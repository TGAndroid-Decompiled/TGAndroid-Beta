package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
public final class gs3 implements Runnable {
    public final byte a;
    public final ls3 b;
    public final z77 c;

    public gs3(ls3 ls3Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = ls3Var;
        this.c = z77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.c;
        ls3 ls3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = ls3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, z77Var.I0().dc_id);
                    executeFast.bindLong(2, z77Var.I0().id);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    long currentTimeMillis = System.currentTimeMillis();
                    int i = z77Var.I0().dc_id;
                    long j = z77Var.I0().id;
                    ls3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + currentTimeMillis + " WHERE hash = " + i + " AND id = " + j).stepThis().dispose();
                    ls3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(z77Var.k.getObjectSize());
                    z77Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = ls3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, z77Var.I0().dc_id);
                    executeFast2.bindLong(3, z77Var.I0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    return;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    return;
                }
        }
    }
}

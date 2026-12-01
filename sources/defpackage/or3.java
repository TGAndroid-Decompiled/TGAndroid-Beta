package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
public final class or3 implements Runnable {
    public final byte a;
    public final tr3 b;
    public final a87 c;

    public or3(tr3 tr3Var, a87 a87Var, byte b) {
        this.a = b;
        this.b = tr3Var;
        this.c = a87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a87 a87Var = this.c;
        tr3 tr3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = tr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, a87Var.F0().dc_id);
                    executeFast.bindLong(2, a87Var.F0().id);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    long currentTimeMillis = System.currentTimeMillis();
                    int i = a87Var.F0().dc_id;
                    long j = a87Var.F0().id;
                    tr3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + currentTimeMillis + " WHERE hash = " + i + " AND id = " + j).stepThis().dispose();
                    tr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(a87Var.k.getObjectSize());
                    a87Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = tr3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, a87Var.F0().dc_id);
                    executeFast2.bindLong(3, a87Var.F0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    return;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                    return;
                }
        }
    }
}

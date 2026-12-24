package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
public final class jt3 implements Runnable {
    public final byte a;
    public final ot3 b;
    public final fc7 c;

    public jt3(ot3 ot3Var, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = ot3Var;
        this.c = fc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fc7 fc7Var = this.c;
        ot3 ot3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = ot3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, fc7Var.I0().dc_id);
                    executeFast.bindLong(2, fc7Var.I0().id);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    long currentTimeMillis = System.currentTimeMillis();
                    int i = fc7Var.I0().dc_id;
                    long j = fc7Var.I0().id;
                    ot3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + currentTimeMillis + " WHERE hash = " + i + " AND id = " + j).stepThis().dispose();
                    ot3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(fc7Var.k.getObjectSize());
                    fc7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = ot3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, fc7Var.I0().dc_id);
                    executeFast2.bindLong(3, fc7Var.I0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
        }
    }
}

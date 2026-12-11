package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
public final class ps3 implements Runnable {
    public final byte a;
    public final us3 b;
    public final ca7 c;

    public ps3(us3 us3Var, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = us3Var;
        this.c = ca7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca7 ca7Var = this.c;
        us3 us3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = us3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, ca7Var.F0().dc_id);
                    executeFast.bindLong(2, ca7Var.F0().id);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    long currentTimeMillis = System.currentTimeMillis();
                    int i = ca7Var.F0().dc_id;
                    long j = ca7Var.F0().id;
                    us3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + currentTimeMillis + " WHERE hash = " + i + " AND id = " + j).stepThis().dispose();
                    us3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ca7Var.k.getObjectSize());
                    ca7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = us3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, ca7Var.F0().dc_id);
                    executeFast2.bindLong(3, ca7Var.F0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    return;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
        }
    }
}

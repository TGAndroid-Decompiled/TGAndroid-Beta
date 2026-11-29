package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
public final class nr3 implements Runnable {
    public final byte a;
    public final sr3 b;
    public final s67 c;

    public nr3(sr3 sr3Var, s67 s67Var, byte b) {
        this.a = b;
        this.b = sr3Var;
        this.c = s67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s67 s67Var = this.c;
        sr3 sr3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = sr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, s67Var.F0().dc_id);
                    executeFast.bindLong(2, s67Var.F0().id);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    long currentTimeMillis = System.currentTimeMillis();
                    int i = s67Var.F0().dc_id;
                    long j = s67Var.F0().id;
                    sr3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + currentTimeMillis + " WHERE hash = " + i + " AND id = " + j).stepThis().dispose();
                    sr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(s67Var.k.getObjectSize());
                    s67Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = sr3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, s67Var.F0().dc_id);
                    executeFast2.bindLong(3, s67Var.F0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    return;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
        }
    }
}

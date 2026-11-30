package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
public final class qq3 implements Runnable {
    public final byte a;
    public final vq3 b;
    public final y57 c;

    public qq3(vq3 vq3Var, y57 y57Var, byte b) {
        this.a = b;
        this.b = vq3Var;
        this.c = y57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y57 y57Var = this.c;
        vq3 vq3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = vq3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, y57Var.F0().dc_id);
                    executeFast.bindLong(2, y57Var.F0().id);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    long currentTimeMillis = System.currentTimeMillis();
                    int i = y57Var.F0().dc_id;
                    long j = y57Var.F0().id;
                    vq3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + currentTimeMillis + " WHERE hash = " + i + " AND id = " + j).stepThis().dispose();
                    vq3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(y57Var.k.getObjectSize());
                    y57Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = vq3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, y57Var.F0().dc_id);
                    executeFast2.bindLong(3, y57Var.F0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    return;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    return;
                }
        }
    }
}

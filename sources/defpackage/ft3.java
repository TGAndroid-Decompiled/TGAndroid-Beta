package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
public final class ft3 implements Runnable {
    public final byte a;
    public final kt3 b;
    public final ab7 c;

    public ft3(kt3 kt3Var, ab7 ab7Var, byte b) {
        this.a = b;
        this.b = kt3Var;
        this.c = ab7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ab7 ab7Var = this.c;
        kt3 kt3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = kt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, ab7Var.F0().dc_id);
                    executeFast.bindLong(2, ab7Var.F0().id);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    long currentTimeMillis = System.currentTimeMillis();
                    int i = ab7Var.F0().dc_id;
                    long j = ab7Var.F0().id;
                    kt3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + currentTimeMillis + " WHERE hash = " + i + " AND id = " + j).stepThis().dispose();
                    kt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ab7Var.k.getObjectSize());
                    ab7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = kt3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, ab7Var.F0().dc_id);
                    executeFast2.bindLong(3, ab7Var.F0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    return;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
        }
    }
}

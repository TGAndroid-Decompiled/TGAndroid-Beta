package defpackage;

import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.TLRPC;
public final class ps6 implements Runnable {
    public final byte a;
    public final nv6 b;
    public final TLRPC.Document c;

    public ps6(nv6 nv6Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = nv6Var;
        this.c = document;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        nv6 nv6Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteDatabase sQLiteDatabase = nv6Var.getMessagesStorage().b;
                    sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                try {
                    SQLiteDatabase sQLiteDatabase2 = nv6Var.getMessagesStorage().b;
                    sQLiteDatabase2.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
        }
    }
}

package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class iu6 implements Runnable {
    public final nv6 a;
    public final long b;
    public final byte c;

    public iu6(nv6 nv6Var, long j, int i) {
        this.a = nv6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        nv6 nv6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = nv6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}

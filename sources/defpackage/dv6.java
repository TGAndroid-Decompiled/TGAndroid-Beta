package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class dv6 implements Runnable {
    public final iw6 a;
    public final long b;
    public final byte c;

    public dv6(iw6 iw6Var, long j, int i) {
        this.a = iw6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        iw6 iw6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = iw6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}

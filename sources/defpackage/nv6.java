package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class nv6 implements Runnable {
    public final sw6 a;
    public final long b;
    public final byte c;

    public nv6(sw6 sw6Var, long j, int i) {
        this.a = sw6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        sw6 sw6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = sw6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}

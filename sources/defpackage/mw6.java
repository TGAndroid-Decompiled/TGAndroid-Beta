package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class mw6 implements Runnable {
    public final rx6 a;
    public final long b;
    public final byte c;

    public mw6(rx6 rx6Var, long j, int i) {
        this.a = rx6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        rx6 rx6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = rx6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}

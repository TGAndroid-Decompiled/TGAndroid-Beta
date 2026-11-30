package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class js6 implements Runnable {
    public final ot6 a;
    public final long b;
    public final byte c;

    public js6(ot6 ot6Var, long j, int i) {
        this.a = ot6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        ot6 ot6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = ot6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}

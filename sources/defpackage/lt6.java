package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class lt6 implements Runnable {
    public final qu6 a;
    public final long b;
    public final byte c;

    public lt6(qu6 qu6Var, long j, int i) {
        this.a = qu6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        qu6 qu6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = qu6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}

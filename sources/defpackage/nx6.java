package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class nx6 implements Runnable {
    public final sy6 a;
    public final long b;
    public final byte c;

    public nx6(sy6 sy6Var, long j, int i) {
        this.a = sy6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        sy6 sy6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = sy6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}

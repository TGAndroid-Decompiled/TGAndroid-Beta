package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class b47 implements Runnable {
    public final i57 a;
    public final long b;
    public final byte c;

    public b47(i57 i57Var, long j, int i) {
        this.a = i57Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        i57 i57Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = i57Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}

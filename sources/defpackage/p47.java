package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class p47 implements Runnable {
    public final x57 a;
    public final long b;
    public final byte c;

    public p47(x57 x57Var, long j, int i) {
        this.a = x57Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        x57 x57Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = x57Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}

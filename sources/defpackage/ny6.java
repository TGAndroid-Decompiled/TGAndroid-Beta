package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class ny6 implements Runnable {
    public final uz6 a;
    public final long b;
    public final byte c;

    public ny6(uz6 uz6Var, long j, int i) {
        this.a = uz6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        uz6 uz6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = uz6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}

package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class kx6 implements Runnable {
    public final py6 a;
    public final long b;
    public final byte c;

    public kx6(py6 py6Var, long j, int i) {
        this.a = py6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        py6 py6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = py6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}

package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class lx6 implements Runnable {
    public final qy6 a;
    public final long b;
    public final byte c;

    public lx6(qy6 qy6Var, long j, int i) {
        this.a = qy6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        qy6 qy6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = qy6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}

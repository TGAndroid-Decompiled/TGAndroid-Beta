package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class hx6 implements Runnable {
    public final my6 a;
    public final long b;
    public final byte c;

    public hx6(my6 my6Var, long j, int i) {
        this.a = my6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        my6 my6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = my6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}

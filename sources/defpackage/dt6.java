package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class dt6 implements Runnable {
    public final iu6 a;
    public final long b;
    public final byte c;

    public dt6(iu6 iu6Var, long j, int i) {
        this.a = iu6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        iu6 iu6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = iu6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}

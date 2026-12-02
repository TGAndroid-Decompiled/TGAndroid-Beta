package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class cv6 implements Runnable {
    public final hw6 a;
    public final long b;
    public final byte c;

    public cv6(hw6 hw6Var, long j, int i) {
        this.a = hw6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        hw6 hw6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = hw6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}

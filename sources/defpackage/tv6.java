package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class tv6 implements Runnable {
    public final yw6 a;
    public final long b;
    public final byte c;

    public tv6(yw6 yw6Var, long j, int i) {
        this.a = yw6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        yw6 yw6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = yw6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}

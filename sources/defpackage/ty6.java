package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class ty6 implements Runnable {
    public final zz6 a;
    public final long b;
    public final byte c;

    public ty6(zz6 zz6Var, long j, int i) {
        this.a = zz6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        zz6 zz6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = zz6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}

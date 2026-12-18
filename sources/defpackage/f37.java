package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class f37 implements Runnable {
    public final l47 a;
    public final long b;
    public final byte c;

    public f37(l47 l47Var, long j, int i) {
        this.a = l47Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        l47 l47Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = l47Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}

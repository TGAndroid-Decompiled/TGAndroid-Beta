package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class ju6 implements Runnable {
    public final ov6 a;
    public final long b;
    public final byte c;

    public ju6(ov6 ov6Var, long j, int i) {
        this.a = ov6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        ov6 ov6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = ov6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}

package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class i47 implements Runnable {
    public final q57 a;
    public final long b;
    public final byte c;

    public i47(q57 q57Var, long j, int i) {
        this.a = q57Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        q57 q57Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = q57Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}

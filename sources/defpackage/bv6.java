package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class bv6 implements Runnable {
    public final gw6 a;
    public final long b;
    public final byte c;

    public bv6(gw6 gw6Var, long j, int i) {
        this.a = gw6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        gw6 gw6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = gw6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}

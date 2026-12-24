package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class dqb implements Runnable {
    public final byte a;
    public final fqb b;
    public final long c;
    public final int d;

    public dqb(fqb fqbVar, long j, int i, byte b) {
        this.a = b;
        this.b = fqbVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        fqb fqbVar = this.b;
        switch (b) {
            case 0:
                et7 et7Var = fqbVar.b;
                SQLiteDatabase sQLiteDatabase = et7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    et7Var.p(th, true);
                    return;
                }
            default:
                et7 et7Var2 = fqbVar.b;
                SQLiteDatabase sQLiteDatabase2 = et7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    et7Var2.p(th2, true);
                    return;
                }
        }
    }
}

package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class gcb implements Runnable {
    public final byte a;
    public final icb b;
    public final long c;
    public final int d;

    public gcb(icb icbVar, long j, int i, byte b) {
        this.a = b;
        this.b = icbVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                pj7 pj7Var = icbVar.b;
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    pj7Var.p(th, true);
                    return;
                }
            default:
                pj7 pj7Var2 = icbVar.b;
                SQLiteDatabase sQLiteDatabase2 = pj7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    pj7Var2.p(th2, true);
                    return;
                }
        }
    }
}

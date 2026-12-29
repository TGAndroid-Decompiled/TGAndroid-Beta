package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class ggb implements Runnable {
    public final byte a;
    public final igb b;
    public final long c;
    public final int d;

    public ggb(igb igbVar, long j, int i, byte b) {
        this.a = b;
        this.b = igbVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        igb igbVar = this.b;
        switch (b) {
            case 0:
                cn7 cn7Var = igbVar.b;
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    cn7Var.p(th, true);
                    return;
                }
            default:
                cn7 cn7Var2 = igbVar.b;
                SQLiteDatabase sQLiteDatabase2 = cn7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    cn7Var2.p(th2, true);
                    return;
                }
        }
    }
}

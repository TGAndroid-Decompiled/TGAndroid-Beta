package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class j9b implements Runnable {
    public final byte a;
    public final l9b b;
    public final long c;
    public final int d;

    public j9b(l9b l9bVar, long j, int i, byte b) {
        this.a = b;
        this.b = l9bVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        l9b l9bVar = this.b;
        switch (b) {
            case 0:
                nh7 nh7Var = l9bVar.b;
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    nh7Var.p(th, true);
                    return;
                }
            default:
                nh7 nh7Var2 = l9bVar.b;
                SQLiteDatabase sQLiteDatabase2 = nh7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    nh7Var2.p(th2, true);
                    return;
                }
        }
    }
}

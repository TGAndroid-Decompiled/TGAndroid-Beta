package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class iab implements Runnable {
    public final byte a;
    public final kab b;
    public final long c;
    public final int d;

    public iab(kab kabVar, long j, int i, byte b) {
        this.a = b;
        this.b = kabVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        kab kabVar = this.b;
        switch (b) {
            case 0:
                uh7 uh7Var = kabVar.b;
                SQLiteDatabase sQLiteDatabase = uh7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    uh7Var.p(th, true);
                    return;
                }
            default:
                uh7 uh7Var2 = kabVar.b;
                SQLiteDatabase sQLiteDatabase2 = uh7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    uh7Var2.p(th2, true);
                    return;
                }
        }
    }
}

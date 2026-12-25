package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class dpb implements Runnable {
    public final byte a;
    public final gpb b;
    public final long c;
    public final int d;

    public dpb(gpb gpbVar, long j, int i, byte b) {
        this.a = b;
        this.b = gpbVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        gpb gpbVar = this.b;
        switch (b) {
            case 0:
                qs7 qs7Var = gpbVar.b;
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    qs7Var.p(th, true);
                    return;
                }
            default:
                qs7 qs7Var2 = gpbVar.b;
                SQLiteDatabase sQLiteDatabase2 = qs7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    qs7Var2.p(th2, true);
                    return;
                }
        }
    }
}

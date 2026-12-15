package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class kgb implements Runnable {
    public final byte a;
    public final mgb b;
    public final long c;
    public final int d;

    public kgb(mgb mgbVar, long j, int i, byte b) {
        this.a = b;
        this.b = mgbVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        mgb mgbVar = this.b;
        switch (b) {
            case 0:
                zl7 zl7Var = mgbVar.b;
                SQLiteDatabase sQLiteDatabase = zl7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    zl7Var.p(th, true);
                    return;
                }
            default:
                zl7 zl7Var2 = mgbVar.b;
                SQLiteDatabase sQLiteDatabase2 = zl7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    zl7Var2.p(th2, true);
                    return;
                }
        }
    }
}

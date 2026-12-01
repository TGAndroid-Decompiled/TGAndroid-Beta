package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class jbb implements Runnable {
    public final byte a;
    public final mbb b;
    public final long c;
    public final int d;

    public jbb(mbb mbbVar, long j, int i, byte b) {
        this.a = b;
        this.b = mbbVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        mbb mbbVar = this.b;
        switch (b) {
            case 0:
                ui7 ui7Var = mbbVar.b;
                SQLiteDatabase sQLiteDatabase = ui7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    ui7Var.p(th, true);
                    return;
                }
            default:
                ui7 ui7Var2 = mbbVar.b;
                SQLiteDatabase sQLiteDatabase2 = ui7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    ui7Var2.p(th2, true);
                    return;
                }
        }
    }
}

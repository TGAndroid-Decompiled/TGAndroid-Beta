package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class mbb implements Runnable {
    public final byte a;
    public final obb b;
    public final long c;
    public final int d;

    public mbb(obb obbVar, long j, int i, byte b) {
        this.a = b;
        this.b = obbVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        obb obbVar = this.b;
        switch (b) {
            case 0:
                vi7 vi7Var = obbVar.b;
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    vi7Var.p(th, true);
                    return;
                }
            default:
                vi7 vi7Var2 = obbVar.b;
                SQLiteDatabase sQLiteDatabase2 = vi7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    vi7Var2.p(th2, true);
                    return;
                }
        }
    }
}

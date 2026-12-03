package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class fcb implements Runnable {
    public final byte a;
    public final hcb b;
    public final long c;
    public final int d;

    public fcb(hcb hcbVar, long j, int i, byte b) {
        this.a = b;
        this.b = hcbVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        hcb hcbVar = this.b;
        switch (b) {
            case 0:
                oj7 oj7Var = hcbVar.b;
                SQLiteDatabase sQLiteDatabase = oj7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    oj7Var.p(th, true);
                    return;
                }
            default:
                oj7 oj7Var2 = hcbVar.b;
                SQLiteDatabase sQLiteDatabase2 = oj7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    oj7Var2.p(th2, true);
                    return;
                }
        }
    }
}

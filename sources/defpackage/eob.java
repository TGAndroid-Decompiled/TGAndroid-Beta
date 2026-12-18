package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class eob implements Runnable {
    public final byte a;
    public final gob b;
    public final long c;
    public final int d;

    public eob(gob gobVar, long j, int i, byte b) {
        this.a = b;
        this.b = gobVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        gob gobVar = this.b;
        switch (b) {
            case 0:
                sr7 sr7Var = gobVar.b;
                SQLiteDatabase sQLiteDatabase = sr7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    sr7Var.p(th, true);
                    return;
                }
            default:
                sr7 sr7Var2 = gobVar.b;
                SQLiteDatabase sQLiteDatabase2 = sr7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    sr7Var2.p(th2, true);
                    return;
                }
        }
    }
}

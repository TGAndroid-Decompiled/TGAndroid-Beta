package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class eeb implements Runnable {
    public final byte a;
    public final heb b;
    public final long c;
    public final int d;

    public eeb(heb hebVar, long j, int i, byte b) {
        this.a = b;
        this.b = hebVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        heb hebVar = this.b;
        switch (b) {
            case 0:
                gk7 gk7Var = hebVar.b;
                SQLiteDatabase sQLiteDatabase = gk7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    gk7Var.p(th, true);
                    return;
                }
            default:
                gk7 gk7Var2 = hebVar.b;
                SQLiteDatabase sQLiteDatabase2 = gk7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    gk7Var2.p(th2, true);
                    return;
                }
        }
    }
}

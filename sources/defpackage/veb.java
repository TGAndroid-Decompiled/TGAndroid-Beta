package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class veb implements Runnable {
    public final byte a;
    public final xeb b;
    public final long c;
    public final int d;

    public veb(xeb xebVar, long j, int i, byte b) {
        this.a = b;
        this.b = xebVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        xeb xebVar = this.b;
        switch (b) {
            case 0:
                zk7 zk7Var = xebVar.b;
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    zk7Var.p(th, true);
                    return;
                }
            default:
                zk7 zk7Var2 = xebVar.b;
                SQLiteDatabase sQLiteDatabase2 = zk7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    zk7Var2.p(th2, true);
                    return;
                }
        }
    }
}

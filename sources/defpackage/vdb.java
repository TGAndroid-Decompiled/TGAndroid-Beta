package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class vdb implements Runnable {
    public final byte a;
    public final ydb b;
    public final long c;
    public final int d;

    public vdb(ydb ydbVar, long j, int i, byte b) {
        this.a = b;
        this.b = ydbVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        ydb ydbVar = this.b;
        switch (b) {
            case 0:
                ak7 ak7Var = ydbVar.b;
                SQLiteDatabase sQLiteDatabase = ak7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    ak7Var.p(th, true);
                    return;
                }
            default:
                ak7 ak7Var2 = ydbVar.b;
                SQLiteDatabase sQLiteDatabase2 = ak7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    ak7Var2.p(th2, true);
                    return;
                }
        }
    }
}

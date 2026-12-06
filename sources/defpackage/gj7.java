package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
public final class gj7 implements Runnable {
    public final byte a;
    public final gk7 b;
    public final long c;
    public final zj7 d;

    public gj7(gk7 gk7Var, long j, zj7 zj7Var, byte b) {
        this.a = b;
        this.b = gk7Var;
        this.c = j;
        this.d = zj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SQLiteCursor sQLiteCursor = null;
        final zj7 zj7Var = this.d;
        long j = this.c;
        gk7 gk7Var = this.b;
        final int i = 0;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = gk7Var.b;
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT COUNT(mid) FROM messages_v2 WHERE uid = " + j, new Object[0]);
                        if (sQLiteCursor.next()) {
                            i = sQLiteCursor.intValue(0);
                        }
                        sQLiteCursor.dispose();
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                int i2 = i;
                                zj7 zj7Var2 = zj7Var;
                                switch (b2) {
                                    case 0:
                                        zj7Var2.a(i2);
                                        return;
                                    default:
                                        zj7Var2.a(i2);
                                        return;
                                }
                            }
                        });
                    } catch (Exception e) {
                        gk7Var.p(e, true);
                        if (sQLiteCursor == null) {
                            return;
                        }
                    }
                    sQLiteCursor.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
            default:
                try {
                    try {
                        final int i2 = -1;
                        if (gk7Var.K.f(j) == null) {
                            sQLiteCursor = gk7Var.b.queryFinalized("SELECT folder_id FROM dialogs WHERE did = ?", Long.valueOf(j));
                            if (sQLiteCursor.next()) {
                                i2 = sQLiteCursor.intValue(0);
                            }
                            sQLiteCursor.dispose();
                        }
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                int i22 = i2;
                                zj7 zj7Var2 = zj7Var;
                                switch (b2) {
                                    case 0:
                                        zj7Var2.a(i22);
                                        return;
                                    default:
                                        zj7Var2.a(i22);
                                        return;
                                }
                            }
                        });
                        if (sQLiteCursor == null) {
                            return;
                        }
                    } catch (Exception e2) {
                        gk7Var.p(e2, true);
                        if (sQLiteCursor == null) {
                            return;
                        }
                    }
                    sQLiteCursor.dispose();
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
        }
    }
}

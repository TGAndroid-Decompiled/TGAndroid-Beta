package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
public final class og7 implements Runnable {
    public final byte a;
    public final nh7 b;
    public final long c;
    public final hh7 d;

    public og7(nh7 nh7Var, long j, hh7 hh7Var, byte b) {
        this.a = b;
        this.b = nh7Var;
        this.c = j;
        this.d = hh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SQLiteCursor sQLiteCursor = null;
        final hh7 hh7Var = this.d;
        long j = this.c;
        nh7 nh7Var = this.b;
        final int i = 0;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = nh7Var.b;
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT COUNT(mid) FROM messages_v2 WHERE uid = " + j, new Object[0]);
                        if (sQLiteCursor.next()) {
                            i = sQLiteCursor.intValue(0);
                        }
                        sQLiteCursor.dispose();
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                int i2 = i;
                                hh7 hh7Var2 = hh7Var;
                                switch (b2) {
                                    case 0:
                                        hh7Var2.a(i2);
                                        return;
                                    default:
                                        hh7Var2.a(i2);
                                        return;
                                }
                            }
                        });
                    } catch (Exception e) {
                        nh7Var.p(e, true);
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
                        if (nh7Var.K.f(j) == null) {
                            sQLiteCursor = nh7Var.b.queryFinalized("SELECT folder_id FROM dialogs WHERE did = ?", Long.valueOf(j));
                            if (sQLiteCursor.next()) {
                                i2 = sQLiteCursor.intValue(0);
                            }
                            sQLiteCursor.dispose();
                        }
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                int i22 = i2;
                                hh7 hh7Var2 = hh7Var;
                                switch (b2) {
                                    case 0:
                                        hh7Var2.a(i22);
                                        return;
                                    default:
                                        hh7Var2.a(i22);
                                        return;
                                }
                            }
                        });
                        if (sQLiteCursor == null) {
                            return;
                        }
                    } catch (Exception e2) {
                        nh7Var.p(e2, true);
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

package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class ngc implements nmb {
    public final byte a;
    public final mx9 b;

    public ngc(mx9 mx9Var, byte b) {
        this.a = b;
        this.b = mx9Var;
    }

    @Override
    public final Object m() {
        SQLiteDatabase a;
        byte b = this.a;
        mx9 mx9Var = this.b;
        switch (b) {
            case 0:
                mx9Var.getClass();
                int i = xk2.e;
                c5d c5dVar = new c5d((byte) 3, false);
                c5dVar.b = null;
                c5dVar.c = new ArrayList();
                c5dVar.d = null;
                c5dVar.e = "";
                HashMap hashMap = new HashMap();
                a = mx9Var.a();
                a.beginTransaction();
                try {
                    xk2 xk2Var = (xk2) mx9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new n98(mx9Var, hashMap, c5dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return xk2Var;
                } finally {
                }
            default:
                long e = mx9Var.b.e() - mx9Var.d.d;
                a = mx9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(e)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        mx9Var.e(i2, ci6.MESSAGE_TOO_OLD, rawQuery.getString(1));
                    }
                    rawQuery.close();
                    int delete = a.delete("events", "timestamp_ms < ?", strArr);
                    a.setTransactionSuccessful();
                    a.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
        }
    }
}

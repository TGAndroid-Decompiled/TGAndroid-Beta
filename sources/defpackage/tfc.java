package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class tfc implements vlb {
    public final byte a;
    public final xw9 b;

    public tfc(xw9 xw9Var, byte b) {
        this.a = b;
        this.b = xw9Var;
    }

    @Override
    public final Object j() {
        SQLiteDatabase a;
        byte b = this.a;
        xw9 xw9Var = this.b;
        switch (b) {
            case 0:
                xw9Var.getClass();
                int i = kk2.e;
                e4d e4dVar = new e4d((byte) 3, false);
                e4dVar.b = null;
                e4dVar.c = new ArrayList();
                e4dVar.d = null;
                e4dVar.e = "";
                HashMap hashMap = new HashMap();
                a = xw9Var.a();
                a.beginTransaction();
                try {
                    kk2 kk2Var = (kk2) xw9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new y88(xw9Var, hashMap, e4dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return kk2Var;
                } finally {
                }
            default:
                long e = xw9Var.b.e() - xw9Var.d.d;
                a = xw9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(e)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        xw9Var.e(i2, ih6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

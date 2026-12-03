package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class ogc implements omb {
    public final byte a;
    public final nx9 b;

    public ogc(nx9 nx9Var, byte b) {
        this.a = b;
        this.b = nx9Var;
    }

    @Override
    public final Object m() {
        SQLiteDatabase a;
        byte b = this.a;
        nx9 nx9Var = this.b;
        switch (b) {
            case 0:
                nx9Var.getClass();
                int i = yk2.e;
                d5d d5dVar = new d5d((byte) 3, false);
                d5dVar.b = null;
                d5dVar.c = new ArrayList();
                d5dVar.d = null;
                d5dVar.e = "";
                HashMap hashMap = new HashMap();
                a = nx9Var.a();
                a.beginTransaction();
                try {
                    yk2 yk2Var = (yk2) nx9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new o98(nx9Var, hashMap, d5dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return yk2Var;
                } finally {
                }
            default:
                long e = nx9Var.b.e() - nx9Var.d.d;
                a = nx9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(e)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        nx9Var.e(i2, ei6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

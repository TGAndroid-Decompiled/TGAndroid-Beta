package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class rfc implements ulb {
    public final byte a;
    public final ww9 b;

    public rfc(ww9 ww9Var, byte b) {
        this.a = b;
        this.b = ww9Var;
    }

    @Override
    public final Object n() {
        SQLiteDatabase a;
        byte b = this.a;
        ww9 ww9Var = this.b;
        switch (b) {
            case 0:
                ww9Var.getClass();
                int i = kk2.e;
                d4d d4dVar = new d4d((byte) 3, false);
                d4dVar.b = null;
                d4dVar.c = new ArrayList();
                d4dVar.d = null;
                d4dVar.e = "";
                HashMap hashMap = new HashMap();
                a = ww9Var.a();
                a.beginTransaction();
                try {
                    kk2 kk2Var = (kk2) ww9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new x88(ww9Var, hashMap, d4dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return kk2Var;
                } finally {
                }
            default:
                long e = ww9Var.b.e() - ww9Var.d.d;
                a = ww9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(e)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        ww9Var.e(i2, jh6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

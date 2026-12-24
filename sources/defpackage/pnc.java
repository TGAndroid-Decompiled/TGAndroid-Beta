package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class pnc implements ftb {
    public final byte a;
    public final w2a b;

    public pnc(w2a w2aVar, byte b) {
        this.a = b;
        this.b = w2aVar;
    }

    @Override
    public final Object n() {
        SQLiteDatabase a;
        byte b = this.a;
        w2a w2aVar = this.b;
        switch (b) {
            case 0:
                w2aVar.getClass();
                int i = sl2.e;
                ?? obj = new Object();
                obj.a = null;
                obj.b = new ArrayList();
                obj.c = null;
                obj.d = "";
                HashMap hashMap = new HashMap();
                a = w2aVar.a();
                a.beginTransaction();
                try {
                    sl2 sl2Var = (sl2) w2a.i(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new ve8(w2aVar, hashMap, (Object) obj, (byte) 10));
                    a.setTransactionSuccessful();
                    return sl2Var;
                } finally {
                }
            default:
                long d = w2aVar.b.d() - w2aVar.d.d;
                a = w2aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(d)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        w2aVar.f(i2, kl6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

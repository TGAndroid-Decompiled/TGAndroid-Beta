package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class mkc implements mqb {
    public final byte a;
    public final x0a b;

    public mkc(x0a x0aVar, byte b) {
        this.a = b;
        this.b = x0aVar;
    }

    @Override
    public final Object m() {
        SQLiteDatabase a;
        byte b = this.a;
        x0a x0aVar = this.b;
        switch (b) {
            case 0:
                x0aVar.getClass();
                int i = sl2.e;
                ?? obj = new Object();
                obj.a = null;
                obj.b = new ArrayList();
                obj.c = null;
                obj.d = "";
                HashMap hashMap = new HashMap();
                a = x0aVar.a();
                a.beginTransaction();
                try {
                    sl2 sl2Var = (sl2) x0a.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new bd8(x0aVar, hashMap, (Object) obj, (byte) 10));
                    a.setTransactionSuccessful();
                    return sl2Var;
                } finally {
                }
            default:
                long c = x0aVar.b.c() - x0aVar.d.d;
                a = x0aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(c)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        x0aVar.e(i2, tk6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class djc implements fpb {
    public final byte a;
    public final a0a b;

    public djc(a0a a0aVar, byte b) {
        this.a = b;
        this.b = a0aVar;
    }

    @Override
    public final Object l() {
        SQLiteDatabase a;
        byte b = this.a;
        a0a a0aVar = this.b;
        switch (b) {
            case 0:
                a0aVar.getClass();
                int i = gl2.e;
                ?? obj = new Object();
                obj.a = null;
                obj.b = new ArrayList();
                obj.c = null;
                obj.d = "";
                HashMap hashMap = new HashMap();
                a = a0aVar.a();
                a.beginTransaction();
                try {
                    gl2 gl2Var = (gl2) a0a.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new ic8(a0aVar, hashMap, (Object) obj, (byte) 10));
                    a.setTransactionSuccessful();
                    return gl2Var;
                } finally {
                }
            default:
                long d = a0aVar.b.d() - a0aVar.d.d;
                a = a0aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(d)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        a0aVar.e(i2, yj6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class tkc implements tqb {
    public final byte a;
    public final a1a b;

    public tkc(a1a a1aVar, byte b) {
        this.a = b;
        this.b = a1aVar;
    }

    @Override
    public final Object m() {
        SQLiteDatabase a;
        byte b = this.a;
        a1a a1aVar = this.b;
        switch (b) {
            case 0:
                a1aVar.getClass();
                int i = sl2.e;
                ?? obj = new Object();
                obj.a = null;
                obj.b = new ArrayList();
                obj.c = null;
                obj.d = "";
                HashMap hashMap = new HashMap();
                a = a1aVar.a();
                a.beginTransaction();
                try {
                    sl2 sl2Var = (sl2) a1a.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new ed8(a1aVar, hashMap, (Object) obj, (byte) 10));
                    a.setTransactionSuccessful();
                    return sl2Var;
                } finally {
                }
            default:
                long c = a1aVar.b.c() - a1aVar.d.d;
                a = a1aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(c)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        a1aVar.e(i2, vk6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

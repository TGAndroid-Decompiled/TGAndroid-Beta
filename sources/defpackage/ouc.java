package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class ouc implements vzb {
    public final byte a;
    public final d9a b;

    public ouc(d9a d9aVar, byte b) {
        this.a = b;
        this.b = d9aVar;
    }

    @Override
    public final Object n() {
        SQLiteDatabase a;
        byte b = this.a;
        d9a d9aVar = this.b;
        switch (b) {
            case 0:
                d9aVar.getClass();
                int i = wn2.e;
                fld fldVar = new fld((byte) 3, false);
                fldVar.b = null;
                fldVar.c = new ArrayList();
                fldVar.d = null;
                fldVar.e = "";
                HashMap hashMap = new HashMap();
                a = d9aVar.a();
                a.beginTransaction();
                try {
                    wn2 wn2Var = (wn2) d9a.l(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new jk8(d9aVar, hashMap, fldVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return wn2Var;
                } finally {
                }
            default:
                long u = d9aVar.b.u() - d9aVar.d.d;
                a = d9aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(u)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        d9aVar.f(i2, jr6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

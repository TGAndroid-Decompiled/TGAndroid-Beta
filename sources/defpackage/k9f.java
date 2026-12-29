package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class k9f implements frb {
    public final byte a;
    public final a2a b;

    public k9f(a2a a2aVar, byte b) {
        this.a = b;
        this.b = a2aVar;
    }

    @Override
    public final Object h() {
        SQLiteDatabase a;
        byte b = this.a;
        a2a a2aVar = this.b;
        switch (b) {
            case 0:
                a2aVar.getClass();
                int i = bl2.e;
                zia ziaVar = new zia((byte) 4, false);
                ziaVar.c = null;
                ziaVar.d = new ArrayList();
                ziaVar.e = null;
                ziaVar.b = "";
                HashMap hashMap = new HashMap();
                a = a2aVar.a();
                a.beginTransaction();
                try {
                    bl2 bl2Var = (bl2) a2a.l(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new ue8(a2aVar, hashMap, ziaVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return bl2Var;
                } finally {
                }
            default:
                long f = a2aVar.b.f() - a2aVar.d.d;
                a = a2aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(f)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        a2aVar.f(i2, tl6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

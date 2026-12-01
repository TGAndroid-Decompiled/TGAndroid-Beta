package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class ofc implements rlb {
    public final byte a;
    public final tw9 b;

    public ofc(tw9 tw9Var, byte b) {
        this.a = b;
        this.b = tw9Var;
    }

    @Override
    public final Object n() {
        SQLiteDatabase a;
        byte b = this.a;
        tw9 tw9Var = this.b;
        switch (b) {
            case 0:
                tw9Var.getClass();
                int i = kk2.e;
                a4d a4dVar = new a4d((byte) 3, false);
                a4dVar.b = null;
                a4dVar.c = new ArrayList();
                a4dVar.d = null;
                a4dVar.e = "";
                HashMap hashMap = new HashMap();
                a = tw9Var.a();
                a.beginTransaction();
                try {
                    kk2 kk2Var = (kk2) tw9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new u88(tw9Var, hashMap, a4dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return kk2Var;
                } finally {
                }
            default:
                long e = tw9Var.b.e() - tw9Var.d.d;
                a = tw9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(e)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        tw9Var.e(i2, ih6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

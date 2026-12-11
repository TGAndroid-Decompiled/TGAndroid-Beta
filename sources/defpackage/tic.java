package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class tic implements bpb {
    public final byte a;
    public final rz9 b;

    public tic(rz9 rz9Var, byte b) {
        this.a = b;
        this.b = rz9Var;
    }

    @Override
    public final Object j() {
        SQLiteDatabase a;
        byte b = this.a;
        rz9 rz9Var = this.b;
        switch (b) {
            case 0:
                rz9Var.getClass();
                int i = gl2.e;
                ?? obj = new Object();
                obj.a = null;
                obj.b = new ArrayList();
                obj.c = null;
                obj.d = "";
                HashMap hashMap = new HashMap();
                a = rz9Var.a();
                a.beginTransaction();
                try {
                    gl2 gl2Var = (gl2) rz9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new zb8(rz9Var, hashMap, (Object) obj, (byte) 10));
                    a.setTransactionSuccessful();
                    return gl2Var;
                } finally {
                }
            default:
                long d = rz9Var.b.d() - rz9Var.d.d;
                a = rz9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(d)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        rz9Var.e(i2, xj6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

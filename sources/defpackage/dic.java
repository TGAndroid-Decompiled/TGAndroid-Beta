package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class dic implements bob {
    public final byte a;
    public final uy9 b;

    public dic(uy9 uy9Var, byte b) {
        this.a = b;
        this.b = uy9Var;
    }

    @Override
    public final Object i() {
        SQLiteDatabase a;
        byte b = this.a;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                uy9Var.getClass();
                int i = xk2.e;
                s6d s6dVar = new s6d((byte) 3, false);
                s6dVar.b = null;
                s6dVar.c = new ArrayList();
                s6dVar.d = null;
                s6dVar.e = "";
                HashMap hashMap = new HashMap();
                a = uy9Var.a();
                a.beginTransaction();
                try {
                    xk2 xk2Var = (xk2) uy9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new wa8(uy9Var, hashMap, s6dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return xk2Var;
                } finally {
                }
            default:
                long e = uy9Var.b.e() - uy9Var.d.d;
                a = uy9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(e)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        uy9Var.e(i2, oi6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

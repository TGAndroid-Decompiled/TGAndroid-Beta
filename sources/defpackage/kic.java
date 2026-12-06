package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class kic implements job {
    public final byte a;
    public final fz9 b;

    public kic(fz9 fz9Var, byte b) {
        this.a = b;
        this.b = fz9Var;
    }

    @Override
    public final Object f() {
        SQLiteDatabase a;
        byte b = this.a;
        fz9 fz9Var = this.b;
        switch (b) {
            case 0:
                fz9Var.getClass();
                int i = cl2.e;
                z6d z6dVar = new z6d((byte) 3, false);
                z6dVar.b = null;
                z6dVar.c = new ArrayList();
                z6dVar.d = null;
                z6dVar.e = "";
                HashMap hashMap = new HashMap();
                a = fz9Var.a();
                a.beginTransaction();
                try {
                    cl2 cl2Var = (cl2) fz9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new db8(fz9Var, hashMap, z6dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return cl2Var;
                } finally {
                }
            default:
                long d = fz9Var.b.d() - fz9Var.d.d;
                a = fz9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(d)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        fz9Var.e(i2, ti6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

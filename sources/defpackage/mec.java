package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class mec implements pkb {
    public final byte a;
    public final uv9 b;

    public mec(uv9 uv9Var, byte b) {
        this.a = b;
        this.b = uv9Var;
    }

    @Override
    public final Object n() {
        SQLiteDatabase a;
        byte b = this.a;
        uv9 uv9Var = this.b;
        switch (b) {
            case 0:
                uv9Var.getClass();
                int i = rj2.e;
                a3d a3dVar = new a3d((byte) 3, false);
                a3dVar.b = null;
                a3dVar.c = new ArrayList();
                a3dVar.d = null;
                a3dVar.e = "";
                HashMap hashMap = new HashMap();
                a = uv9Var.a();
                a.beginTransaction();
                try {
                    rj2 rj2Var = (rj2) uv9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new u78(uv9Var, hashMap, a3dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return rj2Var;
                } finally {
                }
            default:
                long e = uv9Var.b.e() - uv9Var.d.d;
                a = uv9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(e)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        uv9Var.e(i2, lg6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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

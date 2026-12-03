package defpackage;

import android.util.Pair;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class vc7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public vc7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        oj7 oj7Var = (oj7) this.b;
        du7 du7Var = (du7) this.c;
        long j = du7Var.a;
        try {
            SQLiteDatabase sQLiteDatabase = oj7Var.b;
            sQLiteDatabase.executeFast("DELETE FROM story_pushes WHERE uid = " + j).stepThis().dispose();
            SQLitePreparedStatement executeFast = oj7Var.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
            for (Map.Entry entry : du7Var.c.entrySet()) {
                int intValue = ((Integer) entry.getKey()).intValue();
                long longValue = ((Long) ((Pair) entry.getValue()).first).longValue();
                long longValue2 = ((Long) ((Pair) entry.getValue()).second).longValue();
                executeFast.requery();
                executeFast.bindLong(1, j);
                executeFast.bindInteger(2, intValue);
                executeFast.bindLong(3, longValue);
                String str = du7Var.b;
                if (str == null) {
                    str = "";
                    du7Var.b = "";
                }
                executeFast.bindString(4, str);
                executeFast.bindInteger(5, du7Var.d ? 1 : 0);
                executeFast.bindLong(6, longValue2);
                executeFast.step();
            }
            executeFast.dispose();
        } catch (Exception e) {
            oj7Var.p(e, true);
        }
    }

    private final void b() {
        oj7 oj7Var = (oj7) this.b;
        HashMap hashMap = (HashMap) this.c;
        for (nj7 nj7Var : hashMap.keySet()) {
            Integer num = (Integer) hashMap.get(nj7Var);
            num.getClass();
            try {
                SQLiteDatabase sQLiteDatabase = oj7Var.b;
                Locale locale = Locale.US;
                long j = nj7Var.a;
                long j2 = nj7Var.b;
                sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j + " AND topic_id = " + j2 + "), " + num + ") WHERE did = " + j + " AND topic_id = " + j2).stepThis().dispose();
            } catch (SQLiteException e) {
                oj7Var.p(e, true);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc7.run():void");
    }
}

package defpackage;

import android.util.Pair;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class hd7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public hd7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        pj7 pj7Var = (pj7) this.b;
        eu7 eu7Var = (eu7) this.c;
        long j = eu7Var.a;
        try {
            SQLiteDatabase sQLiteDatabase = pj7Var.b;
            sQLiteDatabase.executeFast("DELETE FROM story_pushes WHERE uid = " + j).stepThis().dispose();
            SQLitePreparedStatement executeFast = pj7Var.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
            for (Map.Entry entry : eu7Var.c.entrySet()) {
                int intValue = ((Integer) entry.getKey()).intValue();
                long longValue = ((Long) ((Pair) entry.getValue()).first).longValue();
                long longValue2 = ((Long) ((Pair) entry.getValue()).second).longValue();
                executeFast.requery();
                executeFast.bindLong(1, j);
                executeFast.bindInteger(2, intValue);
                executeFast.bindLong(3, longValue);
                String str = eu7Var.b;
                if (str == null) {
                    str = "";
                    eu7Var.b = "";
                }
                executeFast.bindString(4, str);
                executeFast.bindInteger(5, eu7Var.d ? 1 : 0);
                executeFast.bindLong(6, longValue2);
                executeFast.step();
            }
            executeFast.dispose();
        } catch (Exception e) {
            pj7Var.p(e, true);
        }
    }

    private final void b() {
        pj7 pj7Var = (pj7) this.b;
        HashMap hashMap = (HashMap) this.c;
        for (oj7 oj7Var : hashMap.keySet()) {
            Integer num = (Integer) hashMap.get(oj7Var);
            num.getClass();
            try {
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
                Locale locale = Locale.US;
                long j = oj7Var.a;
                long j2 = oj7Var.b;
                sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j + " AND topic_id = " + j2 + "), " + num + ") WHERE did = " + j + " AND topic_id = " + j2).stepThis().dispose();
            } catch (SQLiteException e) {
                pj7Var.p(e, true);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd7.run():void");
    }
}

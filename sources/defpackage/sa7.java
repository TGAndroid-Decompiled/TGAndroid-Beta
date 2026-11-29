package defpackage;

import android.util.Pair;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class sa7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public sa7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        nh7 nh7Var = (nh7) this.b;
        mr7 mr7Var = (mr7) this.c;
        long j = mr7Var.a;
        try {
            SQLiteDatabase sQLiteDatabase = nh7Var.b;
            sQLiteDatabase.executeFast("DELETE FROM story_pushes WHERE uid = " + j).stepThis().dispose();
            SQLitePreparedStatement executeFast = nh7Var.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
            for (Map.Entry entry : mr7Var.c.entrySet()) {
                int intValue = ((Integer) entry.getKey()).intValue();
                long longValue = ((Long) ((Pair) entry.getValue()).first).longValue();
                long longValue2 = ((Long) ((Pair) entry.getValue()).second).longValue();
                executeFast.requery();
                executeFast.bindLong(1, j);
                executeFast.bindInteger(2, intValue);
                executeFast.bindLong(3, longValue);
                String str = mr7Var.b;
                if (str == null) {
                    str = "";
                    mr7Var.b = "";
                }
                executeFast.bindString(4, str);
                executeFast.bindInteger(5, mr7Var.d ? 1 : 0);
                executeFast.bindLong(6, longValue2);
                executeFast.step();
            }
            executeFast.dispose();
        } catch (Exception e) {
            nh7Var.p(e, true);
        }
    }

    private final void b() {
        nh7 nh7Var = (nh7) this.b;
        HashMap hashMap = (HashMap) this.c;
        for (mh7 mh7Var : hashMap.keySet()) {
            Integer num = (Integer) hashMap.get(mh7Var);
            num.getClass();
            try {
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
                Locale locale = Locale.US;
                long j = mh7Var.a;
                long j2 = mh7Var.b;
                sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j + " AND topic_id = " + j2 + "), " + num + ") WHERE did = " + j + " AND topic_id = " + j2).stepThis().dispose();
            } catch (SQLiteException e) {
                nh7Var.p(e, true);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa7.run():void");
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class pz9 implements Runnable {
    public final byte a;
    public final sz9 b;

    public pz9(sz9 sz9Var, byte b) {
        this.a = b;
        this.b = sz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sz9 sz9Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = wi7.c0(sz9Var.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.stringValue(0);
                        obj.b = queryFinalized.intValue(1);
                        arrayList.add(obj);
                        hashMap.put(obj.a, obj);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new mx9((byte) 2));
                    pm.h3(new yy8(sz9Var, arrayList, hashMap, (byte) 21));
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                try {
                    wi7.c0(sz9Var.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}

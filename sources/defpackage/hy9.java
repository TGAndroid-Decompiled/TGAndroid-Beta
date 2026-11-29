package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class hy9 implements Runnable {
    public final byte a;
    public final ky9 b;

    public hy9(ky9 ky9Var, byte b) {
        this.a = b;
        this.b = ky9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = nh7.a0(ky9Var.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new jo7((byte) 20));
                    hm.c3(new cu9(ky9Var, arrayList, hashMap, (byte) 2));
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                try {
                    nh7.a0(ky9Var.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
        }
    }
}

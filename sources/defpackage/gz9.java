package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class gz9 implements Runnable {
    public final byte a;
    public final jz9 b;

    public gz9(jz9 jz9Var, byte b) {
        this.a = b;
        this.b = jz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jz9 jz9Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = uh7.a0(jz9Var.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new xo7((byte) 20));
                    hl.d3(new oq9(jz9Var, arrayList, hashMap, (byte) 8));
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            default:
                try {
                    uh7.a0(jz9Var.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
        }
    }
}

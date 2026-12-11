package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class d3a implements Runnable {
    public final byte a;
    public final g3a b;

    public d3a(g3a g3aVar, byte b) {
        this.a = b;
        this.b = g3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = zk7.a0(g3aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new or7((byte) 23));
                    am.f3(new ep9(g3aVar, arrayList, hashMap, (byte) 10));
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                try {
                    zk7.a0(g3aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }
}

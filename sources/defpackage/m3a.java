package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class m3a implements Runnable {
    public final byte a;
    public final p3a b;

    public m3a(p3a p3aVar, byte b) {
        this.a = b;
        this.b = p3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p3a p3aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = ml7.a0(p3aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new bs7((byte) 23));
                    bm.f3(new zt9(p3aVar, arrayList, hashMap, (byte) 9));
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                try {
                    ml7.a0(p3aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }
}

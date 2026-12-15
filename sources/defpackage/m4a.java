package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class m4a implements Runnable {
    public final byte a;
    public final p4a b;

    public m4a(p4a p4aVar, byte b) {
        this.a = b;
        this.b = p4aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = zl7.a0(p4aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new ns7((byte) 23));
                    bm.f3(new eq9(p4aVar, arrayList, hashMap, (byte) 12));
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            default:
                try {
                    zl7.a0(p4aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
        }
    }
}

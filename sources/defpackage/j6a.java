package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class j6a implements Runnable {
    public final byte a;
    public final m6a b;

    public j6a(m6a m6aVar, byte b) {
        this.a = b;
        this.b = m6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m6a m6aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = en7.a0(m6aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new wt7((byte) 25));
                    bm.g3(new za9(m6aVar, arrayList, hashMap, (byte) 18));
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                try {
                    en7.a0(m6aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}

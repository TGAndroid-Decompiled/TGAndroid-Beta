package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class j4a implements Runnable {
    public final byte a;
    public final m4a b;

    public j4a(m4a m4aVar, byte b) {
        this.a = b;
        this.b = m4aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m4a m4aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = wl7.a0(m4aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new ks7((byte) 23));
                    bm.f3(new aq9(m4aVar, arrayList, hashMap, (byte) 12));
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                try {
                    wl7.a0(m4aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class j0a implements Runnable {
    public final byte a;
    public final m0a b;

    public j0a(m0a m0aVar, byte b) {
        this.a = b;
        this.b = m0aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m0a m0aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = vi7.a0(m0aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new zp7((byte) 20));
                    gl.d3(new sr9(m0aVar, arrayList, hashMap, (byte) 8));
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                try {
                    vi7.a0(m0aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
        }
    }
}

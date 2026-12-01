package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class f0a implements Runnable {
    public final byte a;
    public final i0a b;

    public f0a(i0a i0aVar, byte b) {
        this.a = b;
        this.b = i0aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i0a i0aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = ui7.a0(i0aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new wp7((byte) 20));
                    gl.d3(new ls9(i0aVar, arrayList, hashMap, (byte) 7));
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                try {
                    ui7.a0(i0aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
        }
    }
}

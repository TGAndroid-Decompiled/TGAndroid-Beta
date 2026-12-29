package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class n5a implements Runnable {
    public final byte a;
    public final q5a b;

    public n5a(q5a q5aVar, byte b) {
        this.a = b;
        this.b = q5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q5a q5aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = cn7.c0(q5aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new k3a((byte) 2));
                    nm.h3(new e49(q5aVar, arrayList, hashMap, (byte) 21));
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                try {
                    cn7.c0(q5aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }
}

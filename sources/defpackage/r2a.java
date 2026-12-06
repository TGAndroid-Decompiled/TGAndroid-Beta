package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class r2a implements Runnable {
    public final byte a;
    public final u2a b;

    public r2a(u2a u2aVar, byte b) {
        this.a = b;
        this.b = u2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u2a u2aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = gk7.a0(u2aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new ir7((byte) 21));
                    ul.e3(new et9(u2aVar, arrayList, hashMap, (byte) 9));
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                try {
                    gk7.a0(u2aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class g2a implements Runnable {
    public final byte a;
    public final j2a b;

    public g2a(j2a j2aVar, byte b) {
        this.a = b;
        this.b = j2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j2a j2aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = ak7.a0(j2aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new cr7((byte) 20));
                    pl.e3(new ts9(j2aVar, arrayList, hashMap, (byte) 9));
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            default:
                try {
                    ak7.a0(j2aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
        }
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class fca implements Runnable {
    public final byte a;
    public final ica b;

    public fca(ica icaVar, byte b) {
        this.a = b;
        this.b = icaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ica icaVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = sr7.a0(icaVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new ku7((byte) 26));
                    cm.f3(new es9(icaVar, arrayList, hashMap));
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                try {
                    sr7.a0(icaVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }
}

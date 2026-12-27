package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class lda implements Runnable {
    public final byte a;
    public final oda b;

    public lda(oda odaVar, byte b) {
        this.a = b;
        this.b = odaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oda odaVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = at7.b0(odaVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new sv7((byte) 28));
                    an.h3(new zc9(odaVar, arrayList, hashMap, (byte) 20));
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                try {
                    at7.b0(odaVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class tda implements Runnable {
    public final byte a;
    public final wda b;

    public tda(wda wdaVar, byte b) {
        this.a = b;
        this.b = wdaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wda wdaVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = et7.a0(wdaVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new wv7((byte) 28));
                    cn.g3(new dd9(wdaVar, arrayList, hashMap, (byte) 20));
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                try {
                    et7.a0(wdaVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
        }
    }
}

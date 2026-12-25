package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class tca implements Runnable {
    public final byte a;
    public final wca b;

    public tca(wca wcaVar, byte b) {
        this.a = b;
        this.b = wcaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wca wcaVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = qs7.a0(wcaVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new iv7((byte) 28));
                    cn.g3(new ig9((Object) wcaVar, arrayList, (Object) hashMap, (byte) 19));
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                try {
                    qs7.a0(wcaVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }
}

package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class bff implements Runnable {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;

    public bff(zpf zpfVar, q3e q3eVar, long j) {
        xgf xgfVar = xgf.UNKNOWN_EVENT;
        this.c = zpfVar;
        this.d = q3eVar;
        this.b = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                hff hffVar = (hff) obj2;
                k0e k0eVar = (k0e) obj;
                HashMap hashMap = hffVar.j;
                l4f l4fVar = l4f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(l4fVar)) {
                    br2 br2Var = new br2((byte) 2);
                    ?? obj3 = new Object();
                    if (br2Var.isEmpty()) {
                        obj3.c = br2Var;
                        hashMap.put(l4fVar, obj3);
                    } else {
                        yf8.d();
                        throw null;
                    }
                }
                tid tidVar = (tid) hashMap.get(l4fVar);
                Long valueOf = Long.valueOf(j);
                br2 br2Var2 = tidVar.c;
                Collection collection = (Collection) br2Var2.get(k0eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        tidVar.d++;
                        br2Var2.put(k0eVar, arrayList);
                    } else {
                        a37.c("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    tidVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (hffVar.c(l4fVar, elapsedRealtime)) {
                    hffVar.i.put(l4fVar, Long.valueOf(elapsedRealtime));
                    ttb.c(1, new znd(hffVar, (byte) 5));
                    return;
                }
                return;
            default:
                zpf zpfVar = (zpf) obj2;
                xgf xgfVar = xgf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                q3e q3eVar = (q3e) obj;
                HashMap hashMap2 = zpfVar.j;
                if (!hashMap2.containsKey(xgfVar)) {
                    br2 br2Var3 = new br2((byte) 1);
                    ?? obj4 = new Object();
                    if (br2Var3.isEmpty()) {
                        obj4.c = br2Var3;
                        hashMap2.put(xgfVar, obj4);
                    } else {
                        yf8.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                br2 br2Var4 = ((ctf) hashMap2.get(xgfVar)).c;
                Collection collection2 = (Collection) br2Var4.get(q3eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        br2Var4.put(q3eVar, arrayList2);
                    } else {
                        a37.c("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (zpfVar.d(xgfVar, elapsedRealtime2)) {
                    zpfVar.i.put(xgfVar, Long.valueOf(elapsedRealtime2));
                    ttb.c(1, new znd(zpfVar));
                    return;
                }
                return;
        }
    }

    public bff(hff hffVar, k0e k0eVar, long j) {
        this.c = hffVar;
        this.d = k0eVar;
        this.b = j;
    }
}

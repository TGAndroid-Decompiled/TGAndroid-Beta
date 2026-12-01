package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class bef implements Runnable {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;

    public bef(zof zofVar, q2e q2eVar, long j) {
        xff xffVar = xff.UNKNOWN_EVENT;
        this.c = zofVar;
        this.d = q2eVar;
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
                hef hefVar = (hef) obj2;
                kzd kzdVar = (kzd) obj;
                HashMap hashMap = hefVar.j;
                n3f n3fVar = n3f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(n3fVar)) {
                    oq2 oq2Var = new oq2((byte) 2);
                    ?? obj3 = new Object();
                    if (oq2Var.isEmpty()) {
                        obj3.c = oq2Var;
                        hashMap.put(n3fVar, obj3);
                    } else {
                        ze8.d();
                        throw null;
                    }
                }
                uhd uhdVar = (uhd) hashMap.get(n3fVar);
                Long valueOf = Long.valueOf(j);
                oq2 oq2Var2 = uhdVar.c;
                Collection collection = (Collection) oq2Var2.get(kzdVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        uhdVar.d++;
                        oq2Var2.put(kzdVar, arrayList);
                    } else {
                        i27.c("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    uhdVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (hefVar.c(n3fVar, elapsedRealtime)) {
                    hefVar.i.put(n3fVar, Long.valueOf(elapsedRealtime));
                    nsb.c(1, new zmd(hefVar, (byte) 5));
                    return;
                }
                return;
            default:
                zof zofVar = (zof) obj2;
                xff xffVar = xff.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                q2e q2eVar = (q2e) obj;
                HashMap hashMap2 = zofVar.j;
                if (!hashMap2.containsKey(xffVar)) {
                    oq2 oq2Var3 = new oq2((byte) 1);
                    ?? obj4 = new Object();
                    if (oq2Var3.isEmpty()) {
                        obj4.c = oq2Var3;
                        hashMap2.put(xffVar, obj4);
                    } else {
                        ze8.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                oq2 oq2Var4 = ((csf) hashMap2.get(xffVar)).c;
                Collection collection2 = (Collection) oq2Var4.get(q2eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        oq2Var4.put(q2eVar, arrayList2);
                    } else {
                        i27.c("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (zofVar.d(xffVar, elapsedRealtime2)) {
                    zofVar.i.put(xffVar, Long.valueOf(elapsedRealtime2));
                    nsb.c(1, new zmd(zofVar));
                    return;
                }
                return;
        }
    }

    public bef(hef hefVar, kzd kzdVar, long j) {
        this.c = hefVar;
        this.d = kzdVar;
        this.b = j;
    }
}

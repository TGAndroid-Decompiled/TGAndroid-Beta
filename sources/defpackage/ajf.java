package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class ajf implements Runnable {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;

    public ajf(ytf ytfVar, p7e p7eVar, long j) {
        vkf vkfVar = vkf.UNKNOWN_EVENT;
        this.c = ytfVar;
        this.d = p7eVar;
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
                gjf gjfVar = (gjf) obj2;
                j4e j4eVar = (j4e) obj;
                HashMap hashMap = gjfVar.j;
                k8f k8fVar = k8f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(k8fVar)) {
                    wr2 wr2Var = new wr2((byte) 2);
                    ?? obj3 = new Object();
                    if (wr2Var.isEmpty()) {
                        obj3.c = wr2Var;
                        hashMap.put(k8fVar, obj3);
                    } else {
                        fd8.h();
                        throw null;
                    }
                }
                tmd tmdVar = (tmd) hashMap.get(k8fVar);
                Long valueOf = Long.valueOf(j);
                wr2 wr2Var2 = tmdVar.c;
                Collection collection = (Collection) wr2Var2.get(j4eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        tmdVar.d++;
                        wr2Var2.put(j4eVar, arrayList);
                    } else {
                        f57.a("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    tmdVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (gjfVar.c(k8fVar, elapsedRealtime)) {
                    gjfVar.i.put(k8fVar, Long.valueOf(elapsedRealtime));
                    c4c.c(1, new j3e(gjfVar, (byte) 3));
                    return;
                }
                return;
            default:
                ytf ytfVar = (ytf) obj2;
                vkf vkfVar = vkf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                p7e p7eVar = (p7e) obj;
                HashMap hashMap2 = ytfVar.j;
                if (!hashMap2.containsKey(vkfVar)) {
                    wr2 wr2Var3 = new wr2((byte) 1);
                    ?? obj4 = new Object();
                    if (wr2Var3.isEmpty()) {
                        obj4.c = wr2Var3;
                        hashMap2.put(vkfVar, obj4);
                    } else {
                        fd8.h();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                wr2 wr2Var4 = ((bxf) hashMap2.get(vkfVar)).c;
                Collection collection2 = (Collection) wr2Var4.get(p7eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        wr2Var4.put(p7eVar, arrayList2);
                    } else {
                        f57.a("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (ytfVar.d(vkfVar, elapsedRealtime2)) {
                    ytfVar.i.put(vkfVar, Long.valueOf(elapsedRealtime2));
                    c4c.c(1, new j3e(ytfVar));
                    return;
                }
                return;
        }
    }

    public ajf(gjf gjfVar, j4e j4eVar, long j) {
        this.c = gjfVar;
        this.d = j4eVar;
        this.b = j;
    }
}

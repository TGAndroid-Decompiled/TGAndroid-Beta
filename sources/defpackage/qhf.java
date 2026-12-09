package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class qhf implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public qhf(nsf nsfVar, e6e e6eVar, long j) {
        ljf ljfVar = ljf.UNKNOWN_EVENT;
        this.c = nsfVar;
        this.d = e6eVar;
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
                whf whfVar = (whf) obj2;
                y2e y2eVar = (y2e) obj;
                HashMap hashMap = whfVar.j;
                a7f a7fVar = a7f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(a7fVar)) {
                    lr2 lr2Var = new lr2((byte) 2);
                    ?? obj3 = new Object();
                    if (lr2Var.isEmpty()) {
                        obj3.c = lr2Var;
                        hashMap.put(a7fVar, obj3);
                    } else {
                        mc8.i();
                        throw null;
                    }
                }
                hld hldVar = (hld) hashMap.get(a7fVar);
                Long valueOf = Long.valueOf(j);
                lr2 lr2Var2 = hldVar.c;
                Collection collection = (Collection) lr2Var2.get(y2eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        hldVar.d++;
                        lr2Var2.put(y2eVar, arrayList);
                    } else {
                        w47.b("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    hldVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (whfVar.c(a7fVar, elapsedRealtime)) {
                    whfVar.i.put(a7fVar, Long.valueOf(elapsedRealtime));
                    kwb.c(1, new y1e(whfVar, (byte) 4));
                    return;
                }
                return;
            default:
                nsf nsfVar = (nsf) obj2;
                ljf ljfVar = ljf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                e6e e6eVar = (e6e) obj;
                HashMap hashMap2 = nsfVar.j;
                if (!hashMap2.containsKey(ljfVar)) {
                    lr2 lr2Var3 = new lr2((byte) 1);
                    ?? obj4 = new Object();
                    if (lr2Var3.isEmpty()) {
                        obj4.c = lr2Var3;
                        hashMap2.put(ljfVar, obj4);
                    } else {
                        mc8.i();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                lr2 lr2Var4 = ((rvf) hashMap2.get(ljfVar)).c;
                Collection collection2 = (Collection) lr2Var4.get(e6eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        lr2Var4.put(e6eVar, arrayList2);
                    } else {
                        w47.b("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (nsfVar.d(ljfVar, elapsedRealtime2)) {
                    nsfVar.i.put(ljfVar, Long.valueOf(elapsedRealtime2));
                    kwb.c(1, new y1e(nsfVar));
                    return;
                }
                return;
        }
    }

    public qhf(whf whfVar, y2e y2eVar, long j) {
        this.c = whfVar;
        this.d = y2eVar;
        this.b = j;
    }
}

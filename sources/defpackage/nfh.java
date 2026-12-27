package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class nfh implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public nfh(lqh lqhVar, f4g f4gVar, long j) {
        jhh jhhVar = jhh.UNKNOWN_EVENT;
        this.c = lqhVar;
        this.d = f4gVar;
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
                tfh tfhVar = (tfh) obj2;
                y0g y0gVar = (y0g) obj;
                HashMap hashMap = tfhVar.j;
                y4h y4hVar = y4h.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(y4hVar)) {
                    wt2 wt2Var = new wt2((byte) 2);
                    ?? obj3 = new Object();
                    if (wt2Var.isEmpty()) {
                        obj3.c = wt2Var;
                        hashMap.put(y4hVar, obj3);
                    } else {
                        lf8.d();
                        throw null;
                    }
                }
                ljf ljfVar = (ljf) hashMap.get(y4hVar);
                Long valueOf = Long.valueOf(j);
                wt2 wt2Var2 = ljfVar.c;
                Collection collection = (Collection) wt2Var2.get(y0gVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        ljfVar.d++;
                        wt2Var2.put(y0gVar, arrayList);
                    } else {
                        bt7.j("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    ljfVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (tfhVar.c(y4hVar, elapsedRealtime)) {
                    tfhVar.i.put(y4hVar, Long.valueOf(elapsedRealtime));
                    kuf.a(1, new mof(tfhVar, (byte) 5));
                    return;
                }
                return;
            default:
                lqh lqhVar = (lqh) obj2;
                jhh jhhVar = jhh.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                f4g f4gVar = (f4g) obj;
                HashMap hashMap2 = lqhVar.j;
                if (!hashMap2.containsKey(jhhVar)) {
                    wt2 wt2Var3 = new wt2((byte) 1);
                    ?? obj4 = new Object();
                    if (wt2Var3.isEmpty()) {
                        obj4.c = wt2Var3;
                        hashMap2.put(jhhVar, obj4);
                    } else {
                        lf8.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                wt2 wt2Var4 = ((oth) hashMap2.get(jhhVar)).c;
                Collection collection2 = (Collection) wt2Var4.get(f4gVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        wt2Var4.put(f4gVar, arrayList2);
                    } else {
                        bt7.j("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (lqhVar.d(jhhVar, elapsedRealtime2)) {
                    lqhVar.i.put(jhhVar, Long.valueOf(elapsedRealtime2));
                    kuf.a(1, new mof(lqhVar));
                    return;
                }
                return;
        }
    }

    public nfh(tfh tfhVar, y0g y0gVar, long j) {
        this.c = tfhVar;
        this.d = y0gVar;
        this.b = j;
    }
}

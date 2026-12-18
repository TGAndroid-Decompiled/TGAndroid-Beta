package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class utf implements Runnable {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;

    public utf(s4g s4gVar, jie jieVar, long j) {
        qvf qvfVar = qvf.UNKNOWN_EVENT;
        this.c = s4gVar;
        this.d = jieVar;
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
                auf aufVar = (auf) obj2;
                cfe cfeVar = (cfe) obj;
                HashMap hashMap = aufVar.j;
                fjf fjfVar = fjf.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(fjfVar)) {
                    bt2 bt2Var = new bt2((byte) 2);
                    ?? obj3 = new Object();
                    if (bt2Var.isEmpty()) {
                        obj3.c = bt2Var;
                        hashMap.put(fjfVar, obj3);
                    } else {
                        ce8.d();
                        throw null;
                    }
                }
                qxd qxdVar = (qxd) hashMap.get(fjfVar);
                Long valueOf = Long.valueOf(j);
                bt2 bt2Var2 = qxdVar.c;
                Collection collection = (Collection) bt2Var2.get(cfeVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        qxdVar.d++;
                        bt2Var2.put(cfeVar, arrayList);
                    } else {
                        tr7.i("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    qxdVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (aufVar.c(fjfVar, elapsedRealtime)) {
                    aufVar.i.put(fjfVar, Long.valueOf(elapsedRealtime));
                    mke.a(1, new cee(aufVar, (byte) 4));
                    return;
                }
                return;
            default:
                s4g s4gVar = (s4g) obj2;
                qvf qvfVar = qvf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                jie jieVar = (jie) obj;
                HashMap hashMap2 = s4gVar.j;
                if (!hashMap2.containsKey(qvfVar)) {
                    bt2 bt2Var3 = new bt2((byte) 1);
                    ?? obj4 = new Object();
                    if (bt2Var3.isEmpty()) {
                        obj4.c = bt2Var3;
                        hashMap2.put(qvfVar, obj4);
                    } else {
                        ce8.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                bt2 bt2Var4 = ((v7g) hashMap2.get(qvfVar)).c;
                Collection collection2 = (Collection) bt2Var4.get(jieVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        bt2Var4.put(jieVar, arrayList2);
                    } else {
                        tr7.i("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (s4gVar.d(qvfVar, elapsedRealtime2)) {
                    s4gVar.i.put(qvfVar, Long.valueOf(elapsedRealtime2));
                    mke.a(1, new cee(s4gVar));
                    return;
                }
                return;
        }
    }

    public utf(auf aufVar, cfe cfeVar, long j) {
        this.c = aufVar;
        this.d = cfeVar;
        this.b = j;
    }
}

package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class mjf implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public mjf(kuf kufVar, b8e b8eVar, long j) {
        hlf hlfVar = hlf.UNKNOWN_EVENT;
        this.c = kufVar;
        this.d = b8eVar;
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
                sjf sjfVar = (sjf) obj2;
                v4e v4eVar = (v4e) obj;
                HashMap hashMap = sjfVar.j;
                w8f w8fVar = w8f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(w8fVar)) {
                    wr2 wr2Var = new wr2((byte) 2);
                    ?? obj3 = new Object();
                    if (wr2Var.isEmpty()) {
                        obj3.c = wr2Var;
                        hashMap.put(w8fVar, obj3);
                    } else {
                        jd8.h();
                        throw null;
                    }
                }
                end endVar = (end) hashMap.get(w8fVar);
                Long valueOf = Long.valueOf(j);
                wr2 wr2Var2 = endVar.c;
                Collection collection = (Collection) wr2Var2.get(v4eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        endVar.d++;
                        wr2Var2.put(v4eVar, arrayList);
                    } else {
                        j57.a("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    endVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (sjfVar.c(w8fVar, elapsedRealtime)) {
                    sjfVar.i.put(w8fVar, Long.valueOf(elapsedRealtime));
                    l4c.c(1, new v3e(sjfVar, (byte) 4));
                    return;
                }
                return;
            default:
                kuf kufVar = (kuf) obj2;
                hlf hlfVar = hlf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                b8e b8eVar = (b8e) obj;
                HashMap hashMap2 = kufVar.j;
                if (!hashMap2.containsKey(hlfVar)) {
                    wr2 wr2Var3 = new wr2((byte) 1);
                    ?? obj4 = new Object();
                    if (wr2Var3.isEmpty()) {
                        obj4.c = wr2Var3;
                        hashMap2.put(hlfVar, obj4);
                    } else {
                        jd8.h();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                wr2 wr2Var4 = ((nxf) hashMap2.get(hlfVar)).c;
                Collection collection2 = (Collection) wr2Var4.get(b8eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        wr2Var4.put(b8eVar, arrayList2);
                    } else {
                        j57.a("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (kufVar.d(hlfVar, elapsedRealtime2)) {
                    kufVar.i.put(hlfVar, Long.valueOf(elapsedRealtime2));
                    l4c.c(1, new v3e(kufVar));
                    return;
                }
                return;
        }
    }

    public mjf(sjf sjfVar, v4e v4eVar, long j) {
        this.c = sjfVar;
        this.d = v4eVar;
        this.b = j;
    }
}

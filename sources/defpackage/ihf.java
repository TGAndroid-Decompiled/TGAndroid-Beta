package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class ihf implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public ihf(fsf fsfVar, x5e x5eVar, long j) {
        djf djfVar = djf.UNKNOWN_EVENT;
        this.c = fsfVar;
        this.d = x5eVar;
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
                ohf ohfVar = (ohf) obj2;
                r2e r2eVar = (r2e) obj;
                HashMap hashMap = ohfVar.j;
                r6f r6fVar = r6f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(r6fVar)) {
                    kr2 kr2Var = new kr2((byte) 2);
                    ?? obj3 = new Object();
                    if (kr2Var.isEmpty()) {
                        obj3.c = kr2Var;
                        hashMap.put(r6fVar, obj3);
                    } else {
                        dc8.i();
                        throw null;
                    }
                }
                ald aldVar = (ald) hashMap.get(r6fVar);
                Long valueOf = Long.valueOf(j);
                kr2 kr2Var2 = aldVar.c;
                Collection collection = (Collection) kr2Var2.get(r2eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        aldVar.d++;
                        kr2Var2.put(r2eVar, arrayList);
                    } else {
                        k47.b("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    aldVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (ohfVar.c(r6fVar, elapsedRealtime)) {
                    ohfVar.i.put(r6fVar, Long.valueOf(elapsedRealtime));
                    gwb.c(1, new r1e(ohfVar, (byte) 3));
                    return;
                }
                return;
            default:
                fsf fsfVar = (fsf) obj2;
                djf djfVar = djf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                x5e x5eVar = (x5e) obj;
                HashMap hashMap2 = fsfVar.j;
                if (!hashMap2.containsKey(djfVar)) {
                    kr2 kr2Var3 = new kr2((byte) 1);
                    ?? obj4 = new Object();
                    if (kr2Var3.isEmpty()) {
                        obj4.c = kr2Var3;
                        hashMap2.put(djfVar, obj4);
                    } else {
                        dc8.i();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                kr2 kr2Var4 = ((jvf) hashMap2.get(djfVar)).c;
                Collection collection2 = (Collection) kr2Var4.get(x5eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        kr2Var4.put(x5eVar, arrayList2);
                    } else {
                        k47.b("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (fsfVar.d(djfVar, elapsedRealtime2)) {
                    fsfVar.i.put(djfVar, Long.valueOf(elapsedRealtime2));
                    gwb.c(1, new r1e(fsfVar));
                    return;
                }
                return;
        }
    }

    public ihf(ohf ohfVar, r2e r2eVar, long j) {
        this.c = ohfVar;
        this.d = r2eVar;
        this.b = j;
    }
}

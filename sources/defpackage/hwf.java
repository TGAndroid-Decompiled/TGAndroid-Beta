package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class hwf implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public hwf(e7g e7gVar, zke zkeVar, long j) {
        dyf dyfVar = dyf.UNKNOWN_EVENT;
        this.c = e7gVar;
        this.d = zkeVar;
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
                nwf nwfVar = (nwf) obj2;
                she sheVar = (she) obj;
                HashMap hashMap = nwfVar.j;
                slf slfVar = slf.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(slfVar)) {
                    eu2 eu2Var = new eu2((byte) 2);
                    ?? obj3 = new Object();
                    if (eu2Var.isEmpty()) {
                        obj3.c = eu2Var;
                        hashMap.put(slfVar, obj3);
                    } else {
                        qf8.d();
                        throw null;
                    }
                }
                e0e e0eVar = (e0e) hashMap.get(slfVar);
                Long valueOf = Long.valueOf(j);
                eu2 eu2Var2 = e0eVar.c;
                Collection collection = (Collection) eu2Var2.get(sheVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        e0eVar.d++;
                        eu2Var2.put(sheVar, arrayList);
                    } else {
                        ft7.h("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    e0eVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (nwfVar.c(slfVar, elapsedRealtime)) {
                    nwfVar.i.put(slfVar, Long.valueOf(elapsedRealtime));
                    ide.a(1, new f5e(nwfVar, (byte) 5));
                    return;
                }
                return;
            default:
                e7g e7gVar = (e7g) obj2;
                dyf dyfVar = dyf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                zke zkeVar = (zke) obj;
                HashMap hashMap2 = e7gVar.j;
                if (!hashMap2.containsKey(dyfVar)) {
                    eu2 eu2Var3 = new eu2((byte) 1);
                    ?? obj4 = new Object();
                    if (eu2Var3.isEmpty()) {
                        obj4.c = eu2Var3;
                        hashMap2.put(dyfVar, obj4);
                    } else {
                        qf8.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                eu2 eu2Var4 = ((hag) hashMap2.get(dyfVar)).c;
                Collection collection2 = (Collection) eu2Var4.get(zkeVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        eu2Var4.put(zkeVar, arrayList2);
                    } else {
                        ft7.h("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (e7gVar.d(dyfVar, elapsedRealtime2)) {
                    e7gVar.i.put(dyfVar, Long.valueOf(elapsedRealtime2));
                    ide.a(1, new f5e(e7gVar));
                    return;
                }
                return;
        }
    }

    public hwf(nwf nwfVar, she sheVar, long j) {
        this.c = nwfVar;
        this.d = sheVar;
        this.b = j;
    }
}

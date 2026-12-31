package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class bhi implements Runnable {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;

    public bhi(xri xriVar, v5h v5hVar, long j) {
        xii xiiVar = xii.UNKNOWN_EVENT;
        this.c = xriVar;
        this.d = v5hVar;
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
                hhi hhiVar = (hhi) obj2;
                o2h o2hVar = (o2h) obj;
                HashMap hashMap = hhiVar.j;
                m6i m6iVar = m6i.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(m6iVar)) {
                    sp2 sp2Var = new sp2((byte) 2);
                    ?? obj3 = new Object();
                    if (sp2Var.isEmpty()) {
                        obj3.c = sp2Var;
                        hashMap.put(m6iVar, obj3);
                    } else {
                        h58.d();
                        throw null;
                    }
                }
                blg blgVar = (blg) hashMap.get(m6iVar);
                Long valueOf = Long.valueOf(j);
                sp2 sp2Var2 = blgVar.c;
                Collection collection = (Collection) sp2Var2.get(o2hVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        blgVar.d++;
                        sp2Var2.put(o2hVar, arrayList);
                    } else {
                        xi7.j("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    blgVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (hhiVar.c(m6iVar, elapsedRealtime)) {
                    hhiVar.i.put(m6iVar, Long.valueOf(elapsedRealtime));
                    emg.a(1, new cgg(hhiVar, (byte) 11));
                    return;
                }
                return;
            default:
                xri xriVar = (xri) obj2;
                xii xiiVar = xii.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                v5h v5hVar = (v5h) obj;
                HashMap hashMap2 = xriVar.j;
                if (!hashMap2.containsKey(xiiVar)) {
                    sp2 sp2Var3 = new sp2((byte) 1);
                    ?? obj4 = new Object();
                    if (sp2Var3.isEmpty()) {
                        obj4.c = sp2Var3;
                        hashMap2.put(xiiVar, obj4);
                    } else {
                        h58.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                sp2 sp2Var4 = ((avi) hashMap2.get(xiiVar)).c;
                Collection collection2 = (Collection) sp2Var4.get(v5hVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        sp2Var4.put(v5hVar, arrayList2);
                    } else {
                        xi7.j("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (xriVar.d(xiiVar, elapsedRealtime2)) {
                    xriVar.i.put(xiiVar, Long.valueOf(elapsedRealtime2));
                    emg.a(1, new cgg(xriVar));
                    return;
                }
                return;
        }
    }

    public bhi(hhi hhiVar, o2h o2hVar, long j) {
        this.c = hhiVar;
        this.d = o2hVar;
        this.b = j;
    }
}

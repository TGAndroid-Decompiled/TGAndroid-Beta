package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class tbf implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public tbf(rmf rmfVar, i0e i0eVar, long j) {
        pdf pdfVar = pdf.UNKNOWN_EVENT;
        this.c = rmfVar;
        this.d = i0eVar;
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
                zbf zbfVar = (zbf) obj2;
                cxd cxdVar = (cxd) obj;
                HashMap hashMap = zbfVar.j;
                e1f e1fVar = e1f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(e1fVar)) {
                    rq2 rq2Var = new rq2((byte) 2);
                    ?? obj3 = new Object();
                    if (rq2Var.isEmpty()) {
                        obj3.c = rq2Var;
                        hashMap.put(e1fVar, obj3);
                    } else {
                        vr8.c();
                        throw null;
                    }
                }
                lfd lfdVar = (lfd) hashMap.get(e1fVar);
                Long valueOf = Long.valueOf(j);
                rq2 rq2Var2 = lfdVar.c;
                Collection collection = (Collection) rq2Var2.get(cxdVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        lfdVar.d++;
                        rq2Var2.put(cxdVar, arrayList);
                    } else {
                        c17.c("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    lfdVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (zbfVar.c(e1fVar, elapsedRealtime)) {
                    zbfVar.i.put(e1fVar, Long.valueOf(elapsedRealtime));
                    yqb.c(1, new cwd(zbfVar, (byte) 3));
                    return;
                }
                return;
            default:
                rmf rmfVar = (rmf) obj2;
                pdf pdfVar = pdf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                i0e i0eVar = (i0e) obj;
                HashMap hashMap2 = rmfVar.j;
                if (!hashMap2.containsKey(pdfVar)) {
                    rq2 rq2Var3 = new rq2((byte) 1);
                    ?? obj4 = new Object();
                    if (rq2Var3.isEmpty()) {
                        obj4.c = rq2Var3;
                        hashMap2.put(pdfVar, obj4);
                    } else {
                        vr8.c();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                rq2 rq2Var4 = ((upf) hashMap2.get(pdfVar)).c;
                Collection collection2 = (Collection) rq2Var4.get(i0eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        rq2Var4.put(i0eVar, arrayList2);
                    } else {
                        c17.c("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (rmfVar.d(pdfVar, elapsedRealtime2)) {
                    rmfVar.i.put(pdfVar, Long.valueOf(elapsedRealtime2));
                    yqb.c(1, new cwd(rmfVar));
                    return;
                }
                return;
        }
    }

    public tbf(zbf zbfVar, cxd cxdVar, long j) {
        this.c = zbfVar;
        this.d = cxdVar;
        this.b = j;
    }
}

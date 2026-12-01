package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class cef implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public cef(apf apfVar, r2e r2eVar, long j) {
        yff yffVar = yff.UNKNOWN_EVENT;
        this.c = apfVar;
        this.d = r2eVar;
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
                ief iefVar = (ief) obj2;
                lzd lzdVar = (lzd) obj;
                HashMap hashMap = iefVar.j;
                o3f o3fVar = o3f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(o3fVar)) {
                    oq2 oq2Var = new oq2((byte) 2);
                    ?? obj3 = new Object();
                    if (oq2Var.isEmpty()) {
                        obj3.c = oq2Var;
                        hashMap.put(o3fVar, obj3);
                    } else {
                        af8.d();
                        throw null;
                    }
                }
                vhd vhdVar = (vhd) hashMap.get(o3fVar);
                Long valueOf = Long.valueOf(j);
                oq2 oq2Var2 = vhdVar.c;
                Collection collection = (Collection) oq2Var2.get(lzdVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        vhdVar.d++;
                        oq2Var2.put(lzdVar, arrayList);
                    } else {
                        h27.c("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    vhdVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (iefVar.c(o3fVar, elapsedRealtime)) {
                    iefVar.i.put(o3fVar, Long.valueOf(elapsedRealtime));
                    psb.c(1, new and(iefVar, (byte) 5));
                    return;
                }
                return;
            default:
                apf apfVar = (apf) obj2;
                yff yffVar = yff.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                r2e r2eVar = (r2e) obj;
                HashMap hashMap2 = apfVar.j;
                if (!hashMap2.containsKey(yffVar)) {
                    oq2 oq2Var3 = new oq2((byte) 1);
                    ?? obj4 = new Object();
                    if (oq2Var3.isEmpty()) {
                        obj4.c = oq2Var3;
                        hashMap2.put(yffVar, obj4);
                    } else {
                        af8.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                oq2 oq2Var4 = ((dsf) hashMap2.get(yffVar)).c;
                Collection collection2 = (Collection) oq2Var4.get(r2eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        oq2Var4.put(r2eVar, arrayList2);
                    } else {
                        h27.c("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (apfVar.d(yffVar, elapsedRealtime2)) {
                    apfVar.i.put(yffVar, Long.valueOf(elapsedRealtime2));
                    psb.c(1, new and(apfVar));
                    return;
                }
                return;
        }
    }

    public cef(ief iefVar, lzd lzdVar, long j) {
        this.c = iefVar;
        this.d = lzdVar;
        this.b = j;
    }
}

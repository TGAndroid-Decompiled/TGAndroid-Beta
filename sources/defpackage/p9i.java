package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class p9i implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public p9i(mki mkiVar, hyg hygVar, long j) {
        kbi kbiVar = kbi.UNKNOWN_EVENT;
        this.c = mkiVar;
        this.d = hygVar;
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
                v9i v9iVar = (v9i) obj2;
                avg avgVar = (avg) obj;
                HashMap hashMap = v9iVar.j;
                yyh yyhVar = yyh.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(yyhVar)) {
                    ir2 ir2Var = new ir2((byte) 2);
                    ?? obj3 = new Object();
                    if (ir2Var.isEmpty()) {
                        obj3.c = ir2Var;
                        hashMap.put(yyhVar, obj3);
                    } else {
                        s98.d();
                        throw null;
                    }
                }
                mdg mdgVar = (mdg) hashMap.get(yyhVar);
                Long valueOf = Long.valueOf(j);
                ir2 ir2Var2 = mdgVar.c;
                Collection collection = (Collection) ir2Var2.get(avgVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        mdgVar.d++;
                        ir2Var2.put(avgVar, arrayList);
                    } else {
                        dn7.j("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    mdgVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (v9iVar.c(yyhVar, elapsedRealtime)) {
                    v9iVar.i.put(yyhVar, Long.valueOf(elapsedRealtime));
                    zkg.a(1, new o9g(v9iVar, (byte) 9));
                    return;
                }
                return;
            default:
                mki mkiVar = (mki) obj2;
                kbi kbiVar = kbi.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                hyg hygVar = (hyg) obj;
                HashMap hashMap2 = mkiVar.j;
                if (!hashMap2.containsKey(kbiVar)) {
                    ir2 ir2Var3 = new ir2((byte) 1);
                    ?? obj4 = new Object();
                    if (ir2Var3.isEmpty()) {
                        obj4.c = ir2Var3;
                        hashMap2.put(kbiVar, obj4);
                    } else {
                        s98.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                ir2 ir2Var4 = ((pni) hashMap2.get(kbiVar)).c;
                Collection collection2 = (Collection) ir2Var4.get(hygVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        ir2Var4.put(hygVar, arrayList2);
                    } else {
                        dn7.j("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (mkiVar.d(kbiVar, elapsedRealtime2)) {
                    mkiVar.i.put(kbiVar, Long.valueOf(elapsedRealtime2));
                    zkg.a(1, new o9g(mkiVar));
                    return;
                }
                return;
        }
    }

    public p9i(v9i v9iVar, avg avgVar, long j) {
        this.c = v9iVar;
        this.d = avgVar;
        this.b = j;
    }
}

package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class rgf implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public rgf(orf orfVar, g5e g5eVar, long j) {
        mif mifVar = mif.UNKNOWN_EVENT;
        this.c = orfVar;
        this.d = g5eVar;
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
                xgf xgfVar = (xgf) obj2;
                a2e a2eVar = (a2e) obj;
                HashMap hashMap = xgfVar.j;
                c6f c6fVar = c6f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(c6fVar)) {
                    cr2 cr2Var = new cr2((byte) 2);
                    ?? obj3 = new Object();
                    if (cr2Var.isEmpty()) {
                        obj3.c = cr2Var;
                        hashMap.put(c6fVar, obj3);
                    } else {
                        ab8.i();
                        throw null;
                    }
                }
                jkd jkdVar = (jkd) hashMap.get(c6fVar);
                Long valueOf = Long.valueOf(j);
                cr2 cr2Var2 = jkdVar.c;
                Collection collection = (Collection) cr2Var2.get(a2eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        jkdVar.d++;
                        cr2Var2.put(a2eVar, arrayList);
                    } else {
                        m37.b("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    jkdVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (xgfVar.c(c6fVar, elapsedRealtime)) {
                    xgfVar.i.put(c6fVar, Long.valueOf(elapsedRealtime));
                    wub.c(1, new ppd(xgfVar, (byte) 5));
                    return;
                }
                return;
            default:
                orf orfVar = (orf) obj2;
                mif mifVar = mif.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                g5e g5eVar = (g5e) obj;
                HashMap hashMap2 = orfVar.j;
                if (!hashMap2.containsKey(mifVar)) {
                    cr2 cr2Var3 = new cr2((byte) 1);
                    ?? obj4 = new Object();
                    if (cr2Var3.isEmpty()) {
                        obj4.c = cr2Var3;
                        hashMap2.put(mifVar, obj4);
                    } else {
                        ab8.i();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                cr2 cr2Var4 = ((suf) hashMap2.get(mifVar)).c;
                Collection collection2 = (Collection) cr2Var4.get(g5eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        cr2Var4.put(g5eVar, arrayList2);
                    } else {
                        m37.b("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (orfVar.d(mifVar, elapsedRealtime2)) {
                    orfVar.i.put(mifVar, Long.valueOf(elapsedRealtime2));
                    wub.c(1, new ppd(orfVar));
                    return;
                }
                return;
        }
    }

    public rgf(xgf xgfVar, a2e a2eVar, long j) {
        this.c = xgfVar;
        this.d = a2eVar;
        this.b = j;
    }
}

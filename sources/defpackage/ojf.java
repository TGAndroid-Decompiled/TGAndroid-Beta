package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class ojf implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public ojf(muf mufVar, d8e d8eVar, long j) {
        jlf jlfVar = jlf.UNKNOWN_EVENT;
        this.c = mufVar;
        this.d = d8eVar;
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
                ujf ujfVar = (ujf) obj2;
                x4e x4eVar = (x4e) obj;
                HashMap hashMap = ujfVar.j;
                y8f y8fVar = y8f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(y8fVar)) {
                    wr2 wr2Var = new wr2((byte) 2);
                    ?? obj3 = new Object();
                    if (wr2Var.isEmpty()) {
                        obj3.c = wr2Var;
                        hashMap.put(y8fVar, obj3);
                    } else {
                        ld8.h();
                        throw null;
                    }
                }
                gnd gndVar = (gnd) hashMap.get(y8fVar);
                Long valueOf = Long.valueOf(j);
                wr2 wr2Var2 = gndVar.c;
                Collection collection = (Collection) wr2Var2.get(x4eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        gndVar.d++;
                        wr2Var2.put(x4eVar, arrayList);
                    } else {
                        l57.a("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    gndVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (ujfVar.c(y8fVar, elapsedRealtime)) {
                    ujfVar.i.put(y8fVar, Long.valueOf(elapsedRealtime));
                    n4c.c(1, new x3e(ujfVar, (byte) 4));
                    return;
                }
                return;
            default:
                muf mufVar = (muf) obj2;
                jlf jlfVar = jlf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                d8e d8eVar = (d8e) obj;
                HashMap hashMap2 = mufVar.j;
                if (!hashMap2.containsKey(jlfVar)) {
                    wr2 wr2Var3 = new wr2((byte) 1);
                    ?? obj4 = new Object();
                    if (wr2Var3.isEmpty()) {
                        obj4.c = wr2Var3;
                        hashMap2.put(jlfVar, obj4);
                    } else {
                        ld8.h();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                wr2 wr2Var4 = ((pxf) hashMap2.get(jlfVar)).c;
                Collection collection2 = (Collection) wr2Var4.get(d8eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        wr2Var4.put(d8eVar, arrayList2);
                    } else {
                        l57.a("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (mufVar.d(jlfVar, elapsedRealtime2)) {
                    mufVar.i.put(jlfVar, Long.valueOf(elapsedRealtime2));
                    n4c.c(1, new x3e(mufVar));
                    return;
                }
                return;
        }
    }

    public ojf(ujf ujfVar, x4e x4eVar, long j) {
        this.c = ujfVar;
        this.d = x4eVar;
        this.b = j;
    }
}

package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class kjf implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public kjf(iuf iufVar, z7e z7eVar, long j) {
        flf flfVar = flf.UNKNOWN_EVENT;
        this.c = iufVar;
        this.d = z7eVar;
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
                qjf qjfVar = (qjf) obj2;
                t4e t4eVar = (t4e) obj;
                HashMap hashMap = qjfVar.j;
                u8f u8fVar = u8f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(u8fVar)) {
                    wr2 wr2Var = new wr2((byte) 2);
                    ?? obj3 = new Object();
                    if (wr2Var.isEmpty()) {
                        obj3.c = wr2Var;
                        hashMap.put(u8fVar, obj3);
                    } else {
                        id8.h();
                        throw null;
                    }
                }
                cnd cndVar = (cnd) hashMap.get(u8fVar);
                Long valueOf = Long.valueOf(j);
                wr2 wr2Var2 = cndVar.c;
                Collection collection = (Collection) wr2Var2.get(t4eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        cndVar.d++;
                        wr2Var2.put(t4eVar, arrayList);
                    } else {
                        i57.a("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    cndVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (qjfVar.c(u8fVar, elapsedRealtime)) {
                    qjfVar.i.put(u8fVar, Long.valueOf(elapsedRealtime));
                    j4c.c(1, new t3e(qjfVar, (byte) 4));
                    return;
                }
                return;
            default:
                iuf iufVar = (iuf) obj2;
                flf flfVar = flf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                z7e z7eVar = (z7e) obj;
                HashMap hashMap2 = iufVar.j;
                if (!hashMap2.containsKey(flfVar)) {
                    wr2 wr2Var3 = new wr2((byte) 1);
                    ?? obj4 = new Object();
                    if (wr2Var3.isEmpty()) {
                        obj4.c = wr2Var3;
                        hashMap2.put(flfVar, obj4);
                    } else {
                        id8.h();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                wr2 wr2Var4 = ((lxf) hashMap2.get(flfVar)).c;
                Collection collection2 = (Collection) wr2Var4.get(z7eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        wr2Var4.put(z7eVar, arrayList2);
                    } else {
                        i57.a("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (iufVar.d(flfVar, elapsedRealtime2)) {
                    iufVar.i.put(flfVar, Long.valueOf(elapsedRealtime2));
                    j4c.c(1, new t3e(iufVar));
                    return;
                }
                return;
        }
    }

    public kjf(qjf qjfVar, t4e t4eVar, long j) {
        this.c = qjfVar;
        this.d = t4eVar;
        this.b = j;
    }
}

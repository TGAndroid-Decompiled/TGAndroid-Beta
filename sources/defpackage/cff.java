package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class cff implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public cff(aqf aqfVar, r3e r3eVar, long j) {
        ygf ygfVar = ygf.UNKNOWN_EVENT;
        this.c = aqfVar;
        this.d = r3eVar;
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
                iff iffVar = (iff) obj2;
                l0e l0eVar = (l0e) obj;
                HashMap hashMap = iffVar.j;
                m4f m4fVar = m4f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(m4fVar)) {
                    br2 br2Var = new br2((byte) 2);
                    ?? obj3 = new Object();
                    if (br2Var.isEmpty()) {
                        obj3.c = br2Var;
                        hashMap.put(m4fVar, obj3);
                    } else {
                        zf8.d();
                        throw null;
                    }
                }
                uid uidVar = (uid) hashMap.get(m4fVar);
                Long valueOf = Long.valueOf(j);
                br2 br2Var2 = uidVar.c;
                Collection collection = (Collection) br2Var2.get(l0eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        uidVar.d++;
                        br2Var2.put(l0eVar, arrayList);
                    } else {
                        b37.c("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    uidVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (iffVar.c(m4fVar, elapsedRealtime)) {
                    iffVar.i.put(m4fVar, Long.valueOf(elapsedRealtime));
                    utb.c(1, new aod(iffVar, (byte) 5));
                    return;
                }
                return;
            default:
                aqf aqfVar = (aqf) obj2;
                ygf ygfVar = ygf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                r3e r3eVar = (r3e) obj;
                HashMap hashMap2 = aqfVar.j;
                if (!hashMap2.containsKey(ygfVar)) {
                    br2 br2Var3 = new br2((byte) 1);
                    ?? obj4 = new Object();
                    if (br2Var3.isEmpty()) {
                        obj4.c = br2Var3;
                        hashMap2.put(ygfVar, obj4);
                    } else {
                        zf8.d();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                br2 br2Var4 = ((dtf) hashMap2.get(ygfVar)).c;
                Collection collection2 = (Collection) br2Var4.get(r3eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        br2Var4.put(r3eVar, arrayList2);
                    } else {
                        b37.c("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (aqfVar.d(ygfVar, elapsedRealtime2)) {
                    aqfVar.i.put(ygfVar, Long.valueOf(elapsedRealtime2));
                    utb.c(1, new aod(aqfVar));
                    return;
                }
                return;
        }
    }

    public cff(iff iffVar, l0e l0eVar, long j) {
        this.c = iffVar;
        this.d = l0eVar;
        this.b = j;
    }
}

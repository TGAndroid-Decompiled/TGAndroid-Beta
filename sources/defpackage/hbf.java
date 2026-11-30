package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class hbf implements Runnable {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;

    public hbf(fmf fmfVar, vzd vzdVar, long j) {
        ddf ddfVar = ddf.UNKNOWN_EVENT;
        this.c = fmfVar;
        this.d = vzdVar;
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
                nbf nbfVar = (nbf) obj2;
                pwd pwdVar = (pwd) obj;
                HashMap hashMap = nbfVar.j;
                s0f s0fVar = s0f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(s0fVar)) {
                    up2 up2Var = new up2((byte) 2);
                    ?? obj3 = new Object();
                    if (up2Var.isEmpty()) {
                        obj3.c = up2Var;
                        hashMap.put(s0fVar, obj3);
                    } else {
                        q09.c();
                        throw null;
                    }
                }
                zed zedVar = (zed) hashMap.get(s0fVar);
                Long valueOf = Long.valueOf(j);
                up2 up2Var2 = zedVar.c;
                Collection collection = (Collection) up2Var2.get(pwdVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (arrayList.add(valueOf)) {
                        zedVar.d++;
                        up2Var2.put(pwdVar, arrayList);
                    } else {
                        l07.e("New Collection violated the Collection spec");
                        return;
                    }
                } else if (collection.add(valueOf)) {
                    zedVar.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (nbfVar.c(s0fVar, elapsedRealtime)) {
                    nbfVar.i.put(s0fVar, Long.valueOf(elapsedRealtime));
                    mqb.c(1, new ake(nbfVar, (byte) 2));
                    return;
                }
                return;
            default:
                fmf fmfVar = (fmf) obj2;
                ddf ddfVar = ddf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                vzd vzdVar = (vzd) obj;
                HashMap hashMap2 = fmfVar.j;
                if (!hashMap2.containsKey(ddfVar)) {
                    up2 up2Var3 = new up2((byte) 1);
                    ?? obj4 = new Object();
                    if (up2Var3.isEmpty()) {
                        obj4.c = up2Var3;
                        hashMap2.put(ddfVar, obj4);
                    } else {
                        q09.c();
                        throw null;
                    }
                }
                Long valueOf2 = Long.valueOf(j);
                up2 up2Var4 = ((ipf) hashMap2.get(ddfVar)).c;
                Collection collection2 = (Collection) up2Var4.get(vzdVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (arrayList2.add(valueOf2)) {
                        up2Var4.put(vzdVar, arrayList2);
                    } else {
                        l07.e("New Collection violated the Collection spec");
                        return;
                    }
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (fmfVar.d(ddfVar, elapsedRealtime2)) {
                    fmfVar.i.put(ddfVar, Long.valueOf(elapsedRealtime2));
                    mqb.c(1, new ake(fmfVar));
                    return;
                }
                return;
        }
    }

    public hbf(nbf nbfVar, pwd pwdVar, long j) {
        this.c = nbfVar;
        this.d = pwdVar;
        this.b = j;
    }
}

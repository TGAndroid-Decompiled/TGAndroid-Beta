package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.data.DataHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
public final class uvd implements Runnable {
    public final byte a;
    public Object b;

    public uvd(uxf uxfVar) {
        this.a = (byte) 8;
        rof rofVar = rof.UNKNOWN_EVENT;
        this.b = uxfVar;
    }

    @Override
    public final void run() {
        d6e d6eVar;
        r2e r2eVar;
        long j;
        m3 m3Var;
        m3 m3Var2;
        double d = 50.0d;
        double d2 = 75.0d;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                bwd bwdVar = (bwd) this.b;
                ej0 ej0Var = bwdVar.d;
                ej0Var.k(0);
                pj0 pj0Var = w2e.i;
                ej0Var.j(24, pj0Var);
                bwdVar.c(pj0Var);
                return;
            case 1:
                w7e w7eVar = (w7e) this.b;
                if (w7eVar != null && (d6eVar = w7eVar.n) != null) {
                    this.b = null;
                    if (d6eVar.isDone()) {
                        Object obj = w7eVar.a;
                        if (obj == null) {
                            if (d6eVar.isDone()) {
                                if (g3e.h.f(w7eVar, null, w7e.h(d6eVar))) {
                                    w7e.j(w7eVar);
                                    return;
                                }
                                return;
                            }
                            p2e p2eVar = new p2e(w7eVar, d6eVar);
                            if (g3e.h.f(w7eVar, null, p2eVar)) {
                                try {
                                    d6eVar.c(p2eVar, g4e.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        r2eVar = new r2e(th);
                                    } catch (Error | Exception unused) {
                                        r2eVar = r2e.b;
                                    }
                                    g3e.h.f(w7eVar, p2eVar, r2eVar);
                                    return;
                                }
                            }
                            obj = w7eVar.a;
                        }
                        if (obj instanceof o2e) {
                            d6eVar.cancel(((o2e) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = w7eVar.r;
                        w7eVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (g3e.h.f(w7eVar, null, new r2e(new TimeoutException(str + ": " + d6eVar.toString())))) {
                            w7e.j(w7eVar);
                        }
                        d6eVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        d6eVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 2:
                List list = ((s7e) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                gbf gbfVar = (gbf) this.b;
                pff pffVar = gbfVar.g;
                if (pffVar != null) {
                    gbfVar.a.a((bnf) gbfVar.c.b(pffVar).a(), 223);
                }
                gbfVar.e();
                return;
            case 4:
                kof kofVar = (kof) this.b;
                HashSet hashSet = kofVar.f;
                SharedPreferences sharedPreferences = kofVar.b;
                HashSet hashSet2 = kofVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = kofVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        kof.i.b("Upload the feature usage report.", new Object[0]);
                        imf l = lmf.l();
                        String str2 = kof.j;
                        l.c();
                        lmf.n((lmf) l.b, str2);
                        String str3 = kofVar.c;
                        l.c();
                        lmf.m((lmf) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        plf l2 = slf.l();
                        l2.c();
                        slf.n((slf) l2.b, arrayList);
                        l2.c();
                        slf.m((slf) l2.b, (lmf) l.a());
                        zmf m = bnf.m();
                        m.c();
                        bnf.s((bnf) m.b, (slf) l2.a());
                        kofVar.a.a((bnf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((mkf) it.next()).a);
                                String j4 = o40.j("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(j4)) {
                                    j4 = o40.j("feature_usage_timestamp_detected_feature_", num);
                                }
                                String j5 = o40.j("feature_usage_timestamp_reported_feature_", num);
                                if (!TextUtils.equals(j4, j5)) {
                                    long j6 = j2;
                                    long j7 = sharedPreferences.getLong(j4, j6);
                                    edit.remove(j4);
                                    if (j7 != j6) {
                                        edit.putLong(j5, j7);
                                    }
                                    j2 = j6;
                                }
                            }
                        }
                        kofVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                cnf cnfVar = (cnf) this.b;
                gcf gcfVar = gcf.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = cnfVar.j;
                oqd oqdVar = (oqd) hashMap.get(gcfVar);
                if (oqdVar != null) {
                    oqd oqdVar2 = oqdVar;
                    iod iodVar = oqdVar2.a;
                    if (iodVar == null) {
                        oqd oqdVar3 = oqdVar2;
                        iod iodVar2 = new iod(oqdVar3, oqdVar3.c);
                        oqdVar2.a = iodVar2;
                        iodVar = iodVar2;
                    }
                    Iterator it2 = iodVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) oqdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(oqdVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(oqdVar, next, list2, (m3) null);
                        }
                        ArrayList arrayList2 = new ArrayList(m3Var);
                        Collections.sort(arrayList2);
                        ?? obj3 = new Object();
                        int size = arrayList2.size();
                        long j8 = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj4 = arrayList2.get(i2);
                            i2++;
                            j8 = ((Long) obj4).longValue() + j8;
                        }
                        obj3.c = Long.valueOf((j8 / arrayList2.size()) & Long.MAX_VALUE);
                        obj3.a = Long.valueOf(cnf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(cnf.a(arrayList2, d2) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(cnf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(cnf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(cnf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        v8f v8fVar = new v8f(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = vbf.TYPE_THIN;
                        b0e b0eVar = new b0e((byte) 4);
                        b0eVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        b0eVar.b = (f8e) next;
                        b0eVar.d = v8fVar;
                        obj5.f = new r8e(b0eVar);
                        m0c.c(1, new ne1(cnfVar, new oy((eq) obj5, 0), gcfVar, cnfVar.b(), (byte) 4));
                        d2 = 75.0d;
                    }
                    hashMap.remove(gcfVar);
                    return;
                }
                return;
            case 6:
                ((mzf) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i3 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                uxf uxfVar = (uxf) this.b;
                rof rofVar = rof.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = uxfVar.j;
                x0g x0gVar = (x0g) hashMap2.get(rofVar);
                if (x0gVar != null) {
                    x0g x0gVar2 = x0gVar;
                    zif zifVar = x0gVar2.a;
                    if (zifVar == null) {
                        x0g x0gVar3 = x0gVar2;
                        zif zifVar2 = new zif(x0gVar3, x0gVar3.c);
                        x0gVar2.a = zifVar2;
                        zifVar = zifVar2;
                    }
                    Iterator it3 = zifVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) x0gVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(x0gVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(x0gVar, next2, list3, m3Var3);
                        }
                        ArrayList arrayList3 = new ArrayList(m3Var2);
                        Collections.sort(arrayList3);
                        ?? obj7 = new Object();
                        int size3 = arrayList3.size();
                        long j9 = 0;
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj8 = arrayList3.get(i4);
                            i4++;
                            j9 = ((Long) obj8).longValue() + j9;
                        }
                        obj7.c = Long.valueOf((j9 / arrayList3.size()) & Long.MAX_VALUE);
                        obj7.a = Long.valueOf(uxf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(uxf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(uxf.a(arrayList3, d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(uxf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(uxf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        fmf fmfVar = new fmf(obj7);
                        int size4 = arrayList3.size();
                        qac qacVar = new qac((byte) 4);
                        qacVar.d = xnf.TYPE_THIN;
                        b0e b0eVar2 = new b0e((byte) 6);
                        b0eVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        b0eVar2.b = (lbe) next2;
                        b0eVar2.d = fmfVar;
                        qacVar.h = new vbe(b0eVar2);
                        uxf uxfVar2 = uxfVar;
                        rof rofVar2 = rofVar;
                        m0c.c(1, new ne1(uxfVar2, new oy(qacVar, 0), rofVar2, uxfVar.c(), (byte) 5));
                        rofVar = rofVar2;
                        uxfVar = uxfVar2;
                        d = 50.0d;
                        i = 3;
                        m3Var3 = null;
                    }
                    hashMap2.remove(rofVar);
                    return;
                }
                return;
        }
    }

    public uvd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public uvd(jod jodVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public uvd() {
        this.a = (byte) 1;
    }
}

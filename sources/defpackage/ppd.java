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
public final class ppd implements Runnable {
    public final byte a;
    public Object b;

    public ppd(orf orfVar) {
        this.a = (byte) 8;
        mif mifVar = mif.UNKNOWN_EVENT;
        this.b = orfVar;
    }

    @Override
    public final void run() {
        xzd xzdVar;
        kwd kwdVar;
        long j;
        m3 m3Var;
        m3 m3Var2;
        double d = 75.0d;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                wpd wpdVar = (wpd) this.b;
                ti0 ti0Var = wpdVar.e;
                ti0Var.k(0);
                fj0 fj0Var = pwd.i;
                ti0Var.j(24, wpdVar.d, fj0Var);
                wpdVar.c(fj0Var);
                return;
            case 1:
                r1e r1eVar = (r1e) this.b;
                if (r1eVar != null && (xzdVar = r1eVar.n) != null) {
                    this.b = null;
                    if (xzdVar.isDone()) {
                        Object obj = r1eVar.a;
                        if (obj == null) {
                            if (xzdVar.isDone()) {
                                if (zwd.h.f(r1eVar, null, r1e.h(xzdVar))) {
                                    r1e.j(r1eVar);
                                    return;
                                }
                                return;
                            }
                            iwd iwdVar = new iwd(r1eVar, xzdVar);
                            if (zwd.h.f(r1eVar, null, iwdVar)) {
                                try {
                                    xzdVar.c(iwdVar, zxd.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        kwdVar = new kwd(th);
                                    } catch (Error | Exception unused) {
                                        kwdVar = kwd.b;
                                    }
                                    zwd.h.f(r1eVar, iwdVar, kwdVar);
                                    return;
                                }
                            }
                            obj = r1eVar.a;
                        }
                        if (obj instanceof hwd) {
                            xzdVar.cancel(((hwd) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = r1eVar.r;
                        r1eVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (zwd.h.f(r1eVar, null, new kwd(new TimeoutException(str + ": " + xzdVar.toString())))) {
                            r1e.j(r1eVar);
                        }
                        xzdVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        xzdVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 2:
                List list = ((n1e) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                c5f c5fVar = (c5f) this.b;
                k9f k9fVar = c5fVar.g;
                if (k9fVar != null) {
                    c5fVar.a.a((wgf) c5fVar.c.b(k9fVar).a(), 223);
                }
                c5fVar.e();
                return;
            case 4:
                fif fifVar = (fif) this.b;
                HashSet hashSet = fifVar.f;
                SharedPreferences sharedPreferences = fifVar.b;
                HashSet hashSet2 = fifVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = fifVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        fif.i.b("Upload the feature usage report.", new Object[0]);
                        dgf l = ggf.l();
                        String str2 = fif.j;
                        l.c();
                        ggf.n((ggf) l.b, str2);
                        String str3 = fifVar.c;
                        l.c();
                        ggf.m((ggf) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        kff l2 = nff.l();
                        l2.c();
                        nff.n((nff) l2.b, arrayList);
                        l2.c();
                        nff.m((nff) l2.b, (ggf) l.a());
                        ugf m = wgf.m();
                        m.c();
                        wgf.s((wgf) m.b, (nff) l2.a());
                        fifVar.a.a((wgf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((hef) it.next()).a);
                                String i2 = a10.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = a10.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = a10.i("feature_usage_timestamp_reported_feature_", num);
                                if (!TextUtils.equals(i2, i3)) {
                                    long j4 = j2;
                                    long j5 = sharedPreferences.getLong(i2, j4);
                                    edit.remove(i2);
                                    if (j5 != j4) {
                                        edit.putLong(i3, j5);
                                    }
                                    j2 = j4;
                                }
                            }
                        }
                        fifVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                xgf xgfVar = (xgf) this.b;
                c6f c6fVar = c6f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = xgfVar.j;
                jkd jkdVar = (jkd) hashMap.get(c6fVar);
                if (jkdVar != null) {
                    jkd jkdVar2 = jkdVar;
                    cid cidVar = jkdVar2.a;
                    if (cidVar == null) {
                        jkd jkdVar3 = jkdVar2;
                        cid cidVar2 = new cid(jkdVar3, jkdVar3.c);
                        jkdVar2.a = cidVar2;
                        cidVar = cidVar2;
                    }
                    Iterator it2 = cidVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) jkdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(jkdVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(jkdVar, next, list2, (m3) null);
                        }
                        ArrayList arrayList2 = new ArrayList(m3Var);
                        Collections.sort(arrayList2);
                        ?? obj3 = new Object();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj4 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj4).longValue() + j6;
                        }
                        obj3.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        obj3.a = Long.valueOf(xgf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(xgf.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(xgf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(xgf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(xgf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        r2f r2fVar = new r2f(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = r5f.TYPE_THIN;
                        c0e c0eVar = new c0e((byte) 1);
                        c0eVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        c0eVar.b = (a2e) next;
                        c0eVar.d = r2fVar;
                        obj5.f = new m2e(c0eVar);
                        wub.c(1, new ee1(xgfVar, new ey((rp) obj5, 0), c6fVar, xgfVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(c6fVar);
                    return;
                }
                return;
            case 6:
                ((gtf) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                orf orfVar = (orf) this.b;
                mif mifVar = mif.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = orfVar.j;
                suf sufVar = (suf) hashMap2.get(mifVar);
                if (sufVar != null) {
                    suf sufVar2 = sufVar;
                    ucf ucfVar = sufVar2.a;
                    if (ucfVar == null) {
                        suf sufVar3 = sufVar2;
                        ucf ucfVar2 = new ucf(sufVar3, sufVar3.c);
                        sufVar2.a = ucfVar2;
                        ucfVar = ucfVar2;
                    }
                    Iterator it3 = ucfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) sufVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(sufVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(sufVar, next2, list3, m3Var3);
                        }
                        ArrayList arrayList3 = new ArrayList(m3Var2);
                        Collections.sort(arrayList3);
                        ?? obj7 = new Object();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj8 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj8).longValue() + j7;
                        }
                        obj7.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        obj7.a = Long.valueOf(orf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(orf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(orf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(orf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(orf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        agf agfVar = new agf(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = shf.TYPE_THIN;
                        c0e c0eVar2 = new c0e((byte) 3);
                        c0eVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        c0eVar2.b = (g5e) next2;
                        c0eVar2.d = agfVar;
                        obj9.h = new q5e(c0eVar2);
                        orf orfVar2 = orfVar;
                        mif mifVar2 = mifVar;
                        wub.c(1, new ee1(orfVar2, new ey((jg4) obj9, 0), mifVar2, orfVar.c(), (byte) 5));
                        mifVar = mifVar2;
                        orfVar = orfVar2;
                        i = 3;
                        m3Var3 = null;
                    }
                    hashMap2.remove(mifVar);
                    return;
                }
                return;
        }
    }

    public ppd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ppd(did didVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public ppd() {
        this.a = (byte) 1;
    }
}

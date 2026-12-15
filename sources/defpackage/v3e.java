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
public final class v3e implements Runnable {
    public final byte a;
    public Object b;

    public v3e(kuf kufVar) {
        this.a = (byte) 7;
        hlf hlfVar = hlf.UNKNOWN_EVENT;
        this.b = kufVar;
    }

    @Override
    public final void run() {
        s2e s2eVar;
        fzd fzdVar;
        long j;
        m3 m3Var;
        m3 m3Var2;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                m4e m4eVar = (m4e) this.b;
                if (m4eVar != null && (s2eVar = m4eVar.n) != null) {
                    this.b = null;
                    if (s2eVar.isDone()) {
                        Object obj = m4eVar.a;
                        if (obj == null) {
                            if (s2eVar.isDone()) {
                                if (uzd.h.f(m4eVar, null, m4e.h(s2eVar))) {
                                    m4e.j(m4eVar);
                                    return;
                                }
                                return;
                            }
                            dzd dzdVar = new dzd(m4eVar, s2eVar);
                            if (uzd.h.f(m4eVar, null, dzdVar)) {
                                try {
                                    s2eVar.c(dzdVar, u0e.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        fzdVar = new fzd(th);
                                    } catch (Error | Exception unused) {
                                        fzdVar = fzd.b;
                                    }
                                    uzd.h.f(m4eVar, dzdVar, fzdVar);
                                    return;
                                }
                            }
                            obj = m4eVar.a;
                        }
                        if (obj instanceof czd) {
                            s2eVar.cancel(((czd) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = m4eVar.r;
                        m4eVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (uzd.h.f(m4eVar, null, new fzd(new TimeoutException(str + ": " + s2eVar.toString())))) {
                            m4e.j(m4eVar);
                        }
                        s2eVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        s2eVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 1:
                List list = ((i4e) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 2:
                w7f w7fVar = (w7f) this.b;
                fcf fcfVar = w7fVar.g;
                if (fcfVar != null) {
                    w7fVar.a.a((rjf) w7fVar.c.b(fcfVar).a(), 223);
                }
                w7fVar.e();
                return;
            case 3:
                alf alfVar = (alf) this.b;
                HashSet hashSet = alfVar.f;
                SharedPreferences sharedPreferences = alfVar.b;
                HashSet hashSet2 = alfVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = alfVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        alf.i.b("Upload the feature usage report.", new Object[0]);
                        yif l = bjf.l();
                        String str2 = alf.j;
                        l.c();
                        bjf.n((bjf) l.b, str2);
                        String str3 = alfVar.c;
                        l.c();
                        bjf.m((bjf) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        fif l2 = iif.l();
                        l2.c();
                        iif.n((iif) l2.b, arrayList);
                        l2.c();
                        iif.m((iif) l2.b, (bjf) l.a());
                        pjf m = rjf.m();
                        m.c();
                        rjf.s((rjf) m.b, (iif) l2.a());
                        alfVar.a.a((rjf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((chf) it.next()).a);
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
                        alfVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                sjf sjfVar = (sjf) this.b;
                w8f w8fVar = w8f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = sjfVar.j;
                end endVar = (end) hashMap.get(w8fVar);
                if (endVar != null) {
                    end endVar2 = endVar;
                    ykd ykdVar = endVar2.a;
                    if (ykdVar == null) {
                        end endVar3 = endVar2;
                        ykd ykdVar2 = new ykd(endVar3, endVar3.c);
                        endVar2.a = ykdVar2;
                        ykdVar = ykdVar2;
                    }
                    Iterator it2 = ykdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) endVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(endVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(endVar, next, list2, (m3) null);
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
                        obj3.a = Long.valueOf(sjf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(sjf.a(arrayList2, 75.0d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(sjf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(sjf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(sjf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        l5f l5fVar = new l5f(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = l8f.TYPE_THIN;
                        byd bydVar = new byd((byte) 3);
                        bydVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        bydVar.b = (v4e) next;
                        bydVar.d = l5fVar;
                        obj5.f = new h5e(bydVar);
                        l4c.c(1, new re1(sjfVar, new oy((eq) obj5, 0), w8fVar, sjfVar.b(), (byte) 4));
                    }
                    hashMap.remove(w8fVar);
                    return;
                }
                return;
            case 5:
                ((cwf) this.b).g(false);
                return;
            case 6:
                DataHolder dataHolder = (DataHolder) this.b;
                int i3 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                kuf kufVar = (kuf) this.b;
                hlf hlfVar = hlf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = kufVar.j;
                nxf nxfVar = (nxf) hashMap2.get(hlfVar);
                if (nxfVar != null) {
                    nxf nxfVar2 = nxfVar;
                    pff pffVar = nxfVar2.a;
                    if (pffVar == null) {
                        nxf nxfVar3 = nxfVar2;
                        pff pffVar2 = new pff(nxfVar3, nxfVar3.c);
                        nxfVar2.a = pffVar2;
                        pffVar = pffVar2;
                    }
                    Iterator it3 = pffVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) nxfVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(nxfVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(nxfVar, next2, list3, m3Var3);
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
                        obj7.a = Long.valueOf(kuf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(kuf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(kuf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(kuf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(kuf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        vif vifVar = new vif(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = nkf.TYPE_THIN;
                        byd bydVar2 = new byd((byte) 5);
                        bydVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        bydVar2.b = (b8e) next2;
                        bydVar2.d = vifVar;
                        obj9.h = new l8e(bydVar2);
                        kuf kufVar2 = kufVar;
                        hlf hlfVar2 = hlfVar;
                        l4c.c(1, new re1(kufVar2, new oy((hh4) obj9, 0), hlfVar2, kufVar.c(), (byte) 5));
                        hlfVar = hlfVar2;
                        kufVar = kufVar2;
                        i = 3;
                        m3Var3 = null;
                    }
                    hashMap2.remove(hlfVar);
                    return;
                }
                return;
        }
    }

    public v3e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public v3e(zkd zkdVar, DataHolder dataHolder) {
        this.a = (byte) 6;
        this.b = dataHolder;
    }

    public v3e() {
        this.a = (byte) 0;
    }
}

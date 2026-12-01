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
public final class and implements Runnable {
    public final byte a;
    public Object b;

    public and(apf apfVar) {
        this.a = (byte) 8;
        yff yffVar = yff.UNKNOWN_EVENT;
        this.b = apfVar;
    }

    @Override
    public final void run() {
        ixd ixdVar;
        wtd wtdVar;
        long j;
        m3 m3Var;
        m3 m3Var2;
        double d = 75.0d;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                hnd hndVar = (hnd) this.b;
                fi0 fi0Var = hndVar.e;
                fi0Var.k(0);
                ri0 ri0Var = bud.i;
                fi0Var.j(24, hndVar.d, ri0Var);
                hndVar.c(ri0Var);
                return;
            case 1:
                czd czdVar = (czd) this.b;
                if (czdVar != null && (ixdVar = czdVar.n) != null) {
                    this.b = null;
                    if (ixdVar.isDone()) {
                        Object obj = czdVar.a;
                        if (obj == null) {
                            if (ixdVar.isDone()) {
                                if (lud.h.f(czdVar, null, czd.h(ixdVar))) {
                                    czd.j(czdVar);
                                    return;
                                }
                                return;
                            }
                            utd utdVar = new utd(czdVar, ixdVar);
                            if (lud.h.f(czdVar, null, utdVar)) {
                                try {
                                    ixdVar.c(utdVar, lvd.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        wtdVar = new wtd(th);
                                    } catch (Error | Exception unused) {
                                        wtdVar = wtd.b;
                                    }
                                    lud.h.f(czdVar, utdVar, wtdVar);
                                    return;
                                }
                            }
                            obj = czdVar.a;
                        }
                        if (obj instanceof ttd) {
                            ixdVar.cancel(((ttd) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = czdVar.r;
                        czdVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (lud.h.f(czdVar, null, new wtd(new TimeoutException(str + ": " + ixdVar.toString())))) {
                            czd.j(czdVar);
                        }
                        ixdVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        ixdVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 2:
                List list = ((yyd) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                o2f o2fVar = (o2f) this.b;
                w6f w6fVar = o2fVar.g;
                if (w6fVar != null) {
                    o2fVar.a.a((hef) o2fVar.c.b(w6fVar).a(), 223);
                }
                o2fVar.e();
                return;
            case 4:
                rff rffVar = (rff) this.b;
                HashSet hashSet = rffVar.f;
                SharedPreferences sharedPreferences = rffVar.b;
                HashSet hashSet2 = rffVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = rffVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        rff.i.b("Upload the feature usage report.", new Object[0]);
                        pdf l = sdf.l();
                        String str2 = rff.j;
                        l.c();
                        sdf.n((sdf) l.b, str2);
                        String str3 = rffVar.c;
                        l.c();
                        sdf.m((sdf) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        wcf l2 = zcf.l();
                        l2.c();
                        zcf.n((zcf) l2.b, arrayList);
                        l2.c();
                        zcf.m((zcf) l2.b, (sdf) l.a());
                        fef m = hef.m();
                        m.c();
                        hef.s((hef) m.b, (zcf) l2.a());
                        rffVar.a.a((hef) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((tbf) it.next()).a);
                                String i2 = m00.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = m00.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = m00.i("feature_usage_timestamp_reported_feature_", num);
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
                        rffVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ief iefVar = (ief) this.b;
                o3f o3fVar = o3f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = iefVar.j;
                vhd vhdVar = (vhd) hashMap.get(o3fVar);
                if (vhdVar != null) {
                    vhd vhdVar2 = vhdVar;
                    pfd pfdVar = vhdVar2.a;
                    if (pfdVar == null) {
                        vhd vhdVar3 = vhdVar2;
                        pfd pfdVar2 = new pfd(vhdVar3, vhdVar3.c);
                        vhdVar2.a = pfdVar2;
                        pfdVar = pfdVar2;
                    }
                    Iterator it2 = pfdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) vhdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(vhdVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(vhdVar, next, list2, (m3) null);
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
                        obj3.a = Long.valueOf(ief.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(ief.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(ief.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(ief.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(ief.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        d0f d0fVar = new d0f(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = d3f.TYPE_THIN;
                        nxd nxdVar = new nxd((byte) 1);
                        nxdVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        nxdVar.b = (lzd) next;
                        nxdVar.d = d0fVar;
                        obj5.f = new xzd(nxdVar);
                        psb.c(1, new rd1(iefVar, new px((dp) obj5, 0), o3fVar, iefVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(o3fVar);
                    return;
                }
                return;
            case 6:
                ((sqf) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                apf apfVar = (apf) this.b;
                yff yffVar = yff.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = apfVar.j;
                dsf dsfVar = (dsf) hashMap2.get(yffVar);
                if (dsfVar != null) {
                    dsf dsfVar2 = dsfVar;
                    gaf gafVar = dsfVar2.a;
                    if (gafVar == null) {
                        dsf dsfVar3 = dsfVar2;
                        gaf gafVar2 = new gaf(dsfVar3, dsfVar3.c);
                        dsfVar2.a = gafVar2;
                        gafVar = gafVar2;
                    }
                    Iterator it3 = gafVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) dsfVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(dsfVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(dsfVar, next2, list3, m3Var3);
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
                        obj7.a = Long.valueOf(apf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(apf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(apf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(apf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(apf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        mdf mdfVar = new mdf(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = eff.TYPE_THIN;
                        nxd nxdVar2 = new nxd((byte) 3);
                        nxdVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        nxdVar2.b = (r2e) next2;
                        nxdVar2.d = mdfVar;
                        obj9.h = new b3e(nxdVar2);
                        apf apfVar2 = apfVar;
                        yff yffVar2 = yffVar;
                        psb.c(1, new rd1(apfVar2, new px((df4) obj9, 0), yffVar2, apfVar.c(), (byte) 5));
                        yffVar = yffVar2;
                        apfVar = apfVar2;
                        i = 3;
                        m3Var3 = null;
                    }
                    hashMap2.remove(yffVar);
                    return;
                }
                return;
        }
    }

    public and(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public and(qfd qfdVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public and() {
        this.a = (byte) 1;
    }
}

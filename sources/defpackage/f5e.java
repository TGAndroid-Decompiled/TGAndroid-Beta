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
public final class f5e implements Runnable {
    public final byte a;
    public Object b;

    public f5e(e7g e7gVar) {
        this.a = (byte) 8;
        dyf dyfVar = dyf.UNKNOWN_EVENT;
        this.b = e7gVar;
    }

    @Override
    public final void run() {
        qfe qfeVar;
        cce cceVar;
        long j;
        m3 m3Var;
        m3 m3Var2;
        double d = 75.0d;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                n5e n5eVar = (n5e) this.b;
                qk0 qk0Var = n5eVar.d;
                qk0Var.k(0);
                bl0 bl0Var = hce.i;
                qk0Var.j(24, bl0Var);
                n5eVar.c(bl0Var);
                return;
            case 1:
                jhe jheVar = (jhe) this.b;
                if (jheVar != null && (qfeVar = jheVar.n) != null) {
                    this.b = null;
                    if (qfeVar.isDone()) {
                        Object obj = jheVar.a;
                        if (obj == null) {
                            if (qfeVar.isDone()) {
                                if (rce.h.f(jheVar, null, jhe.h(qfeVar))) {
                                    jhe.j(jheVar);
                                    return;
                                }
                                return;
                            }
                            ace aceVar = new ace(jheVar, qfeVar);
                            if (rce.h.f(jheVar, null, aceVar)) {
                                try {
                                    qfeVar.c(aceVar, sde.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        cceVar = new cce(th);
                                    } catch (Error | Exception unused) {
                                        cceVar = cce.b;
                                    }
                                    rce.h.f(jheVar, aceVar, cceVar);
                                    return;
                                }
                            }
                            obj = jheVar.a;
                        }
                        if (obj instanceof zbe) {
                            qfeVar.cancel(((zbe) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = jheVar.r;
                        jheVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (rce.h.f(jheVar, null, new cce(new TimeoutException(str + ": " + qfeVar.toString())))) {
                            jhe.j(jheVar);
                        }
                        qfeVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        qfeVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 2:
                List list = ((fhe) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                skf skfVar = (skf) this.b;
                apf apfVar = skfVar.g;
                if (apfVar != null) {
                    skfVar.a.a((mwf) skfVar.c.b(apfVar).a(), 223);
                }
                skfVar.e();
                return;
            case 4:
                wxf wxfVar = (wxf) this.b;
                HashSet hashSet = wxfVar.f;
                SharedPreferences sharedPreferences = wxfVar.b;
                HashSet hashSet2 = wxfVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = wxfVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        wxf.i.b("Upload the feature usage report.", new Object[0]);
                        tvf l = wvf.l();
                        String str2 = wxf.j;
                        l.c();
                        wvf.n((wvf) l.b, str2);
                        String str3 = wxfVar.c;
                        l.c();
                        wvf.m((wvf) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        bvf l2 = dvf.l();
                        l2.c();
                        dvf.n((dvf) l2.b, arrayList);
                        l2.c();
                        dvf.m((dvf) l2.b, (wvf) l.a());
                        kwf m = mwf.m();
                        m.c();
                        mwf.s((mwf) m.b, (dvf) l2.a());
                        wxfVar.a.a((mwf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((xtf) it.next()).a);
                                String i2 = y50.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = y50.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = y50.i("feature_usage_timestamp_reported_feature_", num);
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
                        wxfVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                nwf nwfVar = (nwf) this.b;
                slf slfVar = slf.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = nwfVar.j;
                e0e e0eVar = (e0e) hashMap.get(slfVar);
                if (e0eVar != null) {
                    e0e e0eVar2 = e0eVar;
                    byd bydVar = e0eVar2.a;
                    if (bydVar == null) {
                        e0e e0eVar3 = e0eVar2;
                        byd bydVar2 = new byd(e0eVar3, e0eVar3.c);
                        e0eVar2.a = bydVar2;
                        bydVar = bydVar2;
                    }
                    Iterator it2 = bydVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) e0eVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(e0eVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(e0eVar, next, list2, (m3) null);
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
                        obj3.a = Long.valueOf(nwf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(nwf.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(nwf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(nwf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(nwf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        hif hifVar = new hif(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = hlf.TYPE_THIN;
                        g5e g5eVar = new g5e((byte) 7);
                        g5eVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        g5eVar.b = (she) next;
                        g5eVar.d = hifVar;
                        obj5.f = new eie(g5eVar);
                        ide.a(1, new ig1(nwfVar, new tz((fr) obj5, 0), slfVar, nwfVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(slfVar);
                    return;
                }
                return;
            case 6:
                ((w8g) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                e7g e7gVar = (e7g) this.b;
                dyf dyfVar = dyf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = e7gVar.j;
                hag hagVar = (hag) hashMap2.get(dyfVar);
                if (hagVar != null) {
                    hag hagVar2 = hagVar;
                    ksf ksfVar = hagVar2.a;
                    if (ksfVar == null) {
                        hag hagVar3 = hagVar2;
                        ksf ksfVar2 = new ksf(hagVar3, hagVar3.c);
                        hagVar2.a = ksfVar2;
                        ksfVar = ksfVar2;
                    }
                    Iterator it3 = ksfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) hagVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(hagVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(hagVar, next2, list3, m3Var3);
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
                        obj7.a = Long.valueOf(e7g.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(e7g.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(e7g.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(e7g.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(e7g.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        qvf qvfVar = new qvf(obj7);
                        int size4 = arrayList3.size();
                        oic oicVar = new oic((byte) 4);
                        oicVar.d = jxf.TYPE_THIN;
                        g5e g5eVar2 = new g5e((byte) 9);
                        g5eVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        g5eVar2.b = (zke) next2;
                        g5eVar2.d = qvfVar;
                        oicVar.h = new jle(g5eVar2);
                        e7g e7gVar2 = e7gVar;
                        dyf dyfVar2 = dyfVar;
                        ide.a(1, new ig1(e7gVar2, new tz(oicVar, 0), dyfVar2, e7gVar.c(), (byte) 5));
                        dyfVar = dyfVar2;
                        e7gVar = e7gVar2;
                        m3Var3 = null;
                        i = 3;
                    }
                    hashMap2.remove(dyfVar);
                    return;
                }
                return;
        }
    }

    public f5e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public f5e(cyd cydVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public f5e() {
        this.a = (byte) 1;
    }
}

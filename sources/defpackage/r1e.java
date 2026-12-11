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
public final class r1e implements Runnable {
    public final byte a;
    public final Object b;

    public r1e(fsf fsfVar) {
        this.a = (byte) 6;
        djf djfVar = djf.UNKNOWN_EVENT;
        this.b = fsfVar;
    }

    @Override
    public final void run() {
        long j;
        m3 m3Var;
        m3 m3Var2;
        byte b = this.a;
        double d = 75.0d;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                List list = ((e2e) obj).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 1:
                r5f r5fVar = (r5f) obj;
                aaf aafVar = r5fVar.g;
                if (aafVar != null) {
                    r5fVar.a.a((nhf) r5fVar.c.b(aafVar).a(), 223);
                }
                r5fVar.e();
                return;
            case 2:
                wif wifVar = (wif) obj;
                HashSet hashSet = wifVar.f;
                SharedPreferences sharedPreferences = wifVar.b;
                HashSet hashSet2 = wifVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = wifVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        wif.i.b("Upload the feature usage report.", new Object[0]);
                        ugf l = xgf.l();
                        String str = wif.j;
                        l.c();
                        xgf.n((xgf) l.b, str);
                        String str2 = wifVar.c;
                        l.c();
                        xgf.m((xgf) l.b, str2);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        bgf l2 = egf.l();
                        l2.c();
                        egf.n((egf) l2.b, arrayList);
                        l2.c();
                        egf.m((egf) l2.b, (xgf) l.a());
                        lhf m = nhf.m();
                        m.c();
                        nhf.s((nhf) m.b, (egf) l2.a());
                        wifVar.a.a((nhf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((yef) it.next()).a);
                                String i2 = j10.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = j10.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = j10.i("feature_usage_timestamp_reported_feature_", num);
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
                        wifVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ohf ohfVar = (ohf) obj;
                HashMap hashMap = ohfVar.j;
                r6f r6fVar = r6f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                ald aldVar = (ald) hashMap.get(r6fVar);
                if (aldVar != null) {
                    ald aldVar2 = aldVar;
                    tid tidVar = aldVar2.a;
                    if (tidVar == null) {
                        ald aldVar3 = aldVar2;
                        tid tidVar2 = new tid(aldVar3, aldVar3.c);
                        aldVar2.a = tidVar2;
                        tidVar = tidVar2;
                    }
                    Iterator it2 = tidVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) aldVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(aldVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(aldVar, next, list2, (m3) null);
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
                        obj3.a = Long.valueOf(ohf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(ohf.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(ohf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(ohf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(ohf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        g3f g3fVar = new g3f(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = g6f.TYPE_THIN;
                        r0e r0eVar = new r0e((byte) 2);
                        r0eVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        r0eVar.b = (r2e) next;
                        r0eVar.d = g3fVar;
                        obj5.f = new d3e(r0eVar);
                        ohf ohfVar2 = ohfVar;
                        r6f r6fVar2 = r6fVar;
                        gwb.c(1, new ne1(ohfVar2, new ny((dq) obj5, 0), r6fVar2, ohfVar.b(), (byte) 4));
                        r6fVar = r6fVar2;
                        ohfVar = ohfVar2;
                        d = 75.0d;
                    }
                    hashMap.remove(r6fVar);
                    return;
                }
                return;
            case 4:
                ((xtf) obj).g(false);
                return;
            case 5:
                DataHolder dataHolder = (DataHolder) obj;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                fsf fsfVar = (fsf) obj;
                djf djfVar = djf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = fsfVar.j;
                jvf jvfVar = (jvf) hashMap2.get(djfVar);
                if (jvfVar != null) {
                    jvf jvfVar2 = jvfVar;
                    ldf ldfVar = jvfVar2.a;
                    if (ldfVar == null) {
                        jvf jvfVar3 = jvfVar2;
                        ldf ldfVar2 = new ldf(jvfVar3, jvfVar3.c);
                        jvfVar2.a = ldfVar2;
                        ldfVar = ldfVar2;
                    }
                    Iterator it3 = ldfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) jvfVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(jvfVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(jvfVar, next2, list3, m3Var3);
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
                        obj7.a = Long.valueOf(fsf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(fsf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(fsf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(fsf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(fsf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        rgf rgfVar = new rgf(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = jif.TYPE_THIN;
                        r0e r0eVar2 = new r0e((byte) 4);
                        r0eVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        r0eVar2.b = (x5e) next2;
                        r0eVar2.d = rgfVar;
                        obj9.h = new h6e(r0eVar2);
                        fsf fsfVar2 = fsfVar;
                        djf djfVar2 = djfVar;
                        gwb.c(1, new ne1(fsfVar2, new ny((qg4) obj9, 0), djfVar2, fsfVar.c(), (byte) 5));
                        djfVar = djfVar2;
                        fsfVar = fsfVar2;
                        m3Var3 = null;
                        i = 3;
                    }
                    hashMap2.remove(djfVar);
                    return;
                }
                return;
        }
    }

    public r1e(uid uidVar, DataHolder dataHolder) {
        this.a = (byte) 5;
        this.b = dataHolder;
    }

    public r1e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

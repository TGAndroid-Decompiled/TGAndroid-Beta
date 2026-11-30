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
public final class ixd implements Runnable {
    public final byte a;
    public final Object b;

    public ixd(xnf xnfVar) {
        this.a = (byte) 6;
        vef vefVar = vef.UNKNOWN_EVENT;
        this.b = xnfVar;
    }

    @Override
    public final void run() {
        long j;
        m3 m3Var;
        m3 m3Var2;
        byte b = this.a;
        double d = 75.0d;
        m3 m3Var3 = null;
        int i = 3;
        long j2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                List list = ((vxd) obj).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 1:
                l1f l1fVar = (l1f) obj;
                t5f t5fVar = l1fVar.g;
                if (t5fVar != null) {
                    l1fVar.a.a((edf) l1fVar.c.b(t5fVar).a(), 223);
                }
                l1fVar.e();
                return;
            case 2:
                oef oefVar = (oef) obj;
                HashSet hashSet = oefVar.f;
                SharedPreferences sharedPreferences = oefVar.b;
                HashSet hashSet2 = oefVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = oefVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        oef.i.b("Upload the feature usage report.", new Object[0]);
                        mcf l = pcf.l();
                        String str = oef.j;
                        l.c();
                        pcf.n((pcf) l.b, str);
                        String str2 = oefVar.c;
                        l.c();
                        pcf.m((pcf) l.b, str2);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        tbf l2 = wbf.l();
                        l2.c();
                        wbf.n((wbf) l2.b, arrayList);
                        l2.c();
                        wbf.m((wbf) l2.b, (pcf) l.a());
                        cdf m = edf.m();
                        m.c();
                        edf.s((edf) m.b, (wbf) l2.a());
                        oefVar.a.a((edf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((qaf) it.next()).a);
                                String i2 = b00.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = b00.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = b00.i("feature_usage_timestamp_reported_feature_", num);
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
                        oefVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                fdf fdfVar = (fdf) obj;
                HashMap hashMap = fdfVar.j;
                l2f l2fVar = l2f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                rgd rgdVar = (rgd) hashMap.get(l2fVar);
                if (rgdVar != null) {
                    rgd rgdVar2 = rgdVar;
                    led ledVar = rgdVar2.a;
                    if (ledVar == null) {
                        rgd rgdVar3 = rgdVar2;
                        led ledVar2 = new led(rgdVar3, rgdVar3.c);
                        rgdVar2.a = ledVar2;
                        ledVar = ledVar2;
                    }
                    Iterator it2 = ledVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) rgdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(rgdVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(rgdVar, next, list2, (m3) null);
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
                        obj3.a = Long.valueOf(fdf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(fdf.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(fdf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(fdf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(fdf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        aze azeVar = new aze(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = a2f.TYPE_THIN;
                        jwd jwdVar = new jwd((byte) 1);
                        jwdVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        jwdVar.b = (iyd) next;
                        jwdVar.d = azeVar;
                        obj5.f = new uyd(jwdVar);
                        fdf fdfVar2 = fdfVar;
                        l2f l2fVar2 = l2fVar;
                        irb.c(1, new fd1(fdfVar2, new qx((ep) obj5, 0), l2fVar2, fdfVar.b(), (byte) 3));
                        l2fVar = l2fVar2;
                        fdfVar = fdfVar2;
                        d = 75.0d;
                    }
                    hashMap.remove(l2fVar);
                    return;
                }
                return;
            case 4:
                ((ppf) obj).g(false);
                return;
            case 5:
                DataHolder dataHolder = (DataHolder) obj;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                xnf xnfVar = (xnf) obj;
                vef vefVar = vef.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = xnfVar.j;
                arf arfVar = (arf) hashMap2.get(vefVar);
                if (arfVar != null) {
                    arf arfVar2 = arfVar;
                    d9f d9fVar = arfVar2.a;
                    if (d9fVar == null) {
                        arf arfVar3 = arfVar2;
                        d9f d9fVar2 = new d9f(arfVar3, arfVar3.c);
                        arfVar2.a = d9fVar2;
                        d9fVar = d9fVar2;
                    }
                    Iterator it3 = d9fVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) arfVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(arfVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(arfVar, next2, list3, m3Var3);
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
                        obj7.a = Long.valueOf(xnf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(xnf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(xnf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(xnf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(xnf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        jcf jcfVar = new jcf(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = bef.TYPE_THIN;
                        jwd jwdVar2 = new jwd((byte) 3);
                        jwdVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        jwdVar2.b = (o1e) next2;
                        jwdVar2.d = jcfVar;
                        obj9.h = new y1e(jwdVar2);
                        xnf xnfVar2 = xnfVar;
                        vef vefVar2 = vefVar;
                        irb.c(1, new fd1(xnfVar2, new qx((ie4) obj9, 0), vefVar2, xnfVar.c(), (byte) 4));
                        vefVar = vefVar2;
                        xnfVar = xnfVar2;
                        m3Var3 = null;
                        i = 3;
                    }
                    hashMap2.remove(vefVar);
                    return;
                }
                return;
        }
    }

    public ixd(med medVar, DataHolder dataHolder) {
        this.a = (byte) 5;
        this.b = dataHolder;
    }

    public ixd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

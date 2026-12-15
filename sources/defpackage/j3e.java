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
public final class j3e implements Runnable {
    public final byte a;
    public final Object b;

    public j3e(ytf ytfVar) {
        this.a = (byte) 6;
        vkf vkfVar = vkf.UNKNOWN_EVENT;
        this.b = ytfVar;
    }

    @Override
    public final void run() {
        long j;
        m3 m3Var;
        m3 m3Var2;
        byte b = this.a;
        m3 m3Var3 = null;
        int i = 3;
        long j2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                List list = ((w3e) obj).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 1:
                k7f k7fVar = (k7f) obj;
                tbf tbfVar = k7fVar.g;
                if (tbfVar != null) {
                    k7fVar.a.a((fjf) k7fVar.c.b(tbfVar).a(), 223);
                }
                k7fVar.e();
                return;
            case 2:
                okf okfVar = (okf) obj;
                HashSet hashSet = okfVar.f;
                SharedPreferences sharedPreferences = okfVar.b;
                HashSet hashSet2 = okfVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = okfVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        okf.i.b("Upload the feature usage report.", new Object[0]);
                        mif l = pif.l();
                        String str = okf.j;
                        l.c();
                        pif.n((pif) l.b, str);
                        String str2 = okfVar.c;
                        l.c();
                        pif.m((pif) l.b, str2);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        thf l2 = whf.l();
                        l2.c();
                        whf.n((whf) l2.b, arrayList);
                        l2.c();
                        whf.m((whf) l2.b, (pif) l.a());
                        djf m = fjf.m();
                        m.c();
                        fjf.s((fjf) m.b, (whf) l2.a());
                        okfVar.a.a((fjf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((qgf) it.next()).a);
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
                        okfVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                gjf gjfVar = (gjf) obj;
                HashMap hashMap = gjfVar.j;
                k8f k8fVar = k8f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                tmd tmdVar = (tmd) hashMap.get(k8fVar);
                if (tmdVar != null) {
                    tmd tmdVar2 = tmdVar;
                    nkd nkdVar = tmdVar2.a;
                    if (nkdVar == null) {
                        tmd tmdVar3 = tmdVar2;
                        nkd nkdVar2 = new nkd(tmdVar3, tmdVar3.c);
                        tmdVar2.a = nkdVar2;
                        nkdVar = nkdVar2;
                    }
                    Iterator it2 = nkdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) tmdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(tmdVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(tmdVar, next, list2, (m3) null);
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
                        obj3.a = Long.valueOf(gjf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(gjf.a(arrayList2, 75.0d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(gjf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(gjf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(gjf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        z4f z4fVar = new z4f(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = z7f.TYPE_THIN;
                        pxd pxdVar = new pxd((byte) 3);
                        pxdVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        pxdVar.b = (j4e) next;
                        pxdVar.d = z4fVar;
                        obj5.f = new v4e(pxdVar);
                        gjf gjfVar2 = gjfVar;
                        k8f k8fVar2 = k8fVar;
                        c4c.c(1, new re1(gjfVar2, new oy((eq) obj5, 0), k8fVar2, gjfVar.b(), (byte) 4));
                        k8fVar = k8fVar2;
                        gjfVar = gjfVar2;
                    }
                    hashMap.remove(k8fVar);
                    return;
                }
                return;
            case 4:
                ((qvf) obj).g(false);
                return;
            case 5:
                DataHolder dataHolder = (DataHolder) obj;
                int i3 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                ytf ytfVar = (ytf) obj;
                vkf vkfVar = vkf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = ytfVar.j;
                bxf bxfVar = (bxf) hashMap2.get(vkfVar);
                if (bxfVar != null) {
                    bxf bxfVar2 = bxfVar;
                    dff dffVar = bxfVar2.a;
                    if (dffVar == null) {
                        bxf bxfVar3 = bxfVar2;
                        dff dffVar2 = new dff(bxfVar3, bxfVar3.c);
                        bxfVar2.a = dffVar2;
                        dffVar = dffVar2;
                    }
                    Iterator it3 = dffVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) bxfVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(bxfVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(bxfVar, next2, list3, m3Var3);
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
                        obj7.a = Long.valueOf(ytf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(ytf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(ytf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(ytf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(ytf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        jif jifVar = new jif(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = bkf.TYPE_THIN;
                        pxd pxdVar2 = new pxd((byte) 5);
                        pxdVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        pxdVar2.b = (p7e) next2;
                        pxdVar2.d = jifVar;
                        obj9.h = new z7e(pxdVar2);
                        ytf ytfVar2 = ytfVar;
                        vkf vkfVar2 = vkfVar;
                        c4c.c(1, new re1(ytfVar2, new oy((eh4) obj9, 0), vkfVar2, ytfVar.c(), (byte) 5));
                        vkfVar = vkfVar2;
                        ytfVar = ytfVar2;
                        m3Var3 = null;
                        i = 3;
                    }
                    hashMap2.remove(vkfVar);
                    return;
                }
                return;
        }
    }

    public j3e(okd okdVar, DataHolder dataHolder) {
        this.a = (byte) 5;
        this.b = dataHolder;
    }

    public j3e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

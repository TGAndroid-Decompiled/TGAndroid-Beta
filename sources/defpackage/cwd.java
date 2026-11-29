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
public final class cwd implements Runnable {
    public final byte a;
    public final Object b;

    public cwd(rmf rmfVar) {
        this.a = (byte) 6;
        pdf pdfVar = pdf.UNKNOWN_EVENT;
        this.b = rmfVar;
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
                List list = ((pwd) obj).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 1:
                e0f e0fVar = (e0f) obj;
                n4f n4fVar = e0fVar.g;
                if (n4fVar != null) {
                    e0fVar.a.a((ybf) e0fVar.c.b(n4fVar).a(), 223);
                }
                e0fVar.e();
                return;
            case 2:
                idf idfVar = (idf) obj;
                HashSet hashSet = idfVar.f;
                SharedPreferences sharedPreferences = idfVar.b;
                HashSet hashSet2 = idfVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = idfVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        idf.i.b("Upload the feature usage report.", new Object[0]);
                        gbf l = jbf.l();
                        String str = idf.j;
                        l.c();
                        jbf.n((jbf) l.b, str);
                        String str2 = idfVar.c;
                        l.c();
                        jbf.m((jbf) l.b, str2);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        naf l2 = qaf.l();
                        l2.c();
                        qaf.n((qaf) l2.b, arrayList);
                        l2.c();
                        qaf.m((qaf) l2.b, (jbf) l.a());
                        wbf m = ybf.m();
                        m.c();
                        ybf.s((ybf) m.b, (qaf) l2.a());
                        idfVar.a.a((ybf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((k9f) it.next()).a);
                                String i2 = b10.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = b10.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = b10.i("feature_usage_timestamp_reported_feature_", num);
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
                        idfVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                zbf zbfVar = (zbf) obj;
                HashMap hashMap = zbfVar.j;
                e1f e1fVar = e1f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                lfd lfdVar = (lfd) hashMap.get(e1fVar);
                if (lfdVar != null) {
                    lfd lfdVar2 = lfdVar;
                    fdd fddVar = lfdVar2.a;
                    if (fddVar == null) {
                        lfd lfdVar3 = lfdVar2;
                        fdd fddVar2 = new fdd(lfdVar3, lfdVar3.c);
                        lfdVar2.a = fddVar2;
                        fddVar = fddVar2;
                    }
                    Iterator it2 = fddVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) lfdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(lfdVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(lfdVar, next, list2, (m3) null);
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
                        obj3.a = Long.valueOf(zbf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(zbf.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(zbf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(zbf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(zbf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        txe txeVar = new txe(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = t0f.TYPE_THIN;
                        dvd dvdVar = new dvd((byte) 1);
                        dvdVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        dvdVar.b = (cxd) next;
                        dvdVar.d = txeVar;
                        obj5.f = new oxd(dvdVar);
                        zbf zbfVar2 = zbfVar;
                        e1f e1fVar2 = e1fVar;
                        yqb.c(1, new ee1(zbfVar2, new ry((eq) obj5, 0), e1fVar2, zbfVar.b(), (byte) 3));
                        e1fVar = e1fVar2;
                        zbfVar = zbfVar2;
                        d = 75.0d;
                    }
                    hashMap.remove(e1fVar);
                    return;
                }
                return;
            case 4:
                ((jof) obj).g(false);
                return;
            case 5:
                DataHolder dataHolder = (DataHolder) obj;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                rmf rmfVar = (rmf) obj;
                pdf pdfVar = pdf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = rmfVar.j;
                upf upfVar = (upf) hashMap2.get(pdfVar);
                if (upfVar != null) {
                    upf upfVar2 = upfVar;
                    x7f x7fVar = upfVar2.a;
                    if (x7fVar == null) {
                        upf upfVar3 = upfVar2;
                        x7f x7fVar2 = new x7f(upfVar3, upfVar3.c);
                        upfVar2.a = x7fVar2;
                        x7fVar = x7fVar2;
                    }
                    Iterator it3 = x7fVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) upfVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(upfVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(upfVar, next2, list3, m3Var3);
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
                        obj7.a = Long.valueOf(rmf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(rmf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(rmf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(rmf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(rmf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        dbf dbfVar = new dbf(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = vcf.TYPE_THIN;
                        dvd dvdVar2 = new dvd((byte) 3);
                        dvdVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        dvdVar2.b = (i0e) next2;
                        dvdVar2.d = dbfVar;
                        obj9.h = new s0e(dvdVar2);
                        rmf rmfVar2 = rmfVar;
                        pdf pdfVar2 = pdfVar;
                        yqb.c(1, new ee1(rmfVar2, new ry((q0c) obj9, 0), pdfVar2, rmfVar.c(), (byte) 4));
                        pdfVar = pdfVar2;
                        rmfVar = rmfVar2;
                        m3Var3 = null;
                        i = 3;
                    }
                    hashMap2.remove(pdfVar);
                    return;
                }
                return;
        }
    }

    public cwd(gdd gddVar, DataHolder dataHolder) {
        this.a = (byte) 5;
        this.b = dataHolder;
    }

    public cwd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

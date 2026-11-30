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
public final class ake implements Runnable {
    public final byte a;
    public final Object b;

    public ake(fmf fmfVar) {
        this.a = (byte) 5;
        ddf ddfVar = ddf.UNKNOWN_EVENT;
        this.b = fmfVar;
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
        Object obj = this.b;
        switch (b) {
            case 0:
                sze szeVar = (sze) obj;
                b4f b4fVar = szeVar.g;
                if (b4fVar != null) {
                    szeVar.a.a((mbf) szeVar.c.b(b4fVar).a(), 223);
                }
                szeVar.e();
                return;
            case 1:
                long j2 = 0;
                wcf wcfVar = (wcf) obj;
                HashSet hashSet = wcfVar.f;
                SharedPreferences sharedPreferences = wcfVar.b;
                HashSet hashSet2 = wcfVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = wcfVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        wcf.i.b("Upload the feature usage report.", new Object[0]);
                        uaf l = xaf.l();
                        String str = wcf.j;
                        l.c();
                        xaf.n((xaf) l.b, str);
                        String str2 = wcfVar.c;
                        l.c();
                        xaf.m((xaf) l.b, str2);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        baf l2 = eaf.l();
                        l2.c();
                        eaf.n((eaf) l2.b, arrayList);
                        l2.c();
                        eaf.m((eaf) l2.b, (xaf) l.a());
                        kbf m = mbf.m();
                        m.c();
                        mbf.s((mbf) m.b, (eaf) l2.a());
                        wcfVar.a.a((mbf) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((y8f) it.next()).a);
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
                        wcfVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                nbf nbfVar = (nbf) obj;
                HashMap hashMap = nbfVar.j;
                s0f s0fVar = s0f.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                zed zedVar = (zed) hashMap.get(s0fVar);
                if (zedVar != null) {
                    zed zedVar2 = zedVar;
                    tcd tcdVar = zedVar2.a;
                    if (tcdVar == null) {
                        zed zedVar3 = zedVar2;
                        tcd tcdVar2 = new tcd(zedVar3, zedVar3.c);
                        zedVar2.a = tcdVar2;
                        tcdVar = tcdVar2;
                    }
                    Iterator it2 = tcdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) zedVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list = (List) obj2;
                        if (list instanceof RandomAccess) {
                            m3Var = new m3(zedVar, next, list, (m3) null);
                        } else {
                            m3Var = new m3(zedVar, next, list, (m3) null);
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
                        obj3.a = Long.valueOf(nbf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(nbf.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(nbf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(nbf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(nbf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        hxe hxeVar = new hxe(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = h0f.TYPE_THIN;
                        ewd ewdVar = new ewd((byte) 0);
                        ewdVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        ewdVar.b = (pwd) next;
                        ewdVar.d = hxeVar;
                        obj5.f = new bxd(ewdVar);
                        nbf nbfVar2 = nbfVar;
                        mqb.c(1, new fd1(nbfVar2, new qx((ep) obj5, 0), s0fVar, nbfVar.b(), (byte) 3));
                        nbfVar = nbfVar2;
                        d = 75.0d;
                    }
                    hashMap.remove(s0fVar);
                    return;
                }
                return;
            case 3:
                ((xnf) obj).g(false);
                return;
            case 4:
                DataHolder dataHolder = (DataHolder) obj;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                fmf fmfVar = (fmf) obj;
                ddf ddfVar = ddf.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = fmfVar.j;
                ipf ipfVar = (ipf) hashMap2.get(ddfVar);
                if (ipfVar != null) {
                    ipf ipfVar2 = ipfVar;
                    l7f l7fVar = ipfVar2.a;
                    if (l7fVar == null) {
                        ipf ipfVar3 = ipfVar2;
                        l7f l7fVar2 = new l7f(ipfVar3, ipfVar3.c);
                        ipfVar2.a = l7fVar2;
                        l7fVar = l7fVar2;
                    }
                    Iterator it3 = l7fVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) ipfVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list2 = (List) obj6;
                        if (list2 instanceof RandomAccess) {
                            m3Var2 = new m3(ipfVar, next2, list2, m3Var3);
                        } else {
                            m3Var2 = new m3(ipfVar, next2, list2, m3Var3);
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
                        obj7.a = Long.valueOf(fmf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(fmf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(fmf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(fmf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(fmf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        raf rafVar = new raf(obj7);
                        int size4 = arrayList3.size();
                        ?? obj9 = new Object();
                        obj9.c = jcf.TYPE_THIN;
                        ewd ewdVar2 = new ewd((byte) 2);
                        ewdVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        ewdVar2.b = (vzd) next2;
                        ewdVar2.d = rafVar;
                        obj9.h = new f0e(ewdVar2);
                        fmf fmfVar2 = fmfVar;
                        ddf ddfVar2 = ddfVar;
                        mqb.c(1, new fd1(fmfVar2, new qx((f0c) obj9, 0), ddfVar2, fmfVar.c(), (byte) 4));
                        ddfVar = ddfVar2;
                        fmfVar = fmfVar2;
                        m3Var3 = null;
                        i = 3;
                    }
                    hashMap2.remove(ddfVar);
                    return;
                }
                return;
        }
    }

    public ake(ucd ucdVar, DataHolder dataHolder) {
        this.a = (byte) 4;
        this.b = dataHolder;
    }

    public ake(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

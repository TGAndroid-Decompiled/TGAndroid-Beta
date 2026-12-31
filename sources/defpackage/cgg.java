package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.IOException;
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
import java.util.concurrent.locks.ReentrantLock;
public final class cgg implements Runnable {
    public final byte a;
    public Object b;

    public cgg(xri xriVar) {
        this.a = (byte) 14;
        xii xiiVar = xii.UNKNOWN_EVENT;
        this.b = xriVar;
    }

    private final void a() {
        mng mngVar = (mng) this.b;
        synchronized (mng.i) {
            if (!mngVar.d()) {
                return;
            }
            mngVar.f(15);
        }
    }

    @Override
    public final void run() {
        l0h l0hVar;
        zwg zwgVar;
        long j;
        n3 n3Var;
        n3 n3Var2;
        double d = 50.0d;
        double d2 = 75.0d;
        int i = 3;
        n3 n3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                ((dgg) this.b).k.b(new gt2(4, null, null));
                return;
            case 1:
                return;
            case 2:
                fhg fhgVar = (fhg) this.b;
                ReentrantLock reentrantLock = fhgVar.o;
                reentrantLock.lock();
                try {
                    fhgVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 3:
                sxf sxfVar = (sxf) this.b;
                synchronized (sxfVar.a) {
                    if (sxfVar.b()) {
                        Log.e("WakeLock", String.valueOf(sxfVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        sxfVar.d();
                        if (sxfVar.b()) {
                            sxfVar.c = 1;
                            sxfVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 4:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                kqg kqgVar = (kqg) this.b;
                oj0 oj0Var = kqgVar.d;
                oj0Var.k(0);
                zj0 zj0Var = exg.i;
                oj0Var.j(24, zj0Var);
                kqgVar.c(zj0Var);
                return;
            case 7:
                f2h f2hVar = (f2h) this.b;
                if (f2hVar != null && (l0hVar = f2hVar.n) != null) {
                    this.b = null;
                    if (l0hVar.isDone()) {
                        Object obj = f2hVar.a;
                        if (obj == null) {
                            if (l0hVar.isDone()) {
                                if (oxg.h.f(f2hVar, null, f2h.h(l0hVar))) {
                                    f2h.j(f2hVar);
                                    return;
                                }
                                return;
                            }
                            ywg ywgVar = new ywg(f2hVar, l0hVar);
                            if (oxg.h.f(f2hVar, null, ywgVar)) {
                                try {
                                    l0hVar.c(ywgVar, oyg.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        zwgVar = new zwg(th);
                                    } catch (Error | Exception unused) {
                                        zwgVar = zwg.b;
                                    }
                                    oxg.h.f(f2hVar, ywgVar, zwgVar);
                                    return;
                                }
                            }
                            obj = f2hVar.a;
                        }
                        if (obj instanceof xwg) {
                            l0hVar.cancel(((xwg) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = f2hVar.r;
                        f2hVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (oxg.h.f(f2hVar, null, new zwg(new TimeoutException(str + ": " + l0hVar.toString())))) {
                            f2h.j(f2hVar);
                        }
                        l0hVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        l0hVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 8:
                List list = ((b2h) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 9:
                n5i n5iVar = (n5i) this.b;
                w9i w9iVar = n5iVar.g;
                if (w9iVar != null) {
                    n5iVar.a.a((ghi) n5iVar.c.b(w9iVar).a(), 223);
                }
                n5iVar.e();
                return;
            case 10:
                qii qiiVar = (qii) this.b;
                HashSet hashSet = qiiVar.f;
                SharedPreferences sharedPreferences = qiiVar.b;
                HashSet hashSet2 = qiiVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = qiiVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        qii.i.b("Upload the feature usage report.", new Object[0]);
                        ogi l = qgi.l();
                        String str2 = qii.j;
                        l.c();
                        qgi.n((qgi) l.b, str2);
                        String str3 = qiiVar.c;
                        l.c();
                        qgi.m((qgi) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        wfi l2 = zfi.l();
                        l2.c();
                        zfi.n((zfi) l2.b, arrayList);
                        l2.c();
                        zfi.m((zfi) l2.b, (qgi) l.a());
                        ehi m = ghi.m();
                        m.c();
                        ghi.s((ghi) m.b, (zfi) l2.a());
                        qiiVar.a.a((ghi) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((sei) it.next()).a);
                                String i2 = c50.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = c50.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = c50.i("feature_usage_timestamp_reported_feature_", num);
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
                        qiiVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                hhi hhiVar = (hhi) this.b;
                m6i m6iVar = m6i.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = hhiVar.j;
                blg blgVar = (blg) hashMap.get(m6iVar);
                if (blgVar != null) {
                    blg blgVar2 = blgVar;
                    yig yigVar = blgVar2.a;
                    if (yigVar == null) {
                        blg blgVar3 = blgVar2;
                        yig yigVar2 = new yig(blgVar3, blgVar3.c);
                        blgVar2.a = yigVar2;
                        yigVar = yigVar2;
                    }
                    Iterator it2 = yigVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) blgVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            n3Var = new n3(blgVar, next, list2, (n3) null);
                        } else {
                            n3Var = new n3(blgVar, next, list2, (n3) null);
                        }
                        ArrayList arrayList2 = new ArrayList(n3Var);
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
                        obj3.a = Long.valueOf(hhi.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(hhi.a(arrayList2, d2) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(hhi.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(hhi.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(hhi.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        d3i d3iVar = new d3i(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = b6i.TYPE_THIN;
                        qqf qqfVar = new qqf((byte) 17);
                        qqfVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        qqfVar.b = (o2h) next;
                        qqfVar.d = d3iVar;
                        obj5.f = new a3h(qqfVar);
                        emg.a(1, new fe1(hhiVar, new yy((sq) obj5, 0), m6iVar, hhiVar.b(), (byte) 4));
                        d2 = 75.0d;
                    }
                    hashMap.remove(m6iVar);
                    return;
                }
                return;
            case 12:
                ((pti) this.b).g(false);
                return;
            case 13:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                xri xriVar = (xri) this.b;
                xii xiiVar = xii.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = xriVar.j;
                avi aviVar = (avi) hashMap2.get(xiiVar);
                if (aviVar != null) {
                    avi aviVar2 = aviVar;
                    fdi fdiVar = aviVar2.a;
                    if (fdiVar == null) {
                        avi aviVar3 = aviVar2;
                        fdi fdiVar2 = new fdi(aviVar3, aviVar3.c);
                        aviVar2.a = fdiVar2;
                        fdiVar = fdiVar2;
                    }
                    Iterator it3 = fdiVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) aviVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            n3Var2 = new n3(aviVar, next2, list3, n3Var3);
                        } else {
                            n3Var2 = new n3(aviVar, next2, list3, n3Var3);
                        }
                        ArrayList arrayList3 = new ArrayList(n3Var2);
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
                        obj7.a = Long.valueOf(xri.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(xri.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(xri.a(arrayList3, d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(xri.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(xri.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        lgi lgiVar = new lgi(obj7);
                        int size4 = arrayList3.size();
                        o4f o4fVar = new o4f((byte) 4);
                        o4fVar.d = dii.TYPE_THIN;
                        qqf qqfVar2 = new qqf((byte) 19);
                        qqfVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        qqfVar2.b = (v5h) next2;
                        qqfVar2.d = lgiVar;
                        o4fVar.h = new f6h(qqfVar2);
                        xri xriVar2 = xriVar;
                        xii xiiVar2 = xiiVar;
                        emg.a(1, new fe1(xriVar2, new yy(o4fVar, 0), xiiVar2, xriVar.c(), (byte) 5));
                        xiiVar = xiiVar2;
                        xriVar = xriVar2;
                        d = 50.0d;
                        i = 3;
                        n3Var3 = null;
                    }
                    hashMap2.remove(xiiVar);
                    return;
                }
                return;
        }
    }

    public cgg(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public cgg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj2;
    }

    public cgg(dgg dggVar) {
        this.a = (byte) 0;
        Objects.requireNonNull(dggVar);
        this.b = dggVar;
    }
}

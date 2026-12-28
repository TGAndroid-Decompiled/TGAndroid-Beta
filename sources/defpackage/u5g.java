package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.tasks.TaskCompletionSource;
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
public final class u5g implements Runnable {
    public final byte a;
    public Object b;

    public u5g(sgi sgiVar) {
        this.a = (byte) 12;
        r7i r7iVar = r7i.UNKNOWN_EVENT;
        this.b = sgiVar;
    }

    private final void a() {
        dcg dcgVar = (dcg) this.b;
        synchronized (dcg.i) {
            if (!dcgVar.d()) {
                return;
            }
            dcgVar.f(15);
        }
    }

    @Override
    public final void run() {
        dpg dpgVar;
        rlg rlgVar;
        long j;
        m3 m3Var;
        m3 m3Var2;
        double d = 75.0d;
        int i = 3;
        m3 m3Var3 = null;
        long j2 = 0;
        switch (this.a) {
            case 0:
                w5g w5gVar = (w5g) this.b;
                ReentrantLock reentrantLock = w5gVar.o;
                reentrantLock.lock();
                try {
                    w5gVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 1:
                vlf vlfVar = (vlf) this.b;
                synchronized (vlfVar.a) {
                    if (vlfVar.b()) {
                        Log.e("WakeLock", String.valueOf(vlfVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        vlfVar.d();
                        if (vlfVar.b()) {
                            vlfVar.c = 1;
                            vlfVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 2:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 3:
                a();
                return;
            case 4:
                afg afgVar = (afg) this.b;
                uj0 uj0Var = afgVar.d;
                uj0Var.k(0);
                fk0 fk0Var = wlg.i;
                uj0Var.j(24, fk0Var);
                afgVar.c(fk0Var);
                return;
            case 5:
                wqg wqgVar = (wqg) this.b;
                if (wqgVar != null && (dpgVar = wqgVar.n) != null) {
                    this.b = null;
                    if (dpgVar.isDone()) {
                        Object obj = wqgVar.a;
                        if (obj == null) {
                            if (dpgVar.isDone()) {
                                if (gmg.h.f(wqgVar, null, wqg.h(dpgVar))) {
                                    wqg.j(wqgVar);
                                    return;
                                }
                                return;
                            }
                            plg plgVar = new plg(wqgVar, dpgVar);
                            if (gmg.h.f(wqgVar, null, plgVar)) {
                                try {
                                    dpgVar.c(plgVar, gng.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        rlgVar = new rlg(th);
                                    } catch (Error | Exception unused) {
                                        rlgVar = rlg.b;
                                    }
                                    gmg.h.f(wqgVar, plgVar, rlgVar);
                                    return;
                                }
                            }
                            obj = wqgVar.a;
                        }
                        if (obj instanceof olg) {
                            dpgVar.cancel(((olg) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = wqgVar.r;
                        wqgVar.r = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (gmg.h.f(wqgVar, null, new rlg(new TimeoutException(str + ": " + dpgVar.toString())))) {
                            wqg.j(wqgVar);
                        }
                        dpgVar.cancel(true);
                        return;
                    } catch (Throwable th2) {
                        dpgVar.cancel(true);
                        throw th2;
                    }
                }
                return;
            case 6:
                List list = ((sqg) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 7:
                fuh fuhVar = (fuh) this.b;
                oyh oyhVar = fuhVar.g;
                if (oyhVar != null) {
                    fuhVar.a.a((b6i) fuhVar.c.b(oyhVar).a(), 223);
                }
                fuhVar.e();
                return;
            case 8:
                k7i k7iVar = (k7i) this.b;
                HashSet hashSet = k7iVar.f;
                SharedPreferences sharedPreferences = k7iVar.b;
                HashSet hashSet2 = k7iVar.g;
                if (!hashSet.isEmpty()) {
                    if (true != hashSet2.equals(hashSet)) {
                        j = 86400000;
                    } else {
                        j = 172800000;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = k7iVar.h;
                    if (j3 == 0 || currentTimeMillis - j3 >= j) {
                        k7i.i.b("Upload the feature usage report.", new Object[0]);
                        i5i l = l5i.l();
                        String str2 = k7i.j;
                        l.c();
                        l5i.n((l5i) l.b, str2);
                        String str3 = k7iVar.c;
                        l.c();
                        l5i.m((l5i) l.b, str3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(hashSet);
                        p4i l2 = s4i.l();
                        l2.c();
                        s4i.n((s4i) l2.b, arrayList);
                        l2.c();
                        s4i.m((s4i) l2.b, (l5i) l.a());
                        z5i m = b6i.m();
                        m.c();
                        b6i.s((b6i) m.b, (s4i) l2.a());
                        k7iVar.a.a((b6i) m.a(), 243);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        if (!hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(hashSet);
                            Iterator it = hashSet2.iterator();
                            while (it.hasNext()) {
                                String num = Integer.toString(((m3i) it.next()).a);
                                String i2 = h50.i("feature_usage_timestamp_reported_feature_", num);
                                if (!sharedPreferences.contains(i2)) {
                                    i2 = h50.i("feature_usage_timestamp_detected_feature_", num);
                                }
                                String i3 = h50.i("feature_usage_timestamp_reported_feature_", num);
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
                        k7iVar.h = currentTimeMillis;
                        edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                c6i c6iVar = (c6i) this.b;
                fvh fvhVar = fvh.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                HashMap hashMap = c6iVar.j;
                s9g s9gVar = (s9g) hashMap.get(fvhVar);
                if (s9gVar != null) {
                    s9g s9gVar2 = s9gVar;
                    o7g o7gVar = s9gVar2.a;
                    if (o7gVar == null) {
                        s9g s9gVar3 = s9gVar2;
                        o7g o7gVar2 = new o7g(s9gVar3, s9gVar3.c);
                        s9gVar2.a = o7gVar2;
                        o7gVar = o7gVar2;
                    }
                    Iterator it2 = o7gVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) s9gVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        if (list2 instanceof RandomAccess) {
                            m3Var = new m3(s9gVar, next, list2, (m3) null);
                        } else {
                            m3Var = new m3(s9gVar, next, list2, (m3) null);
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
                        obj3.a = Long.valueOf(c6i.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(c6i.a(arrayList2, d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(c6i.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(c6i.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(c6i.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        urh urhVar = new urh(obj3);
                        int size2 = arrayList2.size();
                        ?? obj5 = new Object();
                        obj5.c = uuh.TYPE_THIN;
                        y7g y7gVar = new y7g((byte) 12);
                        y7gVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        y7gVar.b = (frg) next;
                        y7gVar.d = urhVar;
                        obj5.f = new rrg(y7gVar);
                        fhg.a(1, new te1(c6iVar, new cz((qq) obj5, 0), fvhVar, c6iVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(fvhVar);
                    return;
                }
                return;
            case 10:
                ((kii) this.b).g(false);
                return;
            case 11:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                sgi sgiVar = (sgi) this.b;
                r7i r7iVar = r7i.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = sgiVar.j;
                vji vjiVar = (vji) hashMap2.get(r7iVar);
                if (vjiVar != null) {
                    vji vjiVar2 = vjiVar;
                    y1i y1iVar = vjiVar2.a;
                    if (y1iVar == null) {
                        vji vjiVar3 = vjiVar2;
                        y1i y1iVar2 = new y1i(vjiVar3, vjiVar3.c);
                        vjiVar2.a = y1iVar2;
                        y1iVar = y1iVar2;
                    }
                    Iterator it3 = y1iVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj6 = (Collection) vjiVar.c.get(next2);
                        if (obj6 == null) {
                            obj6 = new ArrayList(i);
                        }
                        List list3 = (List) obj6;
                        if (list3 instanceof RandomAccess) {
                            m3Var2 = new m3(vjiVar, next2, list3, m3Var3);
                        } else {
                            m3Var2 = new m3(vjiVar, next2, list3, m3Var3);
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
                        obj7.a = Long.valueOf(sgi.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        obj7.f = Long.valueOf(sgi.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        obj7.e = Long.valueOf(sgi.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        obj7.d = Long.valueOf(sgi.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        obj7.b = Long.valueOf(sgi.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        f5i f5iVar = new f5i(obj7);
                        int size4 = arrayList3.size();
                        rse rseVar = new rse((byte) 4);
                        rseVar.d = x6i.TYPE_THIN;
                        y7g y7gVar2 = new y7g((byte) 14);
                        y7gVar2.c = Integer.valueOf(size4 & Integer.MAX_VALUE);
                        y7gVar2.b = (mug) next2;
                        y7gVar2.d = f5iVar;
                        rseVar.h = new wug(y7gVar2);
                        sgi sgiVar2 = sgiVar;
                        r7i r7iVar2 = r7iVar;
                        fhg.a(1, new te1(sgiVar2, new cz(rseVar, 0), r7iVar2, sgiVar.c(), (byte) 5));
                        r7iVar = r7iVar2;
                        sgiVar = sgiVar2;
                        m3Var3 = null;
                        i = 3;
                    }
                    hashMap2.remove(r7iVar);
                    return;
                }
                return;
        }
    }

    public u5g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public u5g(p7g p7gVar, DataHolder dataHolder) {
        this.a = (byte) 11;
        this.b = dataHolder;
    }

    public u5g() {
        this.a = (byte) 5;
    }
}

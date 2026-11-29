package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.xml.sax.Attributes;
public final class ufb implements e1a, ip3, OnCompleteListener, kc9, igd, hhd {
    public final byte a;
    public Object b;
    public Object c;

    public ufb(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = hjb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new fjb(k));
            return;
        }
        String k2 = hjb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                fjb fjbVar = (fjb) hashMap.get(str.trim());
                if (fjbVar != null) {
                    ((ArrayList) this.b).add(fjbVar);
                }
            }
        }
    }

    public static String s(ufb ufbVar) {
        List<String> list = (List) ufbVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) ufbVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                no5.i("Invalid application ID: ".concat(str));
                return null;
            }
        }
        if (list != null) {
            if (!list.isEmpty()) {
                if (str == null) {
                    sb.append("/");
                }
                sb.append("/");
                boolean z = true;
                for (String str2 : list) {
                    re1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!re1.a.matcher(str2).matches()) {
                        StringBuilder sb2 = new StringBuilder(str2.length());
                        for (int i = 0; i < str2.length(); i++) {
                            char charAt = str2.charAt(i);
                            if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && ((charAt < '0' || charAt > '9') && charAt != '_' && charAt != '-' && charAt != '.' && charAt != ':'))) {
                                sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                            } else {
                                sb2.append(charAt);
                            }
                        }
                        str2 = sb2.toString();
                    }
                    sb.append(str2);
                    z = false;
                }
            } else {
                no5.i("Must specify at least one namespace");
                return null;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override
    public final void a(String str, String str2) {
        wqc wqcVar = (wqc) this.c;
        jp3 jp3Var = (jp3) this.b;
        if (!wqcVar.K) {
            if (jp3Var == wqcVar.f) {
                wqcVar.a(str, str2);
            }
        } else if (jp3Var == wqcVar.V) {
            wqcVar.V = null;
            if (!str.isEmpty()) {
                wqcVar.w(jp3Var, str);
            }
            wqcVar.i();
            Log.d("VoiceLive", "field: final words in (" + wqcVar.M.size() + " words)");
            wqcVar.q();
        } else if (jp3Var != wqcVar.f) {
        } else {
            Log.d("VoiceLive", "field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                wqcVar.w(jp3Var, str);
            }
            wqcVar.f = null;
            if (b6f.a == wqcVar) {
                b6f.a = null;
            }
            wqcVar.d = null;
            wqcVar.e = null;
            wqcVar.i();
            wqcVar.q();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 10:
                zad zadVar = new zad((tb4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                qad qadVar = (qad) ((nbd) obj).k();
                Parcel c = qadVar.c();
                ead.c(c, zadVar);
                ead.b(c, (fp) this.c);
                c.writeStrongBinder(null);
                qadVar.d(c, 2);
                return;
            default:
                tb4 tb4Var = (tb4) this.b;
                avd avdVar = (avd) obj;
                w6e w6eVar = new w6e(tb4Var, (TaskCompletionSource) obj2);
                Context context = tb4Var.a;
                try {
                    i = r6d.a(context).e(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                pb9 pb9Var = (pb9) this.c;
                pb9Var.f = i;
                c1e c1eVar = (c1e) avdVar.k();
                ip ipVar = new ip(new ir2(-1, -1, 0, true), true);
                ipVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = lod.a;
                obtain.writeStrongBinder(w6eVar);
                obtain.writeInt(1);
                pb9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                ipVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    c1eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override
    public final void b(n08 n08Var) {
        k9c k9cVar = (k9c) this.c;
        SparseArray sparseArray = k9cVar.h;
        ze1 ze1Var = (ze1) this.b;
        if (n08Var.A() == 0 && (n08Var.A() & 128) != 0) {
            n08Var.O(6);
            int a = n08Var.a() / 4;
            for (int i = 0; i < a; i++) {
                n08Var.k(0, 4, ze1Var.b);
                ze1Var.l(0);
                int f = ze1Var.f(16);
                ze1Var.n(3);
                if (f == 0) {
                    ze1Var.n(13);
                } else {
                    int f2 = ze1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new f1a(new e5c(k9cVar, f2)));
                        k9cVar.n++;
                    }
                }
            }
            if (k9cVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void b0(String str, long j, int i, tgd tgdVar, long j2, long j3) {
        int i2;
        ahd ahdVar = (ahd) this.c;
        if (((hhd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(ahdVar.i)};
                hg6 hg6Var = ahdVar.a;
                Log.w(hg6Var.a, hg6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((nc9) ahdVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((mc9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((hhd) this.b).b0(str, j, i2, tgdVar, j2, j3);
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        jp3 jp3Var = (jp3) this.b;
        wqc wqcVar = (wqc) this.c;
        if (jp3Var == wqcVar.f) {
            String[] j = io3.j(strArr, fArr, i);
            wqcVar.J = j;
            zqc zqcVar = wqcVar.h;
            if (zqcVar != null) {
                zqcVar.setDetected(j);
            }
            oqc oqcVar = wqcVar.L;
            if (oqcVar != null) {
                oqcVar.setDetected(wqcVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        jp3 jp3Var = (jp3) this.b;
        wqc wqcVar = (wqc) this.c;
        if (jp3Var == wqcVar.f) {
            wqcVar.e(f);
        }
    }

    @Override
    public final void f(String str) {
        ((wqc) this.c).p((jp3) this.b, str, -1);
    }

    @Override
    public final void g(int i, String str) {
        ((wqc) this.c).p((jp3) this.b, str, i);
    }

    @Override
    public final void h(String str) {
        jp3 jp3Var = (jp3) this.b;
        wqc wqcVar = (wqc) this.c;
        if (jp3Var == wqcVar.f) {
            wqcVar.h(str);
        }
    }

    public final void i(xa9 xa9Var, b39 b39Var) {
        qt qtVar = (qt) this.b;
        pkc pkcVar = (pkc) qtVar.get(xa9Var);
        if (pkcVar == null) {
            pkcVar = pkc.a();
            qtVar.put(xa9Var, pkcVar);
        }
        pkcVar.c = b39Var;
        pkcVar.a |= 8;
    }

    public final void j(xa3 xa3Var) {
        synchronized (xa3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new wic(this, xa3Var, (byte) 1));
        }
    }

    public final String k(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((fjb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return hjb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final java.lang.Integer l(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ufb.l(java.lang.String):java.lang.Integer");
    }

    public final boolean m() {
        ytc ytcVar = (ytc) this.c;
        if (ytcVar.M0 <= 0.0f && !ytcVar.u0()) {
            return false;
        }
        return true;
    }

    public final b39 n(xa9 xa9Var, int i) {
        pkc pkcVar;
        b39 b39Var;
        qt qtVar = (qt) this.b;
        int d = qtVar.d(xa9Var);
        if (d >= 0 && (pkcVar = (pkc) qtVar.i(d)) != null) {
            int i2 = pkcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                pkcVar.a = i3;
                if (i == 4) {
                    b39Var = pkcVar.b;
                } else if (i == 8) {
                    b39Var = pkcVar.c;
                } else {
                    no5.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    qtVar.g(d);
                    pkcVar.a = 0;
                    pkcVar.b = null;
                    pkcVar.c = null;
                    pkc.d.q0(pkcVar);
                }
                return b39Var;
            }
        }
        return null;
    }

    public final void o(xa9 xa9Var) {
        pkc pkcVar = (pkc) ((qt) this.b).get(xa9Var);
        if (pkcVar == null) {
            return;
        }
        pkcVar.a &= -2;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 8:
                h7d h7dVar = (h7d) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (h7dVar.f) {
                    h7dVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((nmb) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    public final void p(xa9 xa9Var) {
        qt qtVar = (qt) this.b;
        zj6 zj6Var = (zj6) this.c;
        int m = zj6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (xa9Var == zj6Var.n(m)) {
                Object[] objArr = zj6Var.c;
                Object obj = objArr[m];
                Object obj2 = sid.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    zj6Var.a = true;
                }
            } else {
                m--;
            }
        }
        pkc pkcVar = (pkc) qtVar.get(xa9Var);
        if (pkcVar != null) {
            qtVar.remove(xa9Var);
            pkcVar.a = 0;
            pkcVar.b = null;
            pkcVar.c = null;
            pkc.d.q0(pkcVar);
        }
    }

    public final void q(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new g8b(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void r(ijc ijcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new mac(this, ijcVar, (byte) 20));
        }
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        hhd hhdVar = (hhd) this.b;
        if (hhdVar != null) {
            hhdVar.t0(str, j, j2, j3);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return "Bounds{lower=" + ((gs5) this.b) + " upper=" + ((gs5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        ied iedVar = (ied) this.b;
        rdd rddVar = (rdd) this.c;
        rddVar.getClass();
        if (ied.e()) {
            z = ((Boolean) ied.c(new tw7("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = rddVar.a();
        } else {
            map = rddVar.e;
        }
        if (map == null) {
            synchronized (rddVar.d) {
                Map map2 = rddVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = rddVar.a();
                    rddVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(iedVar.b);
    }

    @Override
    public final void c(wvb wvbVar, j94 j94Var, m9c m9cVar) {
    }

    public ufb(Context context) {
        this.a = (byte) 15;
        this.b = context;
    }

    public ufb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ufb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ufb(String str, List list) {
        this.a = (byte) 21;
        this.b = str;
        this.c = list;
    }

    public ufb(nmb nmbVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 11;
        this.b = taskCompletionSource;
        Objects.requireNonNull(nmbVar);
        this.c = nmbVar;
    }

    public ufb(s0d s0dVar) {
        this.a = (byte) 19;
        this.b = s0dVar == null ? null : s0dVar.b;
    }

    public ufb(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.b = new poa(0);
                this.c = new zj6();
                return;
        }
    }

    public ufb(Handler handler, xic xicVar) {
        this.a = (byte) 3;
        if (xicVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = xicVar;
    }

    public ufb(wqc wqcVar) {
        this.a = (byte) 5;
        this.c = wqcVar;
    }

    public ufb(k9c k9cVar) {
        this.a = (byte) 2;
        this.c = k9cVar;
        this.b = new ze1(4, new byte[4]);
    }

    public ufb(byte b, boolean z) {
        this.a = b;
    }
}

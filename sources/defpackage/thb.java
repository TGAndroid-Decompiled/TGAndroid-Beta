package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.view.WindowInsetsAnimation;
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
public final class thb implements c3a, hp3, OnCompleteListener, ie9, oid, njd {
    public final byte a;
    public Object b;
    public Object c;

    public thb(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = glb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new elb(k));
            return;
        }
        String k2 = glb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                elb elbVar = (elb) hashMap.get(str.trim());
                if (elbVar != null) {
                    ((ArrayList) this.b).add(elbVar);
                }
            }
        }
    }

    public static String s(thb thbVar) {
        List<String> list = (List) thbVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) thbVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                te6.j("Invalid application ID: ".concat(str));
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
                    ee1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!ee1.a.matcher(str2).matches()) {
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
                te6.j("Must specify at least one namespace");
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
        wsc wscVar = (wsc) this.c;
        ip3 ip3Var = (ip3) this.b;
        if (!wscVar.K) {
            if (ip3Var == wscVar.f) {
                wscVar.a(str, str2);
            }
        } else if (ip3Var == wscVar.V) {
            wscVar.V = null;
            if (!str.isEmpty()) {
                wscVar.w(ip3Var, str);
            }
            wscVar.i();
            Log.d("VoiceLive", "field: final words in (" + wscVar.M.size() + " words)");
            wscVar.q();
        } else if (ip3Var != wscVar.f) {
        } else {
            Log.d("VoiceLive", "field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                wscVar.w(ip3Var, str);
            }
            wscVar.f = null;
            if (j8f.a == wscVar) {
                j8f.a = null;
            }
            wscVar.d = null;
            wscVar.e = null;
            wscVar.i();
            wscVar.q();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 10:
                fdd fddVar = new fdd((nc4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                wcd wcdVar = (wcd) ((tdd) obj).k();
                Parcel c = wcdVar.c();
                kcd.c(c, fddVar);
                kcd.b(c, (eo) this.c);
                c.writeStrongBinder(null);
                wcdVar.d(c, 2);
                return;
            default:
                nc4 nc4Var = (nc4) this.b;
                gxd gxdVar = (gxd) obj;
                b9e b9eVar = new b9e(nc4Var, (TaskCompletionSource) obj2);
                Context context = nc4Var.a;
                try {
                    i = x8d.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                nd9 nd9Var = (nd9) this.c;
                nd9Var.f = i;
                h3e h3eVar = (h3e) gxdVar.k();
                ho hoVar = new ho(new fr2(-1, -1, 0, true), true);
                hoVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = rqd.a;
                obtain.writeStrongBinder(b9eVar);
                obtain.writeInt(1);
                nd9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                hoVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    h3eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override
    public final void b(j28 j28Var) {
        ibc ibcVar = (ibc) this.c;
        SparseArray sparseArray = ibcVar.h;
        ne1 ne1Var = (ne1) this.b;
        if (j28Var.A() == 0 && (j28Var.A() & 128) != 0) {
            j28Var.O(6);
            int a = j28Var.a() / 4;
            for (int i = 0; i < a; i++) {
                j28Var.k(0, 4, ne1Var.b);
                ne1Var.l(0);
                int f = ne1Var.f(16);
                ne1Var.n(3);
                if (f == 0) {
                    ne1Var.n(13);
                } else {
                    int f2 = ne1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new d3a(new d7c(ibcVar, f2)));
                        ibcVar.n++;
                    }
                }
            }
            if (ibcVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void c0(String str, long j, int i, zid zidVar, long j2, long j3) {
        int i2;
        gjd gjdVar = (gjd) this.c;
        if (((njd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(gjdVar.i)};
                oh6 oh6Var = gjdVar.a;
                Log.w(oh6Var.a, oh6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((le9) gjdVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((ke9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((njd) this.b).c0(str, j, i2, zidVar, j2, j3);
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        ip3 ip3Var = (ip3) this.b;
        wsc wscVar = (wsc) this.c;
        if (ip3Var == wscVar.f) {
            String[] j = ho3.j(strArr, fArr, i);
            wscVar.J = j;
            zsc zscVar = wscVar.h;
            if (zscVar != null) {
                zscVar.setDetected(j);
            }
            osc oscVar = wscVar.L;
            if (oscVar != null) {
                oscVar.setDetected(wscVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        ip3 ip3Var = (ip3) this.b;
        wsc wscVar = (wsc) this.c;
        if (ip3Var == wscVar.f) {
            wscVar.e(f);
        }
    }

    @Override
    public final void f(String str) {
        ((wsc) this.c).p((ip3) this.b, str, -1);
    }

    @Override
    public final void g(int i, String str) {
        ((wsc) this.c).p((ip3) this.b, str, i);
    }

    @Override
    public final void h(String str) {
        ip3 ip3Var = (ip3) this.b;
        wsc wscVar = (wsc) this.c;
        if (ip3Var == wscVar.f) {
            wscVar.h(str);
        }
    }

    public final void i(vc9 vc9Var, z49 z49Var) {
        os osVar = (os) this.b;
        mmc mmcVar = (mmc) osVar.get(vc9Var);
        if (mmcVar == null) {
            mmcVar = mmc.a();
            osVar.put(vc9Var, mmcVar);
        }
        mmcVar.c = z49Var;
        mmcVar.a |= 8;
    }

    public final void j(va3 va3Var) {
        synchronized (va3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new vkc(this, va3Var, (byte) 1));
        }
    }

    public final String k(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((elb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return glb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final java.lang.Integer l(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.thb.l(java.lang.String):java.lang.Integer");
    }

    public final boolean m() {
        zvc zvcVar = (zvc) this.c;
        if (zvcVar.R0 <= 0.0f && !zvcVar.t0()) {
            return false;
        }
        return true;
    }

    public final z49 n(vc9 vc9Var, int i) {
        mmc mmcVar;
        z49 z49Var;
        os osVar = (os) this.b;
        int d = osVar.d(vc9Var);
        if (d >= 0 && (mmcVar = (mmc) osVar.i(d)) != null) {
            int i2 = mmcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                mmcVar.a = i3;
                if (i == 4) {
                    z49Var = mmcVar.b;
                } else if (i == 8) {
                    z49Var = mmcVar.c;
                } else {
                    te6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    osVar.g(d);
                    mmcVar.a = 0;
                    mmcVar.b = null;
                    mmcVar.c = null;
                    mmc.d.q0(mmcVar);
                }
                return z49Var;
            }
        }
        return null;
    }

    public final void o(vc9 vc9Var) {
        mmc mmcVar = (mmc) ((os) this.b).get(vc9Var);
        if (mmcVar == null) {
            return;
        }
        mmcVar.a &= -2;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 8:
                n9d n9dVar = (n9d) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (n9dVar.f) {
                    n9dVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((mob) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    public final void p(vc9 vc9Var) {
        os osVar = (os) this.b;
        fl6 fl6Var = (fl6) this.c;
        int m = fl6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (vc9Var == fl6Var.n(m)) {
                Object[] objArr = fl6Var.c;
                Object obj = objArr[m];
                Object obj2 = ykd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    fl6Var.a = true;
                }
            } else {
                m--;
            }
        }
        mmc mmcVar = (mmc) osVar.get(vc9Var);
        if (mmcVar != null) {
            osVar.remove(vc9Var);
            mmcVar.a = 0;
            mmcVar.b = null;
            mmcVar.c = null;
            mmc.d.q0(mmcVar);
        }
    }

    public final void q(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new hab(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void r(hlc hlcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ubc(this, hlcVar, (byte) 23));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return "Bounds{lower=" + ((kt5) this.b) + " upper=" + ((kt5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u0(String str, long j, long j2, long j3) {
        njd njdVar = (njd) this.b;
        if (njdVar != null) {
            njdVar.u0(str, j, j2, j3);
        }
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        ogd ogdVar = (ogd) this.b;
        xfd xfdVar = (xfd) this.c;
        xfdVar.getClass();
        if (ogd.e()) {
            z = ((Boolean) ogd.c(new ry7("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = xfdVar.a();
        } else {
            map = xfdVar.e;
        }
        if (map == null) {
            synchronized (xfdVar.d) {
                Map map2 = xfdVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = xfdVar.a();
                    xfdVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(ogdVar.b);
    }

    @Override
    public final void c(uxb uxbVar, m94 m94Var, kbc kbcVar) {
    }

    public thb(Context context) {
        this.a = (byte) 15;
        this.b = context;
    }

    public thb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public thb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public thb(String str, List list) {
        this.a = (byte) 21;
        this.b = str;
        this.c = list;
    }

    public thb(mob mobVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 11;
        this.b = taskCompletionSource;
        Objects.requireNonNull(mobVar);
        this.c = mobVar;
    }

    public thb(z2d z2dVar) {
        this.a = (byte) 19;
        this.b = z2dVar == null ? null : z2dVar.b;
    }

    public thb(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.b = new rqa(0);
                this.c = new fl6();
                return;
        }
    }

    public thb(Handler handler, wkc wkcVar) {
        this.a = (byte) 3;
        if (wkcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = wkcVar;
    }

    public thb(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 7;
        this.b = k7d.f(bounds);
        this.c = k7d.e(bounds);
    }

    public thb(wsc wscVar) {
        this.a = (byte) 5;
        this.c = wscVar;
    }

    public thb(ibc ibcVar) {
        this.a = (byte) 2;
        this.c = ibcVar;
        this.b = new ne1(4, new byte[4]);
    }

    public thb(byte b, boolean z) {
        this.a = b;
    }
}

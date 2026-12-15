package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Parcel;
import android.os.PowerManager;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
public final class jgc implements e7a, yq3, OnCompleteListener, oi9, qnd, pod {
    public final byte a;
    public Object b;
    public Object c;

    public jgc(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new Object();
                return;
            case 15:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.b = new iva(0);
                this.c = new ro6();
                return;
        }
    }

    public static String s(jgc jgcVar) {
        List<String> list = (List) jgcVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) jgcVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                ei6.j("Invalid application ID: ".concat(str));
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
                    ef1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!ef1.a.matcher(str2).matches()) {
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
                ei6.j("Must specify at least one namespace");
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
        wxc wxcVar = (wxc) this.c;
        zq3 zq3Var = (zq3) this.b;
        if (!wxcVar.K) {
            if (zq3Var == wxcVar.f) {
                wxcVar.a(str, str2);
            }
        } else if (zq3Var == wxcVar.V) {
            wxcVar.V = null;
            if (!str.isEmpty()) {
                wxcVar.w(zq3Var, str);
            }
            wxcVar.g();
            zf4.b("VoiceLive: field: final words in (" + wxcVar.M.size() + " words)");
            wxcVar.p();
        } else if (zq3Var != wxcVar.f) {
        } else {
            zf4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                wxcVar.w(zq3Var, str);
            }
            wxcVar.f = null;
            if (rdf.a == wxcVar) {
                rdf.a = null;
            }
            wxcVar.d = null;
            wxcVar.e = null;
            wxcVar.g();
            wxcVar.p();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 9:
                gid gidVar = new gid((ne4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                xhd xhdVar = (xhd) ((wid) obj).k();
                Parcel c = xhdVar.c();
                lhd.c(c, gidVar);
                lhd.b(c, (fp) this.c);
                c.writeStrongBinder(null);
                xhdVar.d(c, 2);
                return;
            default:
                ne4 ne4Var = (ne4) this.b;
                i2e i2eVar = (i2e) obj;
                cee ceeVar = new cee(ne4Var, (TaskCompletionSource) obj2);
                Context context = ne4Var.a;
                try {
                    i = ydd.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                th9 th9Var = (th9) this.c;
                th9Var.f = i;
                j8e j8eVar = (j8e) i2eVar.k();
                ip ipVar = new ip(new ns2(-1, -1, 0, true), true);
                ipVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = svd.a;
                obtain.writeStrongBinder(ceeVar);
                obtain.writeInt(1);
                th9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                ipVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    j8eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override
    public final void b(p68 p68Var) {
        kgc kgcVar = (kgc) this.c;
        SparseArray sparseArray = kgcVar.h;
        nf1 nf1Var = (nf1) this.b;
        if (p68Var.A() == 0 && (p68Var.A() & 128) != 0) {
            p68Var.O(6);
            int a = p68Var.a() / 4;
            for (int i = 0; i < a; i++) {
                p68Var.k(0, 4, nf1Var.b);
                nf1Var.l(0);
                int f = nf1Var.f(16);
                nf1Var.n(3);
                if (f == 0) {
                    nf1Var.n(13);
                } else {
                    int f2 = nf1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new f7a(new ccc(kgcVar, f2)));
                        kgcVar.n++;
                    }
                }
            }
            if (kgcVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        zq3 zq3Var = (zq3) this.b;
        wxc wxcVar = (wxc) this.c;
        if (zq3Var == wxcVar.f) {
            String[] h = xp3.h(strArr, fArr, i);
            wxcVar.J = h;
            zxc zxcVar = wxcVar.h;
            if (zxcVar != null) {
                zxcVar.setDetected(h);
            }
            nxc nxcVar = wxcVar.L;
            if (nxcVar != null) {
                nxcVar.setDetected(wxcVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        zq3 zq3Var = (zq3) this.b;
        wxc wxcVar = (wxc) this.c;
        if (zq3Var == wxcVar.f) {
            wxcVar.e(f);
        }
    }

    @Override
    public final void f(String str) {
        ((wxc) this.c).o((zq3) this.b, str, -1);
    }

    @Override
    public final void g(String str, long j, int i, bod bodVar, long j2, long j3) {
        int i2;
        iod iodVar = (iod) this.c;
        if (((pod) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(iodVar.i)};
                zk6 zk6Var = iodVar.a;
                Log.w(zk6Var.a, zk6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((ri9) iodVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((qi9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((pod) this.b).g(str, j, i2, bodVar, j2, j3);
        }
    }

    @Override
    public final void h(String str, long j, long j2, long j3) {
        pod podVar = (pod) this.b;
        if (podVar != null) {
            podVar.h(str, j, j2, j3);
        }
    }

    @Override
    public final void i(int i, String str) {
        ((wxc) this.c).o((zq3) this.b, str, i);
    }

    @Override
    public final void j(String str) {
        zq3 zq3Var = (zq3) this.b;
        wxc wxcVar = (wxc) this.c;
        if (zq3Var == wxcVar.f) {
            wxcVar.j(str);
        }
    }

    public final void k(bh9 bh9Var, l99 l99Var) {
        pt ptVar = (pt) this.b;
        nrc nrcVar = (nrc) ptVar.get(bh9Var);
        if (nrcVar == null) {
            nrcVar = nrc.a();
            ptVar.put(bh9Var, nrcVar);
        }
        nrcVar.c = l99Var;
        nrcVar.a |= 8;
    }

    public final void l(kc3 kc3Var) {
        synchronized (kc3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new wpc(this, kc3Var, (byte) 1));
        }
    }

    public final l99 m(bh9 bh9Var, int i) {
        nrc nrcVar;
        l99 l99Var;
        pt ptVar = (pt) this.b;
        int d = ptVar.d(bh9Var);
        if (d >= 0 && (nrcVar = (nrc) ptVar.i(d)) != null) {
            int i2 = nrcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                nrcVar.a = i3;
                if (i == 4) {
                    l99Var = nrcVar.b;
                } else if (i == 8) {
                    l99Var = nrcVar.c;
                } else {
                    ei6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ptVar.g(d);
                    nrcVar.a = 0;
                    nrcVar.b = null;
                    nrcVar.c = null;
                    nrc.d.q0(nrcVar);
                }
                return l99Var;
            }
        }
        return null;
    }

    public final void n(bh9 bh9Var) {
        nrc nrcVar = (nrc) ((pt) this.b).get(bh9Var);
        if (nrcVar == null) {
            return;
        }
        nrcVar.a &= -2;
    }

    public final void o(bh9 bh9Var) {
        pt ptVar = (pt) this.b;
        ro6 ro6Var = (ro6) this.c;
        int m = ro6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (bh9Var == ro6Var.n(m)) {
                Object[] objArr = ro6Var.c;
                Object obj = objArr[m];
                Object obj2 = aqd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    ro6Var.a = true;
                }
            } else {
                m--;
            }
        }
        nrc nrcVar = (nrc) ptVar.get(bh9Var);
        if (nrcVar != null) {
            ptVar.remove(bh9Var);
            nrcVar.a = 0;
            nrcVar.b = null;
            nrcVar.c = null;
            nrc.d.q0(nrcVar);
        }
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 7:
                oed oedVar = (oed) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (oedVar.f) {
                    oedVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((bza) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    public final void p(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ffb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final synchronized void q(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    zpd.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    zpd.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                }
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.c = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public final void r(iqc iqcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new alc(this, iqcVar, (byte) 15));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return "Bounds{lower=" + ((sw5) this.b) + " upper=" + ((sw5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        qld qldVar = (qld) this.b;
        zkd zkdVar = (zkd) this.c;
        zkdVar.getClass();
        if (qld.e()) {
            z = ((Boolean) qld.c(new vk9("gms:phenotype:phenotype_flag:debug_disable_caching", (byte) 2))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = zkdVar.a();
        } else {
            map = zkdVar.e;
        }
        if (map == null) {
            synchronized (zkdVar.d) {
                Map map2 = zkdVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = zkdVar.a();
                    zkdVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(qldVar.b);
    }

    public jgc(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public jgc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public jgc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public jgc(String str, List list) {
        this.a = (byte) 20;
        this.b = str;
        this.c = list;
    }

    public jgc(bza bzaVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 10;
        this.b = taskCompletionSource;
        Objects.requireNonNull(bzaVar);
        this.c = bzaVar;
    }

    public jgc(c8d c8dVar) {
        this.a = (byte) 18;
        this.b = c8dVar == null ? null : c8dVar.b;
    }

    public jgc(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void c(u2c u2cVar, bb4 bb4Var, mgc mgcVar) {
    }

    public jgc(Handler handler, xpc xpcVar) {
        this.a = (byte) 1;
        if (xpcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = xpcVar;
    }

    public jgc(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 6;
        this.b = ncd.f(bounds);
        this.c = ncd.e(bounds);
    }

    public jgc(wxc wxcVar) {
        this.a = (byte) 3;
        this.c = wxcVar;
    }

    public jgc(kgc kgcVar) {
        this.a = (byte) 0;
        this.c = kgcVar;
        this.b = new nf1(4, new byte[4]);
    }
}

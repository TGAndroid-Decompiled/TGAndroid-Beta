package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class a47 extends Binder implements IInterface {
    public final WeakReference a;
    public final z17 b;
    public final CopyOnWriteArraySet c;
    public xf9 d;
    public dg9 e;
    public int f;
    public hs5 i;
    public hs5 j;
    public int k;
    public nzb l;
    public z37 m;
    public y37 n;

    public a47(g27 g27Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(g27Var);
        this.b = new z17(g27Var);
        this.c = new CopyOnWriteArraySet();
        xf9 xf9Var = xf9.r;
        this.d = xf9Var;
        this.e = dg9.h;
        this.i = xf9Var;
        this.j = xf9Var;
        this.k = 0;
    }

    public static void W(g27 g27Var, f17 f17Var, int i, aha ahaVar) {
        try {
            e17 e17Var = f17Var.e;
            e17Var.getClass();
            e17Var.g(i, ahaVar);
            g27Var.c.a(true, true);
        } catch (RemoteException e) {
            qnd.g("MediaSessionStub", "Failed to send result to controller " + f17Var, e);
        }
    }

    public static mq6 X(kv2 kv2Var) {
        return new mq6(new mq6(kv2Var, (byte) 7), (byte) 6);
    }

    public static gc6 e(g27 g27Var, f17 f17Var, int i, x37 x37Var, kv2 kv2Var) {
        if (g27Var.i()) {
            return fs5.b;
        }
        gc6 gc6Var = (gc6) x37Var.l(g27Var, f17Var, i);
        ?? obj = new Object();
        gc6Var.b(new w27(g27Var, obj, kv2Var, gc6Var, (byte) 3), oq3.a);
        return obj;
    }

    public final void P(jo5 jo5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        bga bgaVar;
        Bundle o = wjc.o(bundle2);
        if (jo5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(bga.h, 0);
                if (i2 != 0) {
                    bgaVar = new bga(i2);
                } else {
                    String string = bundle.getString(bga.i);
                    string.getClass();
                    Bundle o2 = wjc.o(bundle.getBundle(bga.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    bgaVar = new bga(string, o2);
                }
                if (so2.i(bgaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        g27 g27Var = (g27) this.a.get();
                        if (g27Var != null && !g27Var.i()) {
                            R(new bf(this, jo5Var.asBinder(), bgaVar, g27Var, i, jo5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(jo5Var, i, bgaVar, 0, new p37(new zf6(z, bgaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                qnd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(f17 f17Var, int i) {
        S(f17Var, i, 1, X(new cr6(this, f17Var, (byte) 6)));
    }

    public final void R(Runnable runnable) {
        g27 g27Var = (g27) this.a.get();
        if (g27Var != null) {
            wjc.X(g27Var.l, runnable);
        }
    }

    public final void S(final f17 f17Var, final int i, int i2, final x37 x37Var) {
        boolean z;
        WeakReference weakReference = this.a;
        g27 g27Var = (g27) weakReference.get();
        if (g27Var != null) {
            if (Looper.myLooper() == g27Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            q4f.p(z);
        }
        final g27 g27Var2 = (g27) weakReference.get();
        if (g27Var2 != null && !g27Var2.i()) {
            z17 z17Var = this.b;
            if (z17Var.Y(f17Var)) {
                if (!z17Var.a0(f17Var, i2)) {
                    W(g27Var2, f17Var, i, new aha(-4));
                    return;
                }
                yrf yrfVar = g27Var2.e;
                g27Var2.q(f17Var);
                yrfVar.getClass();
                if (i2 == 27) {
                    x37Var.l(g27Var2, f17Var, i);
                    z17Var.f(f17Var, i2, new Object());
                    return;
                }
                z17Var.f(f17Var, i2, new pu2() {
                    @Override
                    public final gc6 run() {
                        return (gc6) x37.this.l(g27Var2, f17Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        z17 z17Var = this.b;
        ((WeakReference) z17Var.d).clear();
        rs5 N = z17Var.N();
        int size = N.size();
        int i = 0;
        while (i < size) {
            Object obj = N.get(i);
            i++;
            f17 f17Var = (f17) obj;
            z17Var.k0(f17Var);
            e17 e17Var = f17Var.e;
            if (e17Var != null) {
                e17Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            e17 e17Var2 = ((f17) it.next()).e;
            if (e17Var2 != null) {
                e17Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(pm8 pm8Var, HashMap hashMap) {
        String str;
        Object obj = pm8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(pm8 pm8Var, HashMap hashMap) {
        String str;
        Object obj = pm8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(jo5 jo5Var, int i, Bundle bundle, boolean z) {
        if (jo5Var != null && bundle != null) {
            b(jo5Var, i, 31, new p37(new cr6(new s51((byte) 9, bundle, z), new m37((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final void Z(jo5 jo5Var, int i, IBinder iBinder, boolean z) {
        if (jo5Var != null && iBinder != null) {
            b(jo5Var, i, 20, new p37(new cr6(new s51((byte) 11, iBinder, z), new m37((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final pm8 a(pm8 pm8Var) {
        Object obj;
        Object obj2 = pm8Var.a;
        if (obj2 == null) {
            obj2 = null;
            obj = null;
        } else {
            String str = (String) this.i.get(obj2);
            if (str != null) {
                obj2 = str;
            }
            obj = null;
        }
        int i = pm8Var.b;
        Object obj3 = obj;
        nx6 nx6Var = pm8Var.c;
        Object obj4 = pm8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new pm8(obj2, i, nx6Var, obj3, pm8Var.e, pm8Var.f, pm8Var.g, pm8Var.h, pm8Var.i);
    }

    public final xm8 a0(xm8 xm8Var) {
        z37 z37Var;
        o9c o9cVar;
        boolean z;
        nzb nzbVar = xm8Var.j;
        pm8 pm8Var = xm8Var.d;
        pm8 pm8Var2 = xm8Var.e;
        xga xgaVar = xm8Var.c;
        if (nzbVar.p()) {
            return xm8Var;
        }
        if (!Objects.equals(this.l, nzbVar) || (z37Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            mzb mzbVar = new mzb();
            for (int i = 0; i < nzbVar.o(); i++) {
                nzbVar.n(i, mzbVar);
                Object obj = mzbVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(mzbVar.a);
                    Object obj2 = mzbVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = wjc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            kzb kzbVar = new kzb();
            for (int i3 = 0; i3 < nzbVar.h(); i3++) {
                nzbVar.f(i3, kzbVar, true);
                Object obj3 = kzbVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(kzbVar.b);
                    Object obj4 = kzbVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = wjc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = kzbVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(kzbVar.a);
                    Object obj6 = kzbVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = wjc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(xgaVar.a, hashMap);
            V(pm8Var, hashMap);
            V(pm8Var2, hashMap);
            U(xgaVar.a, hashMap2);
            U(pm8Var, hashMap2);
            U(pm8Var2, hashMap2);
            this.i = hs5.g(hashMap);
            this.j = hs5.g(hashMap2);
            this.l = nzbVar;
            z37Var = new z37(nzbVar, this.i, this.j);
            this.m = z37Var;
        }
        xga xgaVar2 = new xga(a(xgaVar.a), xgaVar.b, xgaVar.c, xgaVar.d, xgaVar.e, xgaVar.f, xgaVar.g, xgaVar.h, xgaVar.i, xgaVar.j);
        pm8 a = a(pm8Var);
        pm8 a2 = a(pm8Var2);
        f84 f84Var = xm8Var.a;
        int i6 = xm8Var.b;
        int i7 = xm8Var.f;
        bm8 bm8Var = xm8Var.g;
        int i8 = xm8Var.h;
        boolean z2 = xm8Var.i;
        int i9 = xm8Var.k;
        ync yncVar = xm8Var.l;
        vx6 vx6Var = xm8Var.m;
        float f = xm8Var.n;
        float f2 = xm8Var.o;
        int i10 = xm8Var.p;
        o00 o00Var = xm8Var.q;
        m63 m63Var = xm8Var.r;
        vg3 vg3Var = xm8Var.s;
        int i11 = xm8Var.t;
        boolean z3 = xm8Var.u;
        boolean z4 = xm8Var.v;
        int i12 = xm8Var.w;
        boolean z5 = xm8Var.x;
        boolean z6 = xm8Var.y;
        int i13 = xm8Var.z;
        int i14 = xm8Var.A;
        vx6 vx6Var2 = xm8Var.B;
        long j = xm8Var.C;
        long j2 = xm8Var.D;
        long j3 = xm8Var.E;
        r9c r9cVar = xm8Var.F;
        o9c o9cVar2 = xm8Var.G;
        if (!z37Var.p()) {
            o9cVar = o9cVar2;
            if (xgaVar2.a.b >= z37Var.e.o()) {
                z = false;
                q4f.p(z);
                return new xm8(f84Var, i6, xgaVar2, a, a2, i7, bm8Var, i8, z2, yncVar, z37Var, i9, vx6Var, f, f2, o00Var, i10, m63Var, vg3Var, i11, z3, z4, i12, i13, i14, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
            }
        } else {
            o9cVar = o9cVar2;
        }
        z = true;
        q4f.p(z);
        return new xm8(f84Var, i6, xgaVar2, a, a2, i7, bm8Var, i8, z2, yncVar, z37Var, i9, vx6Var, f, f2, o00Var, i10, m63Var, vg3Var, i11, z3, z4, i12, i13, i14, z5, z6, vx6Var2, j, j2, j3, r9cVar, o9cVar);
    }

    public final void b(jo5 jo5Var, int i, int i2, x37 x37Var) {
        c(jo5Var, i, new m84(this, i2, x37Var));
    }

    public final xm8 b0(xm8 xm8Var) {
        rs5 rs5Var = xm8Var.F.a;
        ?? xpVar = new xp(4);
        xp xpVar2 = new xp(4);
        for (int i = 0; i < rs5Var.size(); i++) {
            f9c f9cVar = ((q9c) rs5Var.get(i)).b;
            String str = f9cVar.b;
            String str2 = (String) this.d.get(f9cVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = wjc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            xpVar.F(f9cVar, str2);
            xpVar2.x(str, str2);
        }
        this.d = xpVar.D();
        this.e = xpVar2.e(false);
        os5 p = rs5.p();
        for (int i3 = 0; i3 < rs5Var.size(); i3++) {
            q9c q9cVar = (q9c) rs5Var.get(i3);
            p.c(new q9c(c0(q9cVar.b), q9cVar.c, q9cVar.d, q9cVar.e));
        }
        xm8 a = xm8Var.a(new r9c(p.f()));
        o9c o9cVar = a.G;
        if (o9cVar.H.isEmpty()) {
            return a;
        }
        n9c c = o9cVar.a().c();
        khc n = o9cVar.H.values().n();
        while (n.hasNext()) {
            l9c l9cVar = (l9c) n.next();
            c.a(new l9c(c0(l9cVar.a), l9cVar.b));
        }
        return a.d(c.b());
    }

    public final void c(jo5 jo5Var, int i, w37 w37Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            g27 g27Var = (g27) this.a.get();
            if (g27Var != null && !g27Var.i()) {
                R(new g86(this, jo5Var.asBinder(), w37Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final f9c c0(f9c f9cVar) {
        String str;
        String str2 = (String) this.d.get(f9cVar);
        if (str2 == null) {
            str2 = f9cVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = f9cVar.a;
            mr4[] mr4VarArr = f9cVar.d;
            if (i < i2) {
                if (mr4VarArr[i].n != null) {
                    mr4[] mr4VarArr2 = new mr4[i2];
                    for (int i3 = 0; i3 < f9cVar.a; i3++) {
                        mr4 mr4Var = mr4VarArr[i3];
                        String str3 = mr4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            lr4 a = mr4Var.a();
                            a.m = str;
                            mr4VarArr2[i3] = new mr4(a);
                        } else {
                            mr4VarArr2[i3] = mr4Var;
                        }
                    }
                    return new f9c(str2, mr4VarArr2);
                }
                i++;
            } else {
                return new f9c(str2, mr4VarArr);
            }
        }
    }

    public final void d(jo5 jo5Var, final int i, final bga bgaVar, final int i2, final x37 x37Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final g27 g27Var = (g27) this.a.get();
            if (g27Var != null && !g27Var.i()) {
                final IBinder asBinder = jo5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        z17 z17Var = a47.this.b;
                        f17 O = z17Var.O(asBinder);
                        if (O == null || !z17Var.Y(O)) {
                            return;
                        }
                        bga bgaVar2 = bgaVar;
                        g27 g27Var2 = g27Var;
                        int i3 = i;
                        if (bgaVar2 != null) {
                            if (!z17Var.d0(O, bgaVar2)) {
                                a47.W(g27Var2, O, i3, new aha(-4));
                                return;
                            }
                        } else if (!z17Var.c0(O, i2)) {
                            a47.W(g27Var2, O, i3, new aha(-4));
                            return;
                        }
                        x37Var.l(g27Var2, O, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(f17 f17Var, bn8 bn8Var, int i) {
        if (bn8Var.m0(17)) {
            z17 z17Var = this.b;
            if (!z17Var.a0(f17Var, 17) && z17Var.a0(f17Var, 16)) {
                return bn8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        jo5 jo5Var;
        Bundle bundle;
        boolean z;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        switch (i) {
            case 3002:
                jo5 a = nt6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new j84(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                jo5 a2 = nt6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new ge(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                jo5 a3 = nt6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new zf6((byte) 22)));
                    return true;
                }
                break;
            case 3005:
                jo5 a4 = nt6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new zf6((byte) 26)));
                    return true;
                }
                break;
            case 3006:
                jo5 a5 = nt6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new l84((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(nt6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) lxe.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                jo5 a6 = nt6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new p37(new cr6(new h12(bundle2, readLong, (byte) 9), new m37((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(nt6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) lxe.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(nt6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(nt6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                jo5 a7 = nt6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new p37(new cr6(new tf(readStrongBinder, readInt9, readLong2, (byte) 5), new m37((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                jo5 a8 = nt6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new l84((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                jo5 a9 = nt6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        aha a10 = aha.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            g27 g27Var = (g27) this.a.get();
                            if (g27Var != null && !g27Var.i()) {
                                R(new g86(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                jo5 a11 = nt6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                g27 g27Var2 = (g27) weakReference.get();
                if (a11 != null && bundle4 != null && g27Var2 != null) {
                    try {
                        Context context = g27Var2.f;
                        ru2 a12 = ru2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            qnd.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            d7f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            z27 z27Var = new z27(str, callingPid, callingUid);
                            boolean B = qt9.A(context).B(z27Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            f17 f17Var = new f17(z27Var, i3, i4, B, new t37(a11, i4), a12.e);
                            g27 g27Var3 = (g27) weakReference.get();
                            if (g27Var3 != null && !g27Var3.i()) {
                                this.c.add(f17Var);
                                wjc.X(g27Var3.l, new w27(this, g27Var3, f17Var, a11, (byte) 2));
                            } else {
                                d7f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    d7f.a(a11);
                    break;
                }
                break;
            case 3016:
                jo5 a13 = nt6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) lxe.a(parcel, creator), (Bundle) lxe.a(parcel, creator), false);
                return true;
            case 3017:
                jo5 a14 = nt6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new ge(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                jo5 a15 = nt6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new l84((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                jo5 a16 = nt6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new mq6(new i37(this, readInt17, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3020:
                jo5 a17 = nt6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new mq6(new f37(this, readInt19, readInt20), (byte) 6));
                    return true;
                }
                break;
            case 3021:
                jo5 a18 = nt6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new m37((byte) 5)));
                    return true;
                }
                break;
            case 3022:
                jo5 a19 = nt6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new km0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                jo5 a20 = nt6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new kv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((bn8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                jo5 a21 = nt6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new w37(this) {
                        public final a47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(f17 f17Var2, int i5) {
                            byte b = r2;
                            a47 a47Var = this.b;
                            switch (b) {
                                case 0:
                                    a47Var.S(f17Var2, i5, 11, a47.X(new m37((byte) 8)));
                                    return;
                                case 1:
                                    a47Var.Q(f17Var2, i5);
                                    return;
                                case 2:
                                    a47Var.S(f17Var2, i5, 3, a47.X(new m37((byte) 13)));
                                    return;
                                case 3:
                                    a47Var.S(f17Var2, i5, 12, a47.X(new m37((byte) 11)));
                                    return;
                                case 4:
                                    a47Var.S(f17Var2, i5, 1, a47.X(new m37((byte) 7)));
                                    return;
                                case 5:
                                    a47Var.S(f17Var2, i5, 9, a47.X(new m37((byte) 12)));
                                    return;
                                default:
                                    a47Var.S(f17Var2, i5, 7, a47.X(new m37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                jo5 a22 = nt6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new w37(this) {
                        public final a47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(f17 f17Var2, int i5) {
                            byte b = r2;
                            a47 a47Var = this.b;
                            switch (b) {
                                case 0:
                                    a47Var.S(f17Var2, i5, 11, a47.X(new m37((byte) 8)));
                                    return;
                                case 1:
                                    a47Var.Q(f17Var2, i5);
                                    return;
                                case 2:
                                    a47Var.S(f17Var2, i5, 3, a47.X(new m37((byte) 13)));
                                    return;
                                case 3:
                                    a47Var.S(f17Var2, i5, 12, a47.X(new m37((byte) 11)));
                                    return;
                                case 4:
                                    a47Var.S(f17Var2, i5, 1, a47.X(new m37((byte) 7)));
                                    return;
                                case 5:
                                    a47Var.S(f17Var2, i5, 9, a47.X(new m37((byte) 12)));
                                    return;
                                default:
                                    a47Var.S(f17Var2, i5, 7, a47.X(new m37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                jo5 a23 = nt6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new m37((byte) 3)));
                    return true;
                }
                break;
            case 3027:
                jo5 a24 = nt6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new mq6(new bm8(bundle5.getFloat(bm8.e, 1.0f), bundle5.getFloat(bm8.f, 1.0f)), (byte) 5)));
                        break;
                    } catch (RuntimeException e3) {
                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                jo5 a25 = nt6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new j84(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                jo5 a26 = nt6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new p37(new cr6(new x37() {
                        @Override
                        public final Object l(g27 g27Var4, f17 f17Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return g27Var4.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return tve.b(e4);
                                    }
                                case 1:
                                    try {
                                        return g27Var4.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return tve.b(e5);
                                    }
                                case 2:
                                    try {
                                        return g27Var4.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return tve.b(e6);
                                    }
                                default:
                                    try {
                                        vx6 b2 = vx6.b(f17Var2.c, bundle7);
                                        g27Var4.t();
                                        g27Var4.t.j0(b2);
                                        return tve.c(new aha(0));
                                    } catch (RuntimeException e7) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return tve.b(e7);
                                    }
                            }
                        }
                    }, new zf6((byte) 28), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                jo5 a27 = nt6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new p37(new cr6(new x37() {
                        @Override
                        public final Object l(g27 g27Var4, f17 f17Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return g27Var4.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return tve.b(e4);
                                    }
                                case 1:
                                    try {
                                        return g27Var4.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return tve.b(e5);
                                    }
                                case 2:
                                    try {
                                        return g27Var4.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return tve.b(e6);
                                    }
                                default:
                                    try {
                                        vx6 b2 = vx6.b(f17Var2.c, bundle72);
                                        g27Var4.t();
                                        g27Var4.t.j0(b2);
                                        return tve.c(new aha(0));
                                    } catch (RuntimeException e7) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return tve.b(e7);
                                    }
                            }
                        }
                    }, new i37(this, readInt36, (byte) 1), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                jo5 a28 = nt6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new p37(new cr6(new x37() {
                        @Override
                        public final Object l(g27 g27Var4, f17 f17Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        rs5 a29 = e41.a(iBinder);
                                        os5 p = rs5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(nx6.a(f17Var2.c, bundle8));
                                            i6++;
                                        }
                                        return g27Var4.k(f17Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return tve.b(e4);
                                    }
                                case 1:
                                    try {
                                        rs5 a30 = e41.a(iBinder);
                                        os5 p2 = rs5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(nx6.a(f17Var2.c, bundle9));
                                            i6++;
                                        }
                                        return g27Var4.k(f17Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return tve.b(e5);
                                    }
                                default:
                                    try {
                                        rs5 a31 = e41.a(iBinder);
                                        os5 p3 = rs5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(nx6.a(f17Var2.c, bundle10));
                                            i6++;
                                        }
                                        return g27Var4.k(f17Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return tve.b(e6);
                                    }
                            }
                        }
                    }, new zf6((byte) 27), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                jo5 a29 = nt6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new p37(new cr6(new x37() {
                        @Override
                        public final Object l(g27 g27Var4, f17 f17Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        rs5 a292 = e41.a(iBinder);
                                        os5 p = rs5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(nx6.a(f17Var2.c, bundle8));
                                            i6++;
                                        }
                                        return g27Var4.k(f17Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return tve.b(e4);
                                    }
                                case 1:
                                    try {
                                        rs5 a30 = e41.a(iBinder);
                                        os5 p2 = rs5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(nx6.a(f17Var2.c, bundle9));
                                            i6++;
                                        }
                                        return g27Var4.k(f17Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return tve.b(e5);
                                    }
                                default:
                                    try {
                                        rs5 a31 = e41.a(iBinder);
                                        os5 p3 = rs5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(nx6.a(f17Var2.c, bundle10));
                                            i6++;
                                        }
                                        return g27Var4.k(f17Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return tve.b(e6);
                                    }
                            }
                        }
                    }, new i37(this, readInt39, (byte) 3), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                jo5 a30 = nt6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new p37(new x37() {
                        @Override
                        public final Object l(g27 g27Var4, f17 f17Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return g27Var4.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return tve.b(e4);
                                    }
                                case 1:
                                    try {
                                        return g27Var4.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return tve.b(e5);
                                    }
                                case 2:
                                    try {
                                        return g27Var4.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return tve.b(e6);
                                    }
                                default:
                                    try {
                                        vx6 b2 = vx6.b(f17Var2.c, bundle72);
                                        g27Var4.t();
                                        g27Var4.t.j0(b2);
                                        return tve.c(new aha(0));
                                    } catch (RuntimeException e7) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return tve.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                jo5 a31 = nt6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new w37(this) {
                        public final a47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(f17 f17Var2, int i5) {
                            byte b = r2;
                            a47 a47Var = this.b;
                            switch (b) {
                                case 0:
                                    a47Var.S(f17Var2, i5, 11, a47.X(new m37((byte) 8)));
                                    return;
                                case 1:
                                    a47Var.Q(f17Var2, i5);
                                    return;
                                case 2:
                                    a47Var.S(f17Var2, i5, 3, a47.X(new m37((byte) 13)));
                                    return;
                                case 3:
                                    a47Var.S(f17Var2, i5, 12, a47.X(new m37((byte) 11)));
                                    return;
                                case 4:
                                    a47Var.S(f17Var2, i5, 1, a47.X(new m37((byte) 7)));
                                    return;
                                case 5:
                                    a47Var.S(f17Var2, i5, 9, a47.X(new m37((byte) 12)));
                                    return;
                                default:
                                    a47Var.S(f17Var2, i5, 7, a47.X(new m37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                jo5 a32 = nt6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        g27 g27Var4 = (g27) this.a.get();
                        if (g27Var4 != null && !g27Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final a47 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    a47 a47Var = this.b;
                                    switch (b) {
                                        case 0:
                                            z17 z17Var = a47Var.b;
                                            z17Var.F0();
                                            f17 O = z17Var.O(iBinder);
                                            if (O != null) {
                                                z17Var.k0(O);
                                                return;
                                            }
                                            return;
                                        default:
                                            z17 z17Var2 = a47Var.b;
                                            f17 O2 = z17Var2.O(iBinder);
                                            if (O2 != null) {
                                                z17Var2.G(O2);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        return true;
                    } finally {
                    }
                }
                break;
            case 3036:
                jo5 a33 = nt6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new m37((byte) 2)));
                    return true;
                }
                break;
            case 3037:
                jo5 a34 = nt6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new mq6(new i37(this, readInt44, (byte) 0), (byte) 6));
                    return true;
                }
                break;
            case 3038:
                jo5 a35 = nt6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new e50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                jo5 a36 = nt6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new mq6(new tf(this, readInt47, readLong4, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3040:
                jo5 a37 = nt6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new w37(this) {
                        public final a47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(f17 f17Var2, int i5) {
                            byte b = r2;
                            a47 a47Var = this.b;
                            switch (b) {
                                case 0:
                                    a47Var.S(f17Var2, i5, 11, a47.X(new m37((byte) 8)));
                                    return;
                                case 1:
                                    a47Var.Q(f17Var2, i5);
                                    return;
                                case 2:
                                    a47Var.S(f17Var2, i5, 3, a47.X(new m37((byte) 13)));
                                    return;
                                case 3:
                                    a47Var.S(f17Var2, i5, 12, a47.X(new m37((byte) 11)));
                                    return;
                                case 4:
                                    a47Var.S(f17Var2, i5, 1, a47.X(new m37((byte) 7)));
                                    return;
                                case 5:
                                    a47Var.S(f17Var2, i5, 9, a47.X(new m37((byte) 12)));
                                    return;
                                default:
                                    a47Var.S(f17Var2, i5, 7, a47.X(new m37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                jo5 a38 = nt6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new w37(this) {
                        public final a47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(f17 f17Var2, int i5) {
                            byte b = r2;
                            a47 a47Var = this.b;
                            switch (b) {
                                case 0:
                                    a47Var.S(f17Var2, i5, 11, a47.X(new m37((byte) 8)));
                                    return;
                                case 1:
                                    a47Var.Q(f17Var2, i5);
                                    return;
                                case 2:
                                    a47Var.S(f17Var2, i5, 3, a47.X(new m37((byte) 13)));
                                    return;
                                case 3:
                                    a47Var.S(f17Var2, i5, 12, a47.X(new m37((byte) 11)));
                                    return;
                                case 4:
                                    a47Var.S(f17Var2, i5, 1, a47.X(new m37((byte) 7)));
                                    return;
                                case 5:
                                    a47Var.S(f17Var2, i5, 9, a47.X(new m37((byte) 12)));
                                    return;
                                default:
                                    a47Var.S(f17Var2, i5, 7, a47.X(new m37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                jo5 a39 = nt6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new zf6((byte) 23)));
                    return true;
                }
                break;
            case 3043:
                jo5 a40 = nt6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new zf6((byte) 20)));
                    return true;
                }
                break;
            case 3044:
                jo5 a41 = nt6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) lxe.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new cr6(this, surface, (byte) 3)));
                    return true;
                }
                break;
            case 3045:
                jo5 a42 = nt6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        g27 g27Var5 = (g27) this.a.get();
                        if (g27Var5 != null && !g27Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final a47 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    a47 a47Var = this.b;
                                    switch (b) {
                                        case 0:
                                            z17 z17Var = a47Var.b;
                                            z17Var.F0();
                                            f17 O = z17Var.O(iBinder);
                                            if (O != null) {
                                                z17Var.k0(O);
                                                return;
                                            }
                                            return;
                                        default:
                                            z17 z17Var2 = a47Var.b;
                                            f17 O2 = z17Var2.O(iBinder);
                                            if (O2 != null) {
                                                z17Var2.G(O2);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        return true;
                    } finally {
                    }
                }
                break;
            case 3046:
                jo5 a43 = nt6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new w37(this) {
                        public final a47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(f17 f17Var2, int i5) {
                            byte b = r2;
                            a47 a47Var = this.b;
                            switch (b) {
                                case 0:
                                    a47Var.S(f17Var2, i5, 11, a47.X(new m37((byte) 8)));
                                    return;
                                case 1:
                                    a47Var.Q(f17Var2, i5);
                                    return;
                                case 2:
                                    a47Var.S(f17Var2, i5, 3, a47.X(new m37((byte) 13)));
                                    return;
                                case 3:
                                    a47Var.S(f17Var2, i5, 12, a47.X(new m37((byte) 11)));
                                    return;
                                case 4:
                                    a47Var.S(f17Var2, i5, 1, a47.X(new m37((byte) 7)));
                                    return;
                                case 5:
                                    a47Var.S(f17Var2, i5, 9, a47.X(new m37((byte) 12)));
                                    return;
                                default:
                                    a47Var.S(f17Var2, i5, 7, a47.X(new m37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                jo5 a44 = nt6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new w37(this) {
                        public final a47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(f17 f17Var2, int i5) {
                            byte b = r2;
                            a47 a47Var = this.b;
                            switch (b) {
                                case 0:
                                    a47Var.S(f17Var2, i5, 11, a47.X(new m37((byte) 8)));
                                    return;
                                case 1:
                                    a47Var.Q(f17Var2, i5);
                                    return;
                                case 2:
                                    a47Var.S(f17Var2, i5, 3, a47.X(new m37((byte) 13)));
                                    return;
                                case 3:
                                    a47Var.S(f17Var2, i5, 12, a47.X(new m37((byte) 11)));
                                    return;
                                case 4:
                                    a47Var.S(f17Var2, i5, 1, a47.X(new m37((byte) 7)));
                                    return;
                                case 5:
                                    a47Var.S(f17Var2, i5, 9, a47.X(new m37((byte) 12)));
                                    return;
                                default:
                                    a47Var.S(f17Var2, i5, 7, a47.X(new m37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                jo5 a45 = nt6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new cr6(this, o9c.b(bundle9), (byte) 2)));
                        break;
                    } catch (RuntimeException e4) {
                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                jo5 a46 = nt6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        qnd.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new p37(new zf6(readString, l99.a(bundle10)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            qnd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                jo5 a47 = nt6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new p37(new m37(l99.a(bundle11), (byte) 14), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                jo5 a48 = nt6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new km0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                jo5 a49 = nt6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new ge(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                jo5 a50 = nt6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new ge(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                jo5 a51 = nt6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new kv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((bn8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                jo5 a52 = nt6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new p37(new cr6(new x37() {
                        @Override
                        public final Object l(g27 g27Var42, f17 f17Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return g27Var42.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return tve.b(e42);
                                    }
                                case 1:
                                    try {
                                        return g27Var42.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return tve.b(e52);
                                    }
                                case 2:
                                    try {
                                        return g27Var42.k(f17Var2, rs5.u(nx6.a(f17Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return tve.b(e62);
                                    }
                                default:
                                    try {
                                        vx6 b2 = vx6.b(f17Var2.c, bundle72);
                                        g27Var42.t();
                                        g27Var42.t.j0(b2);
                                        return tve.c(new aha(0));
                                    } catch (RuntimeException e7) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return tve.b(e7);
                                    }
                            }
                        }
                    }, new i37(this, readInt68, (byte) 2), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                jo5 a53 = nt6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new p37(new cr6(new x37() {
                        @Override
                        public final Object l(g27 g27Var42, f17 f17Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        rs5 a292 = e41.a(iBinder);
                                        os5 p = rs5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(nx6.a(f17Var2.c, bundle82));
                                            i6++;
                                        }
                                        return g27Var42.k(f17Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return tve.b(e42);
                                    }
                                case 1:
                                    try {
                                        rs5 a302 = e41.a(iBinder);
                                        os5 p2 = rs5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(nx6.a(f17Var2.c, bundle92));
                                            i6++;
                                        }
                                        return g27Var42.k(f17Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return tve.b(e52);
                                    }
                                default:
                                    try {
                                        rs5 a312 = e41.a(iBinder);
                                        os5 p3 = rs5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(nx6.a(f17Var2.c, bundle102));
                                            i6++;
                                        }
                                        return g27Var42.k(f17Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return tve.b(e62);
                                    }
                            }
                        }
                    }, new f37(this, readInt70, readInt71), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                jo5 a54 = nt6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new s51((byte) 10, o00.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                jo5 a55 = nt6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new zf6((byte) 19)));
                    return true;
                }
                break;
            case 3059:
                jo5 a56 = nt6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new m37((byte) 0)));
                    return true;
                }
                break;
            case 3060:
                jo5 a57 = nt6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) lxe.a(parcel, creator2);
                Bundle bundle15 = (Bundle) lxe.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    jo5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    jo5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(jo5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                jo5 a58 = nt6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) lxe.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new d01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                jo5 a59 = nt6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new f37(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                px6 px6Var = null;
                switch (i) {
                    case 4001:
                        jo5 a60 = nt6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    px6Var = px6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    qnd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new p37(new m37(px6Var, (byte) 1), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        jo5 a61 = nt6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                qnd.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new p37(new zf6(readString2, (byte) 24), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        jo5 a62 = nt6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                qnd.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                qnd.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                qnd.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        px6Var = px6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new p37(new zf6(readString3, readInt85, readInt86, px6Var, (byte) 18), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        jo5 a63 = nt6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                qnd.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        px6Var = px6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new p37(new m37(readString4, px6Var, (byte) 6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        jo5 a64 = nt6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                qnd.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                qnd.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                qnd.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        px6Var = px6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new p37(new zf6(readString5, readInt89, readInt90, px6Var, (byte) 29), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        jo5 a65 = nt6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) lxe.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                qnd.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        px6Var = px6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        qnd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new p37(new m37(readString6, px6Var, (byte) 4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        jo5 a66 = nt6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                qnd.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new p37(new zf6(readString7, (byte) 17), (byte) 0));
                            return true;
                        }
                        break;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
        }
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}

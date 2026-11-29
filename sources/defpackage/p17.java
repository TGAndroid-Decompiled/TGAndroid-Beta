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
public final class p17 extends Binder implements IInterface {
    public final WeakReference a;
    public final oz6 b;
    public final CopyOnWriteArraySet c;
    public ac9 d;
    public gc9 e;
    public int f;
    public aq5 i;
    public aq5 j;
    public int k;
    public cvb l;
    public o17 m;
    public n17 n;

    public p17(vz6 vz6Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(vz6Var);
        this.b = new oz6(vz6Var);
        this.c = new CopyOnWriteArraySet();
        ac9 ac9Var = ac9.r;
        this.d = ac9Var;
        this.e = gc9.h;
        this.i = ac9Var;
        this.j = ac9Var;
        this.k = 0;
    }

    public static void W(vz6 vz6Var, uy6 uy6Var, int i, zca zcaVar) {
        try {
            ty6 ty6Var = uy6Var.e;
            ty6Var.getClass();
            ty6Var.g(i, zcaVar);
            vz6Var.c.a(true, true);
        } catch (RemoteException e) {
            rid.g("MediaSessionStub", "Failed to send result to controller " + uy6Var, e);
        }
    }

    public static lh6 X(tu2 tu2Var) {
        return new lh6(new lh6(tu2Var, (byte) 10), (byte) 9);
    }

    public static v96 e(vz6 vz6Var, uy6 uy6Var, int i, m17 m17Var, tu2 tu2Var) {
        if (vz6Var.i()) {
            return yp5.b;
        }
        v96 v96Var = (v96) m17Var.k(vz6Var, uy6Var, i);
        ?? obj = new Object();
        v96Var.b(new l07(vz6Var, obj, tu2Var, v96Var, (byte) 3), tp3.a);
        return obj;
    }

    public final void P(am5 am5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        aca acaVar;
        Bundle o = ifc.o(bundle2);
        if (am5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(aca.h, 0);
                if (i2 != 0) {
                    acaVar = new aca(i2);
                } else {
                    String string = bundle.getString(aca.i);
                    string.getClass();
                    Bundle o2 = ifc.o(bundle.getBundle(aca.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    acaVar = new aca(string, o2);
                }
                if (io2.i(acaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        vz6 vz6Var = (vz6) this.a.get();
                        if (vz6Var != null && !vz6Var.i()) {
                            R(new uf(this, am5Var.asBinder(), acaVar, vz6Var, i, am5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(am5Var, i, acaVar, 0, new e17(new mo6(z, acaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                rid.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(uy6 uy6Var, int i) {
        S(uy6Var, i, 1, X(new qo6(this, uy6Var, (byte) 6)));
    }

    public final void R(Runnable runnable) {
        vz6 vz6Var = (vz6) this.a.get();
        if (vz6Var != null) {
            ifc.X(vz6Var.l, runnable);
        }
    }

    public final void S(final uy6 uy6Var, final int i, int i2, final m17 m17Var) {
        boolean z;
        WeakReference weakReference = this.a;
        vz6 vz6Var = (vz6) weakReference.get();
        if (vz6Var != null) {
            if (Looper.myLooper() == vz6Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
        }
        final vz6 vz6Var2 = (vz6) weakReference.get();
        if (vz6Var2 != null && !vz6Var2.i()) {
            oz6 oz6Var = this.b;
            if (oz6Var.W(uy6Var)) {
                if (!oz6Var.Y(uy6Var, i2)) {
                    W(vz6Var2, uy6Var, i, new zca(-4));
                    return;
                }
                bnf bnfVar = vz6Var2.e;
                vz6Var2.q(uy6Var);
                bnfVar.getClass();
                if (i2 == 27) {
                    m17Var.k(vz6Var2, uy6Var, i);
                    oz6Var.o(uy6Var, i2, new Object());
                    return;
                }
                oz6Var.o(uy6Var, i2, new zt2() {
                    @Override
                    public final v96 run() {
                        return (v96) m17.this.k(vz6Var2, uy6Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        oz6 oz6Var = this.b;
        ((WeakReference) oz6Var.d).clear();
        kq5 L = oz6Var.L();
        int size = L.size();
        int i = 0;
        while (i < size) {
            Object obj = L.get(i);
            i++;
            uy6 uy6Var = (uy6) obj;
            oz6Var.g0(uy6Var);
            ty6 ty6Var = uy6Var.e;
            if (ty6Var != null) {
                ty6Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ty6 ty6Var2 = ((uy6) it.next()).e;
            if (ty6Var2 != null) {
                ty6Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(ni8 ni8Var, HashMap hashMap) {
        String str;
        Object obj = ni8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(ni8 ni8Var, HashMap hashMap) {
        String str;
        Object obj = ni8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(am5 am5Var, int i, Bundle bundle, boolean z) {
        if (am5Var != null && bundle != null) {
            b(am5Var, i, 31, new e17(new qo6(new t51((byte) 9, bundle, z), new c17((byte) 5), (byte) 4), (byte) 1));
        }
    }

    public final void Z(am5 am5Var, int i, IBinder iBinder, boolean z) {
        if (am5Var != null && iBinder != null) {
            b(am5Var, i, 20, new e17(new qo6(new t51((byte) 11, iBinder, z), new c17((byte) 5), (byte) 4), (byte) 1));
        }
    }

    public final ni8 a(ni8 ni8Var) {
        Object obj;
        Object obj2 = ni8Var.a;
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
        int i = ni8Var.b;
        Object obj3 = obj;
        dv6 dv6Var = ni8Var.c;
        Object obj4 = ni8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new ni8(obj2, i, dv6Var, obj3, ni8Var.e, ni8Var.f, ni8Var.g, ni8Var.h, ni8Var.i);
    }

    public final vi8 a0(vi8 vi8Var) {
        o17 o17Var;
        d5c d5cVar;
        boolean z;
        cvb cvbVar = vi8Var.j;
        ni8 ni8Var = vi8Var.d;
        ni8 ni8Var2 = vi8Var.e;
        wca wcaVar = vi8Var.c;
        if (cvbVar.p()) {
            return vi8Var;
        }
        if (!Objects.equals(this.l, cvbVar) || (o17Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            bvb bvbVar = new bvb();
            for (int i = 0; i < cvbVar.o(); i++) {
                cvbVar.n(i, bvbVar);
                Object obj = bvbVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(bvbVar.a);
                    Object obj2 = bvbVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = ifc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            zub zubVar = new zub();
            for (int i3 = 0; i3 < cvbVar.h(); i3++) {
                cvbVar.f(i3, zubVar, true);
                Object obj3 = zubVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(zubVar.b);
                    Object obj4 = zubVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = ifc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = zubVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(zubVar.a);
                    Object obj6 = zubVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = ifc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(wcaVar.a, hashMap);
            V(ni8Var, hashMap);
            V(ni8Var2, hashMap);
            U(wcaVar.a, hashMap2);
            U(ni8Var, hashMap2);
            U(ni8Var2, hashMap2);
            this.i = aq5.g(hashMap);
            this.j = aq5.g(hashMap2);
            this.l = cvbVar;
            o17Var = new o17(cvbVar, this.i, this.j);
            this.m = o17Var;
        }
        wca wcaVar2 = new wca(a(wcaVar.a), wcaVar.b, wcaVar.c, wcaVar.d, wcaVar.e, wcaVar.f, wcaVar.g, wcaVar.h, wcaVar.i, wcaVar.j);
        ni8 a = a(ni8Var);
        ni8 a2 = a(ni8Var2);
        i74 i74Var = vi8Var.a;
        int i6 = vi8Var.b;
        int i7 = vi8Var.f;
        zh8 zh8Var = vi8Var.g;
        int i8 = vi8Var.h;
        boolean z2 = vi8Var.i;
        int i9 = vi8Var.k;
        ijc ijcVar = vi8Var.l;
        lv6 lv6Var = vi8Var.m;
        float f = vi8Var.n;
        float f2 = vi8Var.o;
        int i10 = vi8Var.p;
        o00 o00Var = vi8Var.q;
        u53 u53Var = vi8Var.r;
        fg3 fg3Var = vi8Var.s;
        int i11 = vi8Var.t;
        boolean z3 = vi8Var.u;
        boolean z4 = vi8Var.v;
        int i12 = vi8Var.w;
        boolean z5 = vi8Var.x;
        boolean z6 = vi8Var.y;
        int i13 = vi8Var.z;
        int i14 = vi8Var.A;
        lv6 lv6Var2 = vi8Var.B;
        long j = vi8Var.C;
        long j2 = vi8Var.D;
        long j3 = vi8Var.E;
        g5c g5cVar = vi8Var.F;
        d5c d5cVar2 = vi8Var.G;
        if (!o17Var.p()) {
            d5cVar = d5cVar2;
            if (wcaVar2.a.b >= o17Var.e.o()) {
                z = false;
                kze.p(z);
                return new vi8(i74Var, i6, wcaVar2, a, a2, i7, zh8Var, i8, z2, ijcVar, o17Var, i9, lv6Var, f, f2, o00Var, i10, u53Var, fg3Var, i11, z3, z4, i12, i13, i14, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
            }
        } else {
            d5cVar = d5cVar2;
        }
        z = true;
        kze.p(z);
        return new vi8(i74Var, i6, wcaVar2, a, a2, i7, zh8Var, i8, z2, ijcVar, o17Var, i9, lv6Var, f, f2, o00Var, i10, u53Var, fg3Var, i11, z3, z4, i12, i13, i14, z5, z6, lv6Var2, j, j2, j3, g5cVar, d5cVar);
    }

    public final void b(am5 am5Var, int i, int i2, m17 m17Var) {
        c(am5Var, i, new o74(this, i2, m17Var));
    }

    public final vi8 b0(vi8 vi8Var) {
        kq5 kq5Var = vi8Var.F.a;
        ?? kqVar = new kq(4);
        kq kqVar2 = new kq(4);
        for (int i = 0; i < kq5Var.size(); i++) {
            u4c u4cVar = ((f5c) kq5Var.get(i)).b;
            String str = u4cVar.b;
            String str2 = (String) this.d.get(u4cVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = ifc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            kqVar.F(u4cVar, str2);
            kqVar2.x(str, str2);
        }
        this.d = kqVar.E();
        this.e = kqVar2.e(false);
        hq5 p = kq5.p();
        for (int i3 = 0; i3 < kq5Var.size(); i3++) {
            f5c f5cVar = (f5c) kq5Var.get(i3);
            p.c(new f5c(c0(f5cVar.b), f5cVar.c, f5cVar.d, f5cVar.e));
        }
        vi8 a = vi8Var.a(new g5c(p.f()));
        d5c d5cVar = a.G;
        if (d5cVar.H.isEmpty()) {
            return a;
        }
        c5c c = d5cVar.a().c();
        xcc n = d5cVar.H.values().n();
        while (n.hasNext()) {
            a5c a5cVar = (a5c) n.next();
            c.a(new a5c(c0(a5cVar.a), a5cVar.b));
        }
        return a.d(c.b());
    }

    public final void c(am5 am5Var, int i, l17 l17Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            vz6 vz6Var = (vz6) this.a.get();
            if (vz6Var != null && !vz6Var.i()) {
                R(new v56(this, am5Var.asBinder(), l17Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final u4c c0(u4c u4cVar) {
        String str;
        String str2 = (String) this.d.get(u4cVar);
        if (str2 == null) {
            str2 = u4cVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = u4cVar.a;
            np4[] np4VarArr = u4cVar.d;
            if (i < i2) {
                if (np4VarArr[i].n != null) {
                    np4[] np4VarArr2 = new np4[i2];
                    for (int i3 = 0; i3 < u4cVar.a; i3++) {
                        np4 np4Var = np4VarArr[i3];
                        String str3 = np4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            mp4 a = np4Var.a();
                            a.m = str;
                            np4VarArr2[i3] = new np4(a);
                        } else {
                            np4VarArr2[i3] = np4Var;
                        }
                    }
                    return new u4c(str2, np4VarArr2);
                }
                i++;
            } else {
                return new u4c(str2, np4VarArr);
            }
        }
    }

    public final void d(am5 am5Var, final int i, final aca acaVar, final int i2, final m17 m17Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final vz6 vz6Var = (vz6) this.a.get();
            if (vz6Var != null && !vz6Var.i()) {
                final IBinder asBinder = am5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        oz6 oz6Var = p17.this.b;
                        uy6 M = oz6Var.M(asBinder);
                        if (M == null || !oz6Var.W(M)) {
                            return;
                        }
                        aca acaVar2 = acaVar;
                        vz6 vz6Var2 = vz6Var;
                        int i3 = i;
                        if (acaVar2 != null) {
                            if (!oz6Var.a0(M, acaVar2)) {
                                p17.W(vz6Var2, M, i3, new zca(-4));
                                return;
                            }
                        } else if (!oz6Var.Z(M, i2)) {
                            p17.W(vz6Var2, M, i3, new zca(-4));
                            return;
                        }
                        m17Var.k(vz6Var2, M, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(uy6 uy6Var, zi8 zi8Var, int i) {
        if (zi8Var.m0(17)) {
            oz6 oz6Var = this.b;
            if (!oz6Var.Y(uy6Var, 17) && oz6Var.Y(uy6Var, 16)) {
                return zi8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        am5 am5Var;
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
                am5 a = cr6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new qc(readFloat, (byte) 4)));
                    break;
                }
                break;
            case 3003:
                am5 a2 = cr6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new ye(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                am5 a3 = cr6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new mo6((byte) 17)));
                    return true;
                }
                break;
            case 3005:
                am5 a4 = cr6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new mo6((byte) 21)));
                    return true;
                }
                break;
            case 3006:
                am5 a5 = cr6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new n74((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(cr6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fse.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                am5 a6 = cr6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new e17(new qo6(new h12(bundle2, readLong, (byte) 9), new c17((byte) 5), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(cr6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fse.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(cr6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(cr6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                am5 a7 = cr6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new e17(new qo6(new lg(readStrongBinder, readInt9, readLong2, (byte) 5), new c17((byte) 5), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                am5 a8 = cr6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new n74((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                am5 a9 = cr6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        zca a10 = zca.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            vz6 vz6Var = (vz6) this.a.get();
                            if (vz6Var != null && !vz6Var.i()) {
                                R(new v56(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                am5 a11 = cr6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                vz6 vz6Var2 = (vz6) weakReference.get();
                if (a11 != null && bundle4 != null && vz6Var2 != null) {
                    try {
                        Context context = vz6Var2.f;
                        bu2 a12 = bu2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            rid.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            z1f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            o07 o07Var = new o07(str, callingPid, callingUid);
                            boolean H0 = tp9.G0(context).H0(o07Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            uy6 uy6Var = new uy6(o07Var, i3, i4, H0, new i17(a11, i4), a12.e);
                            vz6 vz6Var3 = (vz6) weakReference.get();
                            if (vz6Var3 != null && !vz6Var3.i()) {
                                this.c.add(uy6Var);
                                ifc.X(vz6Var3.l, new l07(this, vz6Var3, uy6Var, a11, (byte) 2));
                            } else {
                                z1f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    z1f.a(a11);
                    break;
                }
                break;
            case 3016:
                am5 a13 = cr6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) fse.a(parcel, creator), (Bundle) fse.a(parcel, creator), false);
                return true;
            case 3017:
                am5 a14 = cr6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new ye(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                am5 a15 = cr6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new n74((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                am5 a16 = cr6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new lh6(new x07(this, readInt17, (byte) 4), (byte) 9));
                    return true;
                }
                break;
            case 3020:
                am5 a17 = cr6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new lh6(new u07(this, readInt19, readInt20), (byte) 9));
                    return true;
                }
                break;
            case 3021:
                am5 a18 = cr6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new c17((byte) 0)));
                    return true;
                }
                break;
            case 3022:
                am5 a19 = cr6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new mm0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                am5 a20 = cr6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new tu2() {
                        @Override
                        public final void accept(Object obj) {
                            ((zi8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                am5 a21 = cr6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new l17(this) {
                        public final p17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(uy6 uy6Var2, int i5) {
                            byte b = r2;
                            p17 p17Var = this.b;
                            switch (b) {
                                case 0:
                                    p17Var.S(uy6Var2, i5, 11, p17.X(new c17((byte) 3)));
                                    return;
                                case 1:
                                    p17Var.Q(uy6Var2, i5);
                                    return;
                                case 2:
                                    p17Var.S(uy6Var2, i5, 3, p17.X(new c17((byte) 8)));
                                    return;
                                case 3:
                                    p17Var.S(uy6Var2, i5, 12, p17.X(new c17((byte) 6)));
                                    return;
                                case 4:
                                    p17Var.S(uy6Var2, i5, 1, p17.X(new c17((byte) 2)));
                                    return;
                                case 5:
                                    p17Var.S(uy6Var2, i5, 9, p17.X(new c17((byte) 7)));
                                    return;
                                default:
                                    p17Var.S(uy6Var2, i5, 7, p17.X(new c17((byte) 4)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                am5 a22 = cr6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new l17(this) {
                        public final p17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(uy6 uy6Var2, int i5) {
                            byte b = r2;
                            p17 p17Var = this.b;
                            switch (b) {
                                case 0:
                                    p17Var.S(uy6Var2, i5, 11, p17.X(new c17((byte) 3)));
                                    return;
                                case 1:
                                    p17Var.Q(uy6Var2, i5);
                                    return;
                                case 2:
                                    p17Var.S(uy6Var2, i5, 3, p17.X(new c17((byte) 8)));
                                    return;
                                case 3:
                                    p17Var.S(uy6Var2, i5, 12, p17.X(new c17((byte) 6)));
                                    return;
                                case 4:
                                    p17Var.S(uy6Var2, i5, 1, p17.X(new c17((byte) 2)));
                                    return;
                                case 5:
                                    p17Var.S(uy6Var2, i5, 9, p17.X(new c17((byte) 7)));
                                    return;
                                default:
                                    p17Var.S(uy6Var2, i5, 7, p17.X(new c17((byte) 4)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                am5 a23 = cr6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new mo6((byte) 28)));
                    return true;
                }
                break;
            case 3027:
                am5 a24 = cr6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new lh6(new zh8(bundle5.getFloat(zh8.e, 1.0f), bundle5.getFloat(zh8.f, 1.0f)), (byte) 8)));
                        break;
                    } catch (RuntimeException e3) {
                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                am5 a25 = cr6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new qc(readFloat2, (byte) 3)));
                    return true;
                }
                break;
            case 3029:
                am5 a26 = cr6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new e17(new qo6(new m17() {
                        @Override
                        public final Object k(vz6 vz6Var4, uy6 uy6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return vz6Var4.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return pqe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return vz6Var4.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return pqe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return vz6Var4.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return pqe.b(e6);
                                    }
                                default:
                                    try {
                                        lv6 b2 = lv6.b(uy6Var2.c, bundle7);
                                        vz6Var4.t();
                                        vz6Var4.t.j0(b2);
                                        return pqe.c(new zca(0));
                                    } catch (RuntimeException e7) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return pqe.b(e7);
                                    }
                            }
                        }
                    }, new mo6((byte) 23), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                am5 a27 = cr6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new e17(new qo6(new m17() {
                        @Override
                        public final Object k(vz6 vz6Var4, uy6 uy6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return vz6Var4.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return pqe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return vz6Var4.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return pqe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return vz6Var4.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return pqe.b(e6);
                                    }
                                default:
                                    try {
                                        lv6 b2 = lv6.b(uy6Var2.c, bundle72);
                                        vz6Var4.t();
                                        vz6Var4.t.j0(b2);
                                        return pqe.c(new zca(0));
                                    } catch (RuntimeException e7) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return pqe.b(e7);
                                    }
                            }
                        }
                    }, new x07(this, readInt36, (byte) 1), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                am5 a28 = cr6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new e17(new qo6(new m17() {
                        @Override
                        public final Object k(vz6 vz6Var4, uy6 uy6Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        kq5 a29 = f41.a(iBinder);
                                        hq5 p = kq5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(dv6.a(uy6Var2.c, bundle8));
                                            i6++;
                                        }
                                        return vz6Var4.k(uy6Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return pqe.b(e4);
                                    }
                                case 1:
                                    try {
                                        kq5 a30 = f41.a(iBinder);
                                        hq5 p2 = kq5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(dv6.a(uy6Var2.c, bundle9));
                                            i6++;
                                        }
                                        return vz6Var4.k(uy6Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return pqe.b(e5);
                                    }
                                default:
                                    try {
                                        kq5 a31 = f41.a(iBinder);
                                        hq5 p3 = kq5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(dv6.a(uy6Var2.c, bundle10));
                                            i6++;
                                        }
                                        return vz6Var4.k(uy6Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return pqe.b(e6);
                                    }
                            }
                        }
                    }, new mo6((byte) 22), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                am5 a29 = cr6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new e17(new qo6(new m17() {
                        @Override
                        public final Object k(vz6 vz6Var4, uy6 uy6Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        kq5 a292 = f41.a(iBinder);
                                        hq5 p = kq5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(dv6.a(uy6Var2.c, bundle8));
                                            i6++;
                                        }
                                        return vz6Var4.k(uy6Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return pqe.b(e4);
                                    }
                                case 1:
                                    try {
                                        kq5 a30 = f41.a(iBinder);
                                        hq5 p2 = kq5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(dv6.a(uy6Var2.c, bundle9));
                                            i6++;
                                        }
                                        return vz6Var4.k(uy6Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return pqe.b(e5);
                                    }
                                default:
                                    try {
                                        kq5 a31 = f41.a(iBinder);
                                        hq5 p3 = kq5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(dv6.a(uy6Var2.c, bundle10));
                                            i6++;
                                        }
                                        return vz6Var4.k(uy6Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return pqe.b(e6);
                                    }
                            }
                        }
                    }, new x07(this, readInt39, (byte) 3), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                am5 a30 = cr6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new e17(new m17() {
                        @Override
                        public final Object k(vz6 vz6Var4, uy6 uy6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return vz6Var4.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return pqe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return vz6Var4.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return pqe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return vz6Var4.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return pqe.b(e6);
                                    }
                                default:
                                    try {
                                        lv6 b2 = lv6.b(uy6Var2.c, bundle72);
                                        vz6Var4.t();
                                        vz6Var4.t.j0(b2);
                                        return pqe.c(new zca(0));
                                    } catch (RuntimeException e7) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return pqe.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                am5 a31 = cr6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new l17(this) {
                        public final p17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(uy6 uy6Var2, int i5) {
                            byte b = r2;
                            p17 p17Var = this.b;
                            switch (b) {
                                case 0:
                                    p17Var.S(uy6Var2, i5, 11, p17.X(new c17((byte) 3)));
                                    return;
                                case 1:
                                    p17Var.Q(uy6Var2, i5);
                                    return;
                                case 2:
                                    p17Var.S(uy6Var2, i5, 3, p17.X(new c17((byte) 8)));
                                    return;
                                case 3:
                                    p17Var.S(uy6Var2, i5, 12, p17.X(new c17((byte) 6)));
                                    return;
                                case 4:
                                    p17Var.S(uy6Var2, i5, 1, p17.X(new c17((byte) 2)));
                                    return;
                                case 5:
                                    p17Var.S(uy6Var2, i5, 9, p17.X(new c17((byte) 7)));
                                    return;
                                default:
                                    p17Var.S(uy6Var2, i5, 7, p17.X(new c17((byte) 4)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                am5 a32 = cr6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        vz6 vz6Var4 = (vz6) this.a.get();
                        if (vz6Var4 != null && !vz6Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final p17 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    p17 p17Var = this.b;
                                    switch (b) {
                                        case 0:
                                            oz6 oz6Var = p17Var.b;
                                            oz6Var.B0();
                                            uy6 M = oz6Var.M(iBinder);
                                            if (M != null) {
                                                oz6Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            oz6 oz6Var2 = p17Var.b;
                                            uy6 M2 = oz6Var2.M(iBinder);
                                            if (M2 != null) {
                                                oz6Var2.E(M2);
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
                am5 a33 = cr6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new mo6((byte) 27)));
                    return true;
                }
                break;
            case 3037:
                am5 a34 = cr6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new lh6(new x07(this, readInt44, (byte) 0), (byte) 9));
                    return true;
                }
                break;
            case 3038:
                am5 a35 = cr6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new g50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                am5 a36 = cr6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new lh6(new lg(this, readInt47, readLong4, (byte) 4), (byte) 9));
                    return true;
                }
                break;
            case 3040:
                am5 a37 = cr6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new l17(this) {
                        public final p17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(uy6 uy6Var2, int i5) {
                            byte b = r2;
                            p17 p17Var = this.b;
                            switch (b) {
                                case 0:
                                    p17Var.S(uy6Var2, i5, 11, p17.X(new c17((byte) 3)));
                                    return;
                                case 1:
                                    p17Var.Q(uy6Var2, i5);
                                    return;
                                case 2:
                                    p17Var.S(uy6Var2, i5, 3, p17.X(new c17((byte) 8)));
                                    return;
                                case 3:
                                    p17Var.S(uy6Var2, i5, 12, p17.X(new c17((byte) 6)));
                                    return;
                                case 4:
                                    p17Var.S(uy6Var2, i5, 1, p17.X(new c17((byte) 2)));
                                    return;
                                case 5:
                                    p17Var.S(uy6Var2, i5, 9, p17.X(new c17((byte) 7)));
                                    return;
                                default:
                                    p17Var.S(uy6Var2, i5, 7, p17.X(new c17((byte) 4)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                am5 a38 = cr6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new l17(this) {
                        public final p17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(uy6 uy6Var2, int i5) {
                            byte b = r2;
                            p17 p17Var = this.b;
                            switch (b) {
                                case 0:
                                    p17Var.S(uy6Var2, i5, 11, p17.X(new c17((byte) 3)));
                                    return;
                                case 1:
                                    p17Var.Q(uy6Var2, i5);
                                    return;
                                case 2:
                                    p17Var.S(uy6Var2, i5, 3, p17.X(new c17((byte) 8)));
                                    return;
                                case 3:
                                    p17Var.S(uy6Var2, i5, 12, p17.X(new c17((byte) 6)));
                                    return;
                                case 4:
                                    p17Var.S(uy6Var2, i5, 1, p17.X(new c17((byte) 2)));
                                    return;
                                case 5:
                                    p17Var.S(uy6Var2, i5, 9, p17.X(new c17((byte) 7)));
                                    return;
                                default:
                                    p17Var.S(uy6Var2, i5, 7, p17.X(new c17((byte) 4)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                am5 a39 = cr6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new mo6((byte) 18)));
                    return true;
                }
                break;
            case 3043:
                am5 a40 = cr6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new mo6((byte) 15)));
                    return true;
                }
                break;
            case 3044:
                am5 a41 = cr6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) fse.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new qo6(this, surface, (byte) 3)));
                    return true;
                }
                break;
            case 3045:
                am5 a42 = cr6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        vz6 vz6Var5 = (vz6) this.a.get();
                        if (vz6Var5 != null && !vz6Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final p17 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    p17 p17Var = this.b;
                                    switch (b) {
                                        case 0:
                                            oz6 oz6Var = p17Var.b;
                                            oz6Var.B0();
                                            uy6 M = oz6Var.M(iBinder);
                                            if (M != null) {
                                                oz6Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            oz6 oz6Var2 = p17Var.b;
                                            uy6 M2 = oz6Var2.M(iBinder);
                                            if (M2 != null) {
                                                oz6Var2.E(M2);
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
                am5 a43 = cr6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new l17(this) {
                        public final p17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(uy6 uy6Var2, int i5) {
                            byte b = r2;
                            p17 p17Var = this.b;
                            switch (b) {
                                case 0:
                                    p17Var.S(uy6Var2, i5, 11, p17.X(new c17((byte) 3)));
                                    return;
                                case 1:
                                    p17Var.Q(uy6Var2, i5);
                                    return;
                                case 2:
                                    p17Var.S(uy6Var2, i5, 3, p17.X(new c17((byte) 8)));
                                    return;
                                case 3:
                                    p17Var.S(uy6Var2, i5, 12, p17.X(new c17((byte) 6)));
                                    return;
                                case 4:
                                    p17Var.S(uy6Var2, i5, 1, p17.X(new c17((byte) 2)));
                                    return;
                                case 5:
                                    p17Var.S(uy6Var2, i5, 9, p17.X(new c17((byte) 7)));
                                    return;
                                default:
                                    p17Var.S(uy6Var2, i5, 7, p17.X(new c17((byte) 4)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                am5 a44 = cr6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new l17(this) {
                        public final p17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(uy6 uy6Var2, int i5) {
                            byte b = r2;
                            p17 p17Var = this.b;
                            switch (b) {
                                case 0:
                                    p17Var.S(uy6Var2, i5, 11, p17.X(new c17((byte) 3)));
                                    return;
                                case 1:
                                    p17Var.Q(uy6Var2, i5);
                                    return;
                                case 2:
                                    p17Var.S(uy6Var2, i5, 3, p17.X(new c17((byte) 8)));
                                    return;
                                case 3:
                                    p17Var.S(uy6Var2, i5, 12, p17.X(new c17((byte) 6)));
                                    return;
                                case 4:
                                    p17Var.S(uy6Var2, i5, 1, p17.X(new c17((byte) 2)));
                                    return;
                                case 5:
                                    p17Var.S(uy6Var2, i5, 9, p17.X(new c17((byte) 7)));
                                    return;
                                default:
                                    p17Var.S(uy6Var2, i5, 7, p17.X(new c17((byte) 4)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                am5 a45 = cr6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new qo6(this, d5c.b(bundle9), (byte) 2)));
                        break;
                    } catch (RuntimeException e4) {
                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                am5 a46 = cr6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        rid.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new e17(new mo6((byte) 20, h59.a(bundle10), readString), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            rid.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                am5 a47 = cr6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new e17(new c17(h59.a(bundle11)), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                am5 a48 = cr6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new mm0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                am5 a49 = cr6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new ye(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                am5 a50 = cr6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new ye(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                am5 a51 = cr6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new tu2() {
                        @Override
                        public final void accept(Object obj) {
                            ((zi8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                am5 a52 = cr6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new e17(new qo6(new m17() {
                        @Override
                        public final Object k(vz6 vz6Var42, uy6 uy6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return vz6Var42.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return pqe.b(e42);
                                    }
                                case 1:
                                    try {
                                        return vz6Var42.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return pqe.b(e52);
                                    }
                                case 2:
                                    try {
                                        return vz6Var42.k(uy6Var2, kq5.u(dv6.a(uy6Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return pqe.b(e62);
                                    }
                                default:
                                    try {
                                        lv6 b2 = lv6.b(uy6Var2.c, bundle72);
                                        vz6Var42.t();
                                        vz6Var42.t.j0(b2);
                                        return pqe.c(new zca(0));
                                    } catch (RuntimeException e7) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return pqe.b(e7);
                                    }
                            }
                        }
                    }, new x07(this, readInt68, (byte) 2), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                am5 a53 = cr6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new e17(new qo6(new m17() {
                        @Override
                        public final Object k(vz6 vz6Var42, uy6 uy6Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        kq5 a292 = f41.a(iBinder);
                                        hq5 p = kq5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(dv6.a(uy6Var2.c, bundle82));
                                            i6++;
                                        }
                                        return vz6Var42.k(uy6Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return pqe.b(e42);
                                    }
                                case 1:
                                    try {
                                        kq5 a302 = f41.a(iBinder);
                                        hq5 p2 = kq5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(dv6.a(uy6Var2.c, bundle92));
                                            i6++;
                                        }
                                        return vz6Var42.k(uy6Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return pqe.b(e52);
                                    }
                                default:
                                    try {
                                        kq5 a312 = f41.a(iBinder);
                                        hq5 p3 = kq5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(dv6.a(uy6Var2.c, bundle102));
                                            i6++;
                                        }
                                        return vz6Var42.k(uy6Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return pqe.b(e62);
                                    }
                            }
                        }
                    }, new u07(this, readInt70, readInt71), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                am5 a54 = cr6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new t51((byte) 10, o00.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                am5 a55 = cr6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new mo6((byte) 14)));
                    return true;
                }
                break;
            case 3059:
                am5 a56 = cr6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new mo6((byte) 25)));
                    return true;
                }
                break;
            case 3060:
                am5 a57 = cr6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) fse.a(parcel, creator2);
                Bundle bundle15 = (Bundle) fse.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    am5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    am5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(am5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                am5 a58 = cr6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) fse.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new e01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                am5 a59 = cr6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new u07(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                fv6 fv6Var = null;
                switch (i) {
                    case 4001:
                        am5 a60 = cr6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    fv6Var = fv6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    rid.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new e17(new mo6(fv6Var, (byte) 26), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        am5 a61 = cr6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                rid.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new e17(new mo6(readString2, (byte) 19), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        am5 a62 = cr6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                rid.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                rid.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                rid.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        fv6Var = fv6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new e17(new mo6(readString3, readInt85, readInt86, fv6Var, (byte) 13), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        am5 a63 = cr6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                rid.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        fv6Var = fv6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new e17(new c17(readString4, fv6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        am5 a64 = cr6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                rid.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                rid.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                rid.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        fv6Var = fv6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new e17(new mo6(readString5, readInt89, readInt90, fv6Var, (byte) 24), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        am5 a65 = cr6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) fse.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                rid.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        fv6Var = fv6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        rid.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new e17(new mo6((byte) 29, fv6Var, readString6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        am5 a66 = cr6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                rid.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new e17(new mo6(readString7, (byte) 12), (byte) 0));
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

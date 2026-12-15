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
public final class t57 extends Binder implements IInterface {
    public final WeakReference a;
    public final s37 b;
    public final CopyOnWriteArraySet c;
    public ei9 d;
    public ki9 e;
    public int f;
    public mu5 i;
    public mu5 j;
    public int k;
    public a2c l;
    public s57 m;
    public r57 n;

    public t57(a47 a47Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(a47Var);
        this.b = new s37(a47Var);
        this.c = new CopyOnWriteArraySet();
        ei9 ei9Var = ei9.r;
        this.d = ei9Var;
        this.e = ki9.h;
        this.i = ei9Var;
        this.j = ei9Var;
        this.k = 0;
    }

    public static void W(a47 a47Var, x27 x27Var, int i, jja jjaVar) {
        try {
            w27 w27Var = x27Var.e;
            w27Var.getClass();
            w27Var.g(i, jjaVar);
            a47Var.c.a(true, true);
        } catch (RemoteException e) {
            zpd.g("MediaSessionStub", "Failed to send result to controller " + x27Var, e);
        }
    }

    public static rs6 X(ew2 ew2Var) {
        return new rs6(new rs6(ew2Var, (byte) 7), (byte) 6);
    }

    public static le6 e(a47 a47Var, x27 x27Var, int i, q57 q57Var, ew2 ew2Var) {
        if (a47Var.i()) {
            return ku5.b;
        }
        le6 le6Var = (le6) q57Var.k(a47Var, x27Var, i);
        ?? obj = new Object();
        le6Var.b(new u37(a47Var, obj, ew2Var, le6Var, (byte) 4), jr3.a);
        return obj;
    }

    public final void P(nq5 nq5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        jia jiaVar;
        Bundle o = gmc.o(bundle2);
        if (nq5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(jia.h, 0);
                if (i2 != 0) {
                    jiaVar = new jia(i2);
                } else {
                    String string = bundle.getString(jia.i);
                    string.getClass();
                    Bundle o2 = gmc.o(bundle.getBundle(jia.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    jiaVar = new jia(string, o2);
                }
                if (np2.i(jiaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        a47 a47Var = (a47) this.a.get();
                        if (a47Var != null && !a47Var.i()) {
                            R(new of(this, nq5Var.asBinder(), jiaVar, a47Var, i, nq5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(nq5Var, i, jiaVar, 0, new i57(new ei6(z, jiaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                zpd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(x27 x27Var, int i) {
        S(x27Var, i, 1, X(new et6(this, x27Var, (byte) 7)));
    }

    public final void R(Runnable runnable) {
        a47 a47Var = (a47) this.a.get();
        if (a47Var != null) {
            gmc.X(a47Var.l, runnable);
        }
    }

    public final void S(final x27 x27Var, final int i, int i2, final q57 q57Var) {
        boolean z;
        WeakReference weakReference = this.a;
        a47 a47Var = (a47) weakReference.get();
        if (a47Var != null) {
            if (Looper.myLooper() == a47Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            a7f.p(z);
        }
        final a47 a47Var2 = (a47) weakReference.get();
        if (a47Var2 != null && !a47Var2.i()) {
            s37 s37Var = this.b;
            if (s37Var.X(x27Var)) {
                if (!s37Var.Z(x27Var, i2)) {
                    W(a47Var2, x27Var, i, new jja(-4));
                    return;
                }
                iuf iufVar = a47Var2.e;
                a47Var2.q(x27Var);
                iufVar.getClass();
                if (i2 == 27) {
                    q57Var.k(a47Var2, x27Var, i);
                    s37Var.g(x27Var, i2, new Object());
                    return;
                }
                s37Var.g(x27Var, i2, new jv2() {
                    @Override
                    public final le6 run() {
                        return (le6) q57.this.k(a47Var2, x27Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        s37 s37Var = this.b;
        ((WeakReference) s37Var.d).clear();
        wu5 L = s37Var.L();
        int size = L.size();
        int i = 0;
        while (i < size) {
            Object obj = L.get(i);
            i++;
            x27 x27Var = (x27) obj;
            s37Var.g0(x27Var);
            w27 w27Var = x27Var.e;
            if (w27Var != null) {
                w27Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            w27 w27Var2 = ((x27) it.next()).e;
            if (w27Var2 != null) {
                w27Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(to8 to8Var, HashMap hashMap) {
        String str;
        Object obj = to8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(to8 to8Var, HashMap hashMap) {
        String str;
        Object obj = to8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(nq5 nq5Var, int i, Bundle bundle, boolean z) {
        if (nq5Var != null && bundle != null) {
            b(nq5Var, i, 31, new i57(new et6(new c61((byte) 9, bundle, z), new f57((byte) 11), (byte) 5), (byte) 1));
        }
    }

    public final void Z(nq5 nq5Var, int i, IBinder iBinder, boolean z) {
        if (nq5Var != null && iBinder != null) {
            b(nq5Var, i, 20, new i57(new et6(new c61((byte) 11, iBinder, z), new f57((byte) 11), (byte) 5), (byte) 1));
        }
    }

    public final to8 a(to8 to8Var) {
        Object obj;
        Object obj2 = to8Var.a;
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
        int i = to8Var.b;
        Object obj3 = obj;
        hz6 hz6Var = to8Var.c;
        Object obj4 = to8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new to8(obj2, i, hz6Var, obj3, to8Var.e, to8Var.f, to8Var.g, to8Var.h, to8Var.i);
    }

    public final bp8 a0(bp8 bp8Var) {
        s57 s57Var;
        bcc bccVar;
        boolean z;
        a2c a2cVar = bp8Var.j;
        to8 to8Var = bp8Var.d;
        to8 to8Var2 = bp8Var.e;
        fja fjaVar = bp8Var.c;
        if (a2cVar.p()) {
            return bp8Var;
        }
        if (!Objects.equals(this.l, a2cVar) || (s57Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            z1c z1cVar = new z1c();
            for (int i = 0; i < a2cVar.o(); i++) {
                a2cVar.n(i, z1cVar);
                Object obj = z1cVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(z1cVar.a);
                    Object obj2 = z1cVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = gmc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            x1c x1cVar = new x1c();
            for (int i3 = 0; i3 < a2cVar.h(); i3++) {
                a2cVar.f(i3, x1cVar, true);
                Object obj3 = x1cVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(x1cVar.b);
                    Object obj4 = x1cVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = gmc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = x1cVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(x1cVar.a);
                    Object obj6 = x1cVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = gmc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(fjaVar.a, hashMap);
            V(to8Var, hashMap);
            V(to8Var2, hashMap);
            U(fjaVar.a, hashMap2);
            U(to8Var, hashMap2);
            U(to8Var2, hashMap2);
            this.i = mu5.g(hashMap);
            this.j = mu5.g(hashMap2);
            this.l = a2cVar;
            s57Var = new s57(a2cVar, this.i, this.j);
            this.m = s57Var;
        }
        fja fjaVar2 = new fja(a(fjaVar.a), fjaVar.b, fjaVar.c, fjaVar.d, fjaVar.e, fjaVar.f, fjaVar.g, fjaVar.h, fjaVar.i, fjaVar.j);
        to8 a = a(to8Var);
        to8 a2 = a(to8Var2);
        a94 a94Var = bp8Var.a;
        int i6 = bp8Var.b;
        int i7 = bp8Var.f;
        fo8 fo8Var = bp8Var.g;
        int i8 = bp8Var.h;
        boolean z2 = bp8Var.i;
        int i9 = bp8Var.k;
        iqc iqcVar = bp8Var.l;
        pz6 pz6Var = bp8Var.m;
        float f = bp8Var.n;
        float f2 = bp8Var.o;
        int i10 = bp8Var.p;
        y00 y00Var = bp8Var.q;
        i73 i73Var = bp8Var.r;
        rh3 rh3Var = bp8Var.s;
        int i11 = bp8Var.t;
        boolean z3 = bp8Var.u;
        boolean z4 = bp8Var.v;
        int i12 = bp8Var.w;
        boolean z5 = bp8Var.x;
        boolean z6 = bp8Var.y;
        int i13 = bp8Var.z;
        int i14 = bp8Var.A;
        pz6 pz6Var2 = bp8Var.B;
        long j = bp8Var.C;
        long j2 = bp8Var.D;
        long j3 = bp8Var.E;
        ecc eccVar = bp8Var.F;
        bcc bccVar2 = bp8Var.G;
        if (!s57Var.p()) {
            bccVar = bccVar2;
            if (fjaVar2.a.b >= s57Var.e.o()) {
                z = false;
                a7f.p(z);
                return new bp8(a94Var, i6, fjaVar2, a, a2, i7, fo8Var, i8, z2, iqcVar, s57Var, i9, pz6Var, f, f2, y00Var, i10, i73Var, rh3Var, i11, z3, z4, i12, i13, i14, z5, z6, pz6Var2, j, j2, j3, eccVar, bccVar);
            }
        } else {
            bccVar = bccVar2;
        }
        z = true;
        a7f.p(z);
        return new bp8(a94Var, i6, fjaVar2, a, a2, i7, fo8Var, i8, z2, iqcVar, s57Var, i9, pz6Var, f, f2, y00Var, i10, i73Var, rh3Var, i11, z3, z4, i12, i13, i14, z5, z6, pz6Var2, j, j2, j3, eccVar, bccVar);
    }

    public final void b(nq5 nq5Var, int i, int i2, q57 q57Var) {
        c(nq5Var, i, new h94(this, i2, q57Var));
    }

    public final bp8 b0(bp8 bp8Var) {
        wu5 wu5Var = bp8Var.F.a;
        ?? kqVar = new kq(4);
        kq kqVar2 = new kq(4);
        for (int i = 0; i < wu5Var.size(); i++) {
            sbc sbcVar = ((dcc) wu5Var.get(i)).b;
            String str = sbcVar.b;
            String str2 = (String) this.d.get(sbcVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = gmc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            kqVar.D(sbcVar, str2);
            kqVar2.w(str, str2);
        }
        this.d = kqVar.C();
        this.e = kqVar2.e(false);
        tu5 p = wu5.p();
        for (int i3 = 0; i3 < wu5Var.size(); i3++) {
            dcc dccVar = (dcc) wu5Var.get(i3);
            p.c(new dcc(c0(dccVar.b), dccVar.c, dccVar.d, dccVar.e));
        }
        bp8 a = bp8Var.a(new ecc(p.f()));
        bcc bccVar = a.G;
        if (bccVar.H.isEmpty()) {
            return a;
        }
        acc c = bccVar.a().c();
        ujc n = bccVar.H.values().n();
        while (n.hasNext()) {
            ybc ybcVar = (ybc) n.next();
            c.a(new ybc(c0(ybcVar.a), ybcVar.b));
        }
        return a.d(c.b());
    }

    public final void c(nq5 nq5Var, int i, p57 p57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            a47 a47Var = (a47) this.a.get();
            if (a47Var != null && !a47Var.i()) {
                R(new la6(this, nq5Var.asBinder(), p57Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final sbc c0(sbc sbcVar) {
        String str;
        String str2 = (String) this.d.get(sbcVar);
        if (str2 == null) {
            str2 = sbcVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = sbcVar.a;
            fs4[] fs4VarArr = sbcVar.d;
            if (i < i2) {
                if (fs4VarArr[i].n != null) {
                    fs4[] fs4VarArr2 = new fs4[i2];
                    for (int i3 = 0; i3 < sbcVar.a; i3++) {
                        fs4 fs4Var = fs4VarArr[i3];
                        String str3 = fs4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            es4 a = fs4Var.a();
                            a.m = str;
                            fs4VarArr2[i3] = new fs4(a);
                        } else {
                            fs4VarArr2[i3] = fs4Var;
                        }
                    }
                    return new sbc(str2, fs4VarArr2);
                }
                i++;
            } else {
                return new sbc(str2, fs4VarArr);
            }
        }
    }

    public final void d(nq5 nq5Var, final int i, final jia jiaVar, final int i2, final q57 q57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final a47 a47Var = (a47) this.a.get();
            if (a47Var != null && !a47Var.i()) {
                final IBinder asBinder = nq5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        s37 s37Var = t57.this.b;
                        x27 M = s37Var.M(asBinder);
                        if (M == null || !s37Var.X(M)) {
                            return;
                        }
                        jia jiaVar2 = jiaVar;
                        a47 a47Var2 = a47Var;
                        int i3 = i;
                        if (jiaVar2 != null) {
                            if (!s37Var.b0(M, jiaVar2)) {
                                t57.W(a47Var2, M, i3, new jja(-4));
                                return;
                            }
                        } else if (!s37Var.a0(M, i2)) {
                            t57.W(a47Var2, M, i3, new jja(-4));
                            return;
                        }
                        q57Var.k(a47Var2, M, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(x27 x27Var, fp8 fp8Var, int i) {
        if (fp8Var.m0(17)) {
            s37 s37Var = this.b;
            if (!s37Var.Z(x27Var, 17) && s37Var.Z(x27Var, 16)) {
                return fp8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        nq5 nq5Var;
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
                nq5 a = hv6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new e94(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                nq5 a2 = hv6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new te(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                nq5 a3 = hv6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new ei6((byte) 23)));
                    return true;
                }
                break;
            case 3005:
                nq5 a4 = hv6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new ei6((byte) 27)));
                    return true;
                }
                break;
            case 3006:
                nq5 a5 = hv6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new g94((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(hv6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) zze.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                nq5 a6 = hv6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new i57(new et6(new m12(bundle2, readLong, (byte) 9), new f57((byte) 11), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(hv6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) zze.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(hv6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(hv6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                nq5 a7 = hv6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new i57(new et6(new fg(readStrongBinder, readInt9, readLong2, (byte) 5), new f57((byte) 11), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                nq5 a8 = hv6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new g94((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                nq5 a9 = hv6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        jja a10 = jja.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            a47 a47Var = (a47) this.a.get();
                            if (a47Var != null && !a47Var.i()) {
                                R(new la6(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                nq5 a11 = hv6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                a47 a47Var2 = (a47) weakReference.get();
                if (a11 != null && bundle4 != null && a47Var2 != null) {
                    try {
                        Context context = a47Var2.f;
                        lv2 a12 = lv2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            zpd.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            o9f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            s47 s47Var = new s47(str, callingPid, callingUid);
                            boolean E = vv9.C(context).E(s47Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            x27 x27Var = new x27(s47Var, i3, i4, E, new m57(a11, i4), a12.e);
                            a47 a47Var3 = (a47) weakReference.get();
                            if (a47Var3 != null && !a47Var3.i()) {
                                this.c.add(x27Var);
                                gmc.X(a47Var3.l, new u37(this, a47Var3, x27Var, a11));
                            } else {
                                o9f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    o9f.a(a11);
                    break;
                }
                break;
            case 3016:
                nq5 a13 = hv6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) zze.a(parcel, creator), (Bundle) zze.a(parcel, creator), false);
                return true;
            case 3017:
                nq5 a14 = hv6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new te(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                nq5 a15 = hv6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new g94((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                nq5 a16 = hv6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new rs6(new b57(this, readInt17, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3020:
                nq5 a17 = hv6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new rs6(new y47(this, readInt19, readInt20), (byte) 6));
                    return true;
                }
                break;
            case 3021:
                nq5 a18 = hv6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new f57((byte) 6)));
                    return true;
                }
                break;
            case 3022:
                nq5 a19 = hv6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new vm0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                nq5 a20 = hv6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ew2() {
                        @Override
                        public final void accept(Object obj) {
                            ((fp8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                nq5 a21 = hv6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new p57(this) {
                        public final t57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(x27 x27Var2, int i5) {
                            byte b = r2;
                            t57 t57Var = this.b;
                            switch (b) {
                                case 0:
                                    t57Var.S(x27Var2, i5, 11, t57.X(new f57((byte) 9)));
                                    return;
                                case 1:
                                    t57Var.Q(x27Var2, i5);
                                    return;
                                case 2:
                                    t57Var.S(x27Var2, i5, 3, t57.X(new f57((byte) 14)));
                                    return;
                                case 3:
                                    t57Var.S(x27Var2, i5, 12, t57.X(new f57((byte) 12)));
                                    return;
                                case 4:
                                    t57Var.S(x27Var2, i5, 1, t57.X(new f57((byte) 8)));
                                    return;
                                case 5:
                                    t57Var.S(x27Var2, i5, 9, t57.X(new f57((byte) 13)));
                                    return;
                                default:
                                    t57Var.S(x27Var2, i5, 7, t57.X(new f57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                nq5 a22 = hv6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new p57(this) {
                        public final t57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(x27 x27Var2, int i5) {
                            byte b = r2;
                            t57 t57Var = this.b;
                            switch (b) {
                                case 0:
                                    t57Var.S(x27Var2, i5, 11, t57.X(new f57((byte) 9)));
                                    return;
                                case 1:
                                    t57Var.Q(x27Var2, i5);
                                    return;
                                case 2:
                                    t57Var.S(x27Var2, i5, 3, t57.X(new f57((byte) 14)));
                                    return;
                                case 3:
                                    t57Var.S(x27Var2, i5, 12, t57.X(new f57((byte) 12)));
                                    return;
                                case 4:
                                    t57Var.S(x27Var2, i5, 1, t57.X(new f57((byte) 8)));
                                    return;
                                case 5:
                                    t57Var.S(x27Var2, i5, 9, t57.X(new f57((byte) 13)));
                                    return;
                                default:
                                    t57Var.S(x27Var2, i5, 7, t57.X(new f57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                nq5 a23 = hv6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new f57((byte) 4)));
                    return true;
                }
                break;
            case 3027:
                nq5 a24 = hv6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new rs6(new fo8(bundle5.getFloat(fo8.e, 1.0f), bundle5.getFloat(fo8.f, 1.0f)), (byte) 5)));
                        break;
                    } catch (RuntimeException e3) {
                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                nq5 a25 = hv6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new e94(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                nq5 a26 = hv6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new i57(new et6(new q57() {
                        @Override
                        public final Object k(a47 a47Var4, x27 x27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return a47Var4.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return dye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return a47Var4.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return dye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return a47Var4.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return dye.b(e6);
                                    }
                                default:
                                    try {
                                        pz6 b2 = pz6.b(x27Var2.c, bundle7);
                                        a47Var4.t();
                                        a47Var4.t.j0(b2);
                                        return dye.c(new jja(0));
                                    } catch (RuntimeException e7) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return dye.b(e7);
                                    }
                            }
                        }
                    }, new ei6((byte) 29), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                nq5 a27 = hv6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new i57(new et6(new q57() {
                        @Override
                        public final Object k(a47 a47Var4, x27 x27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return a47Var4.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return dye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return a47Var4.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return dye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return a47Var4.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return dye.b(e6);
                                    }
                                default:
                                    try {
                                        pz6 b2 = pz6.b(x27Var2.c, bundle72);
                                        a47Var4.t();
                                        a47Var4.t.j0(b2);
                                        return dye.c(new jja(0));
                                    } catch (RuntimeException e7) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return dye.b(e7);
                                    }
                            }
                        }
                    }, new b57(this, readInt36, (byte) 1), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                nq5 a28 = hv6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new i57(new et6(new q57() {
                        @Override
                        public final Object k(a47 a47Var4, x27 x27Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        wu5 a29 = o41.a(iBinder);
                                        tu5 p = wu5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(hz6.a(x27Var2.c, bundle8));
                                            i6++;
                                        }
                                        return a47Var4.k(x27Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return dye.b(e4);
                                    }
                                case 1:
                                    try {
                                        wu5 a30 = o41.a(iBinder);
                                        tu5 p2 = wu5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(hz6.a(x27Var2.c, bundle9));
                                            i6++;
                                        }
                                        return a47Var4.k(x27Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return dye.b(e5);
                                    }
                                default:
                                    try {
                                        wu5 a31 = o41.a(iBinder);
                                        tu5 p3 = wu5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(hz6.a(x27Var2.c, bundle10));
                                            i6++;
                                        }
                                        return a47Var4.k(x27Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return dye.b(e6);
                                    }
                            }
                        }
                    }, new ei6((byte) 28), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                nq5 a29 = hv6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new i57(new et6(new q57() {
                        @Override
                        public final Object k(a47 a47Var4, x27 x27Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        wu5 a292 = o41.a(iBinder);
                                        tu5 p = wu5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(hz6.a(x27Var2.c, bundle8));
                                            i6++;
                                        }
                                        return a47Var4.k(x27Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return dye.b(e4);
                                    }
                                case 1:
                                    try {
                                        wu5 a30 = o41.a(iBinder);
                                        tu5 p2 = wu5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(hz6.a(x27Var2.c, bundle9));
                                            i6++;
                                        }
                                        return a47Var4.k(x27Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return dye.b(e5);
                                    }
                                default:
                                    try {
                                        wu5 a31 = o41.a(iBinder);
                                        tu5 p3 = wu5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(hz6.a(x27Var2.c, bundle10));
                                            i6++;
                                        }
                                        return a47Var4.k(x27Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return dye.b(e6);
                                    }
                            }
                        }
                    }, new b57(this, readInt39, (byte) 3), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                nq5 a30 = hv6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new i57(new q57() {
                        @Override
                        public final Object k(a47 a47Var4, x27 x27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return a47Var4.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return dye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return a47Var4.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return dye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return a47Var4.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return dye.b(e6);
                                    }
                                default:
                                    try {
                                        pz6 b2 = pz6.b(x27Var2.c, bundle72);
                                        a47Var4.t();
                                        a47Var4.t.j0(b2);
                                        return dye.c(new jja(0));
                                    } catch (RuntimeException e7) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return dye.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                nq5 a31 = hv6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new p57(this) {
                        public final t57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(x27 x27Var2, int i5) {
                            byte b = r2;
                            t57 t57Var = this.b;
                            switch (b) {
                                case 0:
                                    t57Var.S(x27Var2, i5, 11, t57.X(new f57((byte) 9)));
                                    return;
                                case 1:
                                    t57Var.Q(x27Var2, i5);
                                    return;
                                case 2:
                                    t57Var.S(x27Var2, i5, 3, t57.X(new f57((byte) 14)));
                                    return;
                                case 3:
                                    t57Var.S(x27Var2, i5, 12, t57.X(new f57((byte) 12)));
                                    return;
                                case 4:
                                    t57Var.S(x27Var2, i5, 1, t57.X(new f57((byte) 8)));
                                    return;
                                case 5:
                                    t57Var.S(x27Var2, i5, 9, t57.X(new f57((byte) 13)));
                                    return;
                                default:
                                    t57Var.S(x27Var2, i5, 7, t57.X(new f57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                nq5 a32 = hv6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        a47 a47Var4 = (a47) this.a.get();
                        if (a47Var4 != null && !a47Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final t57 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    t57 t57Var = this.b;
                                    switch (b) {
                                        case 0:
                                            s37 s37Var = t57Var.b;
                                            s37Var.y0();
                                            x27 M = s37Var.M(iBinder);
                                            if (M != null) {
                                                s37Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            s37 s37Var2 = t57Var.b;
                                            x27 M2 = s37Var2.M(iBinder);
                                            if (M2 != null) {
                                                s37Var2.F(M2);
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
                nq5 a33 = hv6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new f57((byte) 3)));
                    return true;
                }
                break;
            case 3037:
                nq5 a34 = hv6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new rs6(new b57(this, readInt44, (byte) 0), (byte) 6));
                    return true;
                }
                break;
            case 3038:
                nq5 a35 = hv6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new p50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                nq5 a36 = hv6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new rs6(new fg(this, readInt47, readLong4, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3040:
                nq5 a37 = hv6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new p57(this) {
                        public final t57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(x27 x27Var2, int i5) {
                            byte b = r2;
                            t57 t57Var = this.b;
                            switch (b) {
                                case 0:
                                    t57Var.S(x27Var2, i5, 11, t57.X(new f57((byte) 9)));
                                    return;
                                case 1:
                                    t57Var.Q(x27Var2, i5);
                                    return;
                                case 2:
                                    t57Var.S(x27Var2, i5, 3, t57.X(new f57((byte) 14)));
                                    return;
                                case 3:
                                    t57Var.S(x27Var2, i5, 12, t57.X(new f57((byte) 12)));
                                    return;
                                case 4:
                                    t57Var.S(x27Var2, i5, 1, t57.X(new f57((byte) 8)));
                                    return;
                                case 5:
                                    t57Var.S(x27Var2, i5, 9, t57.X(new f57((byte) 13)));
                                    return;
                                default:
                                    t57Var.S(x27Var2, i5, 7, t57.X(new f57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                nq5 a38 = hv6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new p57(this) {
                        public final t57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(x27 x27Var2, int i5) {
                            byte b = r2;
                            t57 t57Var = this.b;
                            switch (b) {
                                case 0:
                                    t57Var.S(x27Var2, i5, 11, t57.X(new f57((byte) 9)));
                                    return;
                                case 1:
                                    t57Var.Q(x27Var2, i5);
                                    return;
                                case 2:
                                    t57Var.S(x27Var2, i5, 3, t57.X(new f57((byte) 14)));
                                    return;
                                case 3:
                                    t57Var.S(x27Var2, i5, 12, t57.X(new f57((byte) 12)));
                                    return;
                                case 4:
                                    t57Var.S(x27Var2, i5, 1, t57.X(new f57((byte) 8)));
                                    return;
                                case 5:
                                    t57Var.S(x27Var2, i5, 9, t57.X(new f57((byte) 13)));
                                    return;
                                default:
                                    t57Var.S(x27Var2, i5, 7, t57.X(new f57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                nq5 a39 = hv6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new ei6((byte) 24)));
                    return true;
                }
                break;
            case 3043:
                nq5 a40 = hv6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new ei6((byte) 21)));
                    return true;
                }
                break;
            case 3044:
                nq5 a41 = hv6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) zze.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new et6(this, surface, (byte) 4)));
                    return true;
                }
                break;
            case 3045:
                nq5 a42 = hv6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        a47 a47Var5 = (a47) this.a.get();
                        if (a47Var5 != null && !a47Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final t57 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    t57 t57Var = this.b;
                                    switch (b) {
                                        case 0:
                                            s37 s37Var = t57Var.b;
                                            s37Var.y0();
                                            x27 M = s37Var.M(iBinder);
                                            if (M != null) {
                                                s37Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            s37 s37Var2 = t57Var.b;
                                            x27 M2 = s37Var2.M(iBinder);
                                            if (M2 != null) {
                                                s37Var2.F(M2);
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
                nq5 a43 = hv6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new p57(this) {
                        public final t57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(x27 x27Var2, int i5) {
                            byte b = r2;
                            t57 t57Var = this.b;
                            switch (b) {
                                case 0:
                                    t57Var.S(x27Var2, i5, 11, t57.X(new f57((byte) 9)));
                                    return;
                                case 1:
                                    t57Var.Q(x27Var2, i5);
                                    return;
                                case 2:
                                    t57Var.S(x27Var2, i5, 3, t57.X(new f57((byte) 14)));
                                    return;
                                case 3:
                                    t57Var.S(x27Var2, i5, 12, t57.X(new f57((byte) 12)));
                                    return;
                                case 4:
                                    t57Var.S(x27Var2, i5, 1, t57.X(new f57((byte) 8)));
                                    return;
                                case 5:
                                    t57Var.S(x27Var2, i5, 9, t57.X(new f57((byte) 13)));
                                    return;
                                default:
                                    t57Var.S(x27Var2, i5, 7, t57.X(new f57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                nq5 a44 = hv6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new p57(this) {
                        public final t57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(x27 x27Var2, int i5) {
                            byte b = r2;
                            t57 t57Var = this.b;
                            switch (b) {
                                case 0:
                                    t57Var.S(x27Var2, i5, 11, t57.X(new f57((byte) 9)));
                                    return;
                                case 1:
                                    t57Var.Q(x27Var2, i5);
                                    return;
                                case 2:
                                    t57Var.S(x27Var2, i5, 3, t57.X(new f57((byte) 14)));
                                    return;
                                case 3:
                                    t57Var.S(x27Var2, i5, 12, t57.X(new f57((byte) 12)));
                                    return;
                                case 4:
                                    t57Var.S(x27Var2, i5, 1, t57.X(new f57((byte) 8)));
                                    return;
                                case 5:
                                    t57Var.S(x27Var2, i5, 9, t57.X(new f57((byte) 13)));
                                    return;
                                default:
                                    t57Var.S(x27Var2, i5, 7, t57.X(new f57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                nq5 a45 = hv6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new et6(this, bcc.b(bundle9), (byte) 3)));
                        break;
                    } catch (RuntimeException e4) {
                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                nq5 a46 = hv6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        zpd.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new i57(new ei6(readString, rb9.a(bundle10)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            zpd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                nq5 a47 = hv6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new i57(new f57(rb9.a(bundle11), (byte) 15), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                nq5 a48 = hv6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new vm0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                nq5 a49 = hv6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new te(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                nq5 a50 = hv6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new te(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                nq5 a51 = hv6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ew2() {
                        @Override
                        public final void accept(Object obj) {
                            ((fp8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                nq5 a52 = hv6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new i57(new et6(new q57() {
                        @Override
                        public final Object k(a47 a47Var42, x27 x27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return a47Var42.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return dye.b(e42);
                                    }
                                case 1:
                                    try {
                                        return a47Var42.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return dye.b(e52);
                                    }
                                case 2:
                                    try {
                                        return a47Var42.k(x27Var2, wu5.u(hz6.a(x27Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return dye.b(e62);
                                    }
                                default:
                                    try {
                                        pz6 b2 = pz6.b(x27Var2.c, bundle72);
                                        a47Var42.t();
                                        a47Var42.t.j0(b2);
                                        return dye.c(new jja(0));
                                    } catch (RuntimeException e7) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return dye.b(e7);
                                    }
                            }
                        }
                    }, new b57(this, readInt68, (byte) 2), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                nq5 a53 = hv6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new i57(new et6(new q57() {
                        @Override
                        public final Object k(a47 a47Var42, x27 x27Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        wu5 a292 = o41.a(iBinder);
                                        tu5 p = wu5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(hz6.a(x27Var2.c, bundle82));
                                            i6++;
                                        }
                                        return a47Var42.k(x27Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return dye.b(e42);
                                    }
                                case 1:
                                    try {
                                        wu5 a302 = o41.a(iBinder);
                                        tu5 p2 = wu5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(hz6.a(x27Var2.c, bundle92));
                                            i6++;
                                        }
                                        return a47Var42.k(x27Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return dye.b(e52);
                                    }
                                default:
                                    try {
                                        wu5 a312 = o41.a(iBinder);
                                        tu5 p3 = wu5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(hz6.a(x27Var2.c, bundle102));
                                            i6++;
                                        }
                                        return a47Var42.k(x27Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return dye.b(e62);
                                    }
                            }
                        }
                    }, new y47(this, readInt70, readInt71), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                nq5 a54 = hv6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new c61((byte) 10, y00.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                nq5 a55 = hv6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new ei6((byte) 20)));
                    return true;
                }
                break;
            case 3059:
                nq5 a56 = hv6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new f57((byte) 1)));
                    return true;
                }
                break;
            case 3060:
                nq5 a57 = hv6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) zze.a(parcel, creator2);
                Bundle bundle15 = (Bundle) zze.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    nq5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    nq5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(nq5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                nq5 a58 = hv6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) zze.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new n01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                nq5 a59 = hv6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new y47(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                jz6 jz6Var = null;
                switch (i) {
                    case 4001:
                        nq5 a60 = hv6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    jz6Var = jz6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    zpd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new i57(new f57(jz6Var, (byte) 2), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        nq5 a61 = hv6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                zpd.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new i57(new ei6(readString2, (byte) 25), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        nq5 a62 = hv6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                zpd.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                zpd.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                zpd.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        jz6Var = jz6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new i57(new ei6(readString3, readInt85, readInt86, jz6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        nq5 a63 = hv6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                zpd.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        jz6Var = jz6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new i57(new f57(readString4, jz6Var, (byte) 7), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        nq5 a64 = hv6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                zpd.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                zpd.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                zpd.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        jz6Var = jz6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new i57(new f57(readString5, readInt89, readInt90, jz6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        nq5 a65 = hv6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) zze.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                zpd.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        jz6Var = jz6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        zpd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new i57(new f57(readString6, jz6Var, (byte) 5), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        nq5 a66 = hv6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                zpd.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new i57(new ei6(readString7, (byte) 18), (byte) 0));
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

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
public final class uc7 extends Binder implements IInterface {
    public final WeakReference a;
    public final ta7 b;
    public final CopyOnWriteArraySet c;
    public sq9 d;
    public yq9 e;
    public int f;
    public k06 i;
    public k06 j;
    public int k;
    public awd l;
    public tc7 m;
    public sc7 n;

    public uc7(ab7 ab7Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(ab7Var);
        this.b = new ta7(ab7Var);
        this.c = new CopyOnWriteArraySet();
        sq9 sq9Var = sq9.r;
        this.d = sq9Var;
        this.e = yq9.h;
        this.i = sq9Var;
        this.j = sq9Var;
        this.k = 0;
    }

    public static void W(ab7 ab7Var, z97 z97Var, int i, usa usaVar) {
        try {
            y97 y97Var = z97Var.e;
            y97Var.getClass();
            y97Var.h(i, usaVar);
            ab7Var.c.a(true, true);
        } catch (RemoteException e) {
            rmf.h("MediaSessionStub", "Failed to send result to controller " + z97Var, e);
        }
    }

    public static cs6 X(fy2 fy2Var) {
        return new cs6(new cs6(fy2Var, (byte) 12), (byte) 11);
    }

    public static xk6 e(ab7 ab7Var, z97 z97Var, int i, rc7 rc7Var, fy2 fy2Var) {
        if (ab7Var.i()) {
            return i06.b;
        }
        xk6 xk6Var = (xk6) rc7Var.l(ab7Var, z97Var, i);
        ?? obj = new Object();
        xk6Var.b(new qb7(ab7Var, obj, fy2Var, xk6Var, (byte) 3), cv3.a);
        return obj;
    }

    public final void P(iw5 iw5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        vra vraVar;
        Bundle p = ghe.p(bundle2);
        if (iw5Var != null && bundle != null && p != null) {
            try {
                int i2 = bundle.getInt(vra.h, 0);
                if (i2 != 0) {
                    vraVar = new vra(i2);
                } else {
                    String string = bundle.getString(vra.i);
                    string.getClass();
                    Bundle p2 = ghe.p(bundle.getBundle(vra.j));
                    if (p2 == null) {
                        p2 = Bundle.EMPTY;
                    }
                    vraVar = new vra(string, p2);
                }
                if (mr2.i(vraVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        ab7 ab7Var = (ab7) this.a.get();
                        if (ab7Var != null && !ab7Var.i()) {
                            R(new og(this, iw5Var.asBinder(), vraVar, ab7Var, i, iw5Var, (byte) 7));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(iw5Var, i, vraVar, 0, new jc7(new po6(z, vraVar, p), (byte) 1));
            } catch (RuntimeException e) {
                rmf.h("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(z97 z97Var, int i) {
        S(z97Var, i, 1, X(new tt6(this, z97Var, (byte) 10)));
    }

    public final void R(Runnable runnable) {
        ab7 ab7Var = (ab7) this.a.get();
        if (ab7Var != null) {
            ghe.c0(ab7Var.l, runnable);
        }
    }

    public final void S(final z97 z97Var, final int i, int i2, final rc7 rc7Var) {
        boolean z;
        WeakReference weakReference = this.a;
        ab7 ab7Var = (ab7) weakReference.get();
        if (ab7Var != null) {
            if (Looper.myLooper() == ab7Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
        }
        final ab7 ab7Var2 = (ab7) weakReference.get();
        if (ab7Var2 != null && !ab7Var2.i()) {
            ta7 ta7Var = this.b;
            if (ta7Var.a0(z97Var)) {
                if (!ta7Var.c0(z97Var, i2)) {
                    W(ab7Var2, z97Var, i, new usa(-4));
                    return;
                }
                wph wphVar = ab7Var2.e;
                ab7Var2.q(z97Var);
                wphVar.getClass();
                if (i2 == 27) {
                    rc7Var.l(ab7Var2, z97Var, i);
                    ta7Var.i(z97Var, i2, new Object());
                    return;
                }
                ta7Var.i(z97Var, i2, new kx2() {
                    @Override
                    public final xk6 run() {
                        return (xk6) rc7.this.l(ab7Var2, z97Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        ta7 ta7Var = this.b;
        ((WeakReference) ta7Var.d).clear();
        t06 K = ta7Var.K();
        int size = K.size();
        int i = 0;
        while (i < size) {
            Object obj = K.get(i);
            i++;
            z97 z97Var = (z97) obj;
            ta7Var.k0(z97Var);
            y97 y97Var = z97Var.e;
            if (y97Var != null) {
                y97Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            y97 y97Var2 = ((z97) it.next()).e;
            if (y97Var2 != null) {
                y97Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(yw8 yw8Var, HashMap hashMap) {
        String str;
        Object obj = yw8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(yw8 yw8Var, HashMap hashMap) {
        String str;
        Object obj = yw8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(iw5 iw5Var, int i, Bundle bundle, boolean z) {
        if (iw5Var != null && bundle != null) {
            b(iw5Var, i, 31, new jc7(new tt6(new n71((byte) 9, bundle, z), new gc7((byte) 15), (byte) 8), (byte) 1));
        }
    }

    public final void Z(iw5 iw5Var, int i, IBinder iBinder, boolean z) {
        if (iw5Var != null && iBinder != null) {
            b(iw5Var, i, 20, new jc7(new tt6(new n71((byte) 11, iBinder, z), new gc7((byte) 15), (byte) 8), (byte) 1));
        }
    }

    public final yw8 a(yw8 yw8Var) {
        Object obj;
        Object obj2 = yw8Var.a;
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
        int i = yw8Var.b;
        Object obj3 = obj;
        l67 l67Var = yw8Var.c;
        Object obj4 = yw8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new yw8(obj2, i, l67Var, obj3, yw8Var.e, yw8Var.f, yw8Var.g, yw8Var.h, yw8Var.i);
    }

    public final gx8 a0(gx8 gx8Var) {
        tc7 tc7Var;
        e6e e6eVar;
        boolean z;
        awd awdVar = gx8Var.j;
        yw8 yw8Var = gx8Var.d;
        yw8 yw8Var2 = gx8Var.e;
        rsa rsaVar = gx8Var.c;
        if (awdVar.p()) {
            return gx8Var;
        }
        if (!Objects.equals(this.l, awdVar) || (tc7Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            zvd zvdVar = new zvd();
            for (int i = 0; i < awdVar.o(); i++) {
                awdVar.n(i, zvdVar);
                Object obj = zvdVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(zvdVar.a);
                    Object obj2 = zvdVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = ghe.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            xvd xvdVar = new xvd();
            for (int i3 = 0; i3 < awdVar.h(); i3++) {
                awdVar.f(i3, xvdVar, true);
                Object obj3 = xvdVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(xvdVar.b);
                    Object obj4 = xvdVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = ghe.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = xvdVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(xvdVar.a);
                    Object obj6 = xvdVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = ghe.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(rsaVar.a, hashMap);
            V(yw8Var, hashMap);
            V(yw8Var2, hashMap);
            U(rsaVar.a, hashMap2);
            U(yw8Var, hashMap2);
            U(yw8Var2, hashMap2);
            this.i = k06.j(hashMap);
            this.j = k06.j(hashMap2);
            this.l = awdVar;
            tc7Var = new tc7(awdVar, this.i, this.j);
            this.m = tc7Var;
        }
        rsa rsaVar2 = new rsa(a(rsaVar.a), rsaVar.b, rsaVar.c, rsaVar.d, rsaVar.e, rsaVar.f, rsaVar.g, rsaVar.h, rsaVar.i, rsaVar.j);
        yw8 a = a(yw8Var);
        yw8 a2 = a(yw8Var2);
        cd4 cd4Var = gx8Var.a;
        int i6 = gx8Var.b;
        int i7 = gx8Var.f;
        jw8 jw8Var = gx8Var.g;
        int i8 = gx8Var.h;
        boolean z2 = gx8Var.i;
        int i9 = gx8Var.k;
        rme rmeVar = gx8Var.l;
        t67 t67Var = gx8Var.m;
        float f = gx8Var.n;
        float f2 = gx8Var.o;
        int i10 = gx8Var.p;
        c20 c20Var = gx8Var.q;
        g93 g93Var = gx8Var.r;
        el3 el3Var = gx8Var.s;
        int i11 = gx8Var.t;
        boolean z3 = gx8Var.u;
        boolean z4 = gx8Var.v;
        int i12 = gx8Var.w;
        boolean z5 = gx8Var.x;
        boolean z6 = gx8Var.y;
        int i13 = gx8Var.z;
        int i14 = gx8Var.A;
        t67 t67Var2 = gx8Var.B;
        long j = gx8Var.C;
        long j2 = gx8Var.D;
        long j3 = gx8Var.E;
        g6e g6eVar = gx8Var.F;
        e6e e6eVar2 = gx8Var.G;
        if (!tc7Var.p()) {
            e6eVar = e6eVar2;
            if (rsaVar2.a.b >= tc7Var.e.o()) {
                z = false;
                i4h.q(z);
                return new gx8(cd4Var, i6, rsaVar2, a, a2, i7, jw8Var, i8, z2, rmeVar, tc7Var, i9, t67Var, f, f2, c20Var, i10, g93Var, el3Var, i11, z3, z4, i12, i13, i14, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
            }
        } else {
            e6eVar = e6eVar2;
        }
        z = true;
        i4h.q(z);
        return new gx8(cd4Var, i6, rsaVar2, a, a2, i7, jw8Var, i8, z2, rmeVar, tc7Var, i9, t67Var, f, f2, c20Var, i10, g93Var, el3Var, i11, z3, z4, i12, i13, i14, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
    }

    public final void b(iw5 iw5Var, int i, int i2, rc7 rc7Var) {
        c(iw5Var, i, new ld4(this, i2, rc7Var));
    }

    public final gx8 b0(gx8 gx8Var) {
        t06 t06Var = gx8Var.F.a;
        ?? jrVar = new jr(4);
        jr jrVar2 = new jr(4);
        for (int i = 0; i < t06Var.size(); i++) {
            v5e v5eVar = ((f6e) t06Var.get(i)).b;
            String str = v5eVar.b;
            String str2 = (String) this.d.get(v5eVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = ghe.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            jrVar.F(v5eVar, str2);
            jrVar2.x(str, str2);
        }
        this.d = jrVar.E();
        this.e = jrVar2.e(false);
        r06 p = t06.p();
        for (int i3 = 0; i3 < t06Var.size(); i3++) {
            f6e f6eVar = (f6e) t06Var.get(i3);
            p.c(new f6e(c0(f6eVar.b), f6eVar.c, f6eVar.d, f6eVar.e));
        }
        gx8 a = gx8Var.a(new g6e(p.g()));
        e6e e6eVar = a.G;
        if (e6eVar.H.isEmpty()) {
            return a;
        }
        d6e c = e6eVar.a().c();
        jee n = e6eVar.H.values().n();
        while (n.hasNext()) {
            b6e b6eVar = (b6e) n.next();
            c.a(new b6e(c0(b6eVar.a), b6eVar.b));
        }
        return a.d(c.b());
    }

    public final void c(iw5 iw5Var, int i, qc7 qc7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            ab7 ab7Var = (ab7) this.a.get();
            if (ab7Var != null && !ab7Var.i()) {
                R(new wg6(this, iw5Var.asBinder(), qc7Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final v5e c0(v5e v5eVar) {
        String str;
        String str2 = (String) this.d.get(v5eVar);
        if (str2 == null) {
            str2 = v5eVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = v5eVar.a;
            cx4[] cx4VarArr = v5eVar.d;
            if (i < i2) {
                if (cx4VarArr[i].n != null) {
                    cx4[] cx4VarArr2 = new cx4[i2];
                    for (int i3 = 0; i3 < v5eVar.a; i3++) {
                        cx4 cx4Var = cx4VarArr[i3];
                        String str3 = cx4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            bx4 a = cx4Var.a();
                            a.m = str;
                            cx4VarArr2[i3] = new cx4(a);
                        } else {
                            cx4VarArr2[i3] = cx4Var;
                        }
                    }
                    return new v5e(str2, cx4VarArr2);
                }
                i++;
            } else {
                return new v5e(str2, cx4VarArr);
            }
        }
    }

    public final void d(iw5 iw5Var, final int i, final vra vraVar, final int i2, final rc7 rc7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final ab7 ab7Var = (ab7) this.a.get();
            if (ab7Var != null && !ab7Var.i()) {
                final IBinder asBinder = iw5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        ta7 ta7Var = uc7.this.b;
                        z97 L = ta7Var.L(asBinder);
                        if (L == null || !ta7Var.a0(L)) {
                            return;
                        }
                        vra vraVar2 = vraVar;
                        ab7 ab7Var2 = ab7Var;
                        int i3 = i;
                        if (vraVar2 != null) {
                            if (!ta7Var.e0(L, vraVar2)) {
                                uc7.W(ab7Var2, L, i3, new usa(-4));
                                return;
                            }
                        } else if (!ta7Var.d0(L, i2)) {
                            uc7.W(ab7Var2, L, i3, new usa(-4));
                            return;
                        }
                        rc7Var.l(ab7Var2, L, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(z97 z97Var, kx8 kx8Var, int i) {
        if (kx8Var.m0(17)) {
            ta7 ta7Var = this.b;
            if (!ta7Var.c0(z97Var, 17) && ta7Var.c0(z97Var, 16)) {
                return kx8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        iw5 iw5Var;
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
                iw5 a = k27.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new tc(readFloat, (byte) 4)));
                    break;
                }
                break;
            case 3003:
                iw5 a2 = k27.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new uf(readInt3, (byte) 10)));
                    return true;
                }
                break;
            case 3004:
                iw5 a3 = k27.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new po6((byte) 27)));
                    return true;
                }
                break;
            case 3005:
                iw5 a4 = k27.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new gc7((byte) 1)));
                    return true;
                }
                break;
            case 3006:
                iw5 a5 = k27.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new kd4((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(k27.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) axg.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                iw5 a6 = k27.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new jc7(new tt6(new e32(bundle2, readLong, (byte) 10), new gc7((byte) 15), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(k27.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) axg.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(k27.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(k27.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                iw5 a7 = k27.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new jc7(new tt6(new fh(readStrongBinder, readInt9, readLong2, (byte) 5), new gc7((byte) 15), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                iw5 a8 = k27.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new kd4((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                iw5 a9 = k27.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        usa a10 = usa.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            ab7 ab7Var = (ab7) this.a.get();
                            if (ab7Var != null && !ab7Var.i()) {
                                R(new wg6(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                iw5 a11 = k27.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                ab7 ab7Var2 = (ab7) weakReference.get();
                if (a11 != null && bundle4 != null && ab7Var2 != null) {
                    try {
                        Context context = ab7Var2.f;
                        mx2 a12 = mx2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            rmf.g("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            t6h.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            tb7 tb7Var = new tb7(str, callingPid, callingUid);
                            boolean Q = g4a.M(context).Q(tb7Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            z97 z97Var = new z97(tb7Var, i3, i4, Q, new nc7(a11, i4), a12.e);
                            ab7 ab7Var3 = (ab7) weakReference.get();
                            if (ab7Var3 != null && !ab7Var3.i()) {
                                this.c.add(z97Var);
                                ghe.c0(ab7Var3.l, new qb7(this, ab7Var3, z97Var, a11, (byte) 2));
                            } else {
                                t6h.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    t6h.a(a11);
                    break;
                }
                break;
            case 3016:
                iw5 a13 = k27.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) axg.a(parcel, creator), (Bundle) axg.a(parcel, creator), false);
                return true;
            case 3017:
                iw5 a14 = k27.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new uf(readInt14, (byte) 9)));
                    return true;
                }
                break;
            case 3018:
                iw5 a15 = k27.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new kd4((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                iw5 a16 = k27.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new cs6(new cc7(this, readInt17, (byte) 4), (byte) 11));
                    return true;
                }
                break;
            case 3020:
                iw5 a17 = k27.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new cs6(new zb7(this, readInt19, readInt20), (byte) 11));
                    return true;
                }
                break;
            case 3021:
                iw5 a18 = k27.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new gc7((byte) 10)));
                    return true;
                }
                break;
            case 3022:
                iw5 a19 = k27.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new ho0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                iw5 a20 = k27.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new fy2() {
                        @Override
                        public final void accept(Object obj) {
                            ((kx8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                iw5 a21 = k27.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new qc7(this) {
                        public final uc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(z97 z97Var2, int i5) {
                            byte b = r2;
                            uc7 uc7Var = this.b;
                            switch (b) {
                                case 0:
                                    uc7Var.S(z97Var2, i5, 11, uc7.X(new gc7((byte) 13)));
                                    return;
                                case 1:
                                    uc7Var.Q(z97Var2, i5);
                                    return;
                                case 2:
                                    uc7Var.S(z97Var2, i5, 3, uc7.X(new gc7((byte) 18)));
                                    return;
                                case 3:
                                    uc7Var.S(z97Var2, i5, 12, uc7.X(new gc7((byte) 16)));
                                    return;
                                case 4:
                                    uc7Var.S(z97Var2, i5, 1, uc7.X(new gc7((byte) 12)));
                                    return;
                                case 5:
                                    uc7Var.S(z97Var2, i5, 9, uc7.X(new gc7((byte) 17)));
                                    return;
                                default:
                                    uc7Var.S(z97Var2, i5, 7, uc7.X(new gc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                iw5 a22 = k27.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new qc7(this) {
                        public final uc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(z97 z97Var2, int i5) {
                            byte b = r2;
                            uc7 uc7Var = this.b;
                            switch (b) {
                                case 0:
                                    uc7Var.S(z97Var2, i5, 11, uc7.X(new gc7((byte) 13)));
                                    return;
                                case 1:
                                    uc7Var.Q(z97Var2, i5);
                                    return;
                                case 2:
                                    uc7Var.S(z97Var2, i5, 3, uc7.X(new gc7((byte) 18)));
                                    return;
                                case 3:
                                    uc7Var.S(z97Var2, i5, 12, uc7.X(new gc7((byte) 16)));
                                    return;
                                case 4:
                                    uc7Var.S(z97Var2, i5, 1, uc7.X(new gc7((byte) 12)));
                                    return;
                                case 5:
                                    uc7Var.S(z97Var2, i5, 9, uc7.X(new gc7((byte) 17)));
                                    return;
                                default:
                                    uc7Var.S(z97Var2, i5, 7, uc7.X(new gc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                iw5 a23 = k27.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new gc7((byte) 8)));
                    return true;
                }
                break;
            case 3027:
                iw5 a24 = k27.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new cs6(new jw8(bundle5.getFloat(jw8.e, 1.0f), bundle5.getFloat(jw8.f, 1.0f)), (byte) 10)));
                        break;
                    } catch (RuntimeException e3) {
                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                iw5 a25 = k27.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new tc(readFloat2, (byte) 3)));
                    return true;
                }
                break;
            case 3029:
                iw5 a26 = k27.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new jc7(new tt6(new rc7() {
                        @Override
                        public final Object l(ab7 ab7Var4, z97 z97Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return ab7Var4.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return kvg.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ab7Var4.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return kvg.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ab7Var4.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return kvg.b(e6);
                                    }
                                default:
                                    try {
                                        t67 b2 = t67.b(z97Var2.c, bundle7);
                                        ab7Var4.t();
                                        ab7Var4.t.j0(b2);
                                        return kvg.c(new usa(0));
                                    } catch (RuntimeException e7) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return kvg.b(e7);
                                    }
                            }
                        }
                    }, new gc7((byte) 3), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                iw5 a27 = k27.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new jc7(new tt6(new rc7() {
                        @Override
                        public final Object l(ab7 ab7Var4, z97 z97Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return ab7Var4.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return kvg.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ab7Var4.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return kvg.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ab7Var4.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return kvg.b(e6);
                                    }
                                default:
                                    try {
                                        t67 b2 = t67.b(z97Var2.c, bundle72);
                                        ab7Var4.t();
                                        ab7Var4.t.j0(b2);
                                        return kvg.c(new usa(0));
                                    } catch (RuntimeException e7) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return kvg.b(e7);
                                    }
                            }
                        }
                    }, new cc7(this, readInt36, (byte) 1), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                iw5 a28 = k27.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new jc7(new tt6(new rc7() {
                        @Override
                        public final Object l(ab7 ab7Var4, z97 z97Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        t06 a29 = z51.a(iBinder);
                                        r06 p = t06.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(l67.a(z97Var2.c, bundle8));
                                            i6++;
                                        }
                                        return ab7Var4.k(z97Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return kvg.b(e4);
                                    }
                                case 1:
                                    try {
                                        t06 a30 = z51.a(iBinder);
                                        r06 p2 = t06.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(l67.a(z97Var2.c, bundle9));
                                            i6++;
                                        }
                                        return ab7Var4.k(z97Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return kvg.b(e5);
                                    }
                                default:
                                    try {
                                        t06 a31 = z51.a(iBinder);
                                        r06 p3 = t06.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(l67.a(z97Var2.c, bundle10));
                                            i6++;
                                        }
                                        return ab7Var4.k(z97Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return kvg.b(e6);
                                    }
                            }
                        }
                    }, new gc7((byte) 2), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                iw5 a29 = k27.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new jc7(new tt6(new rc7() {
                        @Override
                        public final Object l(ab7 ab7Var4, z97 z97Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        t06 a292 = z51.a(iBinder);
                                        r06 p = t06.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(l67.a(z97Var2.c, bundle8));
                                            i6++;
                                        }
                                        return ab7Var4.k(z97Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return kvg.b(e4);
                                    }
                                case 1:
                                    try {
                                        t06 a30 = z51.a(iBinder);
                                        r06 p2 = t06.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(l67.a(z97Var2.c, bundle9));
                                            i6++;
                                        }
                                        return ab7Var4.k(z97Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return kvg.b(e5);
                                    }
                                default:
                                    try {
                                        t06 a31 = z51.a(iBinder);
                                        r06 p3 = t06.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(l67.a(z97Var2.c, bundle10));
                                            i6++;
                                        }
                                        return ab7Var4.k(z97Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return kvg.b(e6);
                                    }
                            }
                        }
                    }, new cc7(this, readInt39, (byte) 3), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                iw5 a30 = k27.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new jc7(new rc7() {
                        @Override
                        public final Object l(ab7 ab7Var4, z97 z97Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return ab7Var4.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return kvg.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ab7Var4.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return kvg.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ab7Var4.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return kvg.b(e6);
                                    }
                                default:
                                    try {
                                        t67 b2 = t67.b(z97Var2.c, bundle72);
                                        ab7Var4.t();
                                        ab7Var4.t.j0(b2);
                                        return kvg.c(new usa(0));
                                    } catch (RuntimeException e7) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return kvg.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                iw5 a31 = k27.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new qc7(this) {
                        public final uc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(z97 z97Var2, int i5) {
                            byte b = r2;
                            uc7 uc7Var = this.b;
                            switch (b) {
                                case 0:
                                    uc7Var.S(z97Var2, i5, 11, uc7.X(new gc7((byte) 13)));
                                    return;
                                case 1:
                                    uc7Var.Q(z97Var2, i5);
                                    return;
                                case 2:
                                    uc7Var.S(z97Var2, i5, 3, uc7.X(new gc7((byte) 18)));
                                    return;
                                case 3:
                                    uc7Var.S(z97Var2, i5, 12, uc7.X(new gc7((byte) 16)));
                                    return;
                                case 4:
                                    uc7Var.S(z97Var2, i5, 1, uc7.X(new gc7((byte) 12)));
                                    return;
                                case 5:
                                    uc7Var.S(z97Var2, i5, 9, uc7.X(new gc7((byte) 17)));
                                    return;
                                default:
                                    uc7Var.S(z97Var2, i5, 7, uc7.X(new gc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                iw5 a32 = k27.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        ab7 ab7Var4 = (ab7) this.a.get();
                        if (ab7Var4 != null && !ab7Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final uc7 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    uc7 uc7Var = this.b;
                                    switch (b) {
                                        case 0:
                                            ta7 ta7Var = uc7Var.b;
                                            ta7Var.L0();
                                            z97 L = ta7Var.L(iBinder);
                                            if (L != null) {
                                                ta7Var.k0(L);
                                                return;
                                            }
                                            return;
                                        default:
                                            ta7 ta7Var2 = uc7Var.b;
                                            z97 L2 = ta7Var2.L(iBinder);
                                            if (L2 != null) {
                                                ta7Var2.E(L2);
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
                iw5 a33 = k27.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new gc7((byte) 7)));
                    return true;
                }
                break;
            case 3037:
                iw5 a34 = k27.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new cs6(new cc7(this, readInt44, (byte) 0), (byte) 11));
                    return true;
                }
                break;
            case 3038:
                iw5 a35 = k27.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new y60((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                iw5 a36 = k27.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new cs6(new fh(this, readInt47, readLong4, (byte) 4), (byte) 11));
                    return true;
                }
                break;
            case 3040:
                iw5 a37 = k27.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new qc7(this) {
                        public final uc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(z97 z97Var2, int i5) {
                            byte b = r2;
                            uc7 uc7Var = this.b;
                            switch (b) {
                                case 0:
                                    uc7Var.S(z97Var2, i5, 11, uc7.X(new gc7((byte) 13)));
                                    return;
                                case 1:
                                    uc7Var.Q(z97Var2, i5);
                                    return;
                                case 2:
                                    uc7Var.S(z97Var2, i5, 3, uc7.X(new gc7((byte) 18)));
                                    return;
                                case 3:
                                    uc7Var.S(z97Var2, i5, 12, uc7.X(new gc7((byte) 16)));
                                    return;
                                case 4:
                                    uc7Var.S(z97Var2, i5, 1, uc7.X(new gc7((byte) 12)));
                                    return;
                                case 5:
                                    uc7Var.S(z97Var2, i5, 9, uc7.X(new gc7((byte) 17)));
                                    return;
                                default:
                                    uc7Var.S(z97Var2, i5, 7, uc7.X(new gc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                iw5 a38 = k27.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new qc7(this) {
                        public final uc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(z97 z97Var2, int i5) {
                            byte b = r2;
                            uc7 uc7Var = this.b;
                            switch (b) {
                                case 0:
                                    uc7Var.S(z97Var2, i5, 11, uc7.X(new gc7((byte) 13)));
                                    return;
                                case 1:
                                    uc7Var.Q(z97Var2, i5);
                                    return;
                                case 2:
                                    uc7Var.S(z97Var2, i5, 3, uc7.X(new gc7((byte) 18)));
                                    return;
                                case 3:
                                    uc7Var.S(z97Var2, i5, 12, uc7.X(new gc7((byte) 16)));
                                    return;
                                case 4:
                                    uc7Var.S(z97Var2, i5, 1, uc7.X(new gc7((byte) 12)));
                                    return;
                                case 5:
                                    uc7Var.S(z97Var2, i5, 9, uc7.X(new gc7((byte) 17)));
                                    return;
                                default:
                                    uc7Var.S(z97Var2, i5, 7, uc7.X(new gc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                iw5 a39 = k27.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new po6((byte) 28)));
                    return true;
                }
                break;
            case 3043:
                iw5 a40 = k27.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new po6((byte) 25)));
                    return true;
                }
                break;
            case 3044:
                iw5 a41 = k27.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) axg.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new tt6(this, surface, (byte) 7)));
                    return true;
                }
                break;
            case 3045:
                iw5 a42 = k27.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        ab7 ab7Var5 = (ab7) this.a.get();
                        if (ab7Var5 != null && !ab7Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final uc7 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    uc7 uc7Var = this.b;
                                    switch (b) {
                                        case 0:
                                            ta7 ta7Var = uc7Var.b;
                                            ta7Var.L0();
                                            z97 L = ta7Var.L(iBinder);
                                            if (L != null) {
                                                ta7Var.k0(L);
                                                return;
                                            }
                                            return;
                                        default:
                                            ta7 ta7Var2 = uc7Var.b;
                                            z97 L2 = ta7Var2.L(iBinder);
                                            if (L2 != null) {
                                                ta7Var2.E(L2);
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
                iw5 a43 = k27.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new qc7(this) {
                        public final uc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(z97 z97Var2, int i5) {
                            byte b = r2;
                            uc7 uc7Var = this.b;
                            switch (b) {
                                case 0:
                                    uc7Var.S(z97Var2, i5, 11, uc7.X(new gc7((byte) 13)));
                                    return;
                                case 1:
                                    uc7Var.Q(z97Var2, i5);
                                    return;
                                case 2:
                                    uc7Var.S(z97Var2, i5, 3, uc7.X(new gc7((byte) 18)));
                                    return;
                                case 3:
                                    uc7Var.S(z97Var2, i5, 12, uc7.X(new gc7((byte) 16)));
                                    return;
                                case 4:
                                    uc7Var.S(z97Var2, i5, 1, uc7.X(new gc7((byte) 12)));
                                    return;
                                case 5:
                                    uc7Var.S(z97Var2, i5, 9, uc7.X(new gc7((byte) 17)));
                                    return;
                                default:
                                    uc7Var.S(z97Var2, i5, 7, uc7.X(new gc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                iw5 a44 = k27.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new qc7(this) {
                        public final uc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(z97 z97Var2, int i5) {
                            byte b = r2;
                            uc7 uc7Var = this.b;
                            switch (b) {
                                case 0:
                                    uc7Var.S(z97Var2, i5, 11, uc7.X(new gc7((byte) 13)));
                                    return;
                                case 1:
                                    uc7Var.Q(z97Var2, i5);
                                    return;
                                case 2:
                                    uc7Var.S(z97Var2, i5, 3, uc7.X(new gc7((byte) 18)));
                                    return;
                                case 3:
                                    uc7Var.S(z97Var2, i5, 12, uc7.X(new gc7((byte) 16)));
                                    return;
                                case 4:
                                    uc7Var.S(z97Var2, i5, 1, uc7.X(new gc7((byte) 12)));
                                    return;
                                case 5:
                                    uc7Var.S(z97Var2, i5, 9, uc7.X(new gc7((byte) 17)));
                                    return;
                                default:
                                    uc7Var.S(z97Var2, i5, 7, uc7.X(new gc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                iw5 a45 = k27.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new tt6(this, e6e.b(bundle9), (byte) 6)));
                        break;
                    } catch (RuntimeException e4) {
                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                iw5 a46 = k27.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        rmf.g("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new jc7(new gc7((byte) 0, ik9.a(bundle10), readString), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            rmf.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                iw5 a47 = k27.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new jc7(new gc7(ik9.a(bundle11), (byte) 19), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                iw5 a48 = k27.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new ho0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                iw5 a49 = k27.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new uf(readInt62, (byte) 8)));
                    return true;
                }
                break;
            case 3053:
                iw5 a50 = k27.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new uf(readInt64, (byte) 7)));
                    return true;
                }
                break;
            case 3054:
                iw5 a51 = k27.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new fy2() {
                        @Override
                        public final void accept(Object obj) {
                            ((kx8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                iw5 a52 = k27.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new jc7(new tt6(new rc7() {
                        @Override
                        public final Object l(ab7 ab7Var42, z97 z97Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return ab7Var42.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return kvg.b(e42);
                                    }
                                case 1:
                                    try {
                                        return ab7Var42.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return kvg.b(e52);
                                    }
                                case 2:
                                    try {
                                        return ab7Var42.k(z97Var2, t06.u(l67.a(z97Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return kvg.b(e62);
                                    }
                                default:
                                    try {
                                        t67 b2 = t67.b(z97Var2.c, bundle72);
                                        ab7Var42.t();
                                        ab7Var42.t.j0(b2);
                                        return kvg.c(new usa(0));
                                    } catch (RuntimeException e7) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return kvg.b(e7);
                                    }
                            }
                        }
                    }, new cc7(this, readInt68, (byte) 2), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                iw5 a53 = k27.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new jc7(new tt6(new rc7() {
                        @Override
                        public final Object l(ab7 ab7Var42, z97 z97Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        t06 a292 = z51.a(iBinder);
                                        r06 p = t06.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(l67.a(z97Var2.c, bundle82));
                                            i6++;
                                        }
                                        return ab7Var42.k(z97Var2, p.g());
                                    } catch (RuntimeException e42) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return kvg.b(e42);
                                    }
                                case 1:
                                    try {
                                        t06 a302 = z51.a(iBinder);
                                        r06 p2 = t06.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(l67.a(z97Var2.c, bundle92));
                                            i6++;
                                        }
                                        return ab7Var42.k(z97Var2, p2.g());
                                    } catch (RuntimeException e52) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return kvg.b(e52);
                                    }
                                default:
                                    try {
                                        t06 a312 = z51.a(iBinder);
                                        r06 p3 = t06.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(l67.a(z97Var2.c, bundle102));
                                            i6++;
                                        }
                                        return ab7Var42.k(z97Var2, p3.g());
                                    } catch (RuntimeException e62) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return kvg.b(e62);
                                    }
                            }
                        }
                    }, new zb7(this, readInt70, readInt71), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                iw5 a54 = k27.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new n71((byte) 10, c20.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                iw5 a55 = k27.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new po6((byte) 24)));
                    return true;
                }
                break;
            case 3059:
                iw5 a56 = k27.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new gc7((byte) 5)));
                    return true;
                }
                break;
            case 3060:
                iw5 a57 = k27.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) axg.a(parcel, creator2);
                Bundle bundle15 = (Bundle) axg.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    iw5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    iw5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(iw5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                iw5 a58 = k27.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) axg.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new x11(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                iw5 a59 = k27.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new zb7(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                n67 n67Var = null;
                switch (i) {
                    case 4001:
                        iw5 a60 = k27.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    n67Var = n67.a(bundle16);
                                } catch (RuntimeException e8) {
                                    rmf.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new jc7(new gc7(n67Var, (byte) 6), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        iw5 a61 = k27.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                rmf.g("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new jc7(new po6(readString2, (byte) 29), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        iw5 a62 = k27.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                rmf.g("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                rmf.g("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                rmf.g("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        n67Var = n67.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new jc7(new po6(readString3, readInt85, readInt86, n67Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        iw5 a63 = k27.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                rmf.g("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        n67Var = n67.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new jc7(new gc7((byte) 11, n67Var, readString4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        iw5 a64 = k27.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                rmf.g("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                rmf.g("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                rmf.g("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        n67Var = n67.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new jc7(new gc7(readString5, readInt89, readInt90, n67Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        iw5 a65 = k27.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) axg.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                rmf.g("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        n67Var = n67.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        rmf.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new jc7(new gc7((byte) 9, n67Var, readString6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        iw5 a66 = k27.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                rmf.g("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new jc7(new po6(readString7, (byte) 22), (byte) 0));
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

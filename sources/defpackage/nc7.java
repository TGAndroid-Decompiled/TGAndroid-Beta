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
public final class nc7 extends Binder implements IInterface {
    public final WeakReference a;
    public final ma7 b;
    public final CopyOnWriteArraySet c;
    public yp9 d;
    public eq9 e;
    public int f;
    public o06 i;
    public o06 j;
    public int k;
    public lbc l;
    public mc7 m;
    public lc7 n;

    public nc7(ta7 ta7Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(ta7Var);
        this.b = new ma7(ta7Var);
        this.c = new CopyOnWriteArraySet();
        yp9 yp9Var = yp9.r;
        this.d = yp9Var;
        this.e = eq9.h;
        this.i = yp9Var;
        this.j = yp9Var;
        this.k = 0;
    }

    public static void W(ta7 ta7Var, s97 s97Var, int i, csa csaVar) {
        try {
            r97 r97Var = s97Var.e;
            r97Var.getClass();
            r97Var.h(i, csaVar);
            ta7Var.c.a(true, true);
        } catch (RemoteException e) {
            b2e.h("MediaSessionStub", "Failed to send result to controller " + s97Var, e);
        }
    }

    public static gs6 X(ly2 ly2Var) {
        return new gs6(new gs6(ly2Var, (byte) 11), (byte) 10);
    }

    public static bl6 e(ta7 ta7Var, s97 s97Var, int i, kc7 kc7Var, ly2 ly2Var) {
        if (ta7Var.i()) {
            return m06.b;
        }
        bl6 bl6Var = (bl6) kc7Var.j(ta7Var, s97Var, i);
        ?? obj = new Object();
        bl6Var.b(new jb7(ta7Var, obj, ly2Var, bl6Var, (byte) 3), gv3.a);
        return obj;
    }

    public final void P(nw5 nw5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        dra draVar;
        Bundle p = swc.p(bundle2);
        if (nw5Var != null && bundle != null && p != null) {
            try {
                int i2 = bundle.getInt(dra.h, 0);
                if (i2 != 0) {
                    draVar = new dra(i2);
                } else {
                    String string = bundle.getString(dra.i);
                    string.getClass();
                    Bundle p2 = swc.p(bundle.getBundle(dra.j));
                    if (p2 == null) {
                        p2 = Bundle.EMPTY;
                    }
                    draVar = new dra(string, p2);
                }
                if (sr2.i(draVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        ta7 ta7Var = (ta7) this.a.get();
                        if (ta7Var != null && !ta7Var.i()) {
                            R(new pg(this, nw5Var.asBinder(), draVar, ta7Var, i, nw5Var, (byte) 7));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(nw5Var, i, draVar, 0, new cc7(new to6(z, draVar, p), (byte) 1));
            } catch (RuntimeException e) {
                b2e.h("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(s97 s97Var, int i) {
        S(s97Var, i, 1, X(new tu6(this, s97Var, (byte) 9)));
    }

    public final void R(Runnable runnable) {
        ta7 ta7Var = (ta7) this.a.get();
        if (ta7Var != null) {
            swc.c0(ta7Var.l, runnable);
        }
    }

    public final void S(final s97 s97Var, final int i, int i2, final kc7 kc7Var) {
        boolean z;
        WeakReference weakReference = this.a;
        ta7 ta7Var = (ta7) weakReference.get();
        if (ta7Var != null) {
            if (Looper.myLooper() == ta7Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
        }
        final ta7 ta7Var2 = (ta7) weakReference.get();
        if (ta7Var2 != null && !ta7Var2.i()) {
            ma7 ma7Var = this.b;
            if (ma7Var.c0(s97Var)) {
                if (!ma7Var.e0(s97Var, i2)) {
                    W(ta7Var2, s97Var, i, new csa(-4));
                    return;
                }
                h5g h5gVar = ta7Var2.e;
                ta7Var2.q(s97Var);
                h5gVar.getClass();
                if (i2 == 27) {
                    kc7Var.j(ta7Var2, s97Var, i);
                    ma7Var.i(s97Var, i2, new Object());
                    return;
                }
                ma7Var.i(s97Var, i2, new qx2() {
                    @Override
                    public final bl6 run() {
                        return (bl6) kc7.this.j(ta7Var2, s97Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        ma7 ma7Var = this.b;
        ((WeakReference) ma7Var.d).clear();
        x06 P = ma7Var.P();
        int size = P.size();
        int i = 0;
        while (i < size) {
            Object obj = P.get(i);
            i++;
            s97 s97Var = (s97) obj;
            ma7Var.n0(s97Var);
            r97 r97Var = s97Var.e;
            if (r97Var != null) {
                r97Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            r97 r97Var2 = ((s97) it.next()).e;
            if (r97Var2 != null) {
                r97Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(dw8 dw8Var, HashMap hashMap) {
        String str;
        Object obj = dw8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(dw8 dw8Var, HashMap hashMap) {
        String str;
        Object obj = dw8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(nw5 nw5Var, int i, Bundle bundle, boolean z) {
        if (nw5Var != null && bundle != null) {
            b(nw5Var, i, 31, new cc7(new tu6(new r71((byte) 9, bundle, z), new zb7((byte) 15), (byte) 7), (byte) 1));
        }
    }

    public final void Z(nw5 nw5Var, int i, IBinder iBinder, boolean z) {
        if (nw5Var != null && iBinder != null) {
            b(nw5Var, i, 20, new cc7(new tu6(new r71((byte) 11, iBinder, z), new zb7((byte) 15), (byte) 7), (byte) 1));
        }
    }

    public final dw8 a(dw8 dw8Var) {
        Object obj;
        Object obj2 = dw8Var.a;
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
        int i = dw8Var.b;
        Object obj3 = obj;
        d67 d67Var = dw8Var.c;
        Object obj4 = dw8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new dw8(obj2, i, d67Var, obj3, dw8Var.e, dw8Var.f, dw8Var.g, dw8Var.h, dw8Var.i);
    }

    public final lw8 a0(lw8 lw8Var) {
        mc7 mc7Var;
        qlc qlcVar;
        boolean z;
        lbc lbcVar = lw8Var.j;
        dw8 dw8Var = lw8Var.d;
        dw8 dw8Var2 = lw8Var.e;
        zra zraVar = lw8Var.c;
        if (lbcVar.p()) {
            return lw8Var;
        }
        if (!Objects.equals(this.l, lbcVar) || (mc7Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            kbc kbcVar = new kbc();
            for (int i = 0; i < lbcVar.o(); i++) {
                lbcVar.n(i, kbcVar);
                Object obj = kbcVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(kbcVar.a);
                    Object obj2 = kbcVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = swc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            ibc ibcVar = new ibc();
            for (int i3 = 0; i3 < lbcVar.h(); i3++) {
                lbcVar.f(i3, ibcVar, true);
                Object obj3 = ibcVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(ibcVar.b);
                    Object obj4 = ibcVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = swc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = ibcVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(ibcVar.a);
                    Object obj6 = ibcVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = swc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(zraVar.a, hashMap);
            V(dw8Var, hashMap);
            V(dw8Var2, hashMap);
            U(zraVar.a, hashMap2);
            U(dw8Var, hashMap2);
            U(dw8Var2, hashMap2);
            this.i = o06.j(hashMap);
            this.j = o06.j(hashMap2);
            this.l = lbcVar;
            mc7Var = new mc7(lbcVar, this.i, this.j);
            this.m = mc7Var;
        }
        zra zraVar2 = new zra(a(zraVar.a), zraVar.b, zraVar.c, zraVar.d, zraVar.e, zraVar.f, zraVar.g, zraVar.h, zraVar.i, zraVar.j);
        dw8 a = a(dw8Var);
        dw8 a2 = a(dw8Var2);
        hd4 hd4Var = lw8Var.a;
        int i6 = lw8Var.b;
        int i7 = lw8Var.f;
        ov8 ov8Var = lw8Var.g;
        int i8 = lw8Var.h;
        boolean z2 = lw8Var.i;
        int i9 = lw8Var.k;
        a2d a2dVar = lw8Var.l;
        l67 l67Var = lw8Var.m;
        float f = lw8Var.n;
        float f2 = lw8Var.o;
        int i10 = lw8Var.p;
        e20 e20Var = lw8Var.q;
        n93 n93Var = lw8Var.r;
        jl3 jl3Var = lw8Var.s;
        int i11 = lw8Var.t;
        boolean z3 = lw8Var.u;
        boolean z4 = lw8Var.v;
        int i12 = lw8Var.w;
        boolean z5 = lw8Var.x;
        boolean z6 = lw8Var.y;
        int i13 = lw8Var.z;
        int i14 = lw8Var.A;
        l67 l67Var2 = lw8Var.B;
        long j = lw8Var.C;
        long j2 = lw8Var.D;
        long j3 = lw8Var.E;
        tlc tlcVar = lw8Var.F;
        qlc qlcVar2 = lw8Var.G;
        if (!mc7Var.p()) {
            qlcVar = qlcVar2;
            if (zraVar2.a.b >= mc7Var.e.o()) {
                z = false;
                tjf.q(z);
                return new lw8(hd4Var, i6, zraVar2, a, a2, i7, ov8Var, i8, z2, a2dVar, mc7Var, i9, l67Var, f, f2, e20Var, i10, n93Var, jl3Var, i11, z3, z4, i12, i13, i14, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
            }
        } else {
            qlcVar = qlcVar2;
        }
        z = true;
        tjf.q(z);
        return new lw8(hd4Var, i6, zraVar2, a, a2, i7, ov8Var, i8, z2, a2dVar, mc7Var, i9, l67Var, f, f2, e20Var, i10, n93Var, jl3Var, i11, z3, z4, i12, i13, i14, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
    }

    public final void b(nw5 nw5Var, int i, int i2, kc7 kc7Var) {
        c(nw5Var, i, new qd4(this, i2, kc7Var));
    }

    public final lw8 b0(lw8 lw8Var) {
        x06 x06Var = lw8Var.F.a;
        ?? lrVar = new lr(4);
        lr lrVar2 = new lr(4);
        for (int i = 0; i < x06Var.size(); i++) {
            hlc hlcVar = ((slc) x06Var.get(i)).b;
            String str = hlcVar.b;
            String str2 = (String) this.d.get(hlcVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = swc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            lrVar.E(hlcVar, str2);
            lrVar2.x(str, str2);
        }
        this.d = lrVar.D();
        this.e = lrVar2.e(false);
        v06 p = x06.p();
        for (int i3 = 0; i3 < x06Var.size(); i3++) {
            slc slcVar = (slc) x06Var.get(i3);
            p.c(new slc(c0(slcVar.b), slcVar.c, slcVar.d, slcVar.e));
        }
        lw8 a = lw8Var.a(new tlc(p.g()));
        qlc qlcVar = a.G;
        if (qlcVar.H.isEmpty()) {
            return a;
        }
        plc c = qlcVar.a().c();
        wtc n = qlcVar.H.values().n();
        while (n.hasNext()) {
            nlc nlcVar = (nlc) n.next();
            c.a(new nlc(c0(nlcVar.a), nlcVar.b));
        }
        return a.d(c.b());
    }

    public final void c(nw5 nw5Var, int i, jc7 jc7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            ta7 ta7Var = (ta7) this.a.get();
            if (ta7Var != null && !ta7Var.i()) {
                R(new bh6(this, nw5Var.asBinder(), jc7Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final hlc c0(hlc hlcVar) {
        String str;
        String str2 = (String) this.d.get(hlcVar);
        if (str2 == null) {
            str2 = hlcVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = hlcVar.a;
            gx4[] gx4VarArr = hlcVar.d;
            if (i < i2) {
                if (gx4VarArr[i].n != null) {
                    gx4[] gx4VarArr2 = new gx4[i2];
                    for (int i3 = 0; i3 < hlcVar.a; i3++) {
                        gx4 gx4Var = gx4VarArr[i3];
                        String str3 = gx4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            fx4 a = gx4Var.a();
                            a.m = str;
                            gx4VarArr2[i3] = new gx4(a);
                        } else {
                            gx4VarArr2[i3] = gx4Var;
                        }
                    }
                    return new hlc(str2, gx4VarArr2);
                }
                i++;
            } else {
                return new hlc(str2, gx4VarArr);
            }
        }
    }

    public final void d(nw5 nw5Var, final int i, final dra draVar, final int i2, final kc7 kc7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final ta7 ta7Var = (ta7) this.a.get();
            if (ta7Var != null && !ta7Var.i()) {
                final IBinder asBinder = nw5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        ma7 ma7Var = nc7.this.b;
                        s97 R = ma7Var.R(asBinder);
                        if (R == null || !ma7Var.c0(R)) {
                            return;
                        }
                        dra draVar2 = draVar;
                        ta7 ta7Var2 = ta7Var;
                        int i3 = i;
                        if (draVar2 != null) {
                            if (!ma7Var.h0(R, draVar2)) {
                                nc7.W(ta7Var2, R, i3, new csa(-4));
                                return;
                            }
                        } else if (!ma7Var.f0(R, i2)) {
                            nc7.W(ta7Var2, R, i3, new csa(-4));
                            return;
                        }
                        kc7Var.j(ta7Var2, R, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(s97 s97Var, pw8 pw8Var, int i) {
        if (pw8Var.m0(17)) {
            ma7 ma7Var = this.b;
            if (!ma7Var.e0(s97Var, 17) && ma7Var.e0(s97Var, 16)) {
                return pw8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        nw5 nw5Var;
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
                nw5 a = d27.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new tc(readFloat, (byte) 4)));
                    break;
                }
                break;
            case 3003:
                nw5 a2 = d27.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new vf(readInt3, (byte) 10)));
                    return true;
                }
                break;
            case 3004:
                nw5 a3 = d27.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new to6((byte) 27)));
                    return true;
                }
                break;
            case 3005:
                nw5 a4 = d27.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new zb7((byte) 1)));
                    return true;
                }
                break;
            case 3006:
                nw5 a5 = d27.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new pd4((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(d27.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) lcf.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                nw5 a6 = d27.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new cc7(new tu6(new j32(bundle2, readLong, (byte) 9), new zb7((byte) 15), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(d27.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) lcf.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(d27.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(d27.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                nw5 a7 = d27.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new cc7(new tu6(new gh(readStrongBinder, readInt9, readLong2, (byte) 5), new zb7((byte) 15), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                nw5 a8 = d27.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new pd4((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                nw5 a9 = d27.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        csa a10 = csa.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            ta7 ta7Var = (ta7) this.a.get();
                            if (ta7Var != null && !ta7Var.i()) {
                                R(new bh6(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                nw5 a11 = d27.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                ta7 ta7Var2 = (ta7) weakReference.get();
                if (a11 != null && bundle4 != null && ta7Var2 != null) {
                    try {
                        Context context = ta7Var2.f;
                        sx2 a12 = sx2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            b2e.g("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            zlf.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            mb7 mb7Var = new mb7(str, callingPid, callingUid);
                            boolean X = m3a.W(context).X(mb7Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            s97 s97Var = new s97(mb7Var, i3, i4, X, new gc7(a11, i4), a12.e);
                            ta7 ta7Var3 = (ta7) weakReference.get();
                            if (ta7Var3 != null && !ta7Var3.i()) {
                                this.c.add(s97Var);
                                swc.c0(ta7Var3.l, new jb7(this, ta7Var3, s97Var, a11, (byte) 2));
                            } else {
                                zlf.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    zlf.a(a11);
                    break;
                }
                break;
            case 3016:
                nw5 a13 = d27.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) lcf.a(parcel, creator), (Bundle) lcf.a(parcel, creator), false);
                return true;
            case 3017:
                nw5 a14 = d27.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new vf(readInt14, (byte) 9)));
                    return true;
                }
                break;
            case 3018:
                nw5 a15 = d27.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new pd4((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                nw5 a16 = d27.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new gs6(new vb7(this, readInt17, (byte) 4), (byte) 10));
                    return true;
                }
                break;
            case 3020:
                nw5 a17 = d27.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new gs6(new sb7(this, readInt19, readInt20), (byte) 10));
                    return true;
                }
                break;
            case 3021:
                nw5 a18 = d27.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new zb7((byte) 10)));
                    return true;
                }
                break;
            case 3022:
                nw5 a19 = d27.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new ko0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                nw5 a20 = d27.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ly2() {
                        @Override
                        public final void accept(Object obj) {
                            ((pw8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                nw5 a21 = d27.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new jc7(this) {
                        public final nc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(s97 s97Var2, int i5) {
                            byte b = r2;
                            nc7 nc7Var = this.b;
                            switch (b) {
                                case 0:
                                    nc7Var.S(s97Var2, i5, 11, nc7.X(new zb7((byte) 13)));
                                    return;
                                case 1:
                                    nc7Var.Q(s97Var2, i5);
                                    return;
                                case 2:
                                    nc7Var.S(s97Var2, i5, 3, nc7.X(new zb7((byte) 18)));
                                    return;
                                case 3:
                                    nc7Var.S(s97Var2, i5, 12, nc7.X(new zb7((byte) 16)));
                                    return;
                                case 4:
                                    nc7Var.S(s97Var2, i5, 1, nc7.X(new zb7((byte) 12)));
                                    return;
                                case 5:
                                    nc7Var.S(s97Var2, i5, 9, nc7.X(new zb7((byte) 17)));
                                    return;
                                default:
                                    nc7Var.S(s97Var2, i5, 7, nc7.X(new zb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                nw5 a22 = d27.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new jc7(this) {
                        public final nc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(s97 s97Var2, int i5) {
                            byte b = r2;
                            nc7 nc7Var = this.b;
                            switch (b) {
                                case 0:
                                    nc7Var.S(s97Var2, i5, 11, nc7.X(new zb7((byte) 13)));
                                    return;
                                case 1:
                                    nc7Var.Q(s97Var2, i5);
                                    return;
                                case 2:
                                    nc7Var.S(s97Var2, i5, 3, nc7.X(new zb7((byte) 18)));
                                    return;
                                case 3:
                                    nc7Var.S(s97Var2, i5, 12, nc7.X(new zb7((byte) 16)));
                                    return;
                                case 4:
                                    nc7Var.S(s97Var2, i5, 1, nc7.X(new zb7((byte) 12)));
                                    return;
                                case 5:
                                    nc7Var.S(s97Var2, i5, 9, nc7.X(new zb7((byte) 17)));
                                    return;
                                default:
                                    nc7Var.S(s97Var2, i5, 7, nc7.X(new zb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                nw5 a23 = d27.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new zb7((byte) 8)));
                    return true;
                }
                break;
            case 3027:
                nw5 a24 = d27.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new gs6(new ov8(bundle5.getFloat(ov8.e, 1.0f), bundle5.getFloat(ov8.f, 1.0f)), (byte) 9)));
                        break;
                    } catch (RuntimeException e3) {
                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                nw5 a25 = d27.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new tc(readFloat2, (byte) 3)));
                    return true;
                }
                break;
            case 3029:
                nw5 a26 = d27.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new cc7(new tu6(new kc7() {
                        @Override
                        public final Object j(ta7 ta7Var4, s97 s97Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return ta7Var4.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return vaf.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ta7Var4.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return vaf.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ta7Var4.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return vaf.b(e6);
                                    }
                                default:
                                    try {
                                        l67 b2 = l67.b(s97Var2.c, bundle7);
                                        ta7Var4.t();
                                        ta7Var4.t.j0(b2);
                                        return vaf.c(new csa(0));
                                    } catch (RuntimeException e7) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return vaf.b(e7);
                                    }
                            }
                        }
                    }, new zb7((byte) 3), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                nw5 a27 = d27.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new cc7(new tu6(new kc7() {
                        @Override
                        public final Object j(ta7 ta7Var4, s97 s97Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return ta7Var4.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return vaf.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ta7Var4.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return vaf.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ta7Var4.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return vaf.b(e6);
                                    }
                                default:
                                    try {
                                        l67 b2 = l67.b(s97Var2.c, bundle72);
                                        ta7Var4.t();
                                        ta7Var4.t.j0(b2);
                                        return vaf.c(new csa(0));
                                    } catch (RuntimeException e7) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return vaf.b(e7);
                                    }
                            }
                        }
                    }, new vb7(this, readInt36, (byte) 1), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                nw5 a28 = d27.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new cc7(new tu6(new kc7() {
                        @Override
                        public final Object j(ta7 ta7Var4, s97 s97Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        x06 a29 = d61.a(iBinder);
                                        v06 p = x06.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(d67.a(s97Var2.c, bundle8));
                                            i6++;
                                        }
                                        return ta7Var4.k(s97Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return vaf.b(e4);
                                    }
                                case 1:
                                    try {
                                        x06 a30 = d61.a(iBinder);
                                        v06 p2 = x06.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(d67.a(s97Var2.c, bundle9));
                                            i6++;
                                        }
                                        return ta7Var4.k(s97Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return vaf.b(e5);
                                    }
                                default:
                                    try {
                                        x06 a31 = d61.a(iBinder);
                                        v06 p3 = x06.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(d67.a(s97Var2.c, bundle10));
                                            i6++;
                                        }
                                        return ta7Var4.k(s97Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return vaf.b(e6);
                                    }
                            }
                        }
                    }, new zb7((byte) 2), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                nw5 a29 = d27.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new cc7(new tu6(new kc7() {
                        @Override
                        public final Object j(ta7 ta7Var4, s97 s97Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        x06 a292 = d61.a(iBinder);
                                        v06 p = x06.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(d67.a(s97Var2.c, bundle8));
                                            i6++;
                                        }
                                        return ta7Var4.k(s97Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return vaf.b(e4);
                                    }
                                case 1:
                                    try {
                                        x06 a30 = d61.a(iBinder);
                                        v06 p2 = x06.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(d67.a(s97Var2.c, bundle9));
                                            i6++;
                                        }
                                        return ta7Var4.k(s97Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return vaf.b(e5);
                                    }
                                default:
                                    try {
                                        x06 a31 = d61.a(iBinder);
                                        v06 p3 = x06.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(d67.a(s97Var2.c, bundle10));
                                            i6++;
                                        }
                                        return ta7Var4.k(s97Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return vaf.b(e6);
                                    }
                            }
                        }
                    }, new vb7(this, readInt39, (byte) 3), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                nw5 a30 = d27.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new cc7(new kc7() {
                        @Override
                        public final Object j(ta7 ta7Var4, s97 s97Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return ta7Var4.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return vaf.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ta7Var4.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return vaf.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ta7Var4.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return vaf.b(e6);
                                    }
                                default:
                                    try {
                                        l67 b2 = l67.b(s97Var2.c, bundle72);
                                        ta7Var4.t();
                                        ta7Var4.t.j0(b2);
                                        return vaf.c(new csa(0));
                                    } catch (RuntimeException e7) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return vaf.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                nw5 a31 = d27.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new jc7(this) {
                        public final nc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(s97 s97Var2, int i5) {
                            byte b = r2;
                            nc7 nc7Var = this.b;
                            switch (b) {
                                case 0:
                                    nc7Var.S(s97Var2, i5, 11, nc7.X(new zb7((byte) 13)));
                                    return;
                                case 1:
                                    nc7Var.Q(s97Var2, i5);
                                    return;
                                case 2:
                                    nc7Var.S(s97Var2, i5, 3, nc7.X(new zb7((byte) 18)));
                                    return;
                                case 3:
                                    nc7Var.S(s97Var2, i5, 12, nc7.X(new zb7((byte) 16)));
                                    return;
                                case 4:
                                    nc7Var.S(s97Var2, i5, 1, nc7.X(new zb7((byte) 12)));
                                    return;
                                case 5:
                                    nc7Var.S(s97Var2, i5, 9, nc7.X(new zb7((byte) 17)));
                                    return;
                                default:
                                    nc7Var.S(s97Var2, i5, 7, nc7.X(new zb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                nw5 a32 = d27.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        ta7 ta7Var4 = (ta7) this.a.get();
                        if (ta7Var4 != null && !ta7Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final nc7 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    nc7 nc7Var = this.b;
                                    switch (b) {
                                        case 0:
                                            ma7 ma7Var = nc7Var.b;
                                            ma7Var.J0();
                                            s97 R = ma7Var.R(iBinder);
                                            if (R != null) {
                                                ma7Var.n0(R);
                                                return;
                                            }
                                            return;
                                        default:
                                            ma7 ma7Var2 = nc7Var.b;
                                            s97 R2 = ma7Var2.R(iBinder);
                                            if (R2 != null) {
                                                ma7Var2.E(R2);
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
                nw5 a33 = d27.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new zb7((byte) 7)));
                    return true;
                }
                break;
            case 3037:
                nw5 a34 = d27.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new gs6(new vb7(this, readInt44, (byte) 0), (byte) 10));
                    return true;
                }
                break;
            case 3038:
                nw5 a35 = d27.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new a70((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                nw5 a36 = d27.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new gs6(new gh(this, readInt47, readLong4, (byte) 4), (byte) 10));
                    return true;
                }
                break;
            case 3040:
                nw5 a37 = d27.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new jc7(this) {
                        public final nc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(s97 s97Var2, int i5) {
                            byte b = r2;
                            nc7 nc7Var = this.b;
                            switch (b) {
                                case 0:
                                    nc7Var.S(s97Var2, i5, 11, nc7.X(new zb7((byte) 13)));
                                    return;
                                case 1:
                                    nc7Var.Q(s97Var2, i5);
                                    return;
                                case 2:
                                    nc7Var.S(s97Var2, i5, 3, nc7.X(new zb7((byte) 18)));
                                    return;
                                case 3:
                                    nc7Var.S(s97Var2, i5, 12, nc7.X(new zb7((byte) 16)));
                                    return;
                                case 4:
                                    nc7Var.S(s97Var2, i5, 1, nc7.X(new zb7((byte) 12)));
                                    return;
                                case 5:
                                    nc7Var.S(s97Var2, i5, 9, nc7.X(new zb7((byte) 17)));
                                    return;
                                default:
                                    nc7Var.S(s97Var2, i5, 7, nc7.X(new zb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                nw5 a38 = d27.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new jc7(this) {
                        public final nc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(s97 s97Var2, int i5) {
                            byte b = r2;
                            nc7 nc7Var = this.b;
                            switch (b) {
                                case 0:
                                    nc7Var.S(s97Var2, i5, 11, nc7.X(new zb7((byte) 13)));
                                    return;
                                case 1:
                                    nc7Var.Q(s97Var2, i5);
                                    return;
                                case 2:
                                    nc7Var.S(s97Var2, i5, 3, nc7.X(new zb7((byte) 18)));
                                    return;
                                case 3:
                                    nc7Var.S(s97Var2, i5, 12, nc7.X(new zb7((byte) 16)));
                                    return;
                                case 4:
                                    nc7Var.S(s97Var2, i5, 1, nc7.X(new zb7((byte) 12)));
                                    return;
                                case 5:
                                    nc7Var.S(s97Var2, i5, 9, nc7.X(new zb7((byte) 17)));
                                    return;
                                default:
                                    nc7Var.S(s97Var2, i5, 7, nc7.X(new zb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                nw5 a39 = d27.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new to6((byte) 28)));
                    return true;
                }
                break;
            case 3043:
                nw5 a40 = d27.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new to6((byte) 25)));
                    return true;
                }
                break;
            case 3044:
                nw5 a41 = d27.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) lcf.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new tu6(this, surface, (byte) 6)));
                    return true;
                }
                break;
            case 3045:
                nw5 a42 = d27.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        ta7 ta7Var5 = (ta7) this.a.get();
                        if (ta7Var5 != null && !ta7Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final nc7 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    nc7 nc7Var = this.b;
                                    switch (b) {
                                        case 0:
                                            ma7 ma7Var = nc7Var.b;
                                            ma7Var.J0();
                                            s97 R = ma7Var.R(iBinder);
                                            if (R != null) {
                                                ma7Var.n0(R);
                                                return;
                                            }
                                            return;
                                        default:
                                            ma7 ma7Var2 = nc7Var.b;
                                            s97 R2 = ma7Var2.R(iBinder);
                                            if (R2 != null) {
                                                ma7Var2.E(R2);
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
                nw5 a43 = d27.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new jc7(this) {
                        public final nc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(s97 s97Var2, int i5) {
                            byte b = r2;
                            nc7 nc7Var = this.b;
                            switch (b) {
                                case 0:
                                    nc7Var.S(s97Var2, i5, 11, nc7.X(new zb7((byte) 13)));
                                    return;
                                case 1:
                                    nc7Var.Q(s97Var2, i5);
                                    return;
                                case 2:
                                    nc7Var.S(s97Var2, i5, 3, nc7.X(new zb7((byte) 18)));
                                    return;
                                case 3:
                                    nc7Var.S(s97Var2, i5, 12, nc7.X(new zb7((byte) 16)));
                                    return;
                                case 4:
                                    nc7Var.S(s97Var2, i5, 1, nc7.X(new zb7((byte) 12)));
                                    return;
                                case 5:
                                    nc7Var.S(s97Var2, i5, 9, nc7.X(new zb7((byte) 17)));
                                    return;
                                default:
                                    nc7Var.S(s97Var2, i5, 7, nc7.X(new zb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                nw5 a44 = d27.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new jc7(this) {
                        public final nc7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(s97 s97Var2, int i5) {
                            byte b = r2;
                            nc7 nc7Var = this.b;
                            switch (b) {
                                case 0:
                                    nc7Var.S(s97Var2, i5, 11, nc7.X(new zb7((byte) 13)));
                                    return;
                                case 1:
                                    nc7Var.Q(s97Var2, i5);
                                    return;
                                case 2:
                                    nc7Var.S(s97Var2, i5, 3, nc7.X(new zb7((byte) 18)));
                                    return;
                                case 3:
                                    nc7Var.S(s97Var2, i5, 12, nc7.X(new zb7((byte) 16)));
                                    return;
                                case 4:
                                    nc7Var.S(s97Var2, i5, 1, nc7.X(new zb7((byte) 12)));
                                    return;
                                case 5:
                                    nc7Var.S(s97Var2, i5, 9, nc7.X(new zb7((byte) 17)));
                                    return;
                                default:
                                    nc7Var.S(s97Var2, i5, 7, nc7.X(new zb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                nw5 a45 = d27.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new tu6(this, qlc.b(bundle9), (byte) 5)));
                        break;
                    } catch (RuntimeException e4) {
                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                nw5 a46 = d27.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        b2e.g("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new cc7(new zb7((byte) 0, nj9.a(bundle10), readString), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            b2e.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                nw5 a47 = d27.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new cc7(new zb7(nj9.a(bundle11), (byte) 19), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                nw5 a48 = d27.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new ko0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                nw5 a49 = d27.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new vf(readInt62, (byte) 8)));
                    return true;
                }
                break;
            case 3053:
                nw5 a50 = d27.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new vf(readInt64, (byte) 7)));
                    return true;
                }
                break;
            case 3054:
                nw5 a51 = d27.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ly2() {
                        @Override
                        public final void accept(Object obj) {
                            ((pw8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                nw5 a52 = d27.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new cc7(new tu6(new kc7() {
                        @Override
                        public final Object j(ta7 ta7Var42, s97 s97Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return ta7Var42.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return vaf.b(e42);
                                    }
                                case 1:
                                    try {
                                        return ta7Var42.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return vaf.b(e52);
                                    }
                                case 2:
                                    try {
                                        return ta7Var42.k(s97Var2, x06.u(d67.a(s97Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return vaf.b(e62);
                                    }
                                default:
                                    try {
                                        l67 b2 = l67.b(s97Var2.c, bundle72);
                                        ta7Var42.t();
                                        ta7Var42.t.j0(b2);
                                        return vaf.c(new csa(0));
                                    } catch (RuntimeException e7) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return vaf.b(e7);
                                    }
                            }
                        }
                    }, new vb7(this, readInt68, (byte) 2), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                nw5 a53 = d27.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new cc7(new tu6(new kc7() {
                        @Override
                        public final Object j(ta7 ta7Var42, s97 s97Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        x06 a292 = d61.a(iBinder);
                                        v06 p = x06.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(d67.a(s97Var2.c, bundle82));
                                            i6++;
                                        }
                                        return ta7Var42.k(s97Var2, p.g());
                                    } catch (RuntimeException e42) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return vaf.b(e42);
                                    }
                                case 1:
                                    try {
                                        x06 a302 = d61.a(iBinder);
                                        v06 p2 = x06.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(d67.a(s97Var2.c, bundle92));
                                            i6++;
                                        }
                                        return ta7Var42.k(s97Var2, p2.g());
                                    } catch (RuntimeException e52) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return vaf.b(e52);
                                    }
                                default:
                                    try {
                                        x06 a312 = d61.a(iBinder);
                                        v06 p3 = x06.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(d67.a(s97Var2.c, bundle102));
                                            i6++;
                                        }
                                        return ta7Var42.k(s97Var2, p3.g());
                                    } catch (RuntimeException e62) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return vaf.b(e62);
                                    }
                            }
                        }
                    }, new sb7(this, readInt70, readInt71), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                nw5 a54 = d27.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new r71((byte) 10, e20.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                nw5 a55 = d27.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new to6((byte) 24)));
                    return true;
                }
                break;
            case 3059:
                nw5 a56 = d27.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new zb7((byte) 5)));
                    return true;
                }
                break;
            case 3060:
                nw5 a57 = d27.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) lcf.a(parcel, creator2);
                Bundle bundle15 = (Bundle) lcf.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    nw5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    nw5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(nw5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                nw5 a58 = d27.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) lcf.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new b21(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                nw5 a59 = d27.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new sb7(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                f67 f67Var = null;
                switch (i) {
                    case 4001:
                        nw5 a60 = d27.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    f67Var = f67.a(bundle16);
                                } catch (RuntimeException e8) {
                                    b2e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new cc7(new zb7(f67Var, (byte) 6), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        nw5 a61 = d27.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                b2e.g("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new cc7(new to6(readString2, (byte) 29), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        nw5 a62 = d27.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                b2e.g("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                b2e.g("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                b2e.g("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        f67Var = f67.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new cc7(new to6(readString3, readInt85, readInt86, f67Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        nw5 a63 = d27.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                b2e.g("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        f67Var = f67.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new cc7(new zb7((byte) 11, f67Var, readString4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        nw5 a64 = d27.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                b2e.g("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                b2e.g("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                b2e.g("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        f67Var = f67.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new cc7(new zb7(readString5, readInt89, readInt90, f67Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        nw5 a65 = d27.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) lcf.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                b2e.g("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        f67Var = f67.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        b2e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new cc7(new zb7((byte) 9, f67Var, readString6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        nw5 a66 = d27.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                b2e.g("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new cc7(new to6(readString7, (byte) 22), (byte) 0));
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

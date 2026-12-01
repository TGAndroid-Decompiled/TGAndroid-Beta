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
public final class v27 extends Binder implements IInterface {
    public final WeakReference a;
    public final u07 b;
    public final CopyOnWriteArraySet c;
    public ce9 d;
    public ie9 e;
    public int f;
    public er5 i;
    public er5 j;
    public int k;
    public exb l;
    public u27 m;
    public t27 n;

    public v27(b17 b17Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(b17Var);
        this.b = new u07(b17Var);
        this.c = new CopyOnWriteArraySet();
        ce9 ce9Var = ce9.r;
        this.d = ce9Var;
        this.e = ie9.h;
        this.i = ce9Var;
        this.j = ce9Var;
        this.k = 0;
    }

    public static void W(b17 b17Var, a07 a07Var, int i, efa efaVar) {
        try {
            zz6 zz6Var = a07Var.e;
            zz6Var.getClass();
            zz6Var.g(i, efaVar);
            b17Var.c.a(true, true);
        } catch (RemoteException e) {
            bld.g("MediaSessionStub", "Failed to send result to controller " + a07Var, e);
        }
    }

    public static gp6 X(ru2 ru2Var) {
        return new gp6(new gp6(ru2Var, (byte) 7), (byte) 6);
    }

    public static bb6 e(b17 b17Var, a07 a07Var, int i, s27 s27Var, ru2 ru2Var) {
        if (b17Var.i()) {
            return cr5.b;
        }
        bb6 bb6Var = (bb6) s27Var.m(b17Var, a07Var, i);
        ?? obj = new Object();
        bb6Var.b(new r17(b17Var, obj, ru2Var, bb6Var, (byte) 3), sp3.a);
        return obj;
    }

    public final void P(gn5 gn5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        fea feaVar;
        Bundle o = mhc.o(bundle2);
        if (gn5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(fea.h, 0);
                if (i2 != 0) {
                    feaVar = new fea(i2);
                } else {
                    String string = bundle.getString(fea.i);
                    string.getClass();
                    Bundle o2 = mhc.o(bundle.getBundle(fea.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    feaVar = new fea(string, o2);
                }
                if (eo2.i(feaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        b17 b17Var = (b17) this.a.get();
                        if (b17Var != null && !b17Var.i()) {
                            R(new se(this, gn5Var.asBinder(), feaVar, b17Var, i, gn5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(gn5Var, i, feaVar, 0, new k27(new te6(z, feaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                bld.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(a07 a07Var, int i) {
        S(a07Var, i, 1, X(new wp6(this, a07Var, (byte) 6)));
    }

    public final void R(Runnable runnable) {
        b17 b17Var = (b17) this.a.get();
        if (b17Var != null) {
            mhc.X(b17Var.l, runnable);
        }
    }

    public final void S(final a07 a07Var, final int i, int i2, final s27 s27Var) {
        boolean z;
        WeakReference weakReference = this.a;
        b17 b17Var = (b17) weakReference.get();
        if (b17Var != null) {
            if (Looper.myLooper() == b17Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            y1f.p(z);
        }
        final b17 b17Var2 = (b17) weakReference.get();
        if (b17Var2 != null && !b17Var2.i()) {
            u07 u07Var = this.b;
            if (u07Var.Y(a07Var)) {
                if (!u07Var.a0(a07Var, i2)) {
                    W(b17Var2, a07Var, i, new efa(-4));
                    return;
                }
                kpf kpfVar = b17Var2.e;
                b17Var2.q(a07Var);
                kpfVar.getClass();
                if (i2 == 27) {
                    s27Var.m(b17Var2, a07Var, i);
                    u07Var.i(a07Var, i2, new Object());
                    return;
                }
                u07Var.i(a07Var, i2, new wt2() {
                    @Override
                    public final bb6 run() {
                        return (bb6) s27.this.m(b17Var2, a07Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        u07 u07Var = this.b;
        ((WeakReference) u07Var.d).clear();
        or5 N = u07Var.N();
        int size = N.size();
        int i = 0;
        while (i < size) {
            Object obj = N.get(i);
            i++;
            a07 a07Var = (a07) obj;
            u07Var.j0(a07Var);
            zz6 zz6Var = a07Var.e;
            if (zz6Var != null) {
                zz6Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            zz6 zz6Var2 = ((a07) it.next()).e;
            if (zz6Var2 != null) {
                zz6Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(sk8 sk8Var, HashMap hashMap) {
        String str;
        Object obj = sk8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(sk8 sk8Var, HashMap hashMap) {
        String str;
        Object obj = sk8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(gn5 gn5Var, int i, Bundle bundle, boolean z) {
        if (gn5Var != null && bundle != null) {
            b(gn5Var, i, 31, new k27(new wp6(new f51((byte) 9, bundle, z), new h27((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final void Z(gn5 gn5Var, int i, IBinder iBinder, boolean z) {
        if (gn5Var != null && iBinder != null) {
            b(gn5Var, i, 20, new k27(new wp6(new f51((byte) 11, iBinder, z), new h27((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final sk8 a(sk8 sk8Var) {
        Object obj;
        Object obj2 = sk8Var.a;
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
        int i = sk8Var.b;
        Object obj3 = obj;
        iw6 iw6Var = sk8Var.c;
        Object obj4 = sk8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new sk8(obj2, i, iw6Var, obj3, sk8Var.e, sk8Var.f, sk8Var.g, sk8Var.h, sk8Var.i);
    }

    public final al8 a0(al8 al8Var) {
        u27 u27Var;
        h7c h7cVar;
        boolean z;
        exb exbVar = al8Var.j;
        sk8 sk8Var = al8Var.d;
        sk8 sk8Var2 = al8Var.e;
        bfa bfaVar = al8Var.c;
        if (exbVar.p()) {
            return al8Var;
        }
        if (!Objects.equals(this.l, exbVar) || (u27Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            dxb dxbVar = new dxb();
            for (int i = 0; i < exbVar.o(); i++) {
                exbVar.n(i, dxbVar);
                Object obj = dxbVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(dxbVar.a);
                    Object obj2 = dxbVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = mhc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            bxb bxbVar = new bxb();
            for (int i3 = 0; i3 < exbVar.h(); i3++) {
                exbVar.f(i3, bxbVar, true);
                Object obj3 = bxbVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(bxbVar.b);
                    Object obj4 = bxbVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = mhc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = bxbVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(bxbVar.a);
                    Object obj6 = bxbVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = mhc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(bfaVar.a, hashMap);
            V(sk8Var, hashMap);
            V(sk8Var2, hashMap);
            U(bfaVar.a, hashMap2);
            U(sk8Var, hashMap2);
            U(sk8Var2, hashMap2);
            this.i = er5.g(hashMap);
            this.j = er5.g(hashMap2);
            this.l = exbVar;
            u27Var = new u27(exbVar, this.i, this.j);
            this.m = u27Var;
        }
        bfa bfaVar2 = new bfa(a(bfaVar.a), bfaVar.b, bfaVar.c, bfaVar.d, bfaVar.e, bfaVar.f, bfaVar.g, bfaVar.h, bfaVar.i, bfaVar.j);
        sk8 a = a(sk8Var);
        sk8 a2 = a(sk8Var2);
        k74 k74Var = al8Var.a;
        int i6 = al8Var.b;
        int i7 = al8Var.f;
        ek8 ek8Var = al8Var.g;
        int i8 = al8Var.h;
        boolean z2 = al8Var.i;
        int i9 = al8Var.k;
        nlc nlcVar = al8Var.l;
        qw6 qw6Var = al8Var.m;
        float f = al8Var.n;
        float f2 = al8Var.o;
        int i10 = al8Var.p;
        a00 a00Var = al8Var.q;
        t53 t53Var = al8Var.r;
        cg3 cg3Var = al8Var.s;
        int i11 = al8Var.t;
        boolean z3 = al8Var.u;
        boolean z4 = al8Var.v;
        int i12 = al8Var.w;
        boolean z5 = al8Var.x;
        boolean z6 = al8Var.y;
        int i13 = al8Var.z;
        int i14 = al8Var.A;
        qw6 qw6Var2 = al8Var.B;
        long j = al8Var.C;
        long j2 = al8Var.D;
        long j3 = al8Var.E;
        k7c k7cVar = al8Var.F;
        h7c h7cVar2 = al8Var.G;
        if (!u27Var.p()) {
            h7cVar = h7cVar2;
            if (bfaVar2.a.b >= u27Var.e.o()) {
                z = false;
                y1f.p(z);
                return new al8(k74Var, i6, bfaVar2, a, a2, i7, ek8Var, i8, z2, nlcVar, u27Var, i9, qw6Var, f, f2, a00Var, i10, t53Var, cg3Var, i11, z3, z4, i12, i13, i14, z5, z6, qw6Var2, j, j2, j3, k7cVar, h7cVar);
            }
        } else {
            h7cVar = h7cVar2;
        }
        z = true;
        y1f.p(z);
        return new al8(k74Var, i6, bfaVar2, a, a2, i7, ek8Var, i8, z2, nlcVar, u27Var, i9, qw6Var, f, f2, a00Var, i10, t53Var, cg3Var, i11, z3, z4, i12, i13, i14, z5, z6, qw6Var2, j, j2, j3, k7cVar, h7cVar);
    }

    public final void b(gn5 gn5Var, int i, int i2, s27 s27Var) {
        c(gn5Var, i, new r74(this, i2, s27Var));
    }

    public final al8 b0(al8 al8Var) {
        or5 or5Var = al8Var.F.a;
        ?? jpVar = new jp(4);
        jp jpVar2 = new jp(4);
        for (int i = 0; i < or5Var.size(); i++) {
            y6c y6cVar = ((j7c) or5Var.get(i)).b;
            String str = y6cVar.b;
            String str2 = (String) this.d.get(y6cVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = mhc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            jpVar.E(y6cVar, str2);
            jpVar2.x(str, str2);
        }
        this.d = jpVar.D();
        this.e = jpVar2.e(false);
        lr5 p = or5.p();
        for (int i3 = 0; i3 < or5Var.size(); i3++) {
            j7c j7cVar = (j7c) or5Var.get(i3);
            p.c(new j7c(c0(j7cVar.b), j7cVar.c, j7cVar.d, j7cVar.e));
        }
        al8 a = al8Var.a(new k7c(p.f()));
        h7c h7cVar = a.G;
        if (h7cVar.H.isEmpty()) {
            return a;
        }
        g7c c = h7cVar.a().c();
        afc n = h7cVar.H.values().n();
        while (n.hasNext()) {
            e7c e7cVar = (e7c) n.next();
            c.a(new e7c(c0(e7cVar.a), e7cVar.b));
        }
        return a.d(c.b());
    }

    public final void c(gn5 gn5Var, int i, r27 r27Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            b17 b17Var = (b17) this.a.get();
            if (b17Var != null && !b17Var.i()) {
                R(new a76(this, gn5Var.asBinder(), r27Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final y6c c0(y6c y6cVar) {
        String str;
        String str2 = (String) this.d.get(y6cVar);
        if (str2 == null) {
            str2 = y6cVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = y6cVar.a;
            jq4[] jq4VarArr = y6cVar.d;
            if (i < i2) {
                if (jq4VarArr[i].n != null) {
                    jq4[] jq4VarArr2 = new jq4[i2];
                    for (int i3 = 0; i3 < y6cVar.a; i3++) {
                        jq4 jq4Var = jq4VarArr[i3];
                        String str3 = jq4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            iq4 a = jq4Var.a();
                            a.m = str;
                            jq4VarArr2[i3] = new jq4(a);
                        } else {
                            jq4VarArr2[i3] = jq4Var;
                        }
                    }
                    return new y6c(str2, jq4VarArr2);
                }
                i++;
            } else {
                return new y6c(str2, jq4VarArr);
            }
        }
    }

    public final void d(gn5 gn5Var, final int i, final fea feaVar, final int i2, final s27 s27Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final b17 b17Var = (b17) this.a.get();
            if (b17Var != null && !b17Var.i()) {
                final IBinder asBinder = gn5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        u07 u07Var = v27.this.b;
                        a07 O = u07Var.O(asBinder);
                        if (O == null || !u07Var.Y(O)) {
                            return;
                        }
                        fea feaVar2 = feaVar;
                        b17 b17Var2 = b17Var;
                        int i3 = i;
                        if (feaVar2 != null) {
                            if (!u07Var.d0(O, feaVar2)) {
                                v27.W(b17Var2, O, i3, new efa(-4));
                                return;
                            }
                        } else if (!u07Var.c0(O, i2)) {
                            v27.W(b17Var2, O, i3, new efa(-4));
                            return;
                        }
                        s27Var.m(b17Var2, O, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(a07 a07Var, el8 el8Var, int i) {
        if (el8Var.m0(17)) {
            u07 u07Var = this.b;
            if (!u07Var.a0(a07Var, 17) && u07Var.a0(a07Var, 16)) {
                return el8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        gn5 gn5Var;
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
                gn5 a = is6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new o74(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                gn5 a2 = is6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new xd(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                gn5 a3 = is6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new te6((byte) 22)));
                    return true;
                }
                break;
            case 3005:
                gn5 a4 = is6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new te6((byte) 26)));
                    return true;
                }
                break;
            case 3006:
                gn5 a5 = is6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new q74((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(is6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) xue.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                gn5 a6 = is6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new k27(new wp6(new u02(bundle2, readLong, (byte) 9), new h27((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(is6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) xue.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(is6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(is6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                gn5 a7 = is6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new k27(new wp6(new kf(readStrongBinder, readInt9, readLong2, (byte) 5), new h27((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                gn5 a8 = is6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new q74((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                gn5 a9 = is6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        efa a10 = efa.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            b17 b17Var = (b17) this.a.get();
                            if (b17Var != null && !b17Var.i()) {
                                R(new a76(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                gn5 a11 = is6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                b17 b17Var2 = (b17) weakReference.get();
                if (a11 != null && bundle4 != null && b17Var2 != null) {
                    try {
                        Context context = b17Var2.f;
                        yt2 a12 = yt2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            bld.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            l4f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            u17 u17Var = new u17(str, callingPid, callingUid);
                            boolean B = vr9.A(context).B(u17Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            a07 a07Var = new a07(u17Var, i3, i4, B, new o27(a11, i4), a12.e);
                            b17 b17Var3 = (b17) weakReference.get();
                            if (b17Var3 != null && !b17Var3.i()) {
                                this.c.add(a07Var);
                                mhc.X(b17Var3.l, new r17(this, b17Var3, a07Var, a11, (byte) 2));
                            } else {
                                l4f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    l4f.a(a11);
                    break;
                }
                break;
            case 3016:
                gn5 a13 = is6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) xue.a(parcel, creator), (Bundle) xue.a(parcel, creator), false);
                return true;
            case 3017:
                gn5 a14 = is6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new xd(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                gn5 a15 = is6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new q74((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                gn5 a16 = is6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new gp6(new d27(this, readInt17, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3020:
                gn5 a17 = is6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new gp6(new a27(this, readInt19, readInt20), (byte) 6));
                    return true;
                }
                break;
            case 3021:
                gn5 a18 = is6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new h27((byte) 5)));
                    return true;
                }
                break;
            case 3022:
                gn5 a19 = is6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new xl0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                gn5 a20 = is6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ru2() {
                        @Override
                        public final void accept(Object obj) {
                            ((el8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                gn5 a21 = is6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new r27(this) {
                        public final v27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a07 a07Var2, int i5) {
                            byte b = r2;
                            v27 v27Var = this.b;
                            switch (b) {
                                case 0:
                                    v27Var.S(a07Var2, i5, 11, v27.X(new h27((byte) 8)));
                                    return;
                                case 1:
                                    v27Var.Q(a07Var2, i5);
                                    return;
                                case 2:
                                    v27Var.S(a07Var2, i5, 3, v27.X(new h27((byte) 13)));
                                    return;
                                case 3:
                                    v27Var.S(a07Var2, i5, 12, v27.X(new h27((byte) 11)));
                                    return;
                                case 4:
                                    v27Var.S(a07Var2, i5, 1, v27.X(new h27((byte) 7)));
                                    return;
                                case 5:
                                    v27Var.S(a07Var2, i5, 9, v27.X(new h27((byte) 12)));
                                    return;
                                default:
                                    v27Var.S(a07Var2, i5, 7, v27.X(new h27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                gn5 a22 = is6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new r27(this) {
                        public final v27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a07 a07Var2, int i5) {
                            byte b = r2;
                            v27 v27Var = this.b;
                            switch (b) {
                                case 0:
                                    v27Var.S(a07Var2, i5, 11, v27.X(new h27((byte) 8)));
                                    return;
                                case 1:
                                    v27Var.Q(a07Var2, i5);
                                    return;
                                case 2:
                                    v27Var.S(a07Var2, i5, 3, v27.X(new h27((byte) 13)));
                                    return;
                                case 3:
                                    v27Var.S(a07Var2, i5, 12, v27.X(new h27((byte) 11)));
                                    return;
                                case 4:
                                    v27Var.S(a07Var2, i5, 1, v27.X(new h27((byte) 7)));
                                    return;
                                case 5:
                                    v27Var.S(a07Var2, i5, 9, v27.X(new h27((byte) 12)));
                                    return;
                                default:
                                    v27Var.S(a07Var2, i5, 7, v27.X(new h27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                gn5 a23 = is6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new h27((byte) 3)));
                    return true;
                }
                break;
            case 3027:
                gn5 a24 = is6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new gp6(new ek8(bundle5.getFloat(ek8.e, 1.0f), bundle5.getFloat(ek8.f, 1.0f)), (byte) 5)));
                        break;
                    } catch (RuntimeException e3) {
                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                gn5 a25 = is6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new o74(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                gn5 a26 = is6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new k27(new wp6(new s27() {
                        @Override
                        public final Object m(b17 b17Var4, a07 a07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return b17Var4.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return fte.b(e4);
                                    }
                                case 1:
                                    try {
                                        return b17Var4.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return fte.b(e5);
                                    }
                                case 2:
                                    try {
                                        return b17Var4.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return fte.b(e6);
                                    }
                                default:
                                    try {
                                        qw6 b2 = qw6.b(a07Var2.c, bundle7);
                                        b17Var4.t();
                                        b17Var4.t.j0(b2);
                                        return fte.c(new efa(0));
                                    } catch (RuntimeException e7) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return fte.b(e7);
                                    }
                            }
                        }
                    }, new te6((byte) 28), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                gn5 a27 = is6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new k27(new wp6(new s27() {
                        @Override
                        public final Object m(b17 b17Var4, a07 a07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return b17Var4.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return fte.b(e4);
                                    }
                                case 1:
                                    try {
                                        return b17Var4.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return fte.b(e5);
                                    }
                                case 2:
                                    try {
                                        return b17Var4.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return fte.b(e6);
                                    }
                                default:
                                    try {
                                        qw6 b2 = qw6.b(a07Var2.c, bundle72);
                                        b17Var4.t();
                                        b17Var4.t.j0(b2);
                                        return fte.c(new efa(0));
                                    } catch (RuntimeException e7) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return fte.b(e7);
                                    }
                            }
                        }
                    }, new d27(this, readInt36, (byte) 1), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                gn5 a28 = is6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new k27(new wp6(new s27() {
                        @Override
                        public final Object m(b17 b17Var4, a07 a07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        or5 a29 = r31.a(iBinder);
                                        lr5 p = or5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(iw6.a(a07Var2.c, bundle8));
                                            i6++;
                                        }
                                        return b17Var4.k(a07Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return fte.b(e4);
                                    }
                                case 1:
                                    try {
                                        or5 a30 = r31.a(iBinder);
                                        lr5 p2 = or5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(iw6.a(a07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return b17Var4.k(a07Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return fte.b(e5);
                                    }
                                default:
                                    try {
                                        or5 a31 = r31.a(iBinder);
                                        lr5 p3 = or5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(iw6.a(a07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return b17Var4.k(a07Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return fte.b(e6);
                                    }
                            }
                        }
                    }, new te6((byte) 27), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                gn5 a29 = is6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new k27(new wp6(new s27() {
                        @Override
                        public final Object m(b17 b17Var4, a07 a07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        or5 a292 = r31.a(iBinder);
                                        lr5 p = or5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(iw6.a(a07Var2.c, bundle8));
                                            i6++;
                                        }
                                        return b17Var4.k(a07Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return fte.b(e4);
                                    }
                                case 1:
                                    try {
                                        or5 a30 = r31.a(iBinder);
                                        lr5 p2 = or5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(iw6.a(a07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return b17Var4.k(a07Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return fte.b(e5);
                                    }
                                default:
                                    try {
                                        or5 a31 = r31.a(iBinder);
                                        lr5 p3 = or5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(iw6.a(a07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return b17Var4.k(a07Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return fte.b(e6);
                                    }
                            }
                        }
                    }, new d27(this, readInt39, (byte) 3), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                gn5 a30 = is6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new k27(new s27() {
                        @Override
                        public final Object m(b17 b17Var4, a07 a07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return b17Var4.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return fte.b(e4);
                                    }
                                case 1:
                                    try {
                                        return b17Var4.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return fte.b(e5);
                                    }
                                case 2:
                                    try {
                                        return b17Var4.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return fte.b(e6);
                                    }
                                default:
                                    try {
                                        qw6 b2 = qw6.b(a07Var2.c, bundle72);
                                        b17Var4.t();
                                        b17Var4.t.j0(b2);
                                        return fte.c(new efa(0));
                                    } catch (RuntimeException e7) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return fte.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                gn5 a31 = is6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new r27(this) {
                        public final v27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a07 a07Var2, int i5) {
                            byte b = r2;
                            v27 v27Var = this.b;
                            switch (b) {
                                case 0:
                                    v27Var.S(a07Var2, i5, 11, v27.X(new h27((byte) 8)));
                                    return;
                                case 1:
                                    v27Var.Q(a07Var2, i5);
                                    return;
                                case 2:
                                    v27Var.S(a07Var2, i5, 3, v27.X(new h27((byte) 13)));
                                    return;
                                case 3:
                                    v27Var.S(a07Var2, i5, 12, v27.X(new h27((byte) 11)));
                                    return;
                                case 4:
                                    v27Var.S(a07Var2, i5, 1, v27.X(new h27((byte) 7)));
                                    return;
                                case 5:
                                    v27Var.S(a07Var2, i5, 9, v27.X(new h27((byte) 12)));
                                    return;
                                default:
                                    v27Var.S(a07Var2, i5, 7, v27.X(new h27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                gn5 a32 = is6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        b17 b17Var4 = (b17) this.a.get();
                        if (b17Var4 != null && !b17Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final v27 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    v27 v27Var = this.b;
                                    switch (b) {
                                        case 0:
                                            u07 u07Var = v27Var.b;
                                            u07Var.F0();
                                            a07 O = u07Var.O(iBinder);
                                            if (O != null) {
                                                u07Var.j0(O);
                                                return;
                                            }
                                            return;
                                        default:
                                            u07 u07Var2 = v27Var.b;
                                            a07 O2 = u07Var2.O(iBinder);
                                            if (O2 != null) {
                                                u07Var2.G(O2);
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
                gn5 a33 = is6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new h27((byte) 2)));
                    return true;
                }
                break;
            case 3037:
                gn5 a34 = is6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new gp6(new d27(this, readInt44, (byte) 0), (byte) 6));
                    return true;
                }
                break;
            case 3038:
                gn5 a35 = is6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new q40((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                gn5 a36 = is6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new gp6(new kf(this, readInt47, readLong4, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3040:
                gn5 a37 = is6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new r27(this) {
                        public final v27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a07 a07Var2, int i5) {
                            byte b = r2;
                            v27 v27Var = this.b;
                            switch (b) {
                                case 0:
                                    v27Var.S(a07Var2, i5, 11, v27.X(new h27((byte) 8)));
                                    return;
                                case 1:
                                    v27Var.Q(a07Var2, i5);
                                    return;
                                case 2:
                                    v27Var.S(a07Var2, i5, 3, v27.X(new h27((byte) 13)));
                                    return;
                                case 3:
                                    v27Var.S(a07Var2, i5, 12, v27.X(new h27((byte) 11)));
                                    return;
                                case 4:
                                    v27Var.S(a07Var2, i5, 1, v27.X(new h27((byte) 7)));
                                    return;
                                case 5:
                                    v27Var.S(a07Var2, i5, 9, v27.X(new h27((byte) 12)));
                                    return;
                                default:
                                    v27Var.S(a07Var2, i5, 7, v27.X(new h27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                gn5 a38 = is6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new r27(this) {
                        public final v27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a07 a07Var2, int i5) {
                            byte b = r2;
                            v27 v27Var = this.b;
                            switch (b) {
                                case 0:
                                    v27Var.S(a07Var2, i5, 11, v27.X(new h27((byte) 8)));
                                    return;
                                case 1:
                                    v27Var.Q(a07Var2, i5);
                                    return;
                                case 2:
                                    v27Var.S(a07Var2, i5, 3, v27.X(new h27((byte) 13)));
                                    return;
                                case 3:
                                    v27Var.S(a07Var2, i5, 12, v27.X(new h27((byte) 11)));
                                    return;
                                case 4:
                                    v27Var.S(a07Var2, i5, 1, v27.X(new h27((byte) 7)));
                                    return;
                                case 5:
                                    v27Var.S(a07Var2, i5, 9, v27.X(new h27((byte) 12)));
                                    return;
                                default:
                                    v27Var.S(a07Var2, i5, 7, v27.X(new h27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                gn5 a39 = is6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new te6((byte) 23)));
                    return true;
                }
                break;
            case 3043:
                gn5 a40 = is6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new te6((byte) 20)));
                    return true;
                }
                break;
            case 3044:
                gn5 a41 = is6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) xue.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new wp6(this, surface, (byte) 3)));
                    return true;
                }
                break;
            case 3045:
                gn5 a42 = is6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        b17 b17Var5 = (b17) this.a.get();
                        if (b17Var5 != null && !b17Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final v27 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    v27 v27Var = this.b;
                                    switch (b) {
                                        case 0:
                                            u07 u07Var = v27Var.b;
                                            u07Var.F0();
                                            a07 O = u07Var.O(iBinder);
                                            if (O != null) {
                                                u07Var.j0(O);
                                                return;
                                            }
                                            return;
                                        default:
                                            u07 u07Var2 = v27Var.b;
                                            a07 O2 = u07Var2.O(iBinder);
                                            if (O2 != null) {
                                                u07Var2.G(O2);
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
                gn5 a43 = is6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new r27(this) {
                        public final v27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a07 a07Var2, int i5) {
                            byte b = r2;
                            v27 v27Var = this.b;
                            switch (b) {
                                case 0:
                                    v27Var.S(a07Var2, i5, 11, v27.X(new h27((byte) 8)));
                                    return;
                                case 1:
                                    v27Var.Q(a07Var2, i5);
                                    return;
                                case 2:
                                    v27Var.S(a07Var2, i5, 3, v27.X(new h27((byte) 13)));
                                    return;
                                case 3:
                                    v27Var.S(a07Var2, i5, 12, v27.X(new h27((byte) 11)));
                                    return;
                                case 4:
                                    v27Var.S(a07Var2, i5, 1, v27.X(new h27((byte) 7)));
                                    return;
                                case 5:
                                    v27Var.S(a07Var2, i5, 9, v27.X(new h27((byte) 12)));
                                    return;
                                default:
                                    v27Var.S(a07Var2, i5, 7, v27.X(new h27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                gn5 a44 = is6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new r27(this) {
                        public final v27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a07 a07Var2, int i5) {
                            byte b = r2;
                            v27 v27Var = this.b;
                            switch (b) {
                                case 0:
                                    v27Var.S(a07Var2, i5, 11, v27.X(new h27((byte) 8)));
                                    return;
                                case 1:
                                    v27Var.Q(a07Var2, i5);
                                    return;
                                case 2:
                                    v27Var.S(a07Var2, i5, 3, v27.X(new h27((byte) 13)));
                                    return;
                                case 3:
                                    v27Var.S(a07Var2, i5, 12, v27.X(new h27((byte) 11)));
                                    return;
                                case 4:
                                    v27Var.S(a07Var2, i5, 1, v27.X(new h27((byte) 7)));
                                    return;
                                case 5:
                                    v27Var.S(a07Var2, i5, 9, v27.X(new h27((byte) 12)));
                                    return;
                                default:
                                    v27Var.S(a07Var2, i5, 7, v27.X(new h27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                gn5 a45 = is6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new wp6(this, h7c.b(bundle9), (byte) 2)));
                        break;
                    } catch (RuntimeException e4) {
                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                gn5 a46 = is6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        bld.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new k27(new te6(readString, k79.a(bundle10)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            bld.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                gn5 a47 = is6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new k27(new h27(k79.a(bundle11), (byte) 14), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                gn5 a48 = is6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new xl0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                gn5 a49 = is6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new xd(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                gn5 a50 = is6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new xd(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                gn5 a51 = is6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ru2() {
                        @Override
                        public final void accept(Object obj) {
                            ((el8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                gn5 a52 = is6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new k27(new wp6(new s27() {
                        @Override
                        public final Object m(b17 b17Var42, a07 a07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return b17Var42.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return fte.b(e42);
                                    }
                                case 1:
                                    try {
                                        return b17Var42.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return fte.b(e52);
                                    }
                                case 2:
                                    try {
                                        return b17Var42.k(a07Var2, or5.u(iw6.a(a07Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return fte.b(e62);
                                    }
                                default:
                                    try {
                                        qw6 b2 = qw6.b(a07Var2.c, bundle72);
                                        b17Var42.t();
                                        b17Var42.t.j0(b2);
                                        return fte.c(new efa(0));
                                    } catch (RuntimeException e7) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return fte.b(e7);
                                    }
                            }
                        }
                    }, new d27(this, readInt68, (byte) 2), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                gn5 a53 = is6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new k27(new wp6(new s27() {
                        @Override
                        public final Object m(b17 b17Var42, a07 a07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        or5 a292 = r31.a(iBinder);
                                        lr5 p = or5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(iw6.a(a07Var2.c, bundle82));
                                            i6++;
                                        }
                                        return b17Var42.k(a07Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return fte.b(e42);
                                    }
                                case 1:
                                    try {
                                        or5 a302 = r31.a(iBinder);
                                        lr5 p2 = or5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(iw6.a(a07Var2.c, bundle92));
                                            i6++;
                                        }
                                        return b17Var42.k(a07Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return fte.b(e52);
                                    }
                                default:
                                    try {
                                        or5 a312 = r31.a(iBinder);
                                        lr5 p3 = or5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(iw6.a(a07Var2.c, bundle102));
                                            i6++;
                                        }
                                        return b17Var42.k(a07Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return fte.b(e62);
                                    }
                            }
                        }
                    }, new a27(this, readInt70, readInt71), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                gn5 a54 = is6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new f51((byte) 10, a00.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                gn5 a55 = is6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new te6((byte) 19)));
                    return true;
                }
                break;
            case 3059:
                gn5 a56 = is6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new h27((byte) 0)));
                    return true;
                }
                break;
            case 3060:
                gn5 a57 = is6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) xue.a(parcel, creator2);
                Bundle bundle15 = (Bundle) xue.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    gn5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    gn5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(gn5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                gn5 a58 = is6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) xue.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new qz0(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                gn5 a59 = is6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new a27(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                kw6 kw6Var = null;
                switch (i) {
                    case 4001:
                        gn5 a60 = is6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    kw6Var = kw6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    bld.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new k27(new h27(kw6Var, (byte) 1), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        gn5 a61 = is6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                bld.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new k27(new te6(readString2, (byte) 24), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        gn5 a62 = is6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                bld.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                bld.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                bld.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        kw6Var = kw6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new k27(new te6(readString3, readInt85, readInt86, kw6Var, (byte) 18), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        gn5 a63 = is6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                bld.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        kw6Var = kw6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new k27(new h27(readString4, kw6Var, (byte) 6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        gn5 a64 = is6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                bld.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                bld.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                bld.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        kw6Var = kw6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new k27(new te6(readString5, readInt89, readInt90, kw6Var, (byte) 29), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        gn5 a65 = is6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) xue.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                bld.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        kw6Var = kw6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        bld.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new k27(new h27(readString6, kw6Var, (byte) 4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        gn5 a66 = is6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                bld.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new k27(new te6(readString7, (byte) 17), (byte) 0));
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

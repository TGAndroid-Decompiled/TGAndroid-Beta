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
public final class pb7 extends Binder implements IInterface {
    public final WeakReference a;
    public final p97 b;
    public final CopyOnWriteArraySet c;
    public gp9 d;
    public mp9 e;
    public int f;
    public lz5 i;
    public lz5 j;
    public int k;
    public uac l;
    public ob7 m;
    public nb7 n;

    public pb7(w97 w97Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(w97Var);
        this.b = new p97(w97Var);
        this.c = new CopyOnWriteArraySet();
        gp9 gp9Var = gp9.r;
        this.d = gp9Var;
        this.e = mp9.h;
        this.i = gp9Var;
        this.j = gp9Var;
        this.k = 0;
    }

    public static void W(w97 w97Var, v87 v87Var, int i, lra lraVar) {
        try {
            u87 u87Var = v87Var.e;
            u87Var.getClass();
            u87Var.h(i, lraVar);
            w97Var.c.a(true, true);
        } catch (RemoteException e) {
            v0e.h("MediaSessionStub", "Failed to send result to controller " + v87Var, e);
        }
    }

    public static vw6 X(kx2 kx2Var) {
        return new vw6(new vw6(kx2Var, (byte) 8), (byte) 7);
    }

    public static uj6 e(w97 w97Var, v87 v87Var, int i, mb7 mb7Var, kx2 kx2Var) {
        if (w97Var.i()) {
            return jz5.b;
        }
        uj6 uj6Var = (uj6) mb7Var.i(w97Var, v87Var, i);
        ?? obj = new Object();
        uj6Var.b(new j37(w97Var, (Object) obj, kx2Var, uj6Var, (byte) 5), bu3.a);
        return obj;
    }

    public final void P(kv5 kv5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        mqa mqaVar;
        Bundle p = ovc.p(bundle2);
        if (kv5Var != null && bundle != null && p != null) {
            try {
                int i2 = bundle.getInt(mqa.h, 0);
                if (i2 != 0) {
                    mqaVar = new mqa(i2);
                } else {
                    String string = bundle.getString(mqa.i);
                    string.getClass();
                    Bundle p2 = ovc.p(bundle.getBundle(mqa.j));
                    if (p2 == null) {
                        p2 = Bundle.EMPTY;
                    }
                    mqaVar = new mqa(string, p2);
                }
                if (rq2.i(mqaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        w97 w97Var = (w97) this.a.get();
                        if (w97Var != null && !w97Var.i()) {
                            R(new pf(this, kv5Var.asBinder(), mqaVar, w97Var, i, kv5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(kv5Var, i, mqaVar, 0, new eb7(new nn6(z, mqaVar, p), (byte) 1));
            } catch (RuntimeException e) {
                v0e.h("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(v87 v87Var, int i) {
        S(v87Var, i, 1, X(new mt6(this, v87Var, (byte) 8)));
    }

    public final void R(Runnable runnable) {
        w97 w97Var = (w97) this.a.get();
        if (w97Var != null) {
            ovc.c0(w97Var.l, runnable);
        }
    }

    public final void S(final v87 v87Var, final int i, int i2, final mb7 mb7Var) {
        boolean z;
        WeakReference weakReference = this.a;
        w97 w97Var = (w97) weakReference.get();
        if (w97Var != null) {
            if (Looper.myLooper() == w97Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
        }
        final w97 w97Var2 = (w97) weakReference.get();
        if (w97Var2 != null && !w97Var2.i()) {
            p97 p97Var = this.b;
            if (p97Var.b0(v87Var)) {
                if (!p97Var.d0(v87Var, i2)) {
                    W(w97Var2, v87Var, i, new lra(-4));
                    return;
                }
                e4g e4gVar = w97Var2.e;
                w97Var2.q(v87Var);
                e4gVar.getClass();
                if (i2 == 27) {
                    mb7Var.i(w97Var2, v87Var, i);
                    p97Var.i(v87Var, i2, new Object());
                    return;
                }
                p97Var.i(v87Var, i2, new pw2() {
                    @Override
                    public final uj6 run() {
                        return (uj6) mb7.this.i(w97Var2, v87Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        p97 p97Var = this.b;
        ((WeakReference) p97Var.d).clear();
        uz5 P = p97Var.P();
        int size = P.size();
        int i = 0;
        while (i < size) {
            Object obj = P.get(i);
            i++;
            v87 v87Var = (v87) obj;
            p97Var.k0(v87Var);
            u87 u87Var = v87Var.e;
            if (u87Var != null) {
                u87Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            u87 u87Var2 = ((v87) it.next()).e;
            if (u87Var2 != null) {
                u87Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(qv8 qv8Var, HashMap hashMap) {
        String str;
        Object obj = qv8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(qv8 qv8Var, HashMap hashMap) {
        String str;
        Object obj = qv8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(kv5 kv5Var, int i, Bundle bundle, boolean z) {
        if (kv5Var != null && bundle != null) {
            b(kv5Var, i, 31, new eb7(new mt6(new t61((byte) 9, bundle, z), new bb7((byte) 15), (byte) 6), (byte) 1));
        }
    }

    public final void Z(kv5 kv5Var, int i, IBinder iBinder, boolean z) {
        if (kv5Var != null && iBinder != null) {
            b(kv5Var, i, 20, new eb7(new mt6(new t61((byte) 11, iBinder, z), new bb7((byte) 15), (byte) 6), (byte) 1));
        }
    }

    public final qv8 a(qv8 qv8Var) {
        Object obj;
        Object obj2 = qv8Var.a;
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
        int i = qv8Var.b;
        Object obj3 = obj;
        g57 g57Var = qv8Var.c;
        Object obj4 = qv8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new qv8(obj2, i, g57Var, obj3, qv8Var.e, qv8Var.f, qv8Var.g, qv8Var.h, qv8Var.i);
    }

    public final yv8 a0(yv8 yv8Var) {
        ob7 ob7Var;
        wkc wkcVar;
        boolean z;
        uac uacVar = yv8Var.j;
        qv8 qv8Var = yv8Var.d;
        qv8 qv8Var2 = yv8Var.e;
        ira iraVar = yv8Var.c;
        if (uacVar.p()) {
            return yv8Var;
        }
        if (!Objects.equals(this.l, uacVar) || (ob7Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            tac tacVar = new tac();
            for (int i = 0; i < uacVar.o(); i++) {
                uacVar.n(i, tacVar);
                Object obj = tacVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(tacVar.a);
                    Object obj2 = tacVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = ovc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            rac racVar = new rac();
            for (int i3 = 0; i3 < uacVar.h(); i3++) {
                uacVar.f(i3, racVar, true);
                Object obj3 = racVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(racVar.b);
                    Object obj4 = racVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = ovc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = racVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(racVar.a);
                    Object obj6 = racVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = ovc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(iraVar.a, hashMap);
            V(qv8Var, hashMap);
            V(qv8Var2, hashMap);
            U(iraVar.a, hashMap2);
            U(qv8Var, hashMap2);
            U(qv8Var2, hashMap2);
            this.i = lz5.j(hashMap);
            this.j = lz5.j(hashMap2);
            this.l = uacVar;
            ob7Var = new ob7(uacVar, this.i, this.j);
            this.m = ob7Var;
        }
        ira iraVar2 = new ira(a(iraVar.a), iraVar.b, iraVar.c, iraVar.d, iraVar.e, iraVar.f, iraVar.g, iraVar.h, iraVar.i, iraVar.j);
        qv8 a = a(qv8Var);
        qv8 a2 = a(qv8Var2);
        dc4 dc4Var = yv8Var.a;
        int i6 = yv8Var.b;
        int i7 = yv8Var.f;
        bv8 bv8Var = yv8Var.g;
        int i8 = yv8Var.h;
        boolean z2 = yv8Var.i;
        int i9 = yv8Var.k;
        b1d b1dVar = yv8Var.l;
        o57 o57Var = yv8Var.m;
        float f = yv8Var.n;
        float f2 = yv8Var.o;
        int i10 = yv8Var.p;
        e10 e10Var = yv8Var.q;
        l83 l83Var = yv8Var.r;
        gk3 gk3Var = yv8Var.s;
        int i11 = yv8Var.t;
        boolean z3 = yv8Var.u;
        boolean z4 = yv8Var.v;
        int i12 = yv8Var.w;
        boolean z5 = yv8Var.x;
        boolean z6 = yv8Var.y;
        int i13 = yv8Var.z;
        int i14 = yv8Var.A;
        o57 o57Var2 = yv8Var.B;
        long j = yv8Var.C;
        long j2 = yv8Var.D;
        long j3 = yv8Var.E;
        ykc ykcVar = yv8Var.F;
        wkc wkcVar2 = yv8Var.G;
        if (!ob7Var.p()) {
            wkcVar = wkcVar2;
            if (iraVar2.a.b >= ob7Var.e.o()) {
                z = false;
                nif.q(z);
                return new yv8(dc4Var, i6, iraVar2, a, a2, i7, bv8Var, i8, z2, b1dVar, ob7Var, i9, o57Var, f, f2, e10Var, i10, l83Var, gk3Var, i11, z3, z4, i12, i13, i14, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
            }
        } else {
            wkcVar = wkcVar2;
        }
        z = true;
        nif.q(z);
        return new yv8(dc4Var, i6, iraVar2, a, a2, i7, bv8Var, i8, z2, b1dVar, ob7Var, i9, o57Var, f, f2, e10Var, i10, l83Var, gk3Var, i11, z3, z4, i12, i13, i14, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
    }

    public final void b(kv5 kv5Var, int i, int i2, mb7 mb7Var) {
        c(kv5Var, i, new nc4(this, i2, mb7Var));
    }

    public final yv8 b0(yv8 yv8Var) {
        uz5 uz5Var = yv8Var.F.a;
        ?? lqVar = new lq(4);
        lq lqVar2 = new lq(4);
        for (int i = 0; i < uz5Var.size(); i++) {
            nkc nkcVar = ((xkc) uz5Var.get(i)).b;
            String str = nkcVar.b;
            String str2 = (String) this.d.get(nkcVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = ovc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            lqVar.E(nkcVar, str2);
            lqVar2.x(str, str2);
        }
        this.d = lqVar.D();
        this.e = lqVar2.d(false);
        sz5 p = uz5.p();
        for (int i3 = 0; i3 < uz5Var.size(); i3++) {
            xkc xkcVar = (xkc) uz5Var.get(i3);
            p.c(new xkc(c0(xkcVar.b), xkcVar.c, xkcVar.d, xkcVar.e));
        }
        yv8 a = yv8Var.a(new ykc(p.g()));
        wkc wkcVar = a.G;
        if (wkcVar.H.isEmpty()) {
            return a;
        }
        vkc c = wkcVar.a().c();
        xsc n = wkcVar.H.values().n();
        while (n.hasNext()) {
            tkc tkcVar = (tkc) n.next();
            c.a(new tkc(c0(tkcVar.a), tkcVar.b));
        }
        return a.d(c.b());
    }

    public final void c(kv5 kv5Var, int i, lb7 lb7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            w97 w97Var = (w97) this.a.get();
            if (w97Var != null && !w97Var.i()) {
                R(new uf6(this, kv5Var.asBinder(), lb7Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final nkc c0(nkc nkcVar) {
        String str;
        String str2 = (String) this.d.get(nkcVar);
        if (str2 == null) {
            str2 = nkcVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = nkcVar.a;
            ew4[] ew4VarArr = nkcVar.d;
            if (i < i2) {
                if (ew4VarArr[i].n != null) {
                    ew4[] ew4VarArr2 = new ew4[i2];
                    for (int i3 = 0; i3 < nkcVar.a; i3++) {
                        ew4 ew4Var = ew4VarArr[i3];
                        String str3 = ew4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            dw4 a = ew4Var.a();
                            a.m = str;
                            ew4VarArr2[i3] = new ew4(a);
                        } else {
                            ew4VarArr2[i3] = ew4Var;
                        }
                    }
                    return new nkc(str2, ew4VarArr2);
                }
                i++;
            } else {
                return new nkc(str2, ew4VarArr);
            }
        }
    }

    public final void d(kv5 kv5Var, final int i, final mqa mqaVar, final int i2, final mb7 mb7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final w97 w97Var = (w97) this.a.get();
            if (w97Var != null && !w97Var.i()) {
                final IBinder asBinder = kv5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        p97 p97Var = pb7.this.b;
                        v87 Q = p97Var.Q(asBinder);
                        if (Q == null || !p97Var.b0(Q)) {
                            return;
                        }
                        mqa mqaVar2 = mqaVar;
                        w97 w97Var2 = w97Var;
                        int i3 = i;
                        if (mqaVar2 != null) {
                            if (!p97Var.f0(Q, mqaVar2)) {
                                pb7.W(w97Var2, Q, i3, new lra(-4));
                                return;
                            }
                        } else if (!p97Var.e0(Q, i2)) {
                            pb7.W(w97Var2, Q, i3, new lra(-4));
                            return;
                        }
                        mb7Var.i(w97Var2, Q, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(v87 v87Var, cw8 cw8Var, int i) {
        if (cw8Var.m0(17)) {
            p97 p97Var = this.b;
            if (!p97Var.d0(v87Var, 17) && p97Var.d0(v87Var, 16)) {
                return cw8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        kv5 kv5Var;
        Bundle bundle;
        boolean z;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        boolean z2 = false;
        boolean z3 = false;
        final boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        switch (i) {
            case 3002:
                kv5 a = g17.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new kc4(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                kv5 a2 = g17.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new ue(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                kv5 a3 = g17.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new nn6((byte) 27)));
                    return true;
                }
                break;
            case 3005:
                kv5 a4 = g17.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new bb7((byte) 1)));
                    return true;
                }
                break;
            case 3006:
                kv5 a5 = g17.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    z2 = true;
                }
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new mc4((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(g17.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) ebf.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                kv5 a6 = g17.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new eb7(new mt6(new o22(bundle2, readLong, (byte) 10), new bb7((byte) 15), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                kv5 a7 = g17.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                Bundle bundle3 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (parcel.readInt() != 0) {
                    z8 = true;
                }
                Y(a7, readInt8, bundle3, z8);
                return true;
            case 3010:
                Z(g17.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                kv5 a8 = g17.a(parcel.readStrongBinder());
                int readInt9 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (parcel.readInt() != 0) {
                    z7 = true;
                }
                Z(a8, readInt9, readStrongBinder, z7);
                return true;
            case 3012:
                kv5 a9 = g17.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                int readInt11 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a9 != null && readStrongBinder2 != null && (readInt11 == -1 || readInt11 >= 0)) {
                    b(a9, readInt10, 20, new eb7(new mt6(new gg(readStrongBinder2, readInt11, readLong2, (byte) 5), new bb7((byte) 15), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                kv5 a10 = g17.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    z6 = true;
                }
                if (a10 != null) {
                    b(a10, readInt12, 1, X(new mc4((byte) 3, z6)));
                    return true;
                }
                break;
            case 3014:
                kv5 a11 = g17.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                Bundle bundle4 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a11 != null && bundle4 != null) {
                    try {
                        lra a12 = lra.a(bundle4);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            w97 w97Var = (w97) this.a.get();
                            if (w97Var != null && !w97Var.i()) {
                                R(new uf6(this, a11.asBinder(), readInt13, a12, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                kv5 a13 = g17.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle5 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                w97 w97Var2 = (w97) weakReference.get();
                if (a13 != null && bundle5 != null && w97Var2 != null) {
                    try {
                        Context context = w97Var2.f;
                        rw2 a14 = rw2.a(bundle5);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a14.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            v0e.g("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            tkf.a(a13);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a14.d;
                        }
                        try {
                            oa7 oa7Var = new oa7(str, callingPid, callingUid);
                            boolean X = y2a.W(context).X(oa7Var);
                            int i3 = a14.a;
                            int i4 = a14.b;
                            v87 v87Var = new v87(oa7Var, i3, i4, X, new ib7(a13, i4), a14.e);
                            w97 w97Var3 = (w97) weakReference.get();
                            if (w97Var3 != null && !w97Var3.i()) {
                                this.c.add(v87Var);
                                ovc.c0(w97Var3.l, new j37(this, w97Var3, v87Var, a13, (byte) 4));
                            } else {
                                tkf.a(a13);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    tkf.a(a13);
                    break;
                }
                break;
            case 3016:
                kv5 a15 = g17.a(parcel.readStrongBinder());
                int readInt14 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a15, readInt14, (Bundle) ebf.a(parcel, creator), (Bundle) ebf.a(parcel, creator), false);
                return true;
            case 3017:
                kv5 a16 = g17.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                int readInt16 = parcel.readInt();
                if (a16 != null && (readInt16 == 2 || readInt16 == 0 || readInt16 == 1)) {
                    b(a16, readInt15, 15, X(new ue(readInt16, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                kv5 a17 = g17.a(parcel.readStrongBinder());
                int readInt17 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    z5 = true;
                }
                if (a17 != null) {
                    b(a17, readInt17, 14, X(new mc4((byte) 5, z5)));
                    return true;
                }
                break;
            case 3019:
                kv5 a18 = g17.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                if (a18 != null && readInt19 >= 0) {
                    b(a18, readInt18, 20, new vw6(new xa7(this, readInt19, (byte) 4), (byte) 7));
                    return true;
                }
                break;
            case 3020:
                kv5 a19 = g17.a(parcel.readStrongBinder());
                int readInt20 = parcel.readInt();
                int readInt21 = parcel.readInt();
                int readInt22 = parcel.readInt();
                if (a19 != null && readInt21 >= 0 && readInt22 >= readInt21) {
                    b(a19, readInt20, 20, new vw6(new ua7(this, readInt21, readInt22), (byte) 7));
                    return true;
                }
                break;
            case 3021:
                kv5 a20 = g17.a(parcel.readStrongBinder());
                int readInt23 = parcel.readInt();
                if (a20 != null) {
                    b(a20, readInt23, 20, X(new bb7((byte) 10)));
                    return true;
                }
                break;
            case 3022:
                kv5 a21 = g17.a(parcel.readStrongBinder());
                int readInt24 = parcel.readInt();
                int readInt25 = parcel.readInt();
                int readInt26 = parcel.readInt();
                if (a21 != null && readInt25 >= 0 && readInt26 >= 0) {
                    b(a21, readInt24, 20, X(new ln0(readInt25, readInt26, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                kv5 a22 = g17.a(parcel.readStrongBinder());
                int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                final int readInt29 = parcel.readInt();
                final int readInt30 = parcel.readInt();
                if (a22 != null && readInt28 >= 0 && readInt29 >= readInt28 && readInt30 >= 0) {
                    b(a22, readInt27, 20, X(new kx2() {
                        @Override
                        public final void accept(Object obj) {
                            ((cw8) obj).t0(readInt28, readInt29, readInt30);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                kv5 a23 = g17.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    c(a23, readInt31, new lb7(this) {
                        public final pb7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(v87 v87Var2, int i5) {
                            byte b = r2;
                            pb7 pb7Var = this.b;
                            switch (b) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    return;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    return;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    return;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    return;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    return;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    return;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                kv5 a24 = g17.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                if (a24 != null) {
                    c(a24, readInt32, new lb7(this) {
                        public final pb7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(v87 v87Var2, int i5) {
                            byte b = r2;
                            pb7 pb7Var = this.b;
                            switch (b) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    return;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    return;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    return;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    return;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    return;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    return;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                kv5 a25 = g17.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                if (a25 != null) {
                    b(a25, readInt33, 2, X(new bb7((byte) 8)));
                    return true;
                }
                break;
            case 3027:
                kv5 a26 = g17.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                Bundle bundle6 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    try {
                        b(a26, readInt34, 13, X(new vw6(new bv8(bundle6.getFloat(bv8.e, 1.0f), bundle6.getFloat(bv8.f, 1.0f)), (byte) 6)));
                        break;
                    } catch (RuntimeException e3) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                kv5 a27 = g17.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a27 != null && readFloat2 > 0.0f) {
                    b(a27, readInt35, 13, X(new kc4(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                kv5 a28 = g17.a(parcel.readStrongBinder());
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a28 != null && bundle7 != null) {
                    b(a28, readInt36, 20, new eb7(new mt6(new mb7() {
                        @Override
                        public final Object i(w97 w97Var4, v87 v87Var2, int i5) {
                            byte b = r2;
                            Bundle bundle8 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle8)));
                                    } catch (RuntimeException e4) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return l9f.b(e4);
                                    }
                                case 1:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle8)));
                                    } catch (RuntimeException e5) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return l9f.b(e5);
                                    }
                                case 2:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle8)));
                                    } catch (RuntimeException e6) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return l9f.b(e6);
                                    }
                                default:
                                    try {
                                        o57 b2 = o57.b(v87Var2.c, bundle8);
                                        w97Var4.t();
                                        w97Var4.t.j0(b2);
                                        return l9f.c(new lra(0));
                                    } catch (RuntimeException e7) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return l9f.b(e7);
                                    }
                            }
                        }
                    }, new bb7((byte) 3), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                kv5 a29 = g17.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                int readInt38 = parcel.readInt();
                final Bundle bundle8 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a29 != null && bundle8 != null && readInt38 >= 0) {
                    b(a29, readInt37, 20, new eb7(new mt6(new mb7() {
                        @Override
                        public final Object i(w97 w97Var4, v87 v87Var2, int i5) {
                            byte b = r2;
                            Bundle bundle82 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle82)));
                                    } catch (RuntimeException e4) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return l9f.b(e4);
                                    }
                                case 1:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle82)));
                                    } catch (RuntimeException e5) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return l9f.b(e5);
                                    }
                                case 2:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle82)));
                                    } catch (RuntimeException e6) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return l9f.b(e6);
                                    }
                                default:
                                    try {
                                        o57 b2 = o57.b(v87Var2.c, bundle82);
                                        w97Var4.t();
                                        w97Var4.t.j0(b2);
                                        return l9f.c(new lra(0));
                                    } catch (RuntimeException e7) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return l9f.b(e7);
                                    }
                            }
                        }
                    }, new xa7(this, readInt38, (byte) 1), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                kv5 a30 = g17.a(parcel.readStrongBinder());
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a30 != null && readStrongBinder3 != null) {
                    b(a30, readInt39, 20, new eb7(new mt6(new mb7() {
                        @Override
                        public final Object i(w97 w97Var4, v87 v87Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        uz5 a31 = f51.a(iBinder);
                                        sz5 p = uz5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle9 = (Bundle) a31.get(i6);
                                            bundle9.getClass();
                                            p.c(g57.a(v87Var2.c, bundle9));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return l9f.b(e4);
                                    }
                                case 1:
                                    try {
                                        uz5 a32 = f51.a(iBinder);
                                        sz5 p2 = uz5.p();
                                        while (i6 < a32.size()) {
                                            Bundle bundle10 = (Bundle) a32.get(i6);
                                            bundle10.getClass();
                                            p2.c(g57.a(v87Var2.c, bundle10));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return l9f.b(e5);
                                    }
                                default:
                                    try {
                                        uz5 a33 = f51.a(iBinder);
                                        sz5 p3 = uz5.p();
                                        while (i6 < a33.size()) {
                                            Bundle bundle11 = (Bundle) a33.get(i6);
                                            bundle11.getClass();
                                            p3.c(g57.a(v87Var2.c, bundle11));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return l9f.b(e6);
                                    }
                            }
                        }
                    }, new bb7((byte) 2), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                kv5 a31 = g17.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                int readInt41 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a31 != null && readStrongBinder4 != null && readInt41 >= 0) {
                    b(a31, readInt40, 20, new eb7(new mt6(new mb7() {
                        @Override
                        public final Object i(w97 w97Var4, v87 v87Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        uz5 a312 = f51.a(iBinder);
                                        sz5 p = uz5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle9 = (Bundle) a312.get(i6);
                                            bundle9.getClass();
                                            p.c(g57.a(v87Var2.c, bundle9));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return l9f.b(e4);
                                    }
                                case 1:
                                    try {
                                        uz5 a32 = f51.a(iBinder);
                                        sz5 p2 = uz5.p();
                                        while (i6 < a32.size()) {
                                            Bundle bundle10 = (Bundle) a32.get(i6);
                                            bundle10.getClass();
                                            p2.c(g57.a(v87Var2.c, bundle10));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return l9f.b(e5);
                                    }
                                default:
                                    try {
                                        uz5 a33 = f51.a(iBinder);
                                        sz5 p3 = uz5.p();
                                        while (i6 < a33.size()) {
                                            Bundle bundle11 = (Bundle) a33.get(i6);
                                            bundle11.getClass();
                                            p3.c(g57.a(v87Var2.c, bundle11));
                                            i6++;
                                        }
                                        return w97Var4.k(v87Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return l9f.b(e6);
                                    }
                            }
                        }
                    }, new xa7(this, readInt41, (byte) 3), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                kv5 a32 = g17.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                final Bundle bundle9 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a32 != null && bundle9 != null) {
                    b(a32, readInt42, 19, new eb7(new mb7() {
                        @Override
                        public final Object i(w97 w97Var4, v87 v87Var2, int i5) {
                            byte b = r2;
                            Bundle bundle82 = bundle9;
                            switch (b) {
                                case 0:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle82)));
                                    } catch (RuntimeException e4) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return l9f.b(e4);
                                    }
                                case 1:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle82)));
                                    } catch (RuntimeException e5) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return l9f.b(e5);
                                    }
                                case 2:
                                    try {
                                        return w97Var4.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle82)));
                                    } catch (RuntimeException e6) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return l9f.b(e6);
                                    }
                                default:
                                    try {
                                        o57 b2 = o57.b(v87Var2.c, bundle82);
                                        w97Var4.t();
                                        w97Var4.t.j0(b2);
                                        return l9f.c(new lra(0));
                                    } catch (RuntimeException e7) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return l9f.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                kv5 a33 = g17.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                if (a33 != null) {
                    c(a33, readInt43, new lb7(this) {
                        public final pb7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(v87 v87Var2, int i5) {
                            byte b = r2;
                            pb7 pb7Var = this.b;
                            switch (b) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    return;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    return;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    return;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    return;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    return;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    return;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                kv5 a34 = g17.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a34 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        w97 w97Var4 = (w97) this.a.get();
                        if (w97Var4 != null && !w97Var4.i()) {
                            final IBinder asBinder = a34.asBinder();
                            R(new Runnable(this) {
                                public final pb7 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    pb7 pb7Var = this.b;
                                    switch (b) {
                                        case 0:
                                            p97 p97Var = pb7Var.b;
                                            p97Var.H0();
                                            v87 Q = p97Var.Q(iBinder);
                                            if (Q != null) {
                                                p97Var.k0(Q);
                                                return;
                                            }
                                            return;
                                        default:
                                            p97 p97Var2 = pb7Var.b;
                                            v87 Q2 = p97Var2.Q(iBinder);
                                            if (Q2 != null) {
                                                p97Var2.D(Q2);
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
                kv5 a35 = g17.a(parcel.readStrongBinder());
                int readInt44 = parcel.readInt();
                if (a35 != null) {
                    b(a35, readInt44, 4, X(new bb7((byte) 7)));
                    return true;
                }
                break;
            case 3037:
                kv5 a36 = g17.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                int readInt46 = parcel.readInt();
                if (a36 != null && readInt46 >= 0) {
                    b(a36, readInt45, 10, new vw6(new xa7(this, readInt46, (byte) 0), (byte) 7));
                    return true;
                }
                break;
            case 3038:
                kv5 a37 = g17.a(parcel.readStrongBinder());
                int readInt47 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a37 != null) {
                    b(a37, readInt47, 5, X(new a60((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                kv5 a38 = g17.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                int readInt49 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a38 != null && readInt49 >= 0) {
                    b(a38, readInt48, 10, new vw6(new gg(this, readInt49, readLong4, (byte) 4), (byte) 7));
                    return true;
                }
                break;
            case 3040:
                kv5 a39 = g17.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    c(a39, readInt50, new lb7(this) {
                        public final pb7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(v87 v87Var2, int i5) {
                            byte b = r2;
                            pb7 pb7Var = this.b;
                            switch (b) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    return;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    return;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    return;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    return;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    return;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    return;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                kv5 a40 = g17.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    c(a40, readInt51, new lb7(this) {
                        public final pb7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(v87 v87Var2, int i5) {
                            byte b = r2;
                            pb7 pb7Var = this.b;
                            switch (b) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    return;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    return;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    return;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    return;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    return;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    return;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                kv5 a41 = g17.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                if (a41 != null) {
                    b(a41, readInt52, 6, X(new nn6((byte) 28)));
                    return true;
                }
                break;
            case 3043:
                kv5 a42 = g17.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a42 != null) {
                    b(a42, readInt53, 8, X(new nn6((byte) 25)));
                    return true;
                }
                break;
            case 3044:
                kv5 a43 = g17.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                Surface surface = (Surface) ebf.a(parcel, Surface.CREATOR);
                if (a43 != null) {
                    b(a43, readInt54, 27, X(new mt6(this, surface, (byte) 5)));
                    return true;
                }
                break;
            case 3045:
                kv5 a44 = g17.a(parcel.readStrongBinder());
                if (a44 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        w97 w97Var5 = (w97) this.a.get();
                        if (w97Var5 != null && !w97Var5.i()) {
                            final IBinder asBinder2 = a44.asBinder();
                            R(new Runnable(this) {
                                public final pb7 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    pb7 pb7Var = this.b;
                                    switch (b) {
                                        case 0:
                                            p97 p97Var = pb7Var.b;
                                            p97Var.H0();
                                            v87 Q = p97Var.Q(iBinder);
                                            if (Q != null) {
                                                p97Var.k0(Q);
                                                return;
                                            }
                                            return;
                                        default:
                                            p97 p97Var2 = pb7Var.b;
                                            v87 Q2 = p97Var2.Q(iBinder);
                                            if (Q2 != null) {
                                                p97Var2.D(Q2);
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
                kv5 a45 = g17.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                if (a45 != null) {
                    c(a45, readInt55, new lb7(this) {
                        public final pb7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(v87 v87Var2, int i5) {
                            byte b = r2;
                            pb7 pb7Var = this.b;
                            switch (b) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    return;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    return;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    return;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    return;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    return;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    return;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                kv5 a46 = g17.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                if (a46 != null) {
                    c(a46, readInt56, new lb7(this) {
                        public final pb7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(v87 v87Var2, int i5) {
                            byte b = r2;
                            pb7 pb7Var = this.b;
                            switch (b) {
                                case 0:
                                    pb7Var.S(v87Var2, i5, 11, pb7.X(new bb7((byte) 13)));
                                    return;
                                case 1:
                                    pb7Var.Q(v87Var2, i5);
                                    return;
                                case 2:
                                    pb7Var.S(v87Var2, i5, 3, pb7.X(new bb7((byte) 18)));
                                    return;
                                case 3:
                                    pb7Var.S(v87Var2, i5, 12, pb7.X(new bb7((byte) 16)));
                                    return;
                                case 4:
                                    pb7Var.S(v87Var2, i5, 1, pb7.X(new bb7((byte) 12)));
                                    return;
                                case 5:
                                    pb7Var.S(v87Var2, i5, 9, pb7.X(new bb7((byte) 17)));
                                    return;
                                default:
                                    pb7Var.S(v87Var2, i5, 7, pb7.X(new bb7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                kv5 a47 = g17.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle10 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle10 != null) {
                    try {
                        b(a47, readInt57, 29, X(new mt6(this, wkc.b(bundle10), (byte) 4)));
                        break;
                    } catch (RuntimeException e4) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                kv5 a48 = g17.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle11 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a48 != null && readString != null && bundle11 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        v0e.g("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a48, readInt58, null, 40010, new eb7(new bb7((byte) 0, ti9.a(bundle11), readString), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            v0e.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                kv5 a49 = g17.a(parcel.readStrongBinder());
                int readInt59 = parcel.readInt();
                Bundle bundle12 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a49 != null && bundle12 != null) {
                    try {
                        d(a49, readInt59, null, 40010, new eb7(new bb7(ti9.a(bundle12), (byte) 19), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                kv5 a50 = g17.a(parcel.readStrongBinder());
                int readInt60 = parcel.readInt();
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a50 != null && readInt61 >= 0) {
                    b(a50, readInt60, 33, X(new ln0(readInt61, readInt62, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                kv5 a51 = g17.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt63, 34, X(new ue(readInt64, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                kv5 a52 = g17.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                int readInt66 = parcel.readInt();
                if (a52 != null) {
                    b(a52, readInt65, 34, X(new ue(readInt66, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                kv5 a53 = g17.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    z4 = true;
                }
                final int readInt68 = parcel.readInt();
                if (a53 != null) {
                    b(a53, readInt67, 34, X(new kx2() {
                        @Override
                        public final void accept(Object obj) {
                            ((cw8) obj).G(readInt68, z4);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                kv5 a54 = g17.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                final Bundle bundle13 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (a54 != null && bundle13 != null && readInt70 >= 0) {
                    b(a54, readInt69, 20, new eb7(new mt6(new mb7() {
                        @Override
                        public final Object i(w97 w97Var42, v87 v87Var2, int i5) {
                            byte b = r2;
                            Bundle bundle82 = bundle13;
                            switch (b) {
                                case 0:
                                    try {
                                        return w97Var42.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle82)));
                                    } catch (RuntimeException e42) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return l9f.b(e42);
                                    }
                                case 1:
                                    try {
                                        return w97Var42.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle82)));
                                    } catch (RuntimeException e52) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return l9f.b(e52);
                                    }
                                case 2:
                                    try {
                                        return w97Var42.k(v87Var2, uz5.u(g57.a(v87Var2.c, bundle82)));
                                    } catch (RuntimeException e62) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return l9f.b(e62);
                                    }
                                default:
                                    try {
                                        o57 b2 = o57.b(v87Var2.c, bundle82);
                                        w97Var42.t();
                                        w97Var42.t.j0(b2);
                                        return l9f.c(new lra(0));
                                    } catch (RuntimeException e7) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return l9f.b(e7);
                                    }
                            }
                        }
                    }, new xa7(this, readInt70, (byte) 2), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                kv5 a55 = g17.a(parcel.readStrongBinder());
                int readInt71 = parcel.readInt();
                int readInt72 = parcel.readInt();
                int readInt73 = parcel.readInt();
                final IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (a55 != null && readStrongBinder5 != null && readInt72 >= 0 && readInt73 >= readInt72) {
                    b(a55, readInt71, 20, new eb7(new mt6(new mb7() {
                        @Override
                        public final Object i(w97 w97Var42, v87 v87Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder5;
                            switch (b) {
                                case 0:
                                    try {
                                        uz5 a312 = f51.a(iBinder);
                                        sz5 p = uz5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle92 = (Bundle) a312.get(i6);
                                            bundle92.getClass();
                                            p.c(g57.a(v87Var2.c, bundle92));
                                            i6++;
                                        }
                                        return w97Var42.k(v87Var2, p.g());
                                    } catch (RuntimeException e42) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return l9f.b(e42);
                                    }
                                case 1:
                                    try {
                                        uz5 a322 = f51.a(iBinder);
                                        sz5 p2 = uz5.p();
                                        while (i6 < a322.size()) {
                                            Bundle bundle102 = (Bundle) a322.get(i6);
                                            bundle102.getClass();
                                            p2.c(g57.a(v87Var2.c, bundle102));
                                            i6++;
                                        }
                                        return w97Var42.k(v87Var2, p2.g());
                                    } catch (RuntimeException e52) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return l9f.b(e52);
                                    }
                                default:
                                    try {
                                        uz5 a332 = f51.a(iBinder);
                                        sz5 p3 = uz5.p();
                                        while (i6 < a332.size()) {
                                            Bundle bundle112 = (Bundle) a332.get(i6);
                                            bundle112.getClass();
                                            p3.c(g57.a(v87Var2.c, bundle112));
                                            i6++;
                                        }
                                        return w97Var42.k(v87Var2, p3.g());
                                    } catch (RuntimeException e62) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return l9f.b(e62);
                                    }
                            }
                        }
                    }, new ua7(this, readInt72, readInt73), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                kv5 a56 = g17.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                Bundle bundle14 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                if (parcel.readInt() != 0) {
                    z3 = true;
                }
                if (a56 != null && bundle14 != null) {
                    try {
                        b(a56, readInt74, 35, X(new t61((byte) 10, e10.a(bundle14), z3)));
                        break;
                    } catch (RuntimeException e7) {
                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                kv5 a57 = g17.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                if (a57 != null) {
                    b(a57, readInt75, 24, X(new nn6((byte) 24)));
                    return true;
                }
                break;
            case 3059:
                kv5 a58 = g17.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 24, X(new bb7((byte) 5)));
                    return true;
                }
                break;
            case 3060:
                kv5 a59 = g17.a(parcel.readStrongBinder());
                int readInt77 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle15 = (Bundle) ebf.a(parcel, creator2);
                Bundle bundle16 = (Bundle) ebf.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    kv5Var = a59;
                    bundle = bundle15;
                    z = true;
                } else {
                    kv5Var = a59;
                    bundle = bundle15;
                    z = false;
                }
                P(kv5Var, readInt77, bundle, bundle16, z);
                return true;
            case 3061:
                kv5 a60 = g17.a(parcel.readStrongBinder());
                int readInt78 = parcel.readInt();
                Surface surface2 = (Surface) ebf.a(parcel, Surface.CREATOR);
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                if (a60 != null) {
                    b(a60, readInt78, 27, X(new d11(this, surface2, readInt79, readInt80)));
                    return true;
                }
                break;
            case 3062:
                kv5 a61 = g17.a(parcel.readStrongBinder());
                int readInt81 = parcel.readInt();
                int readInt82 = parcel.readInt();
                int readInt83 = parcel.readInt();
                if (a61 != null) {
                    b(a61, readInt81, 27, X(new ua7(this, readInt82, readInt83)));
                    return true;
                }
                break;
            default:
                i57 i57Var = null;
                switch (i) {
                    case 4001:
                        kv5 a62 = g17.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        Bundle bundle17 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (bundle17 != null) {
                                try {
                                    i57Var = i57.a(bundle17);
                                } catch (RuntimeException e8) {
                                    v0e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a62, readInt84, null, 50000, new eb7(new bb7(i57Var, (byte) 6), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        kv5 a63 = g17.a(parcel.readStrongBinder());
                        int readInt85 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                v0e.g("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a63, readInt85, null, 50004, new eb7(new nn6(readString2, (byte) 29), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        kv5 a64 = g17.a(parcel.readStrongBinder());
                        int readInt86 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt87 = parcel.readInt();
                        int readInt88 = parcel.readInt();
                        Bundle bundle18 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                v0e.g("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt87 < 0) {
                                v0e.g("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt88 < 1) {
                                v0e.g("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        i57Var = i57.a(bundle18);
                                    } catch (RuntimeException e9) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a64, readInt86, null, 50003, new eb7(new nn6(readString3, readInt87, readInt88, i57Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        kv5 a65 = g17.a(parcel.readStrongBinder());
                        int readInt89 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle19 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                v0e.g("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        i57Var = i57.a(bundle19);
                                    } catch (RuntimeException e10) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a65, readInt89, null, 50005, new eb7(new bb7((byte) 11, i57Var, readString4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        kv5 a66 = g17.a(parcel.readStrongBinder());
                        int readInt90 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt91 = parcel.readInt();
                        int readInt92 = parcel.readInt();
                        Bundle bundle20 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                v0e.g("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt91 < 0) {
                                v0e.g("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt92 < 1) {
                                v0e.g("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        i57Var = i57.a(bundle20);
                                    } catch (RuntimeException e11) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a66, readInt90, null, 50006, new eb7(new bb7(readString5, readInt91, readInt92, i57Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        kv5 a67 = g17.a(parcel.readStrongBinder());
                        int readInt93 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle21 = (Bundle) ebf.a(parcel, Bundle.CREATOR);
                        if (a67 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                v0e.g("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle21 != null) {
                                    try {
                                        i57Var = i57.a(bundle21);
                                    } catch (RuntimeException e12) {
                                        v0e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a67, readInt93, null, 50001, new eb7(new bb7((byte) 9, i57Var, readString6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        kv5 a68 = g17.a(parcel.readStrongBinder());
                        int readInt94 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a68 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                v0e.g("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a68, readInt94, null, 50002, new eb7(new nn6(readString7, (byte) 22), (byte) 0));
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

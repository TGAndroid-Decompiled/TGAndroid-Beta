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
public final class i37 extends Binder implements IInterface {
    public final WeakReference a;
    public final oh2 b;
    public final CopyOnWriteArraySet c;
    public vd9 d;
    public be9 e;
    public int f;
    public nr5 i;
    public nr5 j;
    public int k;
    public zye l;
    public h37 m;
    public g37 n;

    public i37(n17 n17Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(n17Var);
        this.b = new oh2(n17Var);
        this.c = new CopyOnWriteArraySet();
        vd9 vd9Var = vd9.r;
        this.d = vd9Var;
        this.e = be9.h;
        this.i = vd9Var;
        this.j = vd9Var;
        this.k = 0;
    }

    public static void W(n17 n17Var, l07 l07Var, int i, yda ydaVar) {
        try {
            k07 k07Var = l07Var.e;
            k07Var.getClass();
            k07Var.j(i, ydaVar);
            n17Var.c.a(true, true);
        } catch (RemoteException e) {
            log.h("MediaSessionStub", "Failed to send result to controller " + l07Var, e);
        }
    }

    public static q56 X(zt2 zt2Var) {
        return new q56(new q56(zt2Var, (byte) 15), (byte) 14);
    }

    public static ib6 e(n17 n17Var, l07 l07Var, int i, f37 f37Var, zt2 zt2Var) {
        if (n17Var.i()) {
            return lr5.b;
        }
        ib6 ib6Var = (ib6) f37Var.m(n17Var, l07Var, i);
        ?? obj = new Object();
        ib6Var.b(new h17(n17Var, obj, zt2Var, ib6Var, (byte) 4), mq3.a);
        return obj;
    }

    public final void P(pn5 pn5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        zca zcaVar;
        Bundle p = pjf.p(bundle2);
        if (pn5Var != null && bundle != null && p != null) {
            try {
                int i2 = bundle.getInt(zca.h, 0);
                if (i2 != 0) {
                    zcaVar = new zca(i2);
                } else {
                    String string = bundle.getString(zca.i);
                    string.getClass();
                    Bundle p2 = pjf.p(bundle.getBundle(zca.j));
                    if (p2 == null) {
                        p2 = Bundle.EMPTY;
                    }
                    zcaVar = new zca(string, p2);
                }
                if (kn2.i(zcaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        n17 n17Var = (n17) this.a.get();
                        if (n17Var != null && !n17Var.i()) {
                            R(new rg(this, pn5Var.asBinder(), zcaVar, n17Var, i, pn5Var, (byte) 7));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(pn5Var, i, zcaVar, 0, new x27(new qf6(z, zcaVar, p), (byte) 1));
            } catch (RuntimeException e) {
                log.h("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(l07 l07Var, int i) {
        S(l07Var, i, 1, X(new jk6(this, l07Var, (byte) 10)));
    }

    public final void R(Runnable runnable) {
        n17 n17Var = (n17) this.a.get();
        if (n17Var != null) {
            pjf.c0(n17Var.l, runnable);
        }
    }

    public final void S(final l07 l07Var, final int i, int i2, final f37 f37Var) {
        boolean z;
        WeakReference weakReference = this.a;
        n17 n17Var = (n17) weakReference.get();
        if (n17Var != null) {
            if (Looper.myLooper() == n17Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
        }
        final n17 n17Var2 = (n17) weakReference.get();
        if (n17Var2 != null && !n17Var2.i()) {
            oh2 oh2Var = this.b;
            if (oh2Var.B(l07Var)) {
                if (!oh2Var.C(l07Var, i2)) {
                    W(n17Var2, l07Var, i, new yda(-4));
                    return;
                }
                fk7 fk7Var = n17Var2.e;
                n17Var2.q(l07Var);
                fk7Var.getClass();
                if (i2 == 27) {
                    f37Var.m(n17Var2, l07Var, i);
                    oh2Var.g(l07Var, i2, new Object());
                    return;
                }
                oh2Var.g(l07Var, i2, new dt2() {
                    @Override
                    public final ib6 run() {
                        return (ib6) f37.this.m(n17Var2, l07Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        oh2 oh2Var = this.b;
        ((WeakReference) oh2Var.d).clear();
        vr5 t = oh2Var.t();
        int size = t.size();
        int i = 0;
        while (i < size) {
            Object obj = t.get(i);
            i++;
            l07 l07Var = (l07) obj;
            oh2Var.I(l07Var);
            k07 k07Var = l07Var.e;
            if (k07Var != null) {
                k07Var.g();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            k07 k07Var2 = ((l07) it.next()).e;
            if (k07Var2 != null) {
                k07Var2.g();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(ml8 ml8Var, HashMap hashMap) {
        String str;
        Object obj = ml8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(ml8 ml8Var, HashMap hashMap) {
        String str;
        Object obj = ml8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(pn5 pn5Var, int i, Bundle bundle, boolean z) {
        if (pn5Var != null && bundle != null) {
            b(pn5Var, i, 31, new x27(new jk6(new y51(bundle, z, (byte) 9), new u27((byte) 15), (byte) 8), (byte) 1));
        }
    }

    public final void Z(pn5 pn5Var, int i, IBinder iBinder, boolean z) {
        if (pn5Var != null && iBinder != null) {
            b(pn5Var, i, 20, new x27(new jk6(new y51(iBinder, z, (byte) 11), new u27((byte) 15), (byte) 8), (byte) 1));
        }
    }

    public final ml8 a(ml8 ml8Var) {
        Object obj;
        Object obj2 = ml8Var.a;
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
        int i = ml8Var.b;
        Object obj3 = obj;
        ww6 ww6Var = ml8Var.c;
        Object obj4 = ml8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new ml8(obj2, i, ww6Var, obj3, ml8Var.e, ml8Var.f, ml8Var.g, ml8Var.h, ml8Var.i);
    }

    public final ul8 a0(ul8 ul8Var) {
        h37 h37Var;
        r8f r8fVar;
        boolean z;
        zye zyeVar = ul8Var.j;
        ml8 ml8Var = ul8Var.d;
        ml8 ml8Var2 = ul8Var.e;
        vda vdaVar = ul8Var.c;
        if (zyeVar.p()) {
            return ul8Var;
        }
        if (!Objects.equals(this.l, zyeVar) || (h37Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            yye yyeVar = new yye();
            for (int i = 0; i < zyeVar.o(); i++) {
                zyeVar.n(i, yyeVar);
                Object obj = yyeVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(yyeVar.a);
                    Object obj2 = yyeVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = pjf.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            wye wyeVar = new wye();
            for (int i3 = 0; i3 < zyeVar.h(); i3++) {
                zyeVar.f(i3, wyeVar, true);
                Object obj3 = wyeVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(wyeVar.b);
                    Object obj4 = wyeVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = pjf.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = wyeVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(wyeVar.a);
                    Object obj6 = wyeVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = pjf.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(vdaVar.a, hashMap);
            V(ml8Var, hashMap);
            V(ml8Var2, hashMap);
            U(vdaVar.a, hashMap2);
            U(ml8Var, hashMap2);
            U(ml8Var2, hashMap2);
            this.i = nr5.j(hashMap);
            this.j = nr5.j(hashMap2);
            this.l = zyeVar;
            h37Var = new h37(zyeVar, this.i, this.j);
            this.m = h37Var;
        }
        vda vdaVar2 = new vda(a(vdaVar.a), vdaVar.b, vdaVar.c, vdaVar.d, vdaVar.e, vdaVar.f, vdaVar.g, vdaVar.h, vdaVar.i, vdaVar.j);
        ml8 a = a(ml8Var);
        ml8 a2 = a(ml8Var2);
        n74 n74Var = ul8Var.a;
        int i6 = ul8Var.b;
        int i7 = ul8Var.f;
        xk8 xk8Var = ul8Var.g;
        int i8 = ul8Var.h;
        boolean z2 = ul8Var.i;
        int i9 = ul8Var.k;
        dpf dpfVar = ul8Var.l;
        ex6 ex6Var = ul8Var.m;
        float f = ul8Var.n;
        float f2 = ul8Var.o;
        int i10 = ul8Var.p;
        i10 i10Var = ul8Var.q;
        w43 w43Var = ul8Var.r;
        qg3 qg3Var = ul8Var.s;
        int i11 = ul8Var.t;
        boolean z3 = ul8Var.u;
        boolean z4 = ul8Var.v;
        int i12 = ul8Var.w;
        boolean z5 = ul8Var.x;
        boolean z6 = ul8Var.y;
        int i13 = ul8Var.z;
        int i14 = ul8Var.A;
        ex6 ex6Var2 = ul8Var.B;
        long j = ul8Var.C;
        long j2 = ul8Var.D;
        long j3 = ul8Var.E;
        t8f t8fVar = ul8Var.F;
        r8f r8fVar2 = ul8Var.G;
        if (!h37Var.p()) {
            r8fVar = r8fVar2;
            if (vdaVar2.a.b >= h37Var.e.o()) {
                z = false;
                a7i.q(z);
                return new ul8(n74Var, i6, vdaVar2, a, a2, i7, xk8Var, i8, z2, dpfVar, h37Var, i9, ex6Var, f, f2, i10Var, i10, w43Var, qg3Var, i11, z3, z4, i12, i13, i14, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
            }
        } else {
            r8fVar = r8fVar2;
        }
        z = true;
        a7i.q(z);
        return new ul8(n74Var, i6, vdaVar2, a, a2, i7, xk8Var, i8, z2, dpfVar, h37Var, i9, ex6Var, f, f2, i10Var, i10, w43Var, qg3Var, i11, z3, z4, i12, i13, i14, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
    }

    public final void b(pn5 pn5Var, int i, int i2, f37 f37Var) {
        c(pn5Var, i, new w74(this, i2, f37Var));
    }

    public final ul8 b0(ul8 ul8Var) {
        vr5 vr5Var = ul8Var.F.a;
        ?? yqVar = new yq(4, (byte) 6);
        yq yqVar2 = new yq(4, (byte) 6);
        for (int i = 0; i < vr5Var.size(); i++) {
            i8f i8fVar = ((s8f) vr5Var.get(i)).b;
            String str = i8fVar.b;
            String str2 = (String) this.d.get(i8fVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = pjf.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            yqVar.J(i8fVar, str2);
            yqVar2.y(str, str2);
        }
        this.d = yqVar.H();
        this.e = yqVar2.e(false);
        tr5 p = vr5.p();
        for (int i3 = 0; i3 < vr5Var.size(); i3++) {
            s8f s8fVar = (s8f) vr5Var.get(i3);
            p.c(new s8f(c0(s8fVar.b), s8fVar.c, s8fVar.d, s8fVar.e));
        }
        ul8 a = ul8Var.a(new t8f(p.g()));
        r8f r8fVar = a.G;
        if (r8fVar.H.isEmpty()) {
            return a;
        }
        q8f c = r8fVar.a().c();
        vgf n = r8fVar.H.values().n();
        while (n.hasNext()) {
            o8f o8fVar = (o8f) n.next();
            c.a(new o8f(c0(o8fVar.a), o8fVar.b));
        }
        return a.d(c.b());
    }

    public final void c(pn5 pn5Var, int i, e37 e37Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            n17 n17Var = (n17) this.a.get();
            if (n17Var != null && !n17Var.i()) {
                R(new l76(this, pn5Var.asBinder(), e37Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final i8f c0(i8f i8fVar) {
        String str;
        String str2 = (String) this.d.get(i8fVar);
        if (str2 == null) {
            str2 = i8fVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = i8fVar.a;
            qq4[] qq4VarArr = i8fVar.d;
            if (i < i2) {
                if (qq4VarArr[i].n != null) {
                    qq4[] qq4VarArr2 = new qq4[i2];
                    for (int i3 = 0; i3 < i8fVar.a; i3++) {
                        qq4 qq4Var = qq4VarArr[i3];
                        String str3 = qq4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            pq4 a = qq4Var.a();
                            a.m = str;
                            qq4VarArr2[i3] = new qq4(a);
                        } else {
                            qq4VarArr2[i3] = qq4Var;
                        }
                    }
                    return new i8f(str2, qq4VarArr2);
                }
                i++;
            } else {
                return new i8f(str2, qq4VarArr);
            }
        }
    }

    public final void d(pn5 pn5Var, final int i, final zca zcaVar, final int i2, final f37 f37Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final n17 n17Var = (n17) this.a.get();
            if (n17Var != null && !n17Var.i()) {
                final IBinder asBinder = pn5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        oh2 oh2Var = i37.this.b;
                        l07 u = oh2Var.u(asBinder);
                        if (u == null || !oh2Var.B(u)) {
                            return;
                        }
                        zca zcaVar2 = zcaVar;
                        n17 n17Var2 = n17Var;
                        int i3 = i;
                        if (zcaVar2 != null) {
                            if (!oh2Var.E(u, zcaVar2)) {
                                i37.W(n17Var2, u, i3, new yda(-4));
                                return;
                            }
                        } else if (!oh2Var.D(u, i2)) {
                            i37.W(n17Var2, u, i3, new yda(-4));
                            return;
                        }
                        f37Var.m(n17Var2, u, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(l07 l07Var, yl8 yl8Var, int i) {
        if (yl8Var.m0(17)) {
            oh2 oh2Var = this.b;
            if (!oh2Var.C(l07Var, 17) && oh2Var.C(l07Var, 16)) {
                return yl8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        pn5 pn5Var;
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
                pn5 a = vs6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new rc(readFloat, (byte) 4)));
                    break;
                }
                break;
            case 3003:
                pn5 a2 = vs6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new zf(readInt3, (byte) 10)));
                    return true;
                }
                break;
            case 3004:
                pn5 a3 = vs6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new qf6((byte) 27)));
                    return true;
                }
                break;
            case 3005:
                pn5 a4 = vs6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new u27((byte) 1)));
                    return true;
                }
                break;
            case 3006:
                pn5 a5 = vs6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    z2 = true;
                }
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new v74((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(vs6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) pzh.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                pn5 a6 = vs6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new x27(new jk6(new g02(bundle2, readLong, (byte) 10), new u27((byte) 15), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                pn5 a7 = vs6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                Bundle bundle3 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (parcel.readInt() != 0) {
                    z8 = true;
                }
                Y(a7, readInt8, bundle3, z8);
                return true;
            case 3010:
                Z(vs6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                pn5 a8 = vs6.a(parcel.readStrongBinder());
                int readInt9 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (parcel.readInt() != 0) {
                    z7 = true;
                }
                Z(a8, readInt9, readStrongBinder, z7);
                return true;
            case 3012:
                pn5 a9 = vs6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                int readInt11 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a9 != null && readStrongBinder2 != null && (readInt11 == -1 || readInt11 >= 0)) {
                    b(a9, readInt10, 20, new x27(new jk6(new eh(readStrongBinder2, readInt11, readLong2, (byte) 5), new u27((byte) 15), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                pn5 a10 = vs6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    z6 = true;
                }
                if (a10 != null) {
                    b(a10, readInt12, 1, X(new v74((byte) 3, z6)));
                    return true;
                }
                break;
            case 3014:
                pn5 a11 = vs6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                Bundle bundle4 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a11 != null && bundle4 != null) {
                    try {
                        yda a12 = yda.a(bundle4);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            n17 n17Var = (n17) this.a.get();
                            if (n17Var != null && !n17Var.i()) {
                                R(new l76(this, a11.asBinder(), readInt13, a12, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                pn5 a13 = vs6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle5 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                n17 n17Var2 = (n17) weakReference.get();
                if (a13 != null && bundle5 != null && n17Var2 != null) {
                    try {
                        Context context = n17Var2.f;
                        ft2 a14 = ft2.a(bundle5);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a14.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            log.g("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            a9i.a(a13);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a14.d;
                        }
                        try {
                            h27 h27Var = new h27(str, callingPid, callingUid);
                            boolean j0 = tq9.i0(context).j0(h27Var);
                            int i3 = a14.a;
                            int i4 = a14.b;
                            l07 l07Var = new l07(h27Var, i3, i4, j0, new b37(a13, i4), a14.e);
                            n17 n17Var3 = (n17) weakReference.get();
                            if (n17Var3 != null && !n17Var3.i()) {
                                this.c.add(l07Var);
                                pjf.c0(n17Var3.l, new h17(this, n17Var3, l07Var, a13));
                            } else {
                                a9i.a(a13);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    a9i.a(a13);
                    break;
                }
                break;
            case 3016:
                pn5 a15 = vs6.a(parcel.readStrongBinder());
                int readInt14 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a15, readInt14, (Bundle) pzh.a(parcel, creator), (Bundle) pzh.a(parcel, creator), false);
                return true;
            case 3017:
                pn5 a16 = vs6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                int readInt16 = parcel.readInt();
                if (a16 != null && (readInt16 == 2 || readInt16 == 0 || readInt16 == 1)) {
                    b(a16, readInt15, 15, X(new zf(readInt16, (byte) 9)));
                    return true;
                }
                break;
            case 3018:
                pn5 a17 = vs6.a(parcel.readStrongBinder());
                int readInt17 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    z5 = true;
                }
                if (a17 != null) {
                    b(a17, readInt17, 14, X(new v74((byte) 5, z5)));
                    return true;
                }
                break;
            case 3019:
                pn5 a18 = vs6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                if (a18 != null && readInt19 >= 0) {
                    b(a18, readInt18, 20, new q56(new q27(this, readInt19, (byte) 4), (byte) 14));
                    return true;
                }
                break;
            case 3020:
                pn5 a19 = vs6.a(parcel.readStrongBinder());
                int readInt20 = parcel.readInt();
                int readInt21 = parcel.readInt();
                int readInt22 = parcel.readInt();
                if (a19 != null && readInt21 >= 0 && readInt22 >= readInt21) {
                    b(a19, readInt20, 20, new q56(new n27(this, readInt21, readInt22), (byte) 14));
                    return true;
                }
                break;
            case 3021:
                pn5 a20 = vs6.a(parcel.readStrongBinder());
                int readInt23 = parcel.readInt();
                if (a20 != null) {
                    b(a20, readInt23, 20, X(new u27((byte) 10)));
                    return true;
                }
                break;
            case 3022:
                pn5 a21 = vs6.a(parcel.readStrongBinder());
                int readInt24 = parcel.readInt();
                int readInt25 = parcel.readInt();
                int readInt26 = parcel.readInt();
                if (a21 != null && readInt25 >= 0 && readInt26 >= 0) {
                    b(a21, readInt24, 20, X(new fn0(readInt25, readInt26, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                pn5 a22 = vs6.a(parcel.readStrongBinder());
                int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                final int readInt29 = parcel.readInt();
                final int readInt30 = parcel.readInt();
                if (a22 != null && readInt28 >= 0 && readInt29 >= readInt28 && readInt30 >= 0) {
                    b(a22, readInt27, 20, X(new zt2() {
                        @Override
                        public final void accept(Object obj) {
                            ((yl8) obj).t0(readInt28, readInt29, readInt30);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                pn5 a23 = vs6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    c(a23, readInt31, new e37(this) {
                        public final i37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l07 l07Var2, int i5) {
                            byte b = r2;
                            i37 i37Var = this.b;
                            switch (b) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    return;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    return;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    return;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    return;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    return;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    return;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                pn5 a24 = vs6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                if (a24 != null) {
                    c(a24, readInt32, new e37(this) {
                        public final i37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l07 l07Var2, int i5) {
                            byte b = r2;
                            i37 i37Var = this.b;
                            switch (b) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    return;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    return;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    return;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    return;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    return;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    return;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                pn5 a25 = vs6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                if (a25 != null) {
                    b(a25, readInt33, 2, X(new u27((byte) 8)));
                    return true;
                }
                break;
            case 3027:
                pn5 a26 = vs6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                Bundle bundle6 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    try {
                        b(a26, readInt34, 13, X(new q56(new xk8(bundle6.getFloat(xk8.e, 1.0f), bundle6.getFloat(xk8.f, 1.0f)), (byte) 13)));
                        break;
                    } catch (RuntimeException e3) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                pn5 a27 = vs6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a27 != null && readFloat2 > 0.0f) {
                    b(a27, readInt35, 13, X(new rc(readFloat2, (byte) 3)));
                    return true;
                }
                break;
            case 3029:
                pn5 a28 = vs6.a(parcel.readStrongBinder());
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a28 != null && bundle7 != null) {
                    b(a28, readInt36, 20, new x27(new jk6(new f37() {
                        @Override
                        public final Object m(n17 n17Var4, l07 l07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle8 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle8)));
                                    } catch (RuntimeException e4) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return hyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle8)));
                                    } catch (RuntimeException e5) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return hyh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle8)));
                                    } catch (RuntimeException e6) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return hyh.b(e6);
                                    }
                                default:
                                    try {
                                        ex6 b2 = ex6.b(l07Var2.c, bundle8);
                                        n17Var4.t();
                                        n17Var4.t.j0(b2);
                                        return hyh.c(new yda(0));
                                    } catch (RuntimeException e7) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return hyh.b(e7);
                                    }
                            }
                        }
                    }, new u27((byte) 3), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                pn5 a29 = vs6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                int readInt38 = parcel.readInt();
                final Bundle bundle8 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a29 != null && bundle8 != null && readInt38 >= 0) {
                    b(a29, readInt37, 20, new x27(new jk6(new f37() {
                        @Override
                        public final Object m(n17 n17Var4, l07 l07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle82 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle82)));
                                    } catch (RuntimeException e4) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return hyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle82)));
                                    } catch (RuntimeException e5) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return hyh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle82)));
                                    } catch (RuntimeException e6) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return hyh.b(e6);
                                    }
                                default:
                                    try {
                                        ex6 b2 = ex6.b(l07Var2.c, bundle82);
                                        n17Var4.t();
                                        n17Var4.t.j0(b2);
                                        return hyh.c(new yda(0));
                                    } catch (RuntimeException e7) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return hyh.b(e7);
                                    }
                            }
                        }
                    }, new q27(this, readInt38, (byte) 1), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                pn5 a30 = vs6.a(parcel.readStrongBinder());
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a30 != null && readStrongBinder3 != null) {
                    b(a30, readInt39, 20, new x27(new jk6(new f37() {
                        @Override
                        public final Object m(n17 n17Var4, l07 l07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        vr5 a31 = l41.a(iBinder);
                                        tr5 p = vr5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle9 = (Bundle) a31.get(i6);
                                            bundle9.getClass();
                                            p.c(ww6.a(l07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return hyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        vr5 a32 = l41.a(iBinder);
                                        tr5 p2 = vr5.p();
                                        while (i6 < a32.size()) {
                                            Bundle bundle10 = (Bundle) a32.get(i6);
                                            bundle10.getClass();
                                            p2.c(ww6.a(l07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return hyh.b(e5);
                                    }
                                default:
                                    try {
                                        vr5 a33 = l41.a(iBinder);
                                        tr5 p3 = vr5.p();
                                        while (i6 < a33.size()) {
                                            Bundle bundle11 = (Bundle) a33.get(i6);
                                            bundle11.getClass();
                                            p3.c(ww6.a(l07Var2.c, bundle11));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return hyh.b(e6);
                                    }
                            }
                        }
                    }, new u27((byte) 2), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                pn5 a31 = vs6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                int readInt41 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a31 != null && readStrongBinder4 != null && readInt41 >= 0) {
                    b(a31, readInt40, 20, new x27(new jk6(new f37() {
                        @Override
                        public final Object m(n17 n17Var4, l07 l07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        vr5 a312 = l41.a(iBinder);
                                        tr5 p = vr5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle9 = (Bundle) a312.get(i6);
                                            bundle9.getClass();
                                            p.c(ww6.a(l07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return hyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        vr5 a32 = l41.a(iBinder);
                                        tr5 p2 = vr5.p();
                                        while (i6 < a32.size()) {
                                            Bundle bundle10 = (Bundle) a32.get(i6);
                                            bundle10.getClass();
                                            p2.c(ww6.a(l07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return hyh.b(e5);
                                    }
                                default:
                                    try {
                                        vr5 a33 = l41.a(iBinder);
                                        tr5 p3 = vr5.p();
                                        while (i6 < a33.size()) {
                                            Bundle bundle11 = (Bundle) a33.get(i6);
                                            bundle11.getClass();
                                            p3.c(ww6.a(l07Var2.c, bundle11));
                                            i6++;
                                        }
                                        return n17Var4.k(l07Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return hyh.b(e6);
                                    }
                            }
                        }
                    }, new q27(this, readInt41, (byte) 3), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                pn5 a32 = vs6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                final Bundle bundle9 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a32 != null && bundle9 != null) {
                    b(a32, readInt42, 19, new x27(new f37() {
                        @Override
                        public final Object m(n17 n17Var4, l07 l07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle82 = bundle9;
                            switch (b) {
                                case 0:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle82)));
                                    } catch (RuntimeException e4) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return hyh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle82)));
                                    } catch (RuntimeException e5) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return hyh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return n17Var4.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle82)));
                                    } catch (RuntimeException e6) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return hyh.b(e6);
                                    }
                                default:
                                    try {
                                        ex6 b2 = ex6.b(l07Var2.c, bundle82);
                                        n17Var4.t();
                                        n17Var4.t.j0(b2);
                                        return hyh.c(new yda(0));
                                    } catch (RuntimeException e7) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return hyh.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                pn5 a33 = vs6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                if (a33 != null) {
                    c(a33, readInt43, new e37(this) {
                        public final i37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l07 l07Var2, int i5) {
                            byte b = r2;
                            i37 i37Var = this.b;
                            switch (b) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    return;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    return;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    return;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    return;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    return;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    return;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                pn5 a34 = vs6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a34 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        n17 n17Var4 = (n17) this.a.get();
                        if (n17Var4 != null && !n17Var4.i()) {
                            final IBinder asBinder = a34.asBinder();
                            R(new Runnable(this) {
                                public final i37 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    i37 i37Var = this.b;
                                    switch (b) {
                                        case 0:
                                            oh2 oh2Var = i37Var.b;
                                            oh2Var.O();
                                            l07 u = oh2Var.u(iBinder);
                                            if (u != null) {
                                                oh2Var.I(u);
                                                return;
                                            }
                                            return;
                                        default:
                                            oh2 oh2Var2 = i37Var.b;
                                            l07 u2 = oh2Var2.u(iBinder);
                                            if (u2 != null) {
                                                oh2Var2.q(u2);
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
                pn5 a35 = vs6.a(parcel.readStrongBinder());
                int readInt44 = parcel.readInt();
                if (a35 != null) {
                    b(a35, readInt44, 4, X(new u27((byte) 7)));
                    return true;
                }
                break;
            case 3037:
                pn5 a36 = vs6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                int readInt46 = parcel.readInt();
                if (a36 != null && readInt46 >= 0) {
                    b(a36, readInt45, 10, new q56(new q27(this, readInt46, (byte) 0), (byte) 14));
                    return true;
                }
                break;
            case 3038:
                pn5 a37 = vs6.a(parcel.readStrongBinder());
                int readInt47 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a37 != null) {
                    b(a37, readInt47, 5, X(new e60((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                pn5 a38 = vs6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                int readInt49 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a38 != null && readInt49 >= 0) {
                    b(a38, readInt48, 10, new q56(new eh(this, readInt49, readLong4, (byte) 4), (byte) 14));
                    return true;
                }
                break;
            case 3040:
                pn5 a39 = vs6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    c(a39, readInt50, new e37(this) {
                        public final i37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l07 l07Var2, int i5) {
                            byte b = r2;
                            i37 i37Var = this.b;
                            switch (b) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    return;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    return;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    return;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    return;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    return;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    return;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                pn5 a40 = vs6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    c(a40, readInt51, new e37(this) {
                        public final i37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l07 l07Var2, int i5) {
                            byte b = r2;
                            i37 i37Var = this.b;
                            switch (b) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    return;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    return;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    return;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    return;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    return;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    return;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                pn5 a41 = vs6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                if (a41 != null) {
                    b(a41, readInt52, 6, X(new qf6((byte) 28)));
                    return true;
                }
                break;
            case 3043:
                pn5 a42 = vs6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a42 != null) {
                    b(a42, readInt53, 8, X(new qf6((byte) 25)));
                    return true;
                }
                break;
            case 3044:
                pn5 a43 = vs6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                Surface surface = (Surface) pzh.a(parcel, Surface.CREATOR);
                if (a43 != null) {
                    b(a43, readInt54, 27, X(new jk6(this, surface, (byte) 7)));
                    return true;
                }
                break;
            case 3045:
                pn5 a44 = vs6.a(parcel.readStrongBinder());
                if (a44 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        n17 n17Var5 = (n17) this.a.get();
                        if (n17Var5 != null && !n17Var5.i()) {
                            final IBinder asBinder2 = a44.asBinder();
                            R(new Runnable(this) {
                                public final i37 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    i37 i37Var = this.b;
                                    switch (b) {
                                        case 0:
                                            oh2 oh2Var = i37Var.b;
                                            oh2Var.O();
                                            l07 u = oh2Var.u(iBinder);
                                            if (u != null) {
                                                oh2Var.I(u);
                                                return;
                                            }
                                            return;
                                        default:
                                            oh2 oh2Var2 = i37Var.b;
                                            l07 u2 = oh2Var2.u(iBinder);
                                            if (u2 != null) {
                                                oh2Var2.q(u2);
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
                pn5 a45 = vs6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                if (a45 != null) {
                    c(a45, readInt55, new e37(this) {
                        public final i37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l07 l07Var2, int i5) {
                            byte b = r2;
                            i37 i37Var = this.b;
                            switch (b) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    return;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    return;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    return;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    return;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    return;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    return;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                pn5 a46 = vs6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                if (a46 != null) {
                    c(a46, readInt56, new e37(this) {
                        public final i37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l07 l07Var2, int i5) {
                            byte b = r2;
                            i37 i37Var = this.b;
                            switch (b) {
                                case 0:
                                    i37Var.S(l07Var2, i5, 11, i37.X(new u27((byte) 13)));
                                    return;
                                case 1:
                                    i37Var.Q(l07Var2, i5);
                                    return;
                                case 2:
                                    i37Var.S(l07Var2, i5, 3, i37.X(new u27((byte) 18)));
                                    return;
                                case 3:
                                    i37Var.S(l07Var2, i5, 12, i37.X(new u27((byte) 16)));
                                    return;
                                case 4:
                                    i37Var.S(l07Var2, i5, 1, i37.X(new u27((byte) 12)));
                                    return;
                                case 5:
                                    i37Var.S(l07Var2, i5, 9, i37.X(new u27((byte) 17)));
                                    return;
                                default:
                                    i37Var.S(l07Var2, i5, 7, i37.X(new u27((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                pn5 a47 = vs6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle10 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle10 != null) {
                    try {
                        b(a47, readInt57, 29, X(new jk6(this, r8f.b(bundle10), (byte) 6)));
                        break;
                    } catch (RuntimeException e4) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                pn5 a48 = vs6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle11 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a48 != null && readString != null && bundle11 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        log.g("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a48, readInt58, null, 40010, new x27(new u27(readString, s79.a(bundle11), (byte) 0), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            log.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                pn5 a49 = vs6.a(parcel.readStrongBinder());
                int readInt59 = parcel.readInt();
                Bundle bundle12 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a49 != null && bundle12 != null) {
                    try {
                        d(a49, readInt59, null, 40010, new x27(new u27(s79.a(bundle12), (byte) 19), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                pn5 a50 = vs6.a(parcel.readStrongBinder());
                int readInt60 = parcel.readInt();
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a50 != null && readInt61 >= 0) {
                    b(a50, readInt60, 33, X(new fn0(readInt61, readInt62, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                pn5 a51 = vs6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt63, 34, X(new zf(readInt64, (byte) 8)));
                    return true;
                }
                break;
            case 3053:
                pn5 a52 = vs6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                int readInt66 = parcel.readInt();
                if (a52 != null) {
                    b(a52, readInt65, 34, X(new zf(readInt66, (byte) 7)));
                    return true;
                }
                break;
            case 3054:
                pn5 a53 = vs6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    z4 = true;
                }
                final int readInt68 = parcel.readInt();
                if (a53 != null) {
                    b(a53, readInt67, 34, X(new zt2() {
                        @Override
                        public final void accept(Object obj) {
                            ((yl8) obj).G(readInt68, z4);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                pn5 a54 = vs6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                final Bundle bundle13 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (a54 != null && bundle13 != null && readInt70 >= 0) {
                    b(a54, readInt69, 20, new x27(new jk6(new f37() {
                        @Override
                        public final Object m(n17 n17Var42, l07 l07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle82 = bundle13;
                            switch (b) {
                                case 0:
                                    try {
                                        return n17Var42.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle82)));
                                    } catch (RuntimeException e42) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return hyh.b(e42);
                                    }
                                case 1:
                                    try {
                                        return n17Var42.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle82)));
                                    } catch (RuntimeException e52) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return hyh.b(e52);
                                    }
                                case 2:
                                    try {
                                        return n17Var42.k(l07Var2, vr5.u(ww6.a(l07Var2.c, bundle82)));
                                    } catch (RuntimeException e62) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return hyh.b(e62);
                                    }
                                default:
                                    try {
                                        ex6 b2 = ex6.b(l07Var2.c, bundle82);
                                        n17Var42.t();
                                        n17Var42.t.j0(b2);
                                        return hyh.c(new yda(0));
                                    } catch (RuntimeException e7) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return hyh.b(e7);
                                    }
                            }
                        }
                    }, new q27(this, readInt70, (byte) 2), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                pn5 a55 = vs6.a(parcel.readStrongBinder());
                int readInt71 = parcel.readInt();
                int readInt72 = parcel.readInt();
                int readInt73 = parcel.readInt();
                final IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (a55 != null && readStrongBinder5 != null && readInt72 >= 0 && readInt73 >= readInt72) {
                    b(a55, readInt71, 20, new x27(new jk6(new f37() {
                        @Override
                        public final Object m(n17 n17Var42, l07 l07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder5;
                            switch (b) {
                                case 0:
                                    try {
                                        vr5 a312 = l41.a(iBinder);
                                        tr5 p = vr5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle92 = (Bundle) a312.get(i6);
                                            bundle92.getClass();
                                            p.c(ww6.a(l07Var2.c, bundle92));
                                            i6++;
                                        }
                                        return n17Var42.k(l07Var2, p.g());
                                    } catch (RuntimeException e42) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return hyh.b(e42);
                                    }
                                case 1:
                                    try {
                                        vr5 a322 = l41.a(iBinder);
                                        tr5 p2 = vr5.p();
                                        while (i6 < a322.size()) {
                                            Bundle bundle102 = (Bundle) a322.get(i6);
                                            bundle102.getClass();
                                            p2.c(ww6.a(l07Var2.c, bundle102));
                                            i6++;
                                        }
                                        return n17Var42.k(l07Var2, p2.g());
                                    } catch (RuntimeException e52) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return hyh.b(e52);
                                    }
                                default:
                                    try {
                                        vr5 a332 = l41.a(iBinder);
                                        tr5 p3 = vr5.p();
                                        while (i6 < a332.size()) {
                                            Bundle bundle112 = (Bundle) a332.get(i6);
                                            bundle112.getClass();
                                            p3.c(ww6.a(l07Var2.c, bundle112));
                                            i6++;
                                        }
                                        return n17Var42.k(l07Var2, p3.g());
                                    } catch (RuntimeException e62) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return hyh.b(e62);
                                    }
                            }
                        }
                    }, new n27(this, readInt72, readInt73), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                pn5 a56 = vs6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                Bundle bundle14 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                if (parcel.readInt() != 0) {
                    z3 = true;
                }
                if (a56 != null && bundle14 != null) {
                    try {
                        b(a56, readInt74, 35, X(new y51(i10.a(bundle14), z3, (byte) 10)));
                        break;
                    } catch (RuntimeException e7) {
                        log.h("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                pn5 a57 = vs6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                if (a57 != null) {
                    b(a57, readInt75, 24, X(new qf6((byte) 24)));
                    return true;
                }
                break;
            case 3059:
                pn5 a58 = vs6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 24, X(new u27((byte) 5)));
                    return true;
                }
                break;
            case 3060:
                pn5 a59 = vs6.a(parcel.readStrongBinder());
                int readInt77 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle15 = (Bundle) pzh.a(parcel, creator2);
                Bundle bundle16 = (Bundle) pzh.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    pn5Var = a59;
                    bundle = bundle15;
                    z = true;
                } else {
                    pn5Var = a59;
                    bundle = bundle15;
                    z = false;
                }
                P(pn5Var, readInt77, bundle, bundle16, z);
                return true;
            case 3061:
                pn5 a60 = vs6.a(parcel.readStrongBinder());
                int readInt78 = parcel.readInt();
                Surface surface2 = (Surface) pzh.a(parcel, Surface.CREATOR);
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                if (a60 != null) {
                    b(a60, readInt78, 27, X(new l01(this, surface2, readInt79, readInt80)));
                    return true;
                }
                break;
            case 3062:
                pn5 a61 = vs6.a(parcel.readStrongBinder());
                int readInt81 = parcel.readInt();
                int readInt82 = parcel.readInt();
                int readInt83 = parcel.readInt();
                if (a61 != null) {
                    b(a61, readInt81, 27, X(new n27(this, readInt82, readInt83)));
                    return true;
                }
                break;
            default:
                yw6 yw6Var = null;
                switch (i) {
                    case 4001:
                        pn5 a62 = vs6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        Bundle bundle17 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (bundle17 != null) {
                                try {
                                    yw6Var = yw6.a(bundle17);
                                } catch (RuntimeException e8) {
                                    log.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a62, readInt84, null, 50000, new x27(new u27(yw6Var, (byte) 6), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        pn5 a63 = vs6.a(parcel.readStrongBinder());
                        int readInt85 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                log.g("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a63, readInt85, null, 50004, new x27(new qf6(readString2, (byte) 29), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        pn5 a64 = vs6.a(parcel.readStrongBinder());
                        int readInt86 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt87 = parcel.readInt();
                        int readInt88 = parcel.readInt();
                        Bundle bundle18 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                log.g("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt87 < 0) {
                                log.g("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt88 < 1) {
                                log.g("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        yw6Var = yw6.a(bundle18);
                                    } catch (RuntimeException e9) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a64, readInt86, null, 50003, new x27(new qf6(readString3, readInt87, readInt88, yw6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        pn5 a65 = vs6.a(parcel.readStrongBinder());
                        int readInt89 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle19 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                log.g("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        yw6Var = yw6.a(bundle19);
                                    } catch (RuntimeException e10) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a65, readInt89, null, 50005, new x27(new u27(readString4, yw6Var, (byte) 11), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        pn5 a66 = vs6.a(parcel.readStrongBinder());
                        int readInt90 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt91 = parcel.readInt();
                        int readInt92 = parcel.readInt();
                        Bundle bundle20 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                log.g("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt91 < 0) {
                                log.g("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt92 < 1) {
                                log.g("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        yw6Var = yw6.a(bundle20);
                                    } catch (RuntimeException e11) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a66, readInt90, null, 50006, new x27(new u27(readString5, readInt91, readInt92, yw6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        pn5 a67 = vs6.a(parcel.readStrongBinder());
                        int readInt93 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle21 = (Bundle) pzh.a(parcel, Bundle.CREATOR);
                        if (a67 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                log.g("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle21 != null) {
                                    try {
                                        yw6Var = yw6.a(bundle21);
                                    } catch (RuntimeException e12) {
                                        log.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a67, readInt93, null, 50001, new x27(new u27(readString6, yw6Var, (byte) 9), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        pn5 a68 = vs6.a(parcel.readStrongBinder());
                        int readInt94 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a68 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                log.g("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a68, readInt94, null, 50002, new x27(new qf6(readString7, (byte) 22), (byte) 0));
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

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
public final class f77 extends Binder implements IInterface {
    public final WeakReference a;
    public final cl2 b;
    public final CopyOnWriteArraySet c;
    public fj9 d;
    public lj9 e;
    public int f;
    public wu5 i;
    public wu5 j;
    public int k;
    public dqe l;
    public e77 m;
    public d77 n;

    public f77(l57 l57Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(l57Var);
        this.b = new cl2(l57Var);
        this.c = new CopyOnWriteArraySet();
        fj9 fj9Var = fj9.r;
        this.d = fj9Var;
        this.e = lj9.h;
        this.i = fj9Var;
        this.j = fj9Var;
        this.k = 0;
    }

    public static void W(l57 l57Var, j47 j47Var, int i, gka gkaVar) {
        try {
            i47 i47Var = j47Var.e;
            i47Var.getClass();
            i47Var.i(i, gkaVar);
            l57Var.c.a(true, true);
        } catch (RemoteException e) {
            tgg.h("MediaSessionStub", "Failed to send result to controller " + j47Var, e);
        }
    }

    public static b96 X(ov2 ov2Var) {
        return new b96(new b96(ov2Var, (byte) 14), (byte) 13);
    }

    public static we6 e(l57 l57Var, j47 j47Var, int i, c77 c77Var, ov2 ov2Var) {
        if (l57Var.i()) {
            return uu5.b;
        }
        we6 we6Var = (we6) c77Var.o(l57Var, j47Var, i);
        ?? obj = new Object();
        we6Var.b(new f57(l57Var, obj, ov2Var, we6Var, (byte) 4), cs3.a);
        return obj;
    }

    public final void P(vq5 vq5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        hja hjaVar;
        Bundle p = lbf.p(bundle2);
        if (vq5Var != null && bundle != null && p != null) {
            try {
                int i2 = bundle.getInt(hja.h, 0);
                if (i2 != 0) {
                    hjaVar = new hja(i2);
                } else {
                    String string = bundle.getString(hja.i);
                    string.getClass();
                    Bundle p2 = lbf.p(bundle.getBundle(hja.j));
                    if (p2 == null) {
                        p2 = Bundle.EMPTY;
                    }
                    hjaVar = new hja(string, p2);
                }
                if (yo2.i(hjaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        l57 l57Var = (l57) this.a.get();
                        if (l57Var != null && !l57Var.i()) {
                            R(new pg(this, vq5Var.asBinder(), hjaVar, l57Var, i, vq5Var, (byte) 7));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(vq5Var, i, hjaVar, 0, new u67(new ej6(z, hjaVar, p), (byte) 1));
            } catch (RuntimeException e) {
                tgg.h("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(j47 j47Var, int i) {
        S(j47Var, i, 1, X(new ao6(this, j47Var, (byte) 11)));
    }

    public final void R(Runnable runnable) {
        l57 l57Var = (l57) this.a.get();
        if (l57Var != null) {
            lbf.c0(l57Var.l, runnable);
        }
    }

    public final void S(final j47 j47Var, final int i, int i2, final c77 c77Var) {
        boolean z;
        WeakReference weakReference = this.a;
        l57 l57Var = (l57) weakReference.get();
        if (l57Var != null) {
            if (Looper.myLooper() == l57Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
        }
        final l57 l57Var2 = (l57) weakReference.get();
        if (l57Var2 != null && !l57Var2.i()) {
            cl2 cl2Var = this.b;
            if (cl2Var.B(j47Var)) {
                if (!cl2Var.C(j47Var, i2)) {
                    W(l57Var2, j47Var, i, new gka(-4));
                    return;
                }
                fm5 fm5Var = l57Var2.e;
                l57Var2.q(j47Var);
                fm5Var.getClass();
                if (i2 == 27) {
                    c77Var.o(l57Var2, j47Var, i);
                    cl2Var.g(j47Var, i2, new Object());
                    return;
                }
                cl2Var.g(j47Var, i2, new tu2() {
                    @Override
                    public final we6 run() {
                        return (we6) c77.this.o(l57Var2, j47Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        cl2 cl2Var = this.b;
        ((WeakReference) cl2Var.d).clear();
        fv5 t = cl2Var.t();
        int size = t.size();
        int i = 0;
        while (i < size) {
            Object obj = t.get(i);
            i++;
            j47 j47Var = (j47) obj;
            cl2Var.H(j47Var);
            i47 i47Var = j47Var.e;
            if (i47Var != null) {
                i47Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            i47 i47Var2 = ((j47) it.next()).e;
            if (i47Var2 != null) {
                i47Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(gq8 gq8Var, HashMap hashMap) {
        String str;
        Object obj = gq8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(gq8 gq8Var, HashMap hashMap) {
        String str;
        Object obj = gq8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(vq5 vq5Var, int i, Bundle bundle, boolean z) {
        if (vq5Var != null && bundle != null) {
            b(vq5Var, i, 31, new u67(new ao6(new k61(bundle, z, (byte) 9), new r67((byte) 15), (byte) 9), (byte) 1));
        }
    }

    public final void Z(vq5 vq5Var, int i, IBinder iBinder, boolean z) {
        if (vq5Var != null && iBinder != null) {
            b(vq5Var, i, 20, new u67(new ao6(new k61(iBinder, z, (byte) 11), new r67((byte) 15), (byte) 9), (byte) 1));
        }
    }

    public final gq8 a(gq8 gq8Var) {
        Object obj;
        Object obj2 = gq8Var.a;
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
        int i = gq8Var.b;
        Object obj3 = obj;
        u07 u07Var = gq8Var.c;
        Object obj4 = gq8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new gq8(obj2, i, u07Var, obj3, gq8Var.e, gq8Var.f, gq8Var.g, gq8Var.h, gq8Var.i);
    }

    public final oq8 a0(oq8 oq8Var) {
        e77 e77Var;
        j0f j0fVar;
        boolean z;
        dqe dqeVar = oq8Var.j;
        gq8 gq8Var = oq8Var.d;
        gq8 gq8Var2 = oq8Var.e;
        dka dkaVar = oq8Var.c;
        if (dqeVar.p()) {
            return oq8Var;
        }
        if (!Objects.equals(this.l, dqeVar) || (e77Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            cqe cqeVar = new cqe();
            for (int i = 0; i < dqeVar.o(); i++) {
                dqeVar.n(i, cqeVar);
                Object obj = cqeVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(cqeVar.a);
                    Object obj2 = cqeVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = lbf.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            aqe aqeVar = new aqe();
            for (int i3 = 0; i3 < dqeVar.h(); i3++) {
                dqeVar.f(i3, aqeVar, true);
                Object obj3 = aqeVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(aqeVar.b);
                    Object obj4 = aqeVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = lbf.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = aqeVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(aqeVar.a);
                    Object obj6 = aqeVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = lbf.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(dkaVar.a, hashMap);
            V(gq8Var, hashMap);
            V(gq8Var2, hashMap);
            U(dkaVar.a, hashMap2);
            U(gq8Var, hashMap2);
            U(gq8Var2, hashMap2);
            this.i = wu5.j(hashMap);
            this.j = wu5.j(hashMap2);
            this.l = dqeVar;
            e77Var = new e77(dqeVar, this.i, this.j);
            this.m = e77Var;
        }
        dka dkaVar2 = new dka(a(dkaVar.a), dkaVar.b, dkaVar.c, dkaVar.d, dkaVar.e, dkaVar.f, dkaVar.g, dkaVar.h, dkaVar.i, dkaVar.j);
        gq8 a = a(gq8Var);
        gq8 a2 = a(gq8Var2);
        o94 o94Var = oq8Var.a;
        int i6 = oq8Var.b;
        int i7 = oq8Var.f;
        rp8 rp8Var = oq8Var.g;
        int i8 = oq8Var.h;
        boolean z2 = oq8Var.i;
        int i9 = oq8Var.k;
        ahf ahfVar = oq8Var.l;
        c17 c17Var = oq8Var.m;
        float f = oq8Var.n;
        float f2 = oq8Var.o;
        int i10 = oq8Var.p;
        n10 n10Var = oq8Var.q;
        l63 l63Var = oq8Var.r;
        ii3 ii3Var = oq8Var.s;
        int i11 = oq8Var.t;
        boolean z3 = oq8Var.u;
        boolean z4 = oq8Var.v;
        int i12 = oq8Var.w;
        boolean z5 = oq8Var.x;
        boolean z6 = oq8Var.y;
        int i13 = oq8Var.z;
        int i14 = oq8Var.A;
        c17 c17Var2 = oq8Var.B;
        long j = oq8Var.C;
        long j2 = oq8Var.D;
        long j3 = oq8Var.E;
        l0f l0fVar = oq8Var.F;
        j0f j0fVar2 = oq8Var.G;
        if (!e77Var.p()) {
            j0fVar = j0fVar2;
            if (dkaVar2.a.b >= e77Var.e.o()) {
                z = false;
                wyh.q(z);
                return new oq8(o94Var, i6, dkaVar2, a, a2, i7, rp8Var, i8, z2, ahfVar, e77Var, i9, c17Var, f, f2, n10Var, i10, l63Var, ii3Var, i11, z3, z4, i12, i13, i14, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
            }
        } else {
            j0fVar = j0fVar2;
        }
        z = true;
        wyh.q(z);
        return new oq8(o94Var, i6, dkaVar2, a, a2, i7, rp8Var, i8, z2, ahfVar, e77Var, i9, c17Var, f, f2, n10Var, i10, l63Var, ii3Var, i11, z3, z4, i12, i13, i14, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
    }

    public final void b(vq5 vq5Var, int i, int i2, c77 c77Var) {
        c(vq5Var, i, new x94(this, i2, c77Var));
    }

    public final oq8 b0(oq8 oq8Var) {
        fv5 fv5Var = oq8Var.F.a;
        ?? wqVar = new wq(4);
        wq wqVar2 = new wq(4);
        for (int i = 0; i < fv5Var.size(); i++) {
            a0f a0fVar = ((k0f) fv5Var.get(i)).b;
            String str = a0fVar.b;
            String str2 = (String) this.d.get(a0fVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = lbf.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            wqVar.E(a0fVar, str2);
            wqVar2.x(str, str2);
        }
        this.d = wqVar.D();
        this.e = wqVar2.d(false);
        dv5 p = fv5.p();
        for (int i3 = 0; i3 < fv5Var.size(); i3++) {
            k0f k0fVar = (k0f) fv5Var.get(i3);
            p.c(new k0f(c0(k0fVar.b), k0fVar.c, k0fVar.d, k0fVar.e));
        }
        oq8 a = oq8Var.a(new l0f(p.g()));
        j0f j0fVar = a.G;
        if (j0fVar.H.isEmpty()) {
            return a;
        }
        i0f c = j0fVar.a().c();
        s8f n = j0fVar.H.values().n();
        while (n.hasNext()) {
            g0f g0fVar = (g0f) n.next();
            c.a(new g0f(c0(g0fVar.a), g0fVar.b));
        }
        return a.d(c.b());
    }

    public final void c(vq5 vq5Var, int i, b77 b77Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            l57 l57Var = (l57) this.a.get();
            if (l57Var != null && !l57Var.i()) {
                R(new ya6(this, vq5Var.asBinder(), b77Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final a0f c0(a0f a0fVar) {
        String str;
        String str2 = (String) this.d.get(a0fVar);
        if (str2 == null) {
            str2 = a0fVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = a0fVar.a;
            et4[] et4VarArr = a0fVar.d;
            if (i < i2) {
                if (et4VarArr[i].n != null) {
                    et4[] et4VarArr2 = new et4[i2];
                    for (int i3 = 0; i3 < a0fVar.a; i3++) {
                        et4 et4Var = et4VarArr[i3];
                        String str3 = et4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            dt4 a = et4Var.a();
                            a.m = str;
                            et4VarArr2[i3] = new et4(a);
                        } else {
                            et4VarArr2[i3] = et4Var;
                        }
                    }
                    return new a0f(str2, et4VarArr2);
                }
                i++;
            } else {
                return new a0f(str2, et4VarArr);
            }
        }
    }

    public final void d(vq5 vq5Var, final int i, final hja hjaVar, final int i2, final c77 c77Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final l57 l57Var = (l57) this.a.get();
            if (l57Var != null && !l57Var.i()) {
                final IBinder asBinder = vq5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        cl2 cl2Var = f77.this.b;
                        j47 u = cl2Var.u(asBinder);
                        if (u == null || !cl2Var.B(u)) {
                            return;
                        }
                        hja hjaVar2 = hjaVar;
                        l57 l57Var2 = l57Var;
                        int i3 = i;
                        if (hjaVar2 != null) {
                            if (!cl2Var.E(u, hjaVar2)) {
                                f77.W(l57Var2, u, i3, new gka(-4));
                                return;
                            }
                        } else if (!cl2Var.D(u, i2)) {
                            f77.W(l57Var2, u, i3, new gka(-4));
                            return;
                        }
                        c77Var.o(l57Var2, u, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(j47 j47Var, sq8 sq8Var, int i) {
        if (sq8Var.m0(17)) {
            cl2 cl2Var = this.b;
            if (!cl2Var.C(j47Var, 17) && cl2Var.C(j47Var, 16)) {
                return sq8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        vq5 vq5Var;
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
                vq5 a = tw6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new qc(readFloat, (byte) 4)));
                    break;
                }
                break;
            case 3003:
                vq5 a2 = tw6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new xf(readInt3, (byte) 10)));
                    return true;
                }
                break;
            case 3004:
                vq5 a3 = tw6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new ej6((byte) 27)));
                    return true;
                }
                break;
            case 3005:
                vq5 a4 = tw6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new r67((byte) 1)));
                    return true;
                }
                break;
            case 3006:
                vq5 a5 = tw6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new w94((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(tw6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) hrh.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                vq5 a6 = tw6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new u67(new ao6(new k12(bundle2, readLong, (byte) 10), new r67((byte) 15), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(tw6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) hrh.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(tw6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(tw6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                vq5 a7 = tw6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new u67(new ao6(new ch(readStrongBinder, readInt9, readLong2, (byte) 5), new r67((byte) 15), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                vq5 a8 = tw6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new w94((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                vq5 a9 = tw6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        gka a10 = gka.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            l57 l57Var = (l57) this.a.get();
                            if (l57Var != null && !l57Var.i()) {
                                R(new ya6(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                vq5 a11 = tw6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                l57 l57Var2 = (l57) weakReference.get();
                if (a11 != null && bundle4 != null && l57Var2 != null) {
                    try {
                        Context context = l57Var2.f;
                        vu2 a12 = vu2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            tgg.g("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            z0i.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            e67 e67Var = new e67(str, callingPid, callingUid);
                            boolean K0 = sw9.J0(context).K0(e67Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            j47 j47Var = new j47(e67Var, i3, i4, K0, new y67(a11, i4), a12.e);
                            l57 l57Var3 = (l57) weakReference.get();
                            if (l57Var3 != null && !l57Var3.i()) {
                                this.c.add(j47Var);
                                lbf.c0(l57Var3.l, new f57(this, l57Var3, j47Var, a11));
                            } else {
                                z0i.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    z0i.a(a11);
                    break;
                }
                break;
            case 3016:
                vq5 a13 = tw6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) hrh.a(parcel, creator), (Bundle) hrh.a(parcel, creator), false);
                return true;
            case 3017:
                vq5 a14 = tw6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new xf(readInt14, (byte) 9)));
                    return true;
                }
                break;
            case 3018:
                vq5 a15 = tw6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new w94((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                vq5 a16 = tw6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new b96(new n67(this, readInt17, (byte) 4), (byte) 13));
                    return true;
                }
                break;
            case 3020:
                vq5 a17 = tw6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new b96(new k67(this, readInt19, readInt20), (byte) 13));
                    return true;
                }
                break;
            case 3021:
                vq5 a18 = tw6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new r67((byte) 10)));
                    return true;
                }
                break;
            case 3022:
                vq5 a19 = tw6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new ln0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                vq5 a20 = tw6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ov2() {
                        @Override
                        public final void accept(Object obj) {
                            ((sq8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                vq5 a21 = tw6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new b77(this) {
                        public final f77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(j47 j47Var2, int i5) {
                            byte b = r2;
                            f77 f77Var = this.b;
                            switch (b) {
                                case 0:
                                    f77Var.S(j47Var2, i5, 11, f77.X(new r67((byte) 13)));
                                    return;
                                case 1:
                                    f77Var.Q(j47Var2, i5);
                                    return;
                                case 2:
                                    f77Var.S(j47Var2, i5, 3, f77.X(new r67((byte) 18)));
                                    return;
                                case 3:
                                    f77Var.S(j47Var2, i5, 12, f77.X(new r67((byte) 16)));
                                    return;
                                case 4:
                                    f77Var.S(j47Var2, i5, 1, f77.X(new r67((byte) 12)));
                                    return;
                                case 5:
                                    f77Var.S(j47Var2, i5, 9, f77.X(new r67((byte) 17)));
                                    return;
                                default:
                                    f77Var.S(j47Var2, i5, 7, f77.X(new r67((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                vq5 a22 = tw6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new b77(this) {
                        public final f77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(j47 j47Var2, int i5) {
                            byte b = r2;
                            f77 f77Var = this.b;
                            switch (b) {
                                case 0:
                                    f77Var.S(j47Var2, i5, 11, f77.X(new r67((byte) 13)));
                                    return;
                                case 1:
                                    f77Var.Q(j47Var2, i5);
                                    return;
                                case 2:
                                    f77Var.S(j47Var2, i5, 3, f77.X(new r67((byte) 18)));
                                    return;
                                case 3:
                                    f77Var.S(j47Var2, i5, 12, f77.X(new r67((byte) 16)));
                                    return;
                                case 4:
                                    f77Var.S(j47Var2, i5, 1, f77.X(new r67((byte) 12)));
                                    return;
                                case 5:
                                    f77Var.S(j47Var2, i5, 9, f77.X(new r67((byte) 17)));
                                    return;
                                default:
                                    f77Var.S(j47Var2, i5, 7, f77.X(new r67((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                vq5 a23 = tw6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new r67((byte) 8)));
                    return true;
                }
                break;
            case 3027:
                vq5 a24 = tw6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new b96(new rp8(bundle5.getFloat(rp8.e, 1.0f), bundle5.getFloat(rp8.f, 1.0f)), (byte) 12)));
                        break;
                    } catch (RuntimeException e3) {
                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                vq5 a25 = tw6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new qc(readFloat2, (byte) 3)));
                    return true;
                }
                break;
            case 3029:
                vq5 a26 = tw6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new u67(new ao6(new c77() {
                        @Override
                        public final Object o(l57 l57Var4, j47 j47Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return l57Var4.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return uph.b(e4);
                                    }
                                case 1:
                                    try {
                                        return l57Var4.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return uph.b(e5);
                                    }
                                case 2:
                                    try {
                                        return l57Var4.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return uph.b(e6);
                                    }
                                default:
                                    try {
                                        c17 b2 = c17.b(j47Var2.c, bundle7);
                                        l57Var4.t();
                                        l57Var4.t.j0(b2);
                                        return uph.c(new gka(0));
                                    } catch (RuntimeException e7) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return uph.b(e7);
                                    }
                            }
                        }
                    }, new r67((byte) 3), (byte) 10), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                vq5 a27 = tw6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new u67(new ao6(new c77() {
                        @Override
                        public final Object o(l57 l57Var4, j47 j47Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return l57Var4.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return uph.b(e4);
                                    }
                                case 1:
                                    try {
                                        return l57Var4.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return uph.b(e5);
                                    }
                                case 2:
                                    try {
                                        return l57Var4.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return uph.b(e6);
                                    }
                                default:
                                    try {
                                        c17 b2 = c17.b(j47Var2.c, bundle72);
                                        l57Var4.t();
                                        l57Var4.t.j0(b2);
                                        return uph.c(new gka(0));
                                    } catch (RuntimeException e7) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return uph.b(e7);
                                    }
                            }
                        }
                    }, new n67(this, readInt36, (byte) 1), (byte) 10), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                vq5 a28 = tw6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new u67(new ao6(new c77() {
                        @Override
                        public final Object o(l57 l57Var4, j47 j47Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        fv5 a29 = x41.a(iBinder);
                                        dv5 p = fv5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(u07.a(j47Var2.c, bundle8));
                                            i6++;
                                        }
                                        return l57Var4.k(j47Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return uph.b(e4);
                                    }
                                case 1:
                                    try {
                                        fv5 a30 = x41.a(iBinder);
                                        dv5 p2 = fv5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(u07.a(j47Var2.c, bundle9));
                                            i6++;
                                        }
                                        return l57Var4.k(j47Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return uph.b(e5);
                                    }
                                default:
                                    try {
                                        fv5 a31 = x41.a(iBinder);
                                        dv5 p3 = fv5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(u07.a(j47Var2.c, bundle10));
                                            i6++;
                                        }
                                        return l57Var4.k(j47Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return uph.b(e6);
                                    }
                            }
                        }
                    }, new r67((byte) 2), (byte) 10), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                vq5 a29 = tw6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new u67(new ao6(new c77() {
                        @Override
                        public final Object o(l57 l57Var4, j47 j47Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        fv5 a292 = x41.a(iBinder);
                                        dv5 p = fv5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(u07.a(j47Var2.c, bundle8));
                                            i6++;
                                        }
                                        return l57Var4.k(j47Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return uph.b(e4);
                                    }
                                case 1:
                                    try {
                                        fv5 a30 = x41.a(iBinder);
                                        dv5 p2 = fv5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(u07.a(j47Var2.c, bundle9));
                                            i6++;
                                        }
                                        return l57Var4.k(j47Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return uph.b(e5);
                                    }
                                default:
                                    try {
                                        fv5 a31 = x41.a(iBinder);
                                        dv5 p3 = fv5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(u07.a(j47Var2.c, bundle10));
                                            i6++;
                                        }
                                        return l57Var4.k(j47Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return uph.b(e6);
                                    }
                            }
                        }
                    }, new n67(this, readInt39, (byte) 3), (byte) 10), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                vq5 a30 = tw6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new u67(new c77() {
                        @Override
                        public final Object o(l57 l57Var4, j47 j47Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return l57Var4.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return uph.b(e4);
                                    }
                                case 1:
                                    try {
                                        return l57Var4.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return uph.b(e5);
                                    }
                                case 2:
                                    try {
                                        return l57Var4.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return uph.b(e6);
                                    }
                                default:
                                    try {
                                        c17 b2 = c17.b(j47Var2.c, bundle72);
                                        l57Var4.t();
                                        l57Var4.t.j0(b2);
                                        return uph.c(new gka(0));
                                    } catch (RuntimeException e7) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return uph.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                vq5 a31 = tw6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new b77(this) {
                        public final f77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(j47 j47Var2, int i5) {
                            byte b = r2;
                            f77 f77Var = this.b;
                            switch (b) {
                                case 0:
                                    f77Var.S(j47Var2, i5, 11, f77.X(new r67((byte) 13)));
                                    return;
                                case 1:
                                    f77Var.Q(j47Var2, i5);
                                    return;
                                case 2:
                                    f77Var.S(j47Var2, i5, 3, f77.X(new r67((byte) 18)));
                                    return;
                                case 3:
                                    f77Var.S(j47Var2, i5, 12, f77.X(new r67((byte) 16)));
                                    return;
                                case 4:
                                    f77Var.S(j47Var2, i5, 1, f77.X(new r67((byte) 12)));
                                    return;
                                case 5:
                                    f77Var.S(j47Var2, i5, 9, f77.X(new r67((byte) 17)));
                                    return;
                                default:
                                    f77Var.S(j47Var2, i5, 7, f77.X(new r67((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                vq5 a32 = tw6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        l57 l57Var4 = (l57) this.a.get();
                        if (l57Var4 != null && !l57Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final f77 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    f77 f77Var = this.b;
                                    switch (b) {
                                        case 0:
                                            cl2 cl2Var = f77Var.b;
                                            cl2Var.K();
                                            j47 u = cl2Var.u(iBinder);
                                            if (u != null) {
                                                cl2Var.H(u);
                                                return;
                                            }
                                            return;
                                        default:
                                            cl2 cl2Var2 = f77Var.b;
                                            j47 u2 = cl2Var2.u(iBinder);
                                            if (u2 != null) {
                                                cl2Var2.q(u2);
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
                vq5 a33 = tw6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new r67((byte) 7)));
                    return true;
                }
                break;
            case 3037:
                vq5 a34 = tw6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new b96(new n67(this, readInt44, (byte) 0), (byte) 13));
                    return true;
                }
                break;
            case 3038:
                vq5 a35 = tw6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new j60((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                vq5 a36 = tw6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new b96(new ch(this, readInt47, readLong4, (byte) 4), (byte) 13));
                    return true;
                }
                break;
            case 3040:
                vq5 a37 = tw6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new b77(this) {
                        public final f77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(j47 j47Var2, int i5) {
                            byte b = r2;
                            f77 f77Var = this.b;
                            switch (b) {
                                case 0:
                                    f77Var.S(j47Var2, i5, 11, f77.X(new r67((byte) 13)));
                                    return;
                                case 1:
                                    f77Var.Q(j47Var2, i5);
                                    return;
                                case 2:
                                    f77Var.S(j47Var2, i5, 3, f77.X(new r67((byte) 18)));
                                    return;
                                case 3:
                                    f77Var.S(j47Var2, i5, 12, f77.X(new r67((byte) 16)));
                                    return;
                                case 4:
                                    f77Var.S(j47Var2, i5, 1, f77.X(new r67((byte) 12)));
                                    return;
                                case 5:
                                    f77Var.S(j47Var2, i5, 9, f77.X(new r67((byte) 17)));
                                    return;
                                default:
                                    f77Var.S(j47Var2, i5, 7, f77.X(new r67((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                vq5 a38 = tw6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new b77(this) {
                        public final f77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(j47 j47Var2, int i5) {
                            byte b = r2;
                            f77 f77Var = this.b;
                            switch (b) {
                                case 0:
                                    f77Var.S(j47Var2, i5, 11, f77.X(new r67((byte) 13)));
                                    return;
                                case 1:
                                    f77Var.Q(j47Var2, i5);
                                    return;
                                case 2:
                                    f77Var.S(j47Var2, i5, 3, f77.X(new r67((byte) 18)));
                                    return;
                                case 3:
                                    f77Var.S(j47Var2, i5, 12, f77.X(new r67((byte) 16)));
                                    return;
                                case 4:
                                    f77Var.S(j47Var2, i5, 1, f77.X(new r67((byte) 12)));
                                    return;
                                case 5:
                                    f77Var.S(j47Var2, i5, 9, f77.X(new r67((byte) 17)));
                                    return;
                                default:
                                    f77Var.S(j47Var2, i5, 7, f77.X(new r67((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                vq5 a39 = tw6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new ej6((byte) 28)));
                    return true;
                }
                break;
            case 3043:
                vq5 a40 = tw6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new ej6((byte) 25)));
                    return true;
                }
                break;
            case 3044:
                vq5 a41 = tw6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) hrh.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new ao6(this, surface, (byte) 8)));
                    return true;
                }
                break;
            case 3045:
                vq5 a42 = tw6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        l57 l57Var5 = (l57) this.a.get();
                        if (l57Var5 != null && !l57Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final f77 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    f77 f77Var = this.b;
                                    switch (b) {
                                        case 0:
                                            cl2 cl2Var = f77Var.b;
                                            cl2Var.K();
                                            j47 u = cl2Var.u(iBinder);
                                            if (u != null) {
                                                cl2Var.H(u);
                                                return;
                                            }
                                            return;
                                        default:
                                            cl2 cl2Var2 = f77Var.b;
                                            j47 u2 = cl2Var2.u(iBinder);
                                            if (u2 != null) {
                                                cl2Var2.q(u2);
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
                vq5 a43 = tw6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new b77(this) {
                        public final f77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(j47 j47Var2, int i5) {
                            byte b = r2;
                            f77 f77Var = this.b;
                            switch (b) {
                                case 0:
                                    f77Var.S(j47Var2, i5, 11, f77.X(new r67((byte) 13)));
                                    return;
                                case 1:
                                    f77Var.Q(j47Var2, i5);
                                    return;
                                case 2:
                                    f77Var.S(j47Var2, i5, 3, f77.X(new r67((byte) 18)));
                                    return;
                                case 3:
                                    f77Var.S(j47Var2, i5, 12, f77.X(new r67((byte) 16)));
                                    return;
                                case 4:
                                    f77Var.S(j47Var2, i5, 1, f77.X(new r67((byte) 12)));
                                    return;
                                case 5:
                                    f77Var.S(j47Var2, i5, 9, f77.X(new r67((byte) 17)));
                                    return;
                                default:
                                    f77Var.S(j47Var2, i5, 7, f77.X(new r67((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                vq5 a44 = tw6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new b77(this) {
                        public final f77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(j47 j47Var2, int i5) {
                            byte b = r2;
                            f77 f77Var = this.b;
                            switch (b) {
                                case 0:
                                    f77Var.S(j47Var2, i5, 11, f77.X(new r67((byte) 13)));
                                    return;
                                case 1:
                                    f77Var.Q(j47Var2, i5);
                                    return;
                                case 2:
                                    f77Var.S(j47Var2, i5, 3, f77.X(new r67((byte) 18)));
                                    return;
                                case 3:
                                    f77Var.S(j47Var2, i5, 12, f77.X(new r67((byte) 16)));
                                    return;
                                case 4:
                                    f77Var.S(j47Var2, i5, 1, f77.X(new r67((byte) 12)));
                                    return;
                                case 5:
                                    f77Var.S(j47Var2, i5, 9, f77.X(new r67((byte) 17)));
                                    return;
                                default:
                                    f77Var.S(j47Var2, i5, 7, f77.X(new r67((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                vq5 a45 = tw6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new ao6(this, j0f.b(bundle9), (byte) 7)));
                        break;
                    } catch (RuntimeException e4) {
                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                vq5 a46 = tw6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        tgg.g("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new u67(new r67(readString, ad9.a(bundle10), (byte) 0), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            tgg.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                vq5 a47 = tw6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new u67(new r67(ad9.a(bundle11), (byte) 19), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                vq5 a48 = tw6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new ln0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                vq5 a49 = tw6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new xf(readInt62, (byte) 8)));
                    return true;
                }
                break;
            case 3053:
                vq5 a50 = tw6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new xf(readInt64, (byte) 7)));
                    return true;
                }
                break;
            case 3054:
                vq5 a51 = tw6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ov2() {
                        @Override
                        public final void accept(Object obj) {
                            ((sq8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                vq5 a52 = tw6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new u67(new ao6(new c77() {
                        @Override
                        public final Object o(l57 l57Var42, j47 j47Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return l57Var42.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return uph.b(e42);
                                    }
                                case 1:
                                    try {
                                        return l57Var42.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return uph.b(e52);
                                    }
                                case 2:
                                    try {
                                        return l57Var42.k(j47Var2, fv5.u(u07.a(j47Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return uph.b(e62);
                                    }
                                default:
                                    try {
                                        c17 b2 = c17.b(j47Var2.c, bundle72);
                                        l57Var42.t();
                                        l57Var42.t.j0(b2);
                                        return uph.c(new gka(0));
                                    } catch (RuntimeException e7) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return uph.b(e7);
                                    }
                            }
                        }
                    }, new n67(this, readInt68, (byte) 2), (byte) 10), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                vq5 a53 = tw6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new u67(new ao6(new c77() {
                        @Override
                        public final Object o(l57 l57Var42, j47 j47Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        fv5 a292 = x41.a(iBinder);
                                        dv5 p = fv5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(u07.a(j47Var2.c, bundle82));
                                            i6++;
                                        }
                                        return l57Var42.k(j47Var2, p.g());
                                    } catch (RuntimeException e42) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return uph.b(e42);
                                    }
                                case 1:
                                    try {
                                        fv5 a302 = x41.a(iBinder);
                                        dv5 p2 = fv5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(u07.a(j47Var2.c, bundle92));
                                            i6++;
                                        }
                                        return l57Var42.k(j47Var2, p2.g());
                                    } catch (RuntimeException e52) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return uph.b(e52);
                                    }
                                default:
                                    try {
                                        fv5 a312 = x41.a(iBinder);
                                        dv5 p3 = fv5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(u07.a(j47Var2.c, bundle102));
                                            i6++;
                                        }
                                        return l57Var42.k(j47Var2, p3.g());
                                    } catch (RuntimeException e62) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return uph.b(e62);
                                    }
                            }
                        }
                    }, new k67(this, readInt70, readInt71), (byte) 10), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                vq5 a54 = tw6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new k61(n10.a(bundle13), z6, (byte) 10)));
                        break;
                    } catch (RuntimeException e7) {
                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                vq5 a55 = tw6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new ej6((byte) 24)));
                    return true;
                }
                break;
            case 3059:
                vq5 a56 = tw6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new r67((byte) 5)));
                    return true;
                }
                break;
            case 3060:
                vq5 a57 = tw6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) hrh.a(parcel, creator2);
                Bundle bundle15 = (Bundle) hrh.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    vq5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    vq5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(vq5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                vq5 a58 = tw6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) hrh.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new w01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                vq5 a59 = tw6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new k67(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                w07 w07Var = null;
                switch (i) {
                    case 4001:
                        vq5 a60 = tw6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    w07Var = w07.a(bundle16);
                                } catch (RuntimeException e8) {
                                    tgg.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new u67(new r67(w07Var, (byte) 6), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        vq5 a61 = tw6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                tgg.g("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new u67(new ej6(readString2, (byte) 29), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        vq5 a62 = tw6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                tgg.g("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                tgg.g("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                tgg.g("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        w07Var = w07.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new u67(new ej6(readString3, readInt85, readInt86, w07Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        vq5 a63 = tw6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                tgg.g("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        w07Var = w07.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new u67(new r67(readString4, w07Var, (byte) 11), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        vq5 a64 = tw6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                tgg.g("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                tgg.g("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                tgg.g("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        w07Var = w07.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new u67(new r67(readString5, readInt89, readInt90, w07Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        vq5 a65 = tw6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) hrh.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                tgg.g("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        w07Var = w07.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        tgg.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new u67(new r67(readString6, w07Var, (byte) 9), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        vq5 a66 = tw6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                tgg.g("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new u67(new ej6(readString7, (byte) 22), (byte) 0));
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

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
public final class c77 extends Binder implements IInterface {
    public final WeakReference a;
    public final b57 b;
    public final CopyOnWriteArraySet c;
    public fk9 d;
    public lk9 e;
    public int f;
    public bv5 i;
    public bv5 j;
    public int k;
    public y4c l;
    public b77 m;
    public a77 n;

    public c77(i57 i57Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(i57Var);
        this.b = new b57(i57Var);
        this.c = new CopyOnWriteArraySet();
        fk9 fk9Var = fk9.r;
        this.d = fk9Var;
        this.e = lk9.h;
        this.i = fk9Var;
        this.j = fk9Var;
        this.k = 0;
    }

    public static void W(i57 i57Var, g47 g47Var, int i, mla mlaVar) {
        try {
            f47 f47Var = g47Var.e;
            f47Var.getClass();
            f47Var.g(i, mlaVar);
            i57Var.c.a(true, true);
        } catch (RemoteException e) {
            rtd.g("MediaSessionStub", "Failed to send result to controller " + g47Var, e);
        }
    }

    public static rq6 X(cw2 cw2Var) {
        return new rq6(new rq6(cw2Var, (byte) 9), (byte) 8);
    }

    public static cf6 e(i57 i57Var, g47 g47Var, int i, z67 z67Var, cw2 cw2Var) {
        if (i57Var.i()) {
            return zu5.b;
        }
        cf6 cf6Var = (cf6) z67Var.m(i57Var, g47Var, i);
        ?? obj = new Object();
        cf6Var.b(new h67(i57Var, obj, cw2Var, cf6Var, (byte) 2), pr3.a);
        return obj;
    }

    public final void P(dr5 dr5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        lka lkaVar;
        Bundle o = spc.o(bundle2);
        if (dr5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(lka.h, 0);
                if (i2 != 0) {
                    lkaVar = new lka(i2);
                } else {
                    String string = bundle.getString(lka.i);
                    string.getClass();
                    Bundle o2 = spc.o(bundle.getBundle(lka.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    lkaVar = new lka(string, o2);
                }
                if (lp2.i(lkaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        i57 i57Var = (i57) this.a.get();
                        if (i57Var != null && !i57Var.i()) {
                            R(new of(this, dr5Var.asBinder(), lkaVar, i57Var, i, dr5Var, (byte) 7));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(dr5Var, i, lkaVar, 0, new r67(new vi6(z, lkaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                rtd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(g47 g47Var, int i) {
        S(g47Var, i, 1, X(new yo6(this, g47Var, (byte) 8)));
    }

    public final void R(Runnable runnable) {
        i57 i57Var = (i57) this.a.get();
        if (i57Var != null) {
            spc.X(i57Var.l, runnable);
        }
    }

    public final void S(final g47 g47Var, final int i, int i2, final z67 z67Var) {
        boolean z;
        WeakReference weakReference = this.a;
        i57 i57Var = (i57) weakReference.get();
        if (i57Var != null) {
            if (Looper.myLooper() == i57Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            vaf.p(z);
        }
        final i57 i57Var2 = (i57) weakReference.get();
        if (i57Var2 != null && !i57Var2.i()) {
            b57 b57Var = this.b;
            if (b57Var.Z(g47Var)) {
                if (!b57Var.b0(g47Var, i2)) {
                    W(i57Var2, g47Var, i, new mla(-4));
                    return;
                }
                eyf eyfVar = i57Var2.e;
                i57Var2.q(g47Var);
                eyfVar.getClass();
                if (i2 == 27) {
                    z67Var.m(i57Var2, g47Var, i);
                    b57Var.e(g47Var, i2, new Object());
                    return;
                }
                b57Var.e(g47Var, i2, new hv2() {
                    @Override
                    public final cf6 run() {
                        return (cf6) z67.this.m(i57Var2, g47Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        b57 b57Var = this.b;
        ((WeakReference) b57Var.d).clear();
        lv5 M = b57Var.M();
        int size = M.size();
        int i = 0;
        while (i < size) {
            Object obj = M.get(i);
            i++;
            g47 g47Var = (g47) obj;
            b57Var.i0(g47Var);
            f47 f47Var = g47Var.e;
            if (f47Var != null) {
                f47Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            f47 f47Var2 = ((g47) it.next()).e;
            if (f47Var2 != null) {
                f47Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(pq8 pq8Var, HashMap hashMap) {
        String str;
        Object obj = pq8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(pq8 pq8Var, HashMap hashMap) {
        String str;
        Object obj = pq8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(dr5 dr5Var, int i, Bundle bundle, boolean z) {
        if (dr5Var != null && bundle != null) {
            b(dr5Var, i, 31, new r67(new yo6(new z51((byte) 9, bundle, z), new o67((byte) 11), (byte) 6), (byte) 1));
        }
    }

    public final void Z(dr5 dr5Var, int i, IBinder iBinder, boolean z) {
        if (dr5Var != null && iBinder != null) {
            b(dr5Var, i, 20, new r67(new yo6(new z51((byte) 11, iBinder, z), new o67((byte) 11), (byte) 6), (byte) 1));
        }
    }

    public final pq8 a(pq8 pq8Var) {
        Object obj;
        Object obj2 = pq8Var.a;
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
        int i = pq8Var.b;
        Object obj3 = obj;
        p07 p07Var = pq8Var.c;
        Object obj4 = pq8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new pq8(obj2, i, p07Var, obj3, pq8Var.e, pq8Var.f, pq8Var.g, pq8Var.h, pq8Var.i);
    }

    public final xq8 a0(xq8 xq8Var) {
        b77 b77Var;
        bfc bfcVar;
        boolean z;
        y4c y4cVar = xq8Var.j;
        pq8 pq8Var = xq8Var.d;
        pq8 pq8Var2 = xq8Var.e;
        hla hlaVar = xq8Var.c;
        if (y4cVar.p()) {
            return xq8Var;
        }
        if (!Objects.equals(this.l, y4cVar) || (b77Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            x4c x4cVar = new x4c();
            for (int i = 0; i < y4cVar.o(); i++) {
                y4cVar.n(i, x4cVar);
                Object obj = x4cVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(x4cVar.a);
                    Object obj2 = x4cVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = spc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            v4c v4cVar = new v4c();
            for (int i3 = 0; i3 < y4cVar.h(); i3++) {
                y4cVar.f(i3, v4cVar, true);
                Object obj3 = v4cVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(v4cVar.b);
                    Object obj4 = v4cVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = spc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = v4cVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(v4cVar.a);
                    Object obj6 = v4cVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = spc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(hlaVar.a, hashMap);
            V(pq8Var, hashMap);
            V(pq8Var2, hashMap);
            U(hlaVar.a, hashMap2);
            U(pq8Var, hashMap2);
            U(pq8Var2, hashMap2);
            this.i = bv5.g(hashMap);
            this.j = bv5.g(hashMap2);
            this.l = y4cVar;
            b77Var = new b77(y4cVar, this.i, this.j);
            this.m = b77Var;
        }
        hla hlaVar2 = new hla(a(hlaVar.a), hlaVar.b, hlaVar.c, hlaVar.d, hlaVar.e, hlaVar.f, hlaVar.g, hlaVar.h, hlaVar.i, hlaVar.j);
        pq8 a = a(pq8Var);
        pq8 a2 = a(pq8Var2);
        a94 a94Var = xq8Var.a;
        int i6 = xq8Var.b;
        int i7 = xq8Var.f;
        bq8 bq8Var = xq8Var.g;
        int i8 = xq8Var.h;
        boolean z2 = xq8Var.i;
        int i9 = xq8Var.k;
        buc bucVar = xq8Var.l;
        x07 x07Var = xq8Var.m;
        float f = xq8Var.n;
        float f2 = xq8Var.o;
        int i10 = xq8Var.p;
        z00 z00Var = xq8Var.q;
        d73 d73Var = xq8Var.r;
        ph3 ph3Var = xq8Var.s;
        int i11 = xq8Var.t;
        boolean z3 = xq8Var.u;
        boolean z4 = xq8Var.v;
        int i12 = xq8Var.w;
        boolean z5 = xq8Var.x;
        boolean z6 = xq8Var.y;
        int i13 = xq8Var.z;
        int i14 = xq8Var.A;
        x07 x07Var2 = xq8Var.B;
        long j = xq8Var.C;
        long j2 = xq8Var.D;
        long j3 = xq8Var.E;
        dfc dfcVar = xq8Var.F;
        bfc bfcVar2 = xq8Var.G;
        if (!b77Var.p()) {
            bfcVar = bfcVar2;
            if (hlaVar2.a.b >= b77Var.e.o()) {
                z = false;
                vaf.p(z);
                return new xq8(a94Var, i6, hlaVar2, a, a2, i7, bq8Var, i8, z2, bucVar, b77Var, i9, x07Var, f, f2, z00Var, i10, d73Var, ph3Var, i11, z3, z4, i12, i13, i14, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
            }
        } else {
            bfcVar = bfcVar2;
        }
        z = true;
        vaf.p(z);
        return new xq8(a94Var, i6, hlaVar2, a, a2, i7, bq8Var, i8, z2, bucVar, b77Var, i9, x07Var, f, f2, z00Var, i10, d73Var, ph3Var, i11, z3, z4, i12, i13, i14, z5, z6, x07Var2, j, j2, j3, dfcVar, bfcVar);
    }

    public final void b(dr5 dr5Var, int i, int i2, z67 z67Var) {
        c(dr5Var, i, new h94(this, i2, z67Var));
    }

    public final xq8 b0(xq8 xq8Var) {
        lv5 lv5Var = xq8Var.F.a;
        ?? kqVar = new kq(4);
        kq kqVar2 = new kq(4);
        for (int i = 0; i < lv5Var.size(); i++) {
            sec secVar = ((cfc) lv5Var.get(i)).b;
            String str = secVar.b;
            String str2 = (String) this.d.get(secVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = spc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            kqVar.E(secVar, str2);
            kqVar2.x(str, str2);
        }
        this.d = kqVar.D();
        this.e = kqVar2.d(false);
        iv5 p = lv5.p();
        for (int i3 = 0; i3 < lv5Var.size(); i3++) {
            cfc cfcVar = (cfc) lv5Var.get(i3);
            p.c(new cfc(c0(cfcVar.b), cfcVar.c, cfcVar.d, cfcVar.e));
        }
        xq8 a = xq8Var.a(new dfc(p.f()));
        bfc bfcVar = a.G;
        if (bfcVar.H.isEmpty()) {
            return a;
        }
        afc c = bfcVar.a().c();
        xmc n = bfcVar.H.values().n();
        while (n.hasNext()) {
            yec yecVar = (yec) n.next();
            c.a(new yec(c0(yecVar.a), yecVar.b));
        }
        return a.d(c.b());
    }

    public final void c(dr5 dr5Var, int i, y67 y67Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            i57 i57Var = (i57) this.a.get();
            if (i57Var != null && !i57Var.i()) {
                R(new cb6(this, dr5Var.asBinder(), y67Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final sec c0(sec secVar) {
        String str;
        String str2 = (String) this.d.get(secVar);
        if (str2 == null) {
            str2 = secVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = secVar.a;
            is4[] is4VarArr = secVar.d;
            if (i < i2) {
                if (is4VarArr[i].n != null) {
                    is4[] is4VarArr2 = new is4[i2];
                    for (int i3 = 0; i3 < secVar.a; i3++) {
                        is4 is4Var = is4VarArr[i3];
                        String str3 = is4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            hs4 a = is4Var.a();
                            a.m = str;
                            is4VarArr2[i3] = new is4(a);
                        } else {
                            is4VarArr2[i3] = is4Var;
                        }
                    }
                    return new sec(str2, is4VarArr2);
                }
                i++;
            } else {
                return new sec(str2, is4VarArr);
            }
        }
    }

    public final void d(dr5 dr5Var, final int i, final lka lkaVar, final int i2, final z67 z67Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final i57 i57Var = (i57) this.a.get();
            if (i57Var != null && !i57Var.i()) {
                final IBinder asBinder = dr5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        b57 b57Var = c77.this.b;
                        g47 N = b57Var.N(asBinder);
                        if (N == null || !b57Var.Z(N)) {
                            return;
                        }
                        lka lkaVar2 = lkaVar;
                        i57 i57Var2 = i57Var;
                        int i3 = i;
                        if (lkaVar2 != null) {
                            if (!b57Var.d0(N, lkaVar2)) {
                                c77.W(i57Var2, N, i3, new mla(-4));
                                return;
                            }
                        } else if (!b57Var.c0(N, i2)) {
                            c77.W(i57Var2, N, i3, new mla(-4));
                            return;
                        }
                        z67Var.m(i57Var2, N, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(g47 g47Var, br8 br8Var, int i) {
        if (br8Var.m0(17)) {
            b57 b57Var = this.b;
            if (!b57Var.b0(g47Var, 17) && b57Var.b0(g47Var, 16)) {
                return br8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        switch (i) {
            case 3002:
                dr5 a = ow6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new e94(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                dr5 a2 = ow6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new te(readInt3, (byte) 10)));
                    return true;
                }
                break;
            case 3004:
                dr5 a3 = ow6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new vi6((byte) 23)));
                    return true;
                }
                break;
            case 3005:
                dr5 a4 = ow6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new vi6((byte) 27)));
                    return true;
                }
                break;
            case 3006:
                dr5 a5 = ow6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new g94((byte) 4, z)));
                    return true;
                }
                break;
            case 3007:
                Y(ow6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) p3f.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                dr5 a6 = ow6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle != null) {
                    b(a6, readInt7, 31, new r67(new yo6(new f12(bundle, readLong, (byte) 10), new o67((byte) 11), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(ow6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) p3f.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(ow6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(ow6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                dr5 a7 = ow6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new r67(new yo6(new fg(readStrongBinder, readInt9, readLong2, (byte) 5), new o67((byte) 11), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                dr5 a8 = ow6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new g94((byte) 3, z2)));
                    return true;
                }
                break;
            case 3014:
                dr5 a9 = ow6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle2 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle2 != null) {
                    try {
                        mla a10 = mla.a(bundle2);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            i57 i57Var = (i57) this.a.get();
                            if (i57Var != null && !i57Var.i()) {
                                R(new cb6(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                dr5 a11 = ow6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle3 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                i57 i57Var2 = (i57) weakReference.get();
                if (a11 != null && bundle3 != null && i57Var2 != null) {
                    try {
                        Context context = i57Var2.f;
                        jv2 a12 = jv2.a(bundle3);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            rtd.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            idf.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            a67 a67Var = new a67(str, callingPid, callingUid);
                            boolean c0 = vx9.b0(context).c0(a67Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            g47 g47Var = new g47(a67Var, i3, i4, c0, new v67(a11, i4), a12.e);
                            i57 i57Var3 = (i57) weakReference.get();
                            if (i57Var3 != null && !i57Var3.i()) {
                                this.c.add(g47Var);
                                spc.X(i57Var3.l, new h67(this, i57Var3, g47Var, a11));
                            } else {
                                idf.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    idf.a(a11);
                    break;
                }
                break;
            case 3016:
                dr5 a13 = ow6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) p3f.a(parcel, creator), (Bundle) p3f.a(parcel, creator), false);
                return true;
            case 3017:
                dr5 a14 = ow6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new te(readInt14, (byte) 9)));
                    return true;
                }
                break;
            case 3018:
                dr5 a15 = ow6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new g94((byte) 5, z3)));
                    return true;
                }
                break;
            case 3019:
                dr5 a16 = ow6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new rq6(new k67(this, readInt17, (byte) 4), (byte) 8));
                    return true;
                }
                break;
            case 3020:
                dr5 a17 = ow6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new rq6(new g67(this, readInt19, readInt20), (byte) 8));
                    return true;
                }
                break;
            case 3021:
                dr5 a18 = ow6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new o67((byte) 6)));
                    return true;
                }
                break;
            case 3022:
                dr5 a19 = ow6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new tm0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                dr5 a20 = ow6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new cw2() {
                        @Override
                        public final void accept(Object obj) {
                            ((br8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                dr5 a21 = ow6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new y67(this) {
                        public final c77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(g47 g47Var2, int i5) {
                            byte b = r2;
                            c77 c77Var = this.b;
                            switch (b) {
                                case 0:
                                    c77Var.S(g47Var2, i5, 11, c77.X(new o67((byte) 9)));
                                    return;
                                case 1:
                                    c77Var.Q(g47Var2, i5);
                                    return;
                                case 2:
                                    c77Var.S(g47Var2, i5, 3, c77.X(new o67((byte) 14)));
                                    return;
                                case 3:
                                    c77Var.S(g47Var2, i5, 12, c77.X(new o67((byte) 12)));
                                    return;
                                case 4:
                                    c77Var.S(g47Var2, i5, 1, c77.X(new o67((byte) 8)));
                                    return;
                                case 5:
                                    c77Var.S(g47Var2, i5, 9, c77.X(new o67((byte) 13)));
                                    return;
                                default:
                                    c77Var.S(g47Var2, i5, 7, c77.X(new o67((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                dr5 a22 = ow6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new y67(this) {
                        public final c77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(g47 g47Var2, int i5) {
                            byte b = r2;
                            c77 c77Var = this.b;
                            switch (b) {
                                case 0:
                                    c77Var.S(g47Var2, i5, 11, c77.X(new o67((byte) 9)));
                                    return;
                                case 1:
                                    c77Var.Q(g47Var2, i5);
                                    return;
                                case 2:
                                    c77Var.S(g47Var2, i5, 3, c77.X(new o67((byte) 14)));
                                    return;
                                case 3:
                                    c77Var.S(g47Var2, i5, 12, c77.X(new o67((byte) 12)));
                                    return;
                                case 4:
                                    c77Var.S(g47Var2, i5, 1, c77.X(new o67((byte) 8)));
                                    return;
                                case 5:
                                    c77Var.S(g47Var2, i5, 9, c77.X(new o67((byte) 13)));
                                    return;
                                default:
                                    c77Var.S(g47Var2, i5, 7, c77.X(new o67((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                dr5 a23 = ow6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new o67((byte) 4)));
                    return true;
                }
                break;
            case 3027:
                dr5 a24 = ow6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle4 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle4 != null) {
                    try {
                        b(a24, readInt32, 13, X(new rq6(new bq8(bundle4.getFloat(bq8.e, 1.0f), bundle4.getFloat(bq8.f, 1.0f)), (byte) 7)));
                        break;
                    } catch (RuntimeException e3) {
                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                dr5 a25 = ow6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new e94(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                dr5 a26 = ow6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle5 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle5 != null) {
                    b(a26, readInt34, 20, new r67(new yo6(new z67() {
                        @Override
                        public final Object m(i57 i57Var4, g47 g47Var2, int i5) {
                            byte b = r2;
                            Bundle bundle6 = bundle5;
                            switch (b) {
                                case 0:
                                    try {
                                        return i57Var4.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle6)));
                                    } catch (RuntimeException e4) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return v1f.b(e4);
                                    }
                                case 1:
                                    try {
                                        return i57Var4.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle6)));
                                    } catch (RuntimeException e5) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return v1f.b(e5);
                                    }
                                case 2:
                                    try {
                                        return i57Var4.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle6)));
                                    } catch (RuntimeException e6) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return v1f.b(e6);
                                    }
                                default:
                                    try {
                                        x07 b2 = x07.b(g47Var2.c, bundle6);
                                        i57Var4.t();
                                        i57Var4.t.j0(b2);
                                        return v1f.c(new mla(0));
                                    } catch (RuntimeException e7) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return v1f.b(e7);
                                    }
                            }
                        }
                    }, new vi6((byte) 29), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                dr5 a27 = ow6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle6 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle6 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new r67(new yo6(new z67() {
                        @Override
                        public final Object m(i57 i57Var4, g47 g47Var2, int i5) {
                            byte b = r2;
                            Bundle bundle62 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return i57Var4.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle62)));
                                    } catch (RuntimeException e4) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return v1f.b(e4);
                                    }
                                case 1:
                                    try {
                                        return i57Var4.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle62)));
                                    } catch (RuntimeException e5) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return v1f.b(e5);
                                    }
                                case 2:
                                    try {
                                        return i57Var4.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle62)));
                                    } catch (RuntimeException e6) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return v1f.b(e6);
                                    }
                                default:
                                    try {
                                        x07 b2 = x07.b(g47Var2.c, bundle62);
                                        i57Var4.t();
                                        i57Var4.t.j0(b2);
                                        return v1f.c(new mla(0));
                                    } catch (RuntimeException e7) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return v1f.b(e7);
                                    }
                            }
                        }
                    }, new k67(this, readInt36, (byte) 1), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                dr5 a28 = ow6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new r67(new yo6(new z67() {
                        @Override
                        public final Object m(i57 i57Var4, g47 g47Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        lv5 a29 = l41.a(iBinder);
                                        iv5 p = lv5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle7 = (Bundle) a29.get(i6);
                                            bundle7.getClass();
                                            p.c(p07.a(g47Var2.c, bundle7));
                                            i6++;
                                        }
                                        return i57Var4.k(g47Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return v1f.b(e4);
                                    }
                                case 1:
                                    try {
                                        lv5 a30 = l41.a(iBinder);
                                        iv5 p2 = lv5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle8 = (Bundle) a30.get(i6);
                                            bundle8.getClass();
                                            p2.c(p07.a(g47Var2.c, bundle8));
                                            i6++;
                                        }
                                        return i57Var4.k(g47Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return v1f.b(e5);
                                    }
                                default:
                                    try {
                                        lv5 a31 = l41.a(iBinder);
                                        iv5 p3 = lv5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle9 = (Bundle) a31.get(i6);
                                            bundle9.getClass();
                                            p3.c(p07.a(g47Var2.c, bundle9));
                                            i6++;
                                        }
                                        return i57Var4.k(g47Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return v1f.b(e6);
                                    }
                            }
                        }
                    }, new vi6((byte) 28), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                dr5 a29 = ow6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new r67(new yo6(new z67() {
                        @Override
                        public final Object m(i57 i57Var4, g47 g47Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        lv5 a292 = l41.a(iBinder);
                                        iv5 p = lv5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle7 = (Bundle) a292.get(i6);
                                            bundle7.getClass();
                                            p.c(p07.a(g47Var2.c, bundle7));
                                            i6++;
                                        }
                                        return i57Var4.k(g47Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return v1f.b(e4);
                                    }
                                case 1:
                                    try {
                                        lv5 a30 = l41.a(iBinder);
                                        iv5 p2 = lv5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle8 = (Bundle) a30.get(i6);
                                            bundle8.getClass();
                                            p2.c(p07.a(g47Var2.c, bundle8));
                                            i6++;
                                        }
                                        return i57Var4.k(g47Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return v1f.b(e5);
                                    }
                                default:
                                    try {
                                        lv5 a31 = l41.a(iBinder);
                                        iv5 p3 = lv5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle9 = (Bundle) a31.get(i6);
                                            bundle9.getClass();
                                            p3.c(p07.a(g47Var2.c, bundle9));
                                            i6++;
                                        }
                                        return i57Var4.k(g47Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return v1f.b(e6);
                                    }
                            }
                        }
                    }, new k67(this, readInt39, (byte) 3), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                dr5 a30 = ow6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle7 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle7 != null) {
                    b(a30, readInt40, 19, new r67(new z67() {
                        @Override
                        public final Object m(i57 i57Var4, g47 g47Var2, int i5) {
                            byte b = r2;
                            Bundle bundle62 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return i57Var4.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle62)));
                                    } catch (RuntimeException e4) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return v1f.b(e4);
                                    }
                                case 1:
                                    try {
                                        return i57Var4.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle62)));
                                    } catch (RuntimeException e5) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return v1f.b(e5);
                                    }
                                case 2:
                                    try {
                                        return i57Var4.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle62)));
                                    } catch (RuntimeException e6) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return v1f.b(e6);
                                    }
                                default:
                                    try {
                                        x07 b2 = x07.b(g47Var2.c, bundle62);
                                        i57Var4.t();
                                        i57Var4.t.j0(b2);
                                        return v1f.c(new mla(0));
                                    } catch (RuntimeException e7) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return v1f.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                dr5 a31 = ow6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new y67(this) {
                        public final c77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(g47 g47Var2, int i5) {
                            byte b = r2;
                            c77 c77Var = this.b;
                            switch (b) {
                                case 0:
                                    c77Var.S(g47Var2, i5, 11, c77.X(new o67((byte) 9)));
                                    return;
                                case 1:
                                    c77Var.Q(g47Var2, i5);
                                    return;
                                case 2:
                                    c77Var.S(g47Var2, i5, 3, c77.X(new o67((byte) 14)));
                                    return;
                                case 3:
                                    c77Var.S(g47Var2, i5, 12, c77.X(new o67((byte) 12)));
                                    return;
                                case 4:
                                    c77Var.S(g47Var2, i5, 1, c77.X(new o67((byte) 8)));
                                    return;
                                case 5:
                                    c77Var.S(g47Var2, i5, 9, c77.X(new o67((byte) 13)));
                                    return;
                                default:
                                    c77Var.S(g47Var2, i5, 7, c77.X(new o67((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                dr5 a32 = ow6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        i57 i57Var4 = (i57) this.a.get();
                        if (i57Var4 != null && !i57Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final c77 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    c77 c77Var = this.b;
                                    switch (b) {
                                        case 0:
                                            b57 b57Var = c77Var.b;
                                            b57Var.C0();
                                            g47 N = b57Var.N(iBinder);
                                            if (N != null) {
                                                b57Var.i0(N);
                                                return;
                                            }
                                            return;
                                        default:
                                            b57 b57Var2 = c77Var.b;
                                            g47 N2 = b57Var2.N(iBinder);
                                            if (N2 != null) {
                                                b57Var2.F(N2);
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
                dr5 a33 = ow6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new o67((byte) 3)));
                    return true;
                }
                break;
            case 3037:
                dr5 a34 = ow6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new rq6(new k67(this, readInt44, (byte) 0), (byte) 8));
                    return true;
                }
                break;
            case 3038:
                dr5 a35 = ow6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new p50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                dr5 a36 = ow6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new rq6(new fg(this, readInt47, readLong4, (byte) 4), (byte) 8));
                    return true;
                }
                break;
            case 3040:
                dr5 a37 = ow6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new y67(this) {
                        public final c77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(g47 g47Var2, int i5) {
                            byte b = r2;
                            c77 c77Var = this.b;
                            switch (b) {
                                case 0:
                                    c77Var.S(g47Var2, i5, 11, c77.X(new o67((byte) 9)));
                                    return;
                                case 1:
                                    c77Var.Q(g47Var2, i5);
                                    return;
                                case 2:
                                    c77Var.S(g47Var2, i5, 3, c77.X(new o67((byte) 14)));
                                    return;
                                case 3:
                                    c77Var.S(g47Var2, i5, 12, c77.X(new o67((byte) 12)));
                                    return;
                                case 4:
                                    c77Var.S(g47Var2, i5, 1, c77.X(new o67((byte) 8)));
                                    return;
                                case 5:
                                    c77Var.S(g47Var2, i5, 9, c77.X(new o67((byte) 13)));
                                    return;
                                default:
                                    c77Var.S(g47Var2, i5, 7, c77.X(new o67((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                dr5 a38 = ow6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new y67(this) {
                        public final c77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(g47 g47Var2, int i5) {
                            byte b = r2;
                            c77 c77Var = this.b;
                            switch (b) {
                                case 0:
                                    c77Var.S(g47Var2, i5, 11, c77.X(new o67((byte) 9)));
                                    return;
                                case 1:
                                    c77Var.Q(g47Var2, i5);
                                    return;
                                case 2:
                                    c77Var.S(g47Var2, i5, 3, c77.X(new o67((byte) 14)));
                                    return;
                                case 3:
                                    c77Var.S(g47Var2, i5, 12, c77.X(new o67((byte) 12)));
                                    return;
                                case 4:
                                    c77Var.S(g47Var2, i5, 1, c77.X(new o67((byte) 8)));
                                    return;
                                case 5:
                                    c77Var.S(g47Var2, i5, 9, c77.X(new o67((byte) 13)));
                                    return;
                                default:
                                    c77Var.S(g47Var2, i5, 7, c77.X(new o67((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                dr5 a39 = ow6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new vi6((byte) 24)));
                    return true;
                }
                break;
            case 3043:
                dr5 a40 = ow6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new vi6((byte) 21)));
                    return true;
                }
                break;
            case 3044:
                dr5 a41 = ow6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) p3f.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new yo6(this, surface, (byte) 5)));
                    return true;
                }
                break;
            case 3045:
                dr5 a42 = ow6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        i57 i57Var5 = (i57) this.a.get();
                        if (i57Var5 != null && !i57Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final c77 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    c77 c77Var = this.b;
                                    switch (b) {
                                        case 0:
                                            b57 b57Var = c77Var.b;
                                            b57Var.C0();
                                            g47 N = b57Var.N(iBinder);
                                            if (N != null) {
                                                b57Var.i0(N);
                                                return;
                                            }
                                            return;
                                        default:
                                            b57 b57Var2 = c77Var.b;
                                            g47 N2 = b57Var2.N(iBinder);
                                            if (N2 != null) {
                                                b57Var2.F(N2);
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
                dr5 a43 = ow6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new y67(this) {
                        public final c77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(g47 g47Var2, int i5) {
                            byte b = r2;
                            c77 c77Var = this.b;
                            switch (b) {
                                case 0:
                                    c77Var.S(g47Var2, i5, 11, c77.X(new o67((byte) 9)));
                                    return;
                                case 1:
                                    c77Var.Q(g47Var2, i5);
                                    return;
                                case 2:
                                    c77Var.S(g47Var2, i5, 3, c77.X(new o67((byte) 14)));
                                    return;
                                case 3:
                                    c77Var.S(g47Var2, i5, 12, c77.X(new o67((byte) 12)));
                                    return;
                                case 4:
                                    c77Var.S(g47Var2, i5, 1, c77.X(new o67((byte) 8)));
                                    return;
                                case 5:
                                    c77Var.S(g47Var2, i5, 9, c77.X(new o67((byte) 13)));
                                    return;
                                default:
                                    c77Var.S(g47Var2, i5, 7, c77.X(new o67((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                dr5 a44 = ow6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new y67(this) {
                        public final c77 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(g47 g47Var2, int i5) {
                            byte b = r2;
                            c77 c77Var = this.b;
                            switch (b) {
                                case 0:
                                    c77Var.S(g47Var2, i5, 11, c77.X(new o67((byte) 9)));
                                    return;
                                case 1:
                                    c77Var.Q(g47Var2, i5);
                                    return;
                                case 2:
                                    c77Var.S(g47Var2, i5, 3, c77.X(new o67((byte) 14)));
                                    return;
                                case 3:
                                    c77Var.S(g47Var2, i5, 12, c77.X(new o67((byte) 12)));
                                    return;
                                case 4:
                                    c77Var.S(g47Var2, i5, 1, c77.X(new o67((byte) 8)));
                                    return;
                                case 5:
                                    c77Var.S(g47Var2, i5, 9, c77.X(new o67((byte) 13)));
                                    return;
                                default:
                                    c77Var.S(g47Var2, i5, 7, c77.X(new o67((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                dr5 a45 = ow6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle8 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle8 != null) {
                    try {
                        b(a45, readInt55, 29, X(new yo6(this, bfc.b(bundle8), (byte) 4)));
                        break;
                    } catch (RuntimeException e4) {
                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                dr5 a46 = ow6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle9 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle9 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        rtd.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new r67(new vi6(readString, td9.a(bundle9)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            rtd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                dr5 a47 = ow6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle10 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle10 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new r67(new o67(td9.a(bundle10), (byte) 15), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                dr5 a48 = ow6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new tm0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                dr5 a49 = ow6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new te(readInt62, (byte) 8)));
                    return true;
                }
                break;
            case 3053:
                dr5 a50 = ow6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new te(readInt64, (byte) 7)));
                    return true;
                }
                break;
            case 3054:
                dr5 a51 = ow6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z4 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new cw2() {
                        @Override
                        public final void accept(Object obj) {
                            ((br8) obj).G(readInt66, z4);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                dr5 a52 = ow6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle11 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle11 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new r67(new yo6(new z67() {
                        @Override
                        public final Object m(i57 i57Var42, g47 g47Var2, int i5) {
                            byte b = r2;
                            Bundle bundle62 = bundle11;
                            switch (b) {
                                case 0:
                                    try {
                                        return i57Var42.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle62)));
                                    } catch (RuntimeException e42) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return v1f.b(e42);
                                    }
                                case 1:
                                    try {
                                        return i57Var42.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle62)));
                                    } catch (RuntimeException e52) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return v1f.b(e52);
                                    }
                                case 2:
                                    try {
                                        return i57Var42.k(g47Var2, lv5.u(p07.a(g47Var2.c, bundle62)));
                                    } catch (RuntimeException e62) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return v1f.b(e62);
                                    }
                                default:
                                    try {
                                        x07 b2 = x07.b(g47Var2.c, bundle62);
                                        i57Var42.t();
                                        i57Var42.t.j0(b2);
                                        return v1f.c(new mla(0));
                                    } catch (RuntimeException e7) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return v1f.b(e7);
                                    }
                            }
                        }
                    }, new k67(this, readInt68, (byte) 2), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                dr5 a53 = ow6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new r67(new yo6(new z67() {
                        @Override
                        public final Object m(i57 i57Var42, g47 g47Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        lv5 a292 = l41.a(iBinder);
                                        iv5 p = lv5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle72 = (Bundle) a292.get(i6);
                                            bundle72.getClass();
                                            p.c(p07.a(g47Var2.c, bundle72));
                                            i6++;
                                        }
                                        return i57Var42.k(g47Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return v1f.b(e42);
                                    }
                                case 1:
                                    try {
                                        lv5 a302 = l41.a(iBinder);
                                        iv5 p2 = lv5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle82 = (Bundle) a302.get(i6);
                                            bundle82.getClass();
                                            p2.c(p07.a(g47Var2.c, bundle82));
                                            i6++;
                                        }
                                        return i57Var42.k(g47Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return v1f.b(e52);
                                    }
                                default:
                                    try {
                                        lv5 a312 = l41.a(iBinder);
                                        iv5 p3 = lv5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle92 = (Bundle) a312.get(i6);
                                            bundle92.getClass();
                                            p3.c(p07.a(g47Var2.c, bundle92));
                                            i6++;
                                        }
                                        return i57Var42.k(g47Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return v1f.b(e62);
                                    }
                            }
                        }
                    }, new g67(this, readInt70, readInt71), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                dr5 a54 = ow6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle12 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                boolean z5 = parcel.readInt() != 0;
                if (a54 != null && bundle12 != null) {
                    try {
                        b(a54, readInt72, 35, X(new z51((byte) 10, z00.a(bundle12), z5)));
                        break;
                    } catch (RuntimeException e7) {
                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                dr5 a55 = ow6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new vi6((byte) 20)));
                    return true;
                }
                break;
            case 3059:
                dr5 a56 = ow6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new o67((byte) 1)));
                    return true;
                }
                break;
            case 3060:
                dr5 a57 = ow6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                P(a57, readInt75, (Bundle) p3f.a(parcel, creator2), (Bundle) p3f.a(parcel, creator2), parcel.readInt() != 0);
                return true;
            case 3061:
                dr5 a58 = ow6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) p3f.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new k01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                dr5 a59 = ow6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new g67(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                r07 r07Var = null;
                switch (i) {
                    case 4001:
                        dr5 a60 = ow6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle13 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle13 != null) {
                                try {
                                    r07Var = r07.a(bundle13);
                                } catch (RuntimeException e8) {
                                    rtd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new r67(new o67(r07Var, (byte) 2), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        dr5 a61 = ow6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                rtd.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new r67(new vi6(readString2, (byte) 25), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        dr5 a62 = ow6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle14 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                rtd.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                rtd.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                rtd.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle14 != null) {
                                    try {
                                        r07Var = r07.a(bundle14);
                                    } catch (RuntimeException e9) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new r67(new vi6(readString3, readInt85, readInt86, r07Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        dr5 a63 = ow6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle15 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                rtd.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle15 != null) {
                                    try {
                                        r07Var = r07.a(bundle15);
                                    } catch (RuntimeException e10) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new r67(new o67(readString4, r07Var, (byte) 7), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        dr5 a64 = ow6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle16 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                rtd.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                rtd.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                rtd.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle16 != null) {
                                    try {
                                        r07Var = r07.a(bundle16);
                                    } catch (RuntimeException e11) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new r67(new o67(readString5, readInt89, readInt90, r07Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        dr5 a65 = ow6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle17 = (Bundle) p3f.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                rtd.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        r07Var = r07.a(bundle17);
                                    } catch (RuntimeException e12) {
                                        rtd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new r67(new o67(readString6, r07Var, (byte) 5), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        dr5 a66 = ow6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                rtd.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new r67(new vi6(readString7, (byte) 18), (byte) 0));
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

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
public final class o37 extends Binder implements IInterface {
    public final WeakReference a;
    public final n17 b;
    public final CopyOnWriteArraySet c;
    public re9 d;
    public xe9 e;
    public int f;
    public yr5 i;
    public yr5 j;
    public int k;
    public wxb l;
    public n37 m;
    public m37 n;

    public o37(u17 u17Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(u17Var);
        this.b = new n17(u17Var);
        this.c = new CopyOnWriteArraySet();
        re9 re9Var = re9.r;
        this.d = re9Var;
        this.e = xe9.h;
        this.i = re9Var;
        this.j = re9Var;
        this.k = 0;
    }

    public static void W(u17 u17Var, t07 t07Var, int i, sfa sfaVar) {
        try {
            s07 s07Var = t07Var.e;
            s07Var.getClass();
            s07Var.g(i, sfaVar);
            u17Var.c.a(true, true);
        } catch (RemoteException e) {
            amd.g("MediaSessionStub", "Failed to send result to controller " + t07Var, e);
        }
    }

    public static zp6 X(kv2 kv2Var) {
        return new zp6(new zp6(kv2Var, (byte) 7), (byte) 6);
    }

    public static ub6 e(u17 u17Var, t07 t07Var, int i, l37 l37Var, kv2 kv2Var) {
        if (u17Var.i()) {
            return wr5.b;
        }
        ub6 ub6Var = (ub6) l37Var.l(u17Var, t07Var, i);
        ?? obj = new Object();
        ub6Var.b(new k27(u17Var, obj, kv2Var, ub6Var, (byte) 3), nq3.a);
        return obj;
    }

    public final void P(ao5 ao5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        tea teaVar;
        Bundle o = gic.o(bundle2);
        if (ao5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(tea.h, 0);
                if (i2 != 0) {
                    teaVar = new tea(i2);
                } else {
                    String string = bundle.getString(tea.i);
                    string.getClass();
                    Bundle o2 = gic.o(bundle.getBundle(tea.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    teaVar = new tea(string, o2);
                }
                if (ro2.i(teaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        u17 u17Var = (u17) this.a.get();
                        if (u17Var != null && !u17Var.i()) {
                            R(new af(this, ao5Var.asBinder(), teaVar, u17Var, i, ao5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(ao5Var, i, teaVar, 0, new d37(new nf6(z, teaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                amd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(t07 t07Var, int i) {
        S(t07Var, i, 1, X(new pq6(this, t07Var, (byte) 6)));
    }

    public final void R(Runnable runnable) {
        u17 u17Var = (u17) this.a.get();
        if (u17Var != null) {
            gic.X(u17Var.l, runnable);
        }
    }

    public final void S(final t07 t07Var, final int i, int i2, final l37 l37Var) {
        boolean z;
        WeakReference weakReference = this.a;
        u17 u17Var = (u17) weakReference.get();
        if (u17Var != null) {
            if (Looper.myLooper() == u17Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
        }
        final u17 u17Var2 = (u17) weakReference.get();
        if (u17Var2 != null && !u17Var2.i()) {
            n17 n17Var = this.b;
            if (n17Var.Y(t07Var)) {
                if (!n17Var.a0(t07Var, i2)) {
                    W(u17Var2, t07Var, i, new sfa(-4));
                    return;
                }
                jqf jqfVar = u17Var2.e;
                u17Var2.q(t07Var);
                jqfVar.getClass();
                if (i2 == 27) {
                    l37Var.l(u17Var2, t07Var, i);
                    n17Var.f(t07Var, i2, new Object());
                    return;
                }
                n17Var.f(t07Var, i2, new ou2() {
                    @Override
                    public final ub6 run() {
                        return (ub6) l37.this.l(u17Var2, t07Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        n17 n17Var = this.b;
        ((WeakReference) n17Var.d).clear();
        is5 M = n17Var.M();
        int size = M.size();
        int i = 0;
        while (i < size) {
            Object obj = M.get(i);
            i++;
            t07 t07Var = (t07) obj;
            n17Var.k0(t07Var);
            s07 s07Var = t07Var.e;
            if (s07Var != null) {
                s07Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            s07 s07Var2 = ((t07) it.next()).e;
            if (s07Var2 != null) {
                s07Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(hl8 hl8Var, HashMap hashMap) {
        String str;
        Object obj = hl8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(hl8 hl8Var, HashMap hashMap) {
        String str;
        Object obj = hl8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(ao5 ao5Var, int i, Bundle bundle, boolean z) {
        if (ao5Var != null && bundle != null) {
            b(ao5Var, i, 31, new d37(new pq6(new r51((byte) 9, bundle, z), new a37((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final void Z(ao5 ao5Var, int i, IBinder iBinder, boolean z) {
        if (ao5Var != null && iBinder != null) {
            b(ao5Var, i, 20, new d37(new pq6(new r51((byte) 11, iBinder, z), new a37((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final hl8 a(hl8 hl8Var) {
        Object obj;
        Object obj2 = hl8Var.a;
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
        int i = hl8Var.b;
        Object obj3 = obj;
        bx6 bx6Var = hl8Var.c;
        Object obj4 = hl8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new hl8(obj2, i, bx6Var, obj3, hl8Var.e, hl8Var.f, hl8Var.g, hl8Var.h, hl8Var.i);
    }

    public final pl8 a0(pl8 pl8Var) {
        n37 n37Var;
        z7c z7cVar;
        boolean z;
        wxb wxbVar = pl8Var.j;
        hl8 hl8Var = pl8Var.d;
        hl8 hl8Var2 = pl8Var.e;
        pfa pfaVar = pl8Var.c;
        if (wxbVar.p()) {
            return pl8Var;
        }
        if (!Objects.equals(this.l, wxbVar) || (n37Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            vxb vxbVar = new vxb();
            for (int i = 0; i < wxbVar.o(); i++) {
                wxbVar.n(i, vxbVar);
                Object obj = vxbVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(vxbVar.a);
                    Object obj2 = vxbVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = gic.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            txb txbVar = new txb();
            for (int i3 = 0; i3 < wxbVar.h(); i3++) {
                wxbVar.f(i3, txbVar, true);
                Object obj3 = txbVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(txbVar.b);
                    Object obj4 = txbVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = gic.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = txbVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(txbVar.a);
                    Object obj6 = txbVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = gic.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(pfaVar.a, hashMap);
            V(hl8Var, hashMap);
            V(hl8Var2, hashMap);
            U(pfaVar.a, hashMap2);
            U(hl8Var, hashMap2);
            U(hl8Var2, hashMap2);
            this.i = yr5.g(hashMap);
            this.j = yr5.g(hashMap2);
            this.l = wxbVar;
            n37Var = new n37(wxbVar, this.i, this.j);
            this.m = n37Var;
        }
        pfa pfaVar2 = new pfa(a(pfaVar.a), pfaVar.b, pfaVar.c, pfaVar.d, pfaVar.e, pfaVar.f, pfaVar.g, pfaVar.h, pfaVar.i, pfaVar.j);
        hl8 a = a(hl8Var);
        hl8 a2 = a(hl8Var2);
        f84 f84Var = pl8Var.a;
        int i6 = pl8Var.b;
        int i7 = pl8Var.f;
        tk8 tk8Var = pl8Var.g;
        int i8 = pl8Var.h;
        boolean z2 = pl8Var.i;
        int i9 = pl8Var.k;
        hmc hmcVar = pl8Var.l;
        jx6 jx6Var = pl8Var.m;
        float f = pl8Var.n;
        float f2 = pl8Var.o;
        int i10 = pl8Var.p;
        n00 n00Var = pl8Var.q;
        m63 m63Var = pl8Var.r;
        vg3 vg3Var = pl8Var.s;
        int i11 = pl8Var.t;
        boolean z3 = pl8Var.u;
        boolean z4 = pl8Var.v;
        int i12 = pl8Var.w;
        boolean z5 = pl8Var.x;
        boolean z6 = pl8Var.y;
        int i13 = pl8Var.z;
        int i14 = pl8Var.A;
        jx6 jx6Var2 = pl8Var.B;
        long j = pl8Var.C;
        long j2 = pl8Var.D;
        long j3 = pl8Var.E;
        c8c c8cVar = pl8Var.F;
        z7c z7cVar2 = pl8Var.G;
        if (!n37Var.p()) {
            z7cVar = z7cVar2;
            if (pfaVar2.a.b >= n37Var.e.o()) {
                z = false;
                v2f.p(z);
                return new pl8(f84Var, i6, pfaVar2, a, a2, i7, tk8Var, i8, z2, hmcVar, n37Var, i9, jx6Var, f, f2, n00Var, i10, m63Var, vg3Var, i11, z3, z4, i12, i13, i14, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
            }
        } else {
            z7cVar = z7cVar2;
        }
        z = true;
        v2f.p(z);
        return new pl8(f84Var, i6, pfaVar2, a, a2, i7, tk8Var, i8, z2, hmcVar, n37Var, i9, jx6Var, f, f2, n00Var, i10, m63Var, vg3Var, i11, z3, z4, i12, i13, i14, z5, z6, jx6Var2, j, j2, j3, c8cVar, z7cVar);
    }

    public final void b(ao5 ao5Var, int i, int i2, l37 l37Var) {
        c(ao5Var, i, new m84(this, i2, l37Var));
    }

    public final pl8 b0(pl8 pl8Var) {
        is5 is5Var = pl8Var.F.a;
        ?? wpVar = new wp(4);
        wp wpVar2 = new wp(4);
        for (int i = 0; i < is5Var.size(); i++) {
            q7c q7cVar = ((b8c) is5Var.get(i)).b;
            String str = q7cVar.b;
            String str2 = (String) this.d.get(q7cVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = gic.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            wpVar.F(q7cVar, str2);
            wpVar2.x(str, str2);
        }
        this.d = wpVar.E();
        this.e = wpVar2.e(false);
        fs5 p = is5.p();
        for (int i3 = 0; i3 < is5Var.size(); i3++) {
            b8c b8cVar = (b8c) is5Var.get(i3);
            p.c(new b8c(c0(b8cVar.b), b8cVar.c, b8cVar.d, b8cVar.e));
        }
        pl8 a = pl8Var.a(new c8c(p.f()));
        z7c z7cVar = a.G;
        if (z7cVar.H.isEmpty()) {
            return a;
        }
        y7c c = z7cVar.a().c();
        ufc n = z7cVar.H.values().n();
        while (n.hasNext()) {
            w7c w7cVar = (w7c) n.next();
            c.a(new w7c(c0(w7cVar.a), w7cVar.b));
        }
        return a.d(c.b());
    }

    public final void c(ao5 ao5Var, int i, k37 k37Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            u17 u17Var = (u17) this.a.get();
            if (u17Var != null && !u17Var.i()) {
                R(new u76(this, ao5Var.asBinder(), k37Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final q7c c0(q7c q7cVar) {
        String str;
        String str2 = (String) this.d.get(q7cVar);
        if (str2 == null) {
            str2 = q7cVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = q7cVar.a;
            cr4[] cr4VarArr = q7cVar.d;
            if (i < i2) {
                if (cr4VarArr[i].n != null) {
                    cr4[] cr4VarArr2 = new cr4[i2];
                    for (int i3 = 0; i3 < q7cVar.a; i3++) {
                        cr4 cr4Var = cr4VarArr[i3];
                        String str3 = cr4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            br4 a = cr4Var.a();
                            a.m = str;
                            cr4VarArr2[i3] = new cr4(a);
                        } else {
                            cr4VarArr2[i3] = cr4Var;
                        }
                    }
                    return new q7c(str2, cr4VarArr2);
                }
                i++;
            } else {
                return new q7c(str2, cr4VarArr);
            }
        }
    }

    public final void d(ao5 ao5Var, final int i, final tea teaVar, final int i2, final l37 l37Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final u17 u17Var = (u17) this.a.get();
            if (u17Var != null && !u17Var.i()) {
                final IBinder asBinder = ao5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        n17 n17Var = o37.this.b;
                        t07 N = n17Var.N(asBinder);
                        if (N == null || !n17Var.Y(N)) {
                            return;
                        }
                        tea teaVar2 = teaVar;
                        u17 u17Var2 = u17Var;
                        int i3 = i;
                        if (teaVar2 != null) {
                            if (!n17Var.d0(N, teaVar2)) {
                                o37.W(u17Var2, N, i3, new sfa(-4));
                                return;
                            }
                        } else if (!n17Var.c0(N, i2)) {
                            o37.W(u17Var2, N, i3, new sfa(-4));
                            return;
                        }
                        l37Var.l(u17Var2, N, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(t07 t07Var, tl8 tl8Var, int i) {
        if (tl8Var.m0(17)) {
            n17 n17Var = this.b;
            if (!n17Var.a0(t07Var, 17) && n17Var.a0(t07Var, 16)) {
                return tl8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        ao5 ao5Var;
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
                ao5 a = bt6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new j84(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                ao5 a2 = bt6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new fe(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                ao5 a3 = bt6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new nf6((byte) 22)));
                    return true;
                }
                break;
            case 3005:
                ao5 a4 = bt6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new nf6((byte) 26)));
                    return true;
                }
                break;
            case 3006:
                ao5 a5 = bt6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new l84((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(bt6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) uve.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                ao5 a6 = bt6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new d37(new pq6(new h12(bundle2, readLong, (byte) 9), new a37((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(bt6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) uve.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(bt6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(bt6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                ao5 a7 = bt6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new d37(new pq6(new sf(readStrongBinder, readInt9, readLong2, (byte) 5), new a37((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                ao5 a8 = bt6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new l84((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                ao5 a9 = bt6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        sfa a10 = sfa.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            u17 u17Var = (u17) this.a.get();
                            if (u17Var != null && !u17Var.i()) {
                                R(new u76(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                ao5 a11 = bt6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                u17 u17Var2 = (u17) weakReference.get();
                if (a11 != null && bundle4 != null && u17Var2 != null) {
                    try {
                        Context context = u17Var2.f;
                        qu2 a12 = qu2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            amd.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            i5f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            n27 n27Var = new n27(str, callingPid, callingUid);
                            boolean G = ks9.F(context).G(n27Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            t07 t07Var = new t07(n27Var, i3, i4, G, new h37(a11, i4), a12.e);
                            u17 u17Var3 = (u17) weakReference.get();
                            if (u17Var3 != null && !u17Var3.i()) {
                                this.c.add(t07Var);
                                gic.X(u17Var3.l, new k27(this, u17Var3, t07Var, a11, (byte) 2));
                            } else {
                                i5f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    i5f.a(a11);
                    break;
                }
                break;
            case 3016:
                ao5 a13 = bt6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) uve.a(parcel, creator), (Bundle) uve.a(parcel, creator), false);
                return true;
            case 3017:
                ao5 a14 = bt6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new fe(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                ao5 a15 = bt6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new l84((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                ao5 a16 = bt6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new zp6(new w27(this, readInt17, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3020:
                ao5 a17 = bt6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new zp6(new t27(this, readInt19, readInt20), (byte) 6));
                    return true;
                }
                break;
            case 3021:
                ao5 a18 = bt6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new a37((byte) 5)));
                    return true;
                }
                break;
            case 3022:
                ao5 a19 = bt6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new jm0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                ao5 a20 = bt6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new kv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((tl8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                ao5 a21 = bt6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new k37(this) {
                        public final o37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(t07 t07Var2, int i5) {
                            byte b = r2;
                            o37 o37Var = this.b;
                            switch (b) {
                                case 0:
                                    o37Var.S(t07Var2, i5, 11, o37.X(new a37((byte) 8)));
                                    return;
                                case 1:
                                    o37Var.Q(t07Var2, i5);
                                    return;
                                case 2:
                                    o37Var.S(t07Var2, i5, 3, o37.X(new a37((byte) 13)));
                                    return;
                                case 3:
                                    o37Var.S(t07Var2, i5, 12, o37.X(new a37((byte) 11)));
                                    return;
                                case 4:
                                    o37Var.S(t07Var2, i5, 1, o37.X(new a37((byte) 7)));
                                    return;
                                case 5:
                                    o37Var.S(t07Var2, i5, 9, o37.X(new a37((byte) 12)));
                                    return;
                                default:
                                    o37Var.S(t07Var2, i5, 7, o37.X(new a37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                ao5 a22 = bt6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new k37(this) {
                        public final o37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(t07 t07Var2, int i5) {
                            byte b = r2;
                            o37 o37Var = this.b;
                            switch (b) {
                                case 0:
                                    o37Var.S(t07Var2, i5, 11, o37.X(new a37((byte) 8)));
                                    return;
                                case 1:
                                    o37Var.Q(t07Var2, i5);
                                    return;
                                case 2:
                                    o37Var.S(t07Var2, i5, 3, o37.X(new a37((byte) 13)));
                                    return;
                                case 3:
                                    o37Var.S(t07Var2, i5, 12, o37.X(new a37((byte) 11)));
                                    return;
                                case 4:
                                    o37Var.S(t07Var2, i5, 1, o37.X(new a37((byte) 7)));
                                    return;
                                case 5:
                                    o37Var.S(t07Var2, i5, 9, o37.X(new a37((byte) 12)));
                                    return;
                                default:
                                    o37Var.S(t07Var2, i5, 7, o37.X(new a37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                ao5 a23 = bt6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new a37((byte) 3)));
                    return true;
                }
                break;
            case 3027:
                ao5 a24 = bt6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new zp6(new tk8(bundle5.getFloat(tk8.e, 1.0f), bundle5.getFloat(tk8.f, 1.0f)), (byte) 5)));
                        break;
                    } catch (RuntimeException e3) {
                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                ao5 a25 = bt6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new j84(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                ao5 a26 = bt6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new d37(new pq6(new l37() {
                        @Override
                        public final Object l(u17 u17Var4, t07 t07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return u17Var4.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return due.b(e4);
                                    }
                                case 1:
                                    try {
                                        return u17Var4.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return due.b(e5);
                                    }
                                case 2:
                                    try {
                                        return u17Var4.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return due.b(e6);
                                    }
                                default:
                                    try {
                                        jx6 b2 = jx6.b(t07Var2.c, bundle7);
                                        u17Var4.t();
                                        u17Var4.t.j0(b2);
                                        return due.c(new sfa(0));
                                    } catch (RuntimeException e7) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return due.b(e7);
                                    }
                            }
                        }
                    }, new nf6((byte) 28), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                ao5 a27 = bt6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new d37(new pq6(new l37() {
                        @Override
                        public final Object l(u17 u17Var4, t07 t07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return u17Var4.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return due.b(e4);
                                    }
                                case 1:
                                    try {
                                        return u17Var4.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return due.b(e5);
                                    }
                                case 2:
                                    try {
                                        return u17Var4.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return due.b(e6);
                                    }
                                default:
                                    try {
                                        jx6 b2 = jx6.b(t07Var2.c, bundle72);
                                        u17Var4.t();
                                        u17Var4.t.j0(b2);
                                        return due.c(new sfa(0));
                                    } catch (RuntimeException e7) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return due.b(e7);
                                    }
                            }
                        }
                    }, new w27(this, readInt36, (byte) 1), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                ao5 a28 = bt6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new d37(new pq6(new l37() {
                        @Override
                        public final Object l(u17 u17Var4, t07 t07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        is5 a29 = d41.a(iBinder);
                                        fs5 p = is5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(bx6.a(t07Var2.c, bundle8));
                                            i6++;
                                        }
                                        return u17Var4.k(t07Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return due.b(e4);
                                    }
                                case 1:
                                    try {
                                        is5 a30 = d41.a(iBinder);
                                        fs5 p2 = is5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(bx6.a(t07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return u17Var4.k(t07Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return due.b(e5);
                                    }
                                default:
                                    try {
                                        is5 a31 = d41.a(iBinder);
                                        fs5 p3 = is5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(bx6.a(t07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return u17Var4.k(t07Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return due.b(e6);
                                    }
                            }
                        }
                    }, new nf6((byte) 27), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                ao5 a29 = bt6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new d37(new pq6(new l37() {
                        @Override
                        public final Object l(u17 u17Var4, t07 t07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        is5 a292 = d41.a(iBinder);
                                        fs5 p = is5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(bx6.a(t07Var2.c, bundle8));
                                            i6++;
                                        }
                                        return u17Var4.k(t07Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return due.b(e4);
                                    }
                                case 1:
                                    try {
                                        is5 a30 = d41.a(iBinder);
                                        fs5 p2 = is5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(bx6.a(t07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return u17Var4.k(t07Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return due.b(e5);
                                    }
                                default:
                                    try {
                                        is5 a31 = d41.a(iBinder);
                                        fs5 p3 = is5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(bx6.a(t07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return u17Var4.k(t07Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return due.b(e6);
                                    }
                            }
                        }
                    }, new w27(this, readInt39, (byte) 3), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                ao5 a30 = bt6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new d37(new l37() {
                        @Override
                        public final Object l(u17 u17Var4, t07 t07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return u17Var4.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return due.b(e4);
                                    }
                                case 1:
                                    try {
                                        return u17Var4.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return due.b(e5);
                                    }
                                case 2:
                                    try {
                                        return u17Var4.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return due.b(e6);
                                    }
                                default:
                                    try {
                                        jx6 b2 = jx6.b(t07Var2.c, bundle72);
                                        u17Var4.t();
                                        u17Var4.t.j0(b2);
                                        return due.c(new sfa(0));
                                    } catch (RuntimeException e7) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return due.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                ao5 a31 = bt6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new k37(this) {
                        public final o37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(t07 t07Var2, int i5) {
                            byte b = r2;
                            o37 o37Var = this.b;
                            switch (b) {
                                case 0:
                                    o37Var.S(t07Var2, i5, 11, o37.X(new a37((byte) 8)));
                                    return;
                                case 1:
                                    o37Var.Q(t07Var2, i5);
                                    return;
                                case 2:
                                    o37Var.S(t07Var2, i5, 3, o37.X(new a37((byte) 13)));
                                    return;
                                case 3:
                                    o37Var.S(t07Var2, i5, 12, o37.X(new a37((byte) 11)));
                                    return;
                                case 4:
                                    o37Var.S(t07Var2, i5, 1, o37.X(new a37((byte) 7)));
                                    return;
                                case 5:
                                    o37Var.S(t07Var2, i5, 9, o37.X(new a37((byte) 12)));
                                    return;
                                default:
                                    o37Var.S(t07Var2, i5, 7, o37.X(new a37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                ao5 a32 = bt6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        u17 u17Var4 = (u17) this.a.get();
                        if (u17Var4 != null && !u17Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final o37 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    o37 o37Var = this.b;
                                    switch (b) {
                                        case 0:
                                            n17 n17Var = o37Var.b;
                                            n17Var.F0();
                                            t07 N = n17Var.N(iBinder);
                                            if (N != null) {
                                                n17Var.k0(N);
                                                return;
                                            }
                                            return;
                                        default:
                                            n17 n17Var2 = o37Var.b;
                                            t07 N2 = n17Var2.N(iBinder);
                                            if (N2 != null) {
                                                n17Var2.G(N2);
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
                ao5 a33 = bt6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new a37((byte) 2)));
                    return true;
                }
                break;
            case 3037:
                ao5 a34 = bt6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new zp6(new w27(this, readInt44, (byte) 0), (byte) 6));
                    return true;
                }
                break;
            case 3038:
                ao5 a35 = bt6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new d50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                ao5 a36 = bt6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new zp6(new sf(this, readInt47, readLong4, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3040:
                ao5 a37 = bt6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new k37(this) {
                        public final o37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(t07 t07Var2, int i5) {
                            byte b = r2;
                            o37 o37Var = this.b;
                            switch (b) {
                                case 0:
                                    o37Var.S(t07Var2, i5, 11, o37.X(new a37((byte) 8)));
                                    return;
                                case 1:
                                    o37Var.Q(t07Var2, i5);
                                    return;
                                case 2:
                                    o37Var.S(t07Var2, i5, 3, o37.X(new a37((byte) 13)));
                                    return;
                                case 3:
                                    o37Var.S(t07Var2, i5, 12, o37.X(new a37((byte) 11)));
                                    return;
                                case 4:
                                    o37Var.S(t07Var2, i5, 1, o37.X(new a37((byte) 7)));
                                    return;
                                case 5:
                                    o37Var.S(t07Var2, i5, 9, o37.X(new a37((byte) 12)));
                                    return;
                                default:
                                    o37Var.S(t07Var2, i5, 7, o37.X(new a37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                ao5 a38 = bt6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new k37(this) {
                        public final o37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(t07 t07Var2, int i5) {
                            byte b = r2;
                            o37 o37Var = this.b;
                            switch (b) {
                                case 0:
                                    o37Var.S(t07Var2, i5, 11, o37.X(new a37((byte) 8)));
                                    return;
                                case 1:
                                    o37Var.Q(t07Var2, i5);
                                    return;
                                case 2:
                                    o37Var.S(t07Var2, i5, 3, o37.X(new a37((byte) 13)));
                                    return;
                                case 3:
                                    o37Var.S(t07Var2, i5, 12, o37.X(new a37((byte) 11)));
                                    return;
                                case 4:
                                    o37Var.S(t07Var2, i5, 1, o37.X(new a37((byte) 7)));
                                    return;
                                case 5:
                                    o37Var.S(t07Var2, i5, 9, o37.X(new a37((byte) 12)));
                                    return;
                                default:
                                    o37Var.S(t07Var2, i5, 7, o37.X(new a37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                ao5 a39 = bt6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new nf6((byte) 23)));
                    return true;
                }
                break;
            case 3043:
                ao5 a40 = bt6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new nf6((byte) 20)));
                    return true;
                }
                break;
            case 3044:
                ao5 a41 = bt6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) uve.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new pq6(this, surface, (byte) 3)));
                    return true;
                }
                break;
            case 3045:
                ao5 a42 = bt6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        u17 u17Var5 = (u17) this.a.get();
                        if (u17Var5 != null && !u17Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final o37 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    o37 o37Var = this.b;
                                    switch (b) {
                                        case 0:
                                            n17 n17Var = o37Var.b;
                                            n17Var.F0();
                                            t07 N = n17Var.N(iBinder);
                                            if (N != null) {
                                                n17Var.k0(N);
                                                return;
                                            }
                                            return;
                                        default:
                                            n17 n17Var2 = o37Var.b;
                                            t07 N2 = n17Var2.N(iBinder);
                                            if (N2 != null) {
                                                n17Var2.G(N2);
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
                ao5 a43 = bt6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new k37(this) {
                        public final o37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(t07 t07Var2, int i5) {
                            byte b = r2;
                            o37 o37Var = this.b;
                            switch (b) {
                                case 0:
                                    o37Var.S(t07Var2, i5, 11, o37.X(new a37((byte) 8)));
                                    return;
                                case 1:
                                    o37Var.Q(t07Var2, i5);
                                    return;
                                case 2:
                                    o37Var.S(t07Var2, i5, 3, o37.X(new a37((byte) 13)));
                                    return;
                                case 3:
                                    o37Var.S(t07Var2, i5, 12, o37.X(new a37((byte) 11)));
                                    return;
                                case 4:
                                    o37Var.S(t07Var2, i5, 1, o37.X(new a37((byte) 7)));
                                    return;
                                case 5:
                                    o37Var.S(t07Var2, i5, 9, o37.X(new a37((byte) 12)));
                                    return;
                                default:
                                    o37Var.S(t07Var2, i5, 7, o37.X(new a37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                ao5 a44 = bt6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new k37(this) {
                        public final o37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(t07 t07Var2, int i5) {
                            byte b = r2;
                            o37 o37Var = this.b;
                            switch (b) {
                                case 0:
                                    o37Var.S(t07Var2, i5, 11, o37.X(new a37((byte) 8)));
                                    return;
                                case 1:
                                    o37Var.Q(t07Var2, i5);
                                    return;
                                case 2:
                                    o37Var.S(t07Var2, i5, 3, o37.X(new a37((byte) 13)));
                                    return;
                                case 3:
                                    o37Var.S(t07Var2, i5, 12, o37.X(new a37((byte) 11)));
                                    return;
                                case 4:
                                    o37Var.S(t07Var2, i5, 1, o37.X(new a37((byte) 7)));
                                    return;
                                case 5:
                                    o37Var.S(t07Var2, i5, 9, o37.X(new a37((byte) 12)));
                                    return;
                                default:
                                    o37Var.S(t07Var2, i5, 7, o37.X(new a37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                ao5 a45 = bt6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new pq6(this, z7c.b(bundle9), (byte) 2)));
                        break;
                    } catch (RuntimeException e4) {
                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                ao5 a46 = bt6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        amd.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new d37(new nf6(readString, b89.a(bundle10)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            amd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                ao5 a47 = bt6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new d37(new a37(b89.a(bundle11), (byte) 14), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                ao5 a48 = bt6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new jm0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                ao5 a49 = bt6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new fe(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                ao5 a50 = bt6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new fe(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                ao5 a51 = bt6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new kv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((tl8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                ao5 a52 = bt6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new d37(new pq6(new l37() {
                        @Override
                        public final Object l(u17 u17Var42, t07 t07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return u17Var42.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return due.b(e42);
                                    }
                                case 1:
                                    try {
                                        return u17Var42.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return due.b(e52);
                                    }
                                case 2:
                                    try {
                                        return u17Var42.k(t07Var2, is5.u(bx6.a(t07Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return due.b(e62);
                                    }
                                default:
                                    try {
                                        jx6 b2 = jx6.b(t07Var2.c, bundle72);
                                        u17Var42.t();
                                        u17Var42.t.j0(b2);
                                        return due.c(new sfa(0));
                                    } catch (RuntimeException e7) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return due.b(e7);
                                    }
                            }
                        }
                    }, new w27(this, readInt68, (byte) 2), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                ao5 a53 = bt6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new d37(new pq6(new l37() {
                        @Override
                        public final Object l(u17 u17Var42, t07 t07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        is5 a292 = d41.a(iBinder);
                                        fs5 p = is5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(bx6.a(t07Var2.c, bundle82));
                                            i6++;
                                        }
                                        return u17Var42.k(t07Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return due.b(e42);
                                    }
                                case 1:
                                    try {
                                        is5 a302 = d41.a(iBinder);
                                        fs5 p2 = is5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(bx6.a(t07Var2.c, bundle92));
                                            i6++;
                                        }
                                        return u17Var42.k(t07Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return due.b(e52);
                                    }
                                default:
                                    try {
                                        is5 a312 = d41.a(iBinder);
                                        fs5 p3 = is5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(bx6.a(t07Var2.c, bundle102));
                                            i6++;
                                        }
                                        return u17Var42.k(t07Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return due.b(e62);
                                    }
                            }
                        }
                    }, new t27(this, readInt70, readInt71), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                ao5 a54 = bt6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new r51((byte) 10, n00.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                ao5 a55 = bt6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new nf6((byte) 19)));
                    return true;
                }
                break;
            case 3059:
                ao5 a56 = bt6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new a37((byte) 0)));
                    return true;
                }
                break;
            case 3060:
                ao5 a57 = bt6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) uve.a(parcel, creator2);
                Bundle bundle15 = (Bundle) uve.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    ao5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    ao5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(ao5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                ao5 a58 = bt6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) uve.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new c01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                ao5 a59 = bt6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new t27(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                dx6 dx6Var = null;
                switch (i) {
                    case 4001:
                        ao5 a60 = bt6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    dx6Var = dx6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    amd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new d37(new a37(dx6Var, (byte) 1), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        ao5 a61 = bt6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                amd.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new d37(new nf6(readString2, (byte) 24), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        ao5 a62 = bt6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                amd.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                amd.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                amd.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        dx6Var = dx6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new d37(new nf6(readString3, readInt85, readInt86, dx6Var, (byte) 18), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        ao5 a63 = bt6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                amd.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        dx6Var = dx6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new d37(new a37(readString4, dx6Var, (byte) 6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        ao5 a64 = bt6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                amd.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                amd.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                amd.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        dx6Var = dx6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new d37(new nf6(readString5, readInt89, readInt90, dx6Var, (byte) 29), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        ao5 a65 = bt6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                amd.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        dx6Var = dx6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new d37(new a37(readString6, dx6Var, (byte) 4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        ao5 a66 = bt6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                amd.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new d37(new nf6(readString7, (byte) 17), (byte) 0));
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

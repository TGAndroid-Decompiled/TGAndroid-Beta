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
public final class q37 extends Binder implements IInterface {
    public final WeakReference a;
    public final p17 b;
    public final CopyOnWriteArraySet c;
    public se9 d;
    public ye9 e;
    public int f;
    public as5 i;
    public as5 j;
    public int k;
    public wxb l;
    public p37 m;
    public o37 n;

    public q37(w17 w17Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(w17Var);
        this.b = new p17(w17Var);
        this.c = new CopyOnWriteArraySet();
        se9 se9Var = se9.r;
        this.d = se9Var;
        this.e = ye9.h;
        this.i = se9Var;
        this.j = se9Var;
        this.k = 0;
    }

    public static void W(w17 w17Var, u07 u07Var, int i, tfa tfaVar) {
        try {
            t07 t07Var = u07Var.e;
            t07Var.getClass();
            t07Var.g(i, tfaVar);
            w17Var.c.a(true, true);
        } catch (RemoteException e) {
            amd.g("MediaSessionStub", "Failed to send result to controller " + u07Var, e);
        }
    }

    public static bq6 X(lv2 lv2Var) {
        return new bq6(new bq6(lv2Var, (byte) 7), (byte) 6);
    }

    public static wb6 e(w17 w17Var, u07 u07Var, int i, n37 n37Var, lv2 lv2Var) {
        if (w17Var.i()) {
            return yr5.b;
        }
        wb6 wb6Var = (wb6) n37Var.l(w17Var, u07Var, i);
        ?? obj = new Object();
        wb6Var.b(new m27(w17Var, obj, lv2Var, wb6Var, (byte) 3), oq3.a);
        return obj;
    }

    public final void P(co5 co5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        uea ueaVar;
        Bundle o = hic.o(bundle2);
        if (co5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(uea.h, 0);
                if (i2 != 0) {
                    ueaVar = new uea(i2);
                } else {
                    String string = bundle.getString(uea.i);
                    string.getClass();
                    Bundle o2 = hic.o(bundle.getBundle(uea.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    ueaVar = new uea(string, o2);
                }
                if (so2.i(ueaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        w17 w17Var = (w17) this.a.get();
                        if (w17Var != null && !w17Var.i()) {
                            R(new bf(this, co5Var.asBinder(), ueaVar, w17Var, i, co5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(co5Var, i, ueaVar, 0, new f37(new pf6(z, ueaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                amd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(u07 u07Var, int i) {
        S(u07Var, i, 1, X(new rq6(this, u07Var, (byte) 6)));
    }

    public final void R(Runnable runnable) {
        w17 w17Var = (w17) this.a.get();
        if (w17Var != null) {
            hic.X(w17Var.l, runnable);
        }
    }

    public final void S(final u07 u07Var, final int i, int i2, final n37 n37Var) {
        boolean z;
        WeakReference weakReference = this.a;
        w17 w17Var = (w17) weakReference.get();
        if (w17Var != null) {
            if (Looper.myLooper() == w17Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
        }
        final w17 w17Var2 = (w17) weakReference.get();
        if (w17Var2 != null && !w17Var2.i()) {
            p17 p17Var = this.b;
            if (p17Var.Y(u07Var)) {
                if (!p17Var.a0(u07Var, i2)) {
                    W(w17Var2, u07Var, i, new tfa(-4));
                    return;
                }
                jqf jqfVar = w17Var2.e;
                w17Var2.q(u07Var);
                jqfVar.getClass();
                if (i2 == 27) {
                    n37Var.l(w17Var2, u07Var, i);
                    p17Var.f(u07Var, i2, new Object());
                    return;
                }
                p17Var.f(u07Var, i2, new pu2() {
                    @Override
                    public final wb6 run() {
                        return (wb6) n37.this.l(w17Var2, u07Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        p17 p17Var = this.b;
        ((WeakReference) p17Var.d).clear();
        ks5 M = p17Var.M();
        int size = M.size();
        int i = 0;
        while (i < size) {
            Object obj = M.get(i);
            i++;
            u07 u07Var = (u07) obj;
            p17Var.k0(u07Var);
            t07 t07Var = u07Var.e;
            if (t07Var != null) {
                t07Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            t07 t07Var2 = ((u07) it.next()).e;
            if (t07Var2 != null) {
                t07Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(il8 il8Var, HashMap hashMap) {
        String str;
        Object obj = il8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(il8 il8Var, HashMap hashMap) {
        String str;
        Object obj = il8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(co5 co5Var, int i, Bundle bundle, boolean z) {
        if (co5Var != null && bundle != null) {
            b(co5Var, i, 31, new f37(new rq6(new s51((byte) 9, bundle, z), new c37((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final void Z(co5 co5Var, int i, IBinder iBinder, boolean z) {
        if (co5Var != null && iBinder != null) {
            b(co5Var, i, 20, new f37(new rq6(new s51((byte) 11, iBinder, z), new c37((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final il8 a(il8 il8Var) {
        Object obj;
        Object obj2 = il8Var.a;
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
        int i = il8Var.b;
        Object obj3 = obj;
        dx6 dx6Var = il8Var.c;
        Object obj4 = il8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new il8(obj2, i, dx6Var, obj3, il8Var.e, il8Var.f, il8Var.g, il8Var.h, il8Var.i);
    }

    public final ql8 a0(ql8 ql8Var) {
        p37 p37Var;
        a8c a8cVar;
        boolean z;
        wxb wxbVar = ql8Var.j;
        il8 il8Var = ql8Var.d;
        il8 il8Var2 = ql8Var.e;
        qfa qfaVar = ql8Var.c;
        if (wxbVar.p()) {
            return ql8Var;
        }
        if (!Objects.equals(this.l, wxbVar) || (p37Var = this.m) == null) {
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
                        String str2 = hic.a;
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
                        String str4 = hic.a;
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
                        String str6 = hic.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(qfaVar.a, hashMap);
            V(il8Var, hashMap);
            V(il8Var2, hashMap);
            U(qfaVar.a, hashMap2);
            U(il8Var, hashMap2);
            U(il8Var2, hashMap2);
            this.i = as5.g(hashMap);
            this.j = as5.g(hashMap2);
            this.l = wxbVar;
            p37Var = new p37(wxbVar, this.i, this.j);
            this.m = p37Var;
        }
        qfa qfaVar2 = new qfa(a(qfaVar.a), qfaVar.b, qfaVar.c, qfaVar.d, qfaVar.e, qfaVar.f, qfaVar.g, qfaVar.h, qfaVar.i, qfaVar.j);
        il8 a = a(il8Var);
        il8 a2 = a(il8Var2);
        g84 g84Var = ql8Var.a;
        int i6 = ql8Var.b;
        int i7 = ql8Var.f;
        uk8 uk8Var = ql8Var.g;
        int i8 = ql8Var.h;
        boolean z2 = ql8Var.i;
        int i9 = ql8Var.k;
        imc imcVar = ql8Var.l;
        lx6 lx6Var = ql8Var.m;
        float f = ql8Var.n;
        float f2 = ql8Var.o;
        int i10 = ql8Var.p;
        o00 o00Var = ql8Var.q;
        n63 n63Var = ql8Var.r;
        wg3 wg3Var = ql8Var.s;
        int i11 = ql8Var.t;
        boolean z3 = ql8Var.u;
        boolean z4 = ql8Var.v;
        int i12 = ql8Var.w;
        boolean z5 = ql8Var.x;
        boolean z6 = ql8Var.y;
        int i13 = ql8Var.z;
        int i14 = ql8Var.A;
        lx6 lx6Var2 = ql8Var.B;
        long j = ql8Var.C;
        long j2 = ql8Var.D;
        long j3 = ql8Var.E;
        d8c d8cVar = ql8Var.F;
        a8c a8cVar2 = ql8Var.G;
        if (!p37Var.p()) {
            a8cVar = a8cVar2;
            if (qfaVar2.a.b >= p37Var.e.o()) {
                z = false;
                v2f.p(z);
                return new ql8(g84Var, i6, qfaVar2, a, a2, i7, uk8Var, i8, z2, imcVar, p37Var, i9, lx6Var, f, f2, o00Var, i10, n63Var, wg3Var, i11, z3, z4, i12, i13, i14, z5, z6, lx6Var2, j, j2, j3, d8cVar, a8cVar);
            }
        } else {
            a8cVar = a8cVar2;
        }
        z = true;
        v2f.p(z);
        return new ql8(g84Var, i6, qfaVar2, a, a2, i7, uk8Var, i8, z2, imcVar, p37Var, i9, lx6Var, f, f2, o00Var, i10, n63Var, wg3Var, i11, z3, z4, i12, i13, i14, z5, z6, lx6Var2, j, j2, j3, d8cVar, a8cVar);
    }

    public final void b(co5 co5Var, int i, int i2, n37 n37Var) {
        c(co5Var, i, new n84(this, i2, n37Var));
    }

    public final ql8 b0(ql8 ql8Var) {
        ks5 ks5Var = ql8Var.F.a;
        ?? xpVar = new xp(4);
        xp xpVar2 = new xp(4);
        for (int i = 0; i < ks5Var.size(); i++) {
            r7c r7cVar = ((c8c) ks5Var.get(i)).b;
            String str = r7cVar.b;
            String str2 = (String) this.d.get(r7cVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = hic.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            xpVar.F(r7cVar, str2);
            xpVar2.x(str, str2);
        }
        this.d = xpVar.E();
        this.e = xpVar2.e(false);
        hs5 p = ks5.p();
        for (int i3 = 0; i3 < ks5Var.size(); i3++) {
            c8c c8cVar = (c8c) ks5Var.get(i3);
            p.c(new c8c(c0(c8cVar.b), c8cVar.c, c8cVar.d, c8cVar.e));
        }
        ql8 a = ql8Var.a(new d8c(p.f()));
        a8c a8cVar = a.G;
        if (a8cVar.H.isEmpty()) {
            return a;
        }
        z7c c = a8cVar.a().c();
        vfc n = a8cVar.H.values().n();
        while (n.hasNext()) {
            x7c x7cVar = (x7c) n.next();
            c.a(new x7c(c0(x7cVar.a), x7cVar.b));
        }
        return a.d(c.b());
    }

    public final void c(co5 co5Var, int i, m37 m37Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            w17 w17Var = (w17) this.a.get();
            if (w17Var != null && !w17Var.i()) {
                R(new w76(this, co5Var.asBinder(), m37Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final r7c c0(r7c r7cVar) {
        String str;
        String str2 = (String) this.d.get(r7cVar);
        if (str2 == null) {
            str2 = r7cVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = r7cVar.a;
            er4[] er4VarArr = r7cVar.d;
            if (i < i2) {
                if (er4VarArr[i].n != null) {
                    er4[] er4VarArr2 = new er4[i2];
                    for (int i3 = 0; i3 < r7cVar.a; i3++) {
                        er4 er4Var = er4VarArr[i3];
                        String str3 = er4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            dr4 a = er4Var.a();
                            a.m = str;
                            er4VarArr2[i3] = new er4(a);
                        } else {
                            er4VarArr2[i3] = er4Var;
                        }
                    }
                    return new r7c(str2, er4VarArr2);
                }
                i++;
            } else {
                return new r7c(str2, er4VarArr);
            }
        }
    }

    public final void d(co5 co5Var, final int i, final uea ueaVar, final int i2, final n37 n37Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final w17 w17Var = (w17) this.a.get();
            if (w17Var != null && !w17Var.i()) {
                final IBinder asBinder = co5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        p17 p17Var = q37.this.b;
                        u07 N = p17Var.N(asBinder);
                        if (N == null || !p17Var.Y(N)) {
                            return;
                        }
                        uea ueaVar2 = ueaVar;
                        w17 w17Var2 = w17Var;
                        int i3 = i;
                        if (ueaVar2 != null) {
                            if (!p17Var.d0(N, ueaVar2)) {
                                q37.W(w17Var2, N, i3, new tfa(-4));
                                return;
                            }
                        } else if (!p17Var.c0(N, i2)) {
                            q37.W(w17Var2, N, i3, new tfa(-4));
                            return;
                        }
                        n37Var.l(w17Var2, N, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(u07 u07Var, ul8 ul8Var, int i) {
        if (ul8Var.m0(17)) {
            p17 p17Var = this.b;
            if (!p17Var.a0(u07Var, 17) && p17Var.a0(u07Var, 16)) {
                return ul8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        co5 co5Var;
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
                co5 a = dt6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new k84(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                co5 a2 = dt6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new ge(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                co5 a3 = dt6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new pf6((byte) 22)));
                    return true;
                }
                break;
            case 3005:
                co5 a4 = dt6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new pf6((byte) 26)));
                    return true;
                }
                break;
            case 3006:
                co5 a5 = dt6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new m84((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(dt6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) uve.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                co5 a6 = dt6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new f37(new rq6(new i12(bundle2, readLong, (byte) 9), new c37((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(dt6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) uve.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(dt6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(dt6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                co5 a7 = dt6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new f37(new rq6(new tf(readStrongBinder, readInt9, readLong2, (byte) 5), new c37((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                co5 a8 = dt6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new m84((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                co5 a9 = dt6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        tfa a10 = tfa.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            w17 w17Var = (w17) this.a.get();
                            if (w17Var != null && !w17Var.i()) {
                                R(new w76(this, a9.asBinder(), readInt11, a10, (byte) 4));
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
                co5 a11 = dt6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                w17 w17Var2 = (w17) weakReference.get();
                if (a11 != null && bundle4 != null && w17Var2 != null) {
                    try {
                        Context context = w17Var2.f;
                        ru2 a12 = ru2.a(bundle4);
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
                            p27 p27Var = new p27(str, callingPid, callingUid);
                            boolean G = ls9.F(context).G(p27Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            u07 u07Var = new u07(p27Var, i3, i4, G, new j37(a11, i4), a12.e);
                            w17 w17Var3 = (w17) weakReference.get();
                            if (w17Var3 != null && !w17Var3.i()) {
                                this.c.add(u07Var);
                                hic.X(w17Var3.l, new m27(this, w17Var3, u07Var, a11, (byte) 2));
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
                co5 a13 = dt6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) uve.a(parcel, creator), (Bundle) uve.a(parcel, creator), false);
                return true;
            case 3017:
                co5 a14 = dt6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new ge(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                co5 a15 = dt6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new m84((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                co5 a16 = dt6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new bq6(new y27(this, readInt17, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3020:
                co5 a17 = dt6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new bq6(new v27(this, readInt19, readInt20), (byte) 6));
                    return true;
                }
                break;
            case 3021:
                co5 a18 = dt6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new c37((byte) 5)));
                    return true;
                }
                break;
            case 3022:
                co5 a19 = dt6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new km0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                co5 a20 = dt6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new lv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((ul8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                co5 a21 = dt6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new m37(this) {
                        public final q37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(u07 u07Var2, int i5) {
                            byte b = r2;
                            q37 q37Var = this.b;
                            switch (b) {
                                case 0:
                                    q37Var.S(u07Var2, i5, 11, q37.X(new c37((byte) 8)));
                                    return;
                                case 1:
                                    q37Var.Q(u07Var2, i5);
                                    return;
                                case 2:
                                    q37Var.S(u07Var2, i5, 3, q37.X(new c37((byte) 13)));
                                    return;
                                case 3:
                                    q37Var.S(u07Var2, i5, 12, q37.X(new c37((byte) 11)));
                                    return;
                                case 4:
                                    q37Var.S(u07Var2, i5, 1, q37.X(new c37((byte) 7)));
                                    return;
                                case 5:
                                    q37Var.S(u07Var2, i5, 9, q37.X(new c37((byte) 12)));
                                    return;
                                default:
                                    q37Var.S(u07Var2, i5, 7, q37.X(new c37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                co5 a22 = dt6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new m37(this) {
                        public final q37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(u07 u07Var2, int i5) {
                            byte b = r2;
                            q37 q37Var = this.b;
                            switch (b) {
                                case 0:
                                    q37Var.S(u07Var2, i5, 11, q37.X(new c37((byte) 8)));
                                    return;
                                case 1:
                                    q37Var.Q(u07Var2, i5);
                                    return;
                                case 2:
                                    q37Var.S(u07Var2, i5, 3, q37.X(new c37((byte) 13)));
                                    return;
                                case 3:
                                    q37Var.S(u07Var2, i5, 12, q37.X(new c37((byte) 11)));
                                    return;
                                case 4:
                                    q37Var.S(u07Var2, i5, 1, q37.X(new c37((byte) 7)));
                                    return;
                                case 5:
                                    q37Var.S(u07Var2, i5, 9, q37.X(new c37((byte) 12)));
                                    return;
                                default:
                                    q37Var.S(u07Var2, i5, 7, q37.X(new c37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                co5 a23 = dt6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new c37((byte) 3)));
                    return true;
                }
                break;
            case 3027:
                co5 a24 = dt6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new bq6(new uk8(bundle5.getFloat(uk8.e, 1.0f), bundle5.getFloat(uk8.f, 1.0f)), (byte) 5)));
                        break;
                    } catch (RuntimeException e3) {
                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                co5 a25 = dt6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new k84(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                co5 a26 = dt6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new f37(new rq6(new n37() {
                        @Override
                        public final Object l(w17 w17Var4, u07 u07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return w17Var4.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return due.b(e4);
                                    }
                                case 1:
                                    try {
                                        return w17Var4.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return due.b(e5);
                                    }
                                case 2:
                                    try {
                                        return w17Var4.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return due.b(e6);
                                    }
                                default:
                                    try {
                                        lx6 b2 = lx6.b(u07Var2.c, bundle7);
                                        w17Var4.t();
                                        w17Var4.t.j0(b2);
                                        return due.c(new tfa(0));
                                    } catch (RuntimeException e7) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return due.b(e7);
                                    }
                            }
                        }
                    }, new pf6((byte) 28), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                co5 a27 = dt6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new f37(new rq6(new n37() {
                        @Override
                        public final Object l(w17 w17Var4, u07 u07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return w17Var4.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return due.b(e4);
                                    }
                                case 1:
                                    try {
                                        return w17Var4.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return due.b(e5);
                                    }
                                case 2:
                                    try {
                                        return w17Var4.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return due.b(e6);
                                    }
                                default:
                                    try {
                                        lx6 b2 = lx6.b(u07Var2.c, bundle72);
                                        w17Var4.t();
                                        w17Var4.t.j0(b2);
                                        return due.c(new tfa(0));
                                    } catch (RuntimeException e7) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return due.b(e7);
                                    }
                            }
                        }
                    }, new y27(this, readInt36, (byte) 1), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                co5 a28 = dt6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new f37(new rq6(new n37() {
                        @Override
                        public final Object l(w17 w17Var4, u07 u07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        ks5 a29 = e41.a(iBinder);
                                        hs5 p = ks5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(dx6.a(u07Var2.c, bundle8));
                                            i6++;
                                        }
                                        return w17Var4.k(u07Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return due.b(e4);
                                    }
                                case 1:
                                    try {
                                        ks5 a30 = e41.a(iBinder);
                                        hs5 p2 = ks5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(dx6.a(u07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return w17Var4.k(u07Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return due.b(e5);
                                    }
                                default:
                                    try {
                                        ks5 a31 = e41.a(iBinder);
                                        hs5 p3 = ks5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(dx6.a(u07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return w17Var4.k(u07Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return due.b(e6);
                                    }
                            }
                        }
                    }, new pf6((byte) 27), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                co5 a29 = dt6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new f37(new rq6(new n37() {
                        @Override
                        public final Object l(w17 w17Var4, u07 u07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        ks5 a292 = e41.a(iBinder);
                                        hs5 p = ks5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(dx6.a(u07Var2.c, bundle8));
                                            i6++;
                                        }
                                        return w17Var4.k(u07Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return due.b(e4);
                                    }
                                case 1:
                                    try {
                                        ks5 a30 = e41.a(iBinder);
                                        hs5 p2 = ks5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(dx6.a(u07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return w17Var4.k(u07Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return due.b(e5);
                                    }
                                default:
                                    try {
                                        ks5 a31 = e41.a(iBinder);
                                        hs5 p3 = ks5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(dx6.a(u07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return w17Var4.k(u07Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return due.b(e6);
                                    }
                            }
                        }
                    }, new y27(this, readInt39, (byte) 3), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                co5 a30 = dt6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new f37(new n37() {
                        @Override
                        public final Object l(w17 w17Var4, u07 u07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return w17Var4.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return due.b(e4);
                                    }
                                case 1:
                                    try {
                                        return w17Var4.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return due.b(e5);
                                    }
                                case 2:
                                    try {
                                        return w17Var4.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return due.b(e6);
                                    }
                                default:
                                    try {
                                        lx6 b2 = lx6.b(u07Var2.c, bundle72);
                                        w17Var4.t();
                                        w17Var4.t.j0(b2);
                                        return due.c(new tfa(0));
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
                co5 a31 = dt6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new m37(this) {
                        public final q37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(u07 u07Var2, int i5) {
                            byte b = r2;
                            q37 q37Var = this.b;
                            switch (b) {
                                case 0:
                                    q37Var.S(u07Var2, i5, 11, q37.X(new c37((byte) 8)));
                                    return;
                                case 1:
                                    q37Var.Q(u07Var2, i5);
                                    return;
                                case 2:
                                    q37Var.S(u07Var2, i5, 3, q37.X(new c37((byte) 13)));
                                    return;
                                case 3:
                                    q37Var.S(u07Var2, i5, 12, q37.X(new c37((byte) 11)));
                                    return;
                                case 4:
                                    q37Var.S(u07Var2, i5, 1, q37.X(new c37((byte) 7)));
                                    return;
                                case 5:
                                    q37Var.S(u07Var2, i5, 9, q37.X(new c37((byte) 12)));
                                    return;
                                default:
                                    q37Var.S(u07Var2, i5, 7, q37.X(new c37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                co5 a32 = dt6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        w17 w17Var4 = (w17) this.a.get();
                        if (w17Var4 != null && !w17Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final q37 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    q37 q37Var = this.b;
                                    switch (b) {
                                        case 0:
                                            p17 p17Var = q37Var.b;
                                            p17Var.F0();
                                            u07 N = p17Var.N(iBinder);
                                            if (N != null) {
                                                p17Var.k0(N);
                                                return;
                                            }
                                            return;
                                        default:
                                            p17 p17Var2 = q37Var.b;
                                            u07 N2 = p17Var2.N(iBinder);
                                            if (N2 != null) {
                                                p17Var2.G(N2);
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
                co5 a33 = dt6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new c37((byte) 2)));
                    return true;
                }
                break;
            case 3037:
                co5 a34 = dt6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new bq6(new y27(this, readInt44, (byte) 0), (byte) 6));
                    return true;
                }
                break;
            case 3038:
                co5 a35 = dt6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new e50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                co5 a36 = dt6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new bq6(new tf(this, readInt47, readLong4, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3040:
                co5 a37 = dt6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new m37(this) {
                        public final q37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(u07 u07Var2, int i5) {
                            byte b = r2;
                            q37 q37Var = this.b;
                            switch (b) {
                                case 0:
                                    q37Var.S(u07Var2, i5, 11, q37.X(new c37((byte) 8)));
                                    return;
                                case 1:
                                    q37Var.Q(u07Var2, i5);
                                    return;
                                case 2:
                                    q37Var.S(u07Var2, i5, 3, q37.X(new c37((byte) 13)));
                                    return;
                                case 3:
                                    q37Var.S(u07Var2, i5, 12, q37.X(new c37((byte) 11)));
                                    return;
                                case 4:
                                    q37Var.S(u07Var2, i5, 1, q37.X(new c37((byte) 7)));
                                    return;
                                case 5:
                                    q37Var.S(u07Var2, i5, 9, q37.X(new c37((byte) 12)));
                                    return;
                                default:
                                    q37Var.S(u07Var2, i5, 7, q37.X(new c37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                co5 a38 = dt6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new m37(this) {
                        public final q37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(u07 u07Var2, int i5) {
                            byte b = r2;
                            q37 q37Var = this.b;
                            switch (b) {
                                case 0:
                                    q37Var.S(u07Var2, i5, 11, q37.X(new c37((byte) 8)));
                                    return;
                                case 1:
                                    q37Var.Q(u07Var2, i5);
                                    return;
                                case 2:
                                    q37Var.S(u07Var2, i5, 3, q37.X(new c37((byte) 13)));
                                    return;
                                case 3:
                                    q37Var.S(u07Var2, i5, 12, q37.X(new c37((byte) 11)));
                                    return;
                                case 4:
                                    q37Var.S(u07Var2, i5, 1, q37.X(new c37((byte) 7)));
                                    return;
                                case 5:
                                    q37Var.S(u07Var2, i5, 9, q37.X(new c37((byte) 12)));
                                    return;
                                default:
                                    q37Var.S(u07Var2, i5, 7, q37.X(new c37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                co5 a39 = dt6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new pf6((byte) 23)));
                    return true;
                }
                break;
            case 3043:
                co5 a40 = dt6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new pf6((byte) 20)));
                    return true;
                }
                break;
            case 3044:
                co5 a41 = dt6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) uve.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new rq6(this, surface, (byte) 3)));
                    return true;
                }
                break;
            case 3045:
                co5 a42 = dt6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        w17 w17Var5 = (w17) this.a.get();
                        if (w17Var5 != null && !w17Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final q37 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    q37 q37Var = this.b;
                                    switch (b) {
                                        case 0:
                                            p17 p17Var = q37Var.b;
                                            p17Var.F0();
                                            u07 N = p17Var.N(iBinder);
                                            if (N != null) {
                                                p17Var.k0(N);
                                                return;
                                            }
                                            return;
                                        default:
                                            p17 p17Var2 = q37Var.b;
                                            u07 N2 = p17Var2.N(iBinder);
                                            if (N2 != null) {
                                                p17Var2.G(N2);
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
                co5 a43 = dt6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new m37(this) {
                        public final q37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(u07 u07Var2, int i5) {
                            byte b = r2;
                            q37 q37Var = this.b;
                            switch (b) {
                                case 0:
                                    q37Var.S(u07Var2, i5, 11, q37.X(new c37((byte) 8)));
                                    return;
                                case 1:
                                    q37Var.Q(u07Var2, i5);
                                    return;
                                case 2:
                                    q37Var.S(u07Var2, i5, 3, q37.X(new c37((byte) 13)));
                                    return;
                                case 3:
                                    q37Var.S(u07Var2, i5, 12, q37.X(new c37((byte) 11)));
                                    return;
                                case 4:
                                    q37Var.S(u07Var2, i5, 1, q37.X(new c37((byte) 7)));
                                    return;
                                case 5:
                                    q37Var.S(u07Var2, i5, 9, q37.X(new c37((byte) 12)));
                                    return;
                                default:
                                    q37Var.S(u07Var2, i5, 7, q37.X(new c37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                co5 a44 = dt6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new m37(this) {
                        public final q37 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(u07 u07Var2, int i5) {
                            byte b = r2;
                            q37 q37Var = this.b;
                            switch (b) {
                                case 0:
                                    q37Var.S(u07Var2, i5, 11, q37.X(new c37((byte) 8)));
                                    return;
                                case 1:
                                    q37Var.Q(u07Var2, i5);
                                    return;
                                case 2:
                                    q37Var.S(u07Var2, i5, 3, q37.X(new c37((byte) 13)));
                                    return;
                                case 3:
                                    q37Var.S(u07Var2, i5, 12, q37.X(new c37((byte) 11)));
                                    return;
                                case 4:
                                    q37Var.S(u07Var2, i5, 1, q37.X(new c37((byte) 7)));
                                    return;
                                case 5:
                                    q37Var.S(u07Var2, i5, 9, q37.X(new c37((byte) 12)));
                                    return;
                                default:
                                    q37Var.S(u07Var2, i5, 7, q37.X(new c37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                co5 a45 = dt6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new rq6(this, a8c.b(bundle9), (byte) 2)));
                        break;
                    } catch (RuntimeException e4) {
                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                co5 a46 = dt6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        amd.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new f37(new pf6(readString, c89.a(bundle10)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            amd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                co5 a47 = dt6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new f37(new c37(c89.a(bundle11), (byte) 14), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                co5 a48 = dt6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new km0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                co5 a49 = dt6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new ge(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                co5 a50 = dt6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new ge(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                co5 a51 = dt6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new lv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((ul8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                co5 a52 = dt6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new f37(new rq6(new n37() {
                        @Override
                        public final Object l(w17 w17Var42, u07 u07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return w17Var42.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return due.b(e42);
                                    }
                                case 1:
                                    try {
                                        return w17Var42.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return due.b(e52);
                                    }
                                case 2:
                                    try {
                                        return w17Var42.k(u07Var2, ks5.u(dx6.a(u07Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return due.b(e62);
                                    }
                                default:
                                    try {
                                        lx6 b2 = lx6.b(u07Var2.c, bundle72);
                                        w17Var42.t();
                                        w17Var42.t.j0(b2);
                                        return due.c(new tfa(0));
                                    } catch (RuntimeException e7) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return due.b(e7);
                                    }
                            }
                        }
                    }, new y27(this, readInt68, (byte) 2), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                co5 a53 = dt6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new f37(new rq6(new n37() {
                        @Override
                        public final Object l(w17 w17Var42, u07 u07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        ks5 a292 = e41.a(iBinder);
                                        hs5 p = ks5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(dx6.a(u07Var2.c, bundle82));
                                            i6++;
                                        }
                                        return w17Var42.k(u07Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return due.b(e42);
                                    }
                                case 1:
                                    try {
                                        ks5 a302 = e41.a(iBinder);
                                        hs5 p2 = ks5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(dx6.a(u07Var2.c, bundle92));
                                            i6++;
                                        }
                                        return w17Var42.k(u07Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return due.b(e52);
                                    }
                                default:
                                    try {
                                        ks5 a312 = e41.a(iBinder);
                                        hs5 p3 = ks5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(dx6.a(u07Var2.c, bundle102));
                                            i6++;
                                        }
                                        return w17Var42.k(u07Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return due.b(e62);
                                    }
                            }
                        }
                    }, new v27(this, readInt70, readInt71), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                co5 a54 = dt6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new s51((byte) 10, o00.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                co5 a55 = dt6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new pf6((byte) 19)));
                    return true;
                }
                break;
            case 3059:
                co5 a56 = dt6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new c37((byte) 0)));
                    return true;
                }
                break;
            case 3060:
                co5 a57 = dt6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) uve.a(parcel, creator2);
                Bundle bundle15 = (Bundle) uve.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    co5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    co5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(co5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                co5 a58 = dt6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) uve.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new d01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                co5 a59 = dt6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new v27(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                fx6 fx6Var = null;
                switch (i) {
                    case 4001:
                        co5 a60 = dt6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) uve.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    fx6Var = fx6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    amd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new f37(new c37(fx6Var, (byte) 1), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        co5 a61 = dt6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                amd.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new f37(new pf6(readString2, (byte) 24), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        co5 a62 = dt6.a(parcel.readStrongBinder());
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
                                        fx6Var = fx6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new f37(new pf6(readString3, readInt85, readInt86, fx6Var, (byte) 18), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        co5 a63 = dt6.a(parcel.readStrongBinder());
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
                                        fx6Var = fx6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new f37(new c37(readString4, fx6Var, (byte) 6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        co5 a64 = dt6.a(parcel.readStrongBinder());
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
                                        fx6Var = fx6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new f37(new pf6(readString5, readInt89, readInt90, fx6Var, (byte) 29), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        co5 a65 = dt6.a(parcel.readStrongBinder());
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
                                        fx6Var = fx6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        amd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new f37(new c37(readString6, fx6Var, (byte) 4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        co5 a66 = dt6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                amd.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new f37(new pf6(readString7, (byte) 17), (byte) 0));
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

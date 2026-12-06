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
public final class g47 extends Binder implements IInterface {
    public final WeakReference a;
    public final f27 b;
    public final CopyOnWriteArraySet c;
    public hg9 d;
    public ng9 e;
    public int f;
    public os5 i;
    public os5 j;
    public int k;
    public uzb l;
    public f47 m;
    public e47 n;

    public g47(m27 m27Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(m27Var);
        this.b = new f27(m27Var);
        this.c = new CopyOnWriteArraySet();
        hg9 hg9Var = hg9.r;
        this.d = hg9Var;
        this.e = ng9.h;
        this.i = hg9Var;
        this.j = hg9Var;
        this.k = 0;
    }

    public static void W(m27 m27Var, l17 l17Var, int i, lha lhaVar) {
        try {
            k17 k17Var = l17Var.e;
            k17Var.getClass();
            k17Var.g(i, lhaVar);
            m27Var.c.a(true, true);
        } catch (RemoteException e) {
            vnd.g("MediaSessionStub", "Failed to send result to controller " + l17Var, e);
        }
    }

    public static sq6 X(ov2 ov2Var) {
        return new sq6(new sq6(ov2Var, (byte) 7), (byte) 6);
    }

    public static lc6 e(m27 m27Var, l17 l17Var, int i, d47 d47Var, ov2 ov2Var) {
        if (m27Var.i()) {
            return ms5.b;
        }
        lc6 lc6Var = (lc6) d47Var.m(m27Var, l17Var, i);
        ?? obj = new Object();
        lc6Var.b(new c37(m27Var, obj, ov2Var, lc6Var, (byte) 3), tq3.a);
        return obj;
    }

    public final void P(po5 po5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        mga mgaVar;
        Bundle o = dkc.o(bundle2);
        if (po5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(mga.h, 0);
                if (i2 != 0) {
                    mgaVar = new mga(i2);
                } else {
                    String string = bundle.getString(mga.i);
                    string.getClass();
                    Bundle o2 = dkc.o(bundle.getBundle(mga.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    mgaVar = new mga(string, o2);
                }
                if (wo2.i(mgaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        m27 m27Var = (m27) this.a.get();
                        if (m27Var != null && !m27Var.i()) {
                            R(new hf(this, po5Var.asBinder(), mgaVar, m27Var, i, po5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(po5Var, i, mgaVar, 0, new v37(new eg6(z, mgaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                vnd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(l17 l17Var, int i) {
        S(l17Var, i, 1, X(new ir6(this, l17Var, (byte) 6)));
    }

    public final void R(Runnable runnable) {
        m27 m27Var = (m27) this.a.get();
        if (m27Var != null) {
            dkc.X(m27Var.l, runnable);
        }
    }

    public final void S(final l17 l17Var, final int i, int i2, final d47 d47Var) {
        boolean z;
        WeakReference weakReference = this.a;
        m27 m27Var = (m27) weakReference.get();
        if (m27Var != null) {
            if (Looper.myLooper() == m27Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
        }
        final m27 m27Var2 = (m27) weakReference.get();
        if (m27Var2 != null && !m27Var2.i()) {
            f27 f27Var = this.b;
            if (f27Var.Y(l17Var)) {
                if (!f27Var.a0(l17Var, i2)) {
                    W(m27Var2, l17Var, i, new lha(-4));
                    return;
                }
                esf esfVar = m27Var2.e;
                m27Var2.q(l17Var);
                esfVar.getClass();
                if (i2 == 27) {
                    d47Var.m(m27Var2, l17Var, i);
                    f27Var.d(l17Var, i2, new Object());
                    return;
                }
                f27Var.d(l17Var, i2, new tu2() {
                    @Override
                    public final lc6 run() {
                        return (lc6) d47.this.m(m27Var2, l17Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        f27 f27Var = this.b;
        ((WeakReference) f27Var.d).clear();
        ys5 M = f27Var.M();
        int size = M.size();
        int i = 0;
        while (i < size) {
            Object obj = M.get(i);
            i++;
            l17 l17Var = (l17) obj;
            f27Var.j0(l17Var);
            k17 k17Var = l17Var.e;
            if (k17Var != null) {
                k17Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            k17 k17Var2 = ((l17) it.next()).e;
            if (k17Var2 != null) {
                k17Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(wm8 wm8Var, HashMap hashMap) {
        String str;
        Object obj = wm8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(wm8 wm8Var, HashMap hashMap) {
        String str;
        Object obj = wm8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(po5 po5Var, int i, Bundle bundle, boolean z) {
        if (po5Var != null && bundle != null) {
            b(po5Var, i, 31, new v37(new ir6(new x51((byte) 9, bundle, z), new s37((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final void Z(po5 po5Var, int i, IBinder iBinder, boolean z) {
        if (po5Var != null && iBinder != null) {
            b(po5Var, i, 20, new v37(new ir6(new x51((byte) 11, iBinder, z), new s37((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final wm8 a(wm8 wm8Var) {
        Object obj;
        Object obj2 = wm8Var.a;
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
        int i = wm8Var.b;
        Object obj3 = obj;
        tx6 tx6Var = wm8Var.c;
        Object obj4 = wm8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new wm8(obj2, i, tx6Var, obj3, wm8Var.e, wm8Var.f, wm8Var.g, wm8Var.h, wm8Var.i);
    }

    public final en8 a0(en8 en8Var) {
        f47 f47Var;
        u9c u9cVar;
        boolean z;
        uzb uzbVar = en8Var.j;
        wm8 wm8Var = en8Var.d;
        wm8 wm8Var2 = en8Var.e;
        iha ihaVar = en8Var.c;
        if (uzbVar.p()) {
            return en8Var;
        }
        if (!Objects.equals(this.l, uzbVar) || (f47Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            tzb tzbVar = new tzb();
            for (int i = 0; i < uzbVar.o(); i++) {
                uzbVar.n(i, tzbVar);
                Object obj = tzbVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(tzbVar.a);
                    Object obj2 = tzbVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = dkc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            rzb rzbVar = new rzb();
            for (int i3 = 0; i3 < uzbVar.h(); i3++) {
                uzbVar.f(i3, rzbVar, true);
                Object obj3 = rzbVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(rzbVar.b);
                    Object obj4 = rzbVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = dkc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = rzbVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(rzbVar.a);
                    Object obj6 = rzbVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = dkc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(ihaVar.a, hashMap);
            V(wm8Var, hashMap);
            V(wm8Var2, hashMap);
            U(ihaVar.a, hashMap2);
            U(wm8Var, hashMap2);
            U(wm8Var2, hashMap2);
            this.i = os5.g(hashMap);
            this.j = os5.g(hashMap2);
            this.l = uzbVar;
            f47Var = new f47(uzbVar, this.i, this.j);
            this.m = f47Var;
        }
        iha ihaVar2 = new iha(a(ihaVar.a), ihaVar.b, ihaVar.c, ihaVar.d, ihaVar.e, ihaVar.f, ihaVar.g, ihaVar.h, ihaVar.i, ihaVar.j);
        wm8 a = a(wm8Var);
        wm8 a2 = a(wm8Var2);
        j84 j84Var = en8Var.a;
        int i6 = en8Var.b;
        int i7 = en8Var.f;
        im8 im8Var = en8Var.g;
        int i8 = en8Var.h;
        boolean z2 = en8Var.i;
        int i9 = en8Var.k;
        foc focVar = en8Var.l;
        by6 by6Var = en8Var.m;
        float f = en8Var.n;
        float f2 = en8Var.o;
        int i10 = en8Var.p;
        t00 t00Var = en8Var.q;
        q63 q63Var = en8Var.r;
        bh3 bh3Var = en8Var.s;
        int i11 = en8Var.t;
        boolean z3 = en8Var.u;
        boolean z4 = en8Var.v;
        int i12 = en8Var.w;
        boolean z5 = en8Var.x;
        boolean z6 = en8Var.y;
        int i13 = en8Var.z;
        int i14 = en8Var.A;
        by6 by6Var2 = en8Var.B;
        long j = en8Var.C;
        long j2 = en8Var.D;
        long j3 = en8Var.E;
        x9c x9cVar = en8Var.F;
        u9c u9cVar2 = en8Var.G;
        if (!f47Var.p()) {
            u9cVar = u9cVar2;
            if (ihaVar2.a.b >= f47Var.e.o()) {
                z = false;
                u4f.p(z);
                return new en8(j84Var, i6, ihaVar2, a, a2, i7, im8Var, i8, z2, focVar, f47Var, i9, by6Var, f, f2, t00Var, i10, q63Var, bh3Var, i11, z3, z4, i12, i13, i14, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
            }
        } else {
            u9cVar = u9cVar2;
        }
        z = true;
        u4f.p(z);
        return new en8(j84Var, i6, ihaVar2, a, a2, i7, im8Var, i8, z2, focVar, f47Var, i9, by6Var, f, f2, t00Var, i10, q63Var, bh3Var, i11, z3, z4, i12, i13, i14, z5, z6, by6Var2, j, j2, j3, x9cVar, u9cVar);
    }

    public final void b(po5 po5Var, int i, int i2, d47 d47Var) {
        c(po5Var, i, new q84(this, i2, d47Var));
    }

    public final en8 b0(en8 en8Var) {
        ys5 ys5Var = en8Var.F.a;
        ?? cqVar = new cq(4);
        cq cqVar2 = new cq(4);
        for (int i = 0; i < ys5Var.size(); i++) {
            l9c l9cVar = ((w9c) ys5Var.get(i)).b;
            String str = l9cVar.b;
            String str2 = (String) this.d.get(l9cVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = dkc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            cqVar.F(l9cVar, str2);
            cqVar2.x(str, str2);
        }
        this.d = cqVar.E();
        this.e = cqVar2.e(false);
        vs5 p = ys5.p();
        for (int i3 = 0; i3 < ys5Var.size(); i3++) {
            w9c w9cVar = (w9c) ys5Var.get(i3);
            p.c(new w9c(c0(w9cVar.b), w9cVar.c, w9cVar.d, w9cVar.e));
        }
        en8 a = en8Var.a(new x9c(p.f()));
        u9c u9cVar = a.G;
        if (u9cVar.H.isEmpty()) {
            return a;
        }
        t9c c = u9cVar.a().c();
        rhc n = u9cVar.H.values().n();
        while (n.hasNext()) {
            r9c r9cVar = (r9c) n.next();
            c.a(new r9c(c0(r9cVar.a), r9cVar.b));
        }
        return a.d(c.b());
    }

    public final void c(po5 po5Var, int i, c47 c47Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            m27 m27Var = (m27) this.a.get();
            if (m27Var != null && !m27Var.i()) {
                R(new l86(this, po5Var.asBinder(), c47Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final l9c c0(l9c l9cVar) {
        String str;
        String str2 = (String) this.d.get(l9cVar);
        if (str2 == null) {
            str2 = l9cVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = l9cVar.a;
            or4[] or4VarArr = l9cVar.d;
            if (i < i2) {
                if (or4VarArr[i].n != null) {
                    or4[] or4VarArr2 = new or4[i2];
                    for (int i3 = 0; i3 < l9cVar.a; i3++) {
                        or4 or4Var = or4VarArr[i3];
                        String str3 = or4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            nr4 a = or4Var.a();
                            a.m = str;
                            or4VarArr2[i3] = new or4(a);
                        } else {
                            or4VarArr2[i3] = or4Var;
                        }
                    }
                    return new l9c(str2, or4VarArr2);
                }
                i++;
            } else {
                return new l9c(str2, or4VarArr);
            }
        }
    }

    public final void d(po5 po5Var, final int i, final mga mgaVar, final int i2, final d47 d47Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final m27 m27Var = (m27) this.a.get();
            if (m27Var != null && !m27Var.i()) {
                final IBinder asBinder = po5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        f27 f27Var = g47.this.b;
                        l17 N = f27Var.N(asBinder);
                        if (N == null || !f27Var.Y(N)) {
                            return;
                        }
                        mga mgaVar2 = mgaVar;
                        m27 m27Var2 = m27Var;
                        int i3 = i;
                        if (mgaVar2 != null) {
                            if (!f27Var.c0(N, mgaVar2)) {
                                g47.W(m27Var2, N, i3, new lha(-4));
                                return;
                            }
                        } else if (!f27Var.b0(N, i2)) {
                            g47.W(m27Var2, N, i3, new lha(-4));
                            return;
                        }
                        d47Var.m(m27Var2, N, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(l17 l17Var, in8 in8Var, int i) {
        if (in8Var.m0(17)) {
            f27 f27Var = this.b;
            if (!f27Var.a0(l17Var, 17) && f27Var.a0(l17Var, 16)) {
                return in8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        po5 po5Var;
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
                po5 a = tt6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new n84(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                po5 a2 = tt6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new me(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                po5 a3 = tt6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new eg6((byte) 22)));
                    return true;
                }
                break;
            case 3005:
                po5 a4 = tt6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new eg6((byte) 26)));
                    return true;
                }
                break;
            case 3006:
                po5 a5 = tt6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new p84((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(tt6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) pxe.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                po5 a6 = tt6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new v37(new ir6(new m12(bundle2, readLong, (byte) 9), new s37((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(tt6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) pxe.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(tt6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(tt6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                po5 a7 = tt6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new v37(new ir6(new zf(readStrongBinder, readInt9, readLong2, (byte) 5), new s37((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                po5 a8 = tt6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new p84((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                po5 a9 = tt6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        lha a10 = lha.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            m27 m27Var = (m27) this.a.get();
                            if (m27Var != null && !m27Var.i()) {
                                R(new l86(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                po5 a11 = tt6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                m27 m27Var2 = (m27) weakReference.get();
                if (a11 != null && bundle4 != null && m27Var2 != null) {
                    try {
                        Context context = m27Var2.f;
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
                            vnd.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            h7f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            f37 f37Var = new f37(str, callingPid, callingUid);
                            boolean v = bu9.t(context).v(f37Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            l17 l17Var = new l17(f37Var, i3, i4, v, new z37(a11, i4), a12.e);
                            m27 m27Var3 = (m27) weakReference.get();
                            if (m27Var3 != null && !m27Var3.i()) {
                                this.c.add(l17Var);
                                dkc.X(m27Var3.l, new c37(this, m27Var3, l17Var, a11, (byte) 2));
                            } else {
                                h7f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    h7f.a(a11);
                    break;
                }
                break;
            case 3016:
                po5 a13 = tt6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) pxe.a(parcel, creator), (Bundle) pxe.a(parcel, creator), false);
                return true;
            case 3017:
                po5 a14 = tt6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new me(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                po5 a15 = tt6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new p84((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                po5 a16 = tt6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new sq6(new o37(this, readInt17, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3020:
                po5 a17 = tt6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new sq6(new l37(this, readInt19, readInt20), (byte) 6));
                    return true;
                }
                break;
            case 3021:
                po5 a18 = tt6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new s37((byte) 5)));
                    return true;
                }
                break;
            case 3022:
                po5 a19 = tt6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new pm0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                po5 a20 = tt6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ov2() {
                        @Override
                        public final void accept(Object obj) {
                            ((in8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                po5 a21 = tt6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new c47(this) {
                        public final g47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l17 l17Var2, int i5) {
                            byte b = r2;
                            g47 g47Var = this.b;
                            switch (b) {
                                case 0:
                                    g47Var.S(l17Var2, i5, 11, g47.X(new s37((byte) 8)));
                                    return;
                                case 1:
                                    g47Var.Q(l17Var2, i5);
                                    return;
                                case 2:
                                    g47Var.S(l17Var2, i5, 3, g47.X(new s37((byte) 13)));
                                    return;
                                case 3:
                                    g47Var.S(l17Var2, i5, 12, g47.X(new s37((byte) 11)));
                                    return;
                                case 4:
                                    g47Var.S(l17Var2, i5, 1, g47.X(new s37((byte) 7)));
                                    return;
                                case 5:
                                    g47Var.S(l17Var2, i5, 9, g47.X(new s37((byte) 12)));
                                    return;
                                default:
                                    g47Var.S(l17Var2, i5, 7, g47.X(new s37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                po5 a22 = tt6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new c47(this) {
                        public final g47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l17 l17Var2, int i5) {
                            byte b = r2;
                            g47 g47Var = this.b;
                            switch (b) {
                                case 0:
                                    g47Var.S(l17Var2, i5, 11, g47.X(new s37((byte) 8)));
                                    return;
                                case 1:
                                    g47Var.Q(l17Var2, i5);
                                    return;
                                case 2:
                                    g47Var.S(l17Var2, i5, 3, g47.X(new s37((byte) 13)));
                                    return;
                                case 3:
                                    g47Var.S(l17Var2, i5, 12, g47.X(new s37((byte) 11)));
                                    return;
                                case 4:
                                    g47Var.S(l17Var2, i5, 1, g47.X(new s37((byte) 7)));
                                    return;
                                case 5:
                                    g47Var.S(l17Var2, i5, 9, g47.X(new s37((byte) 12)));
                                    return;
                                default:
                                    g47Var.S(l17Var2, i5, 7, g47.X(new s37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                po5 a23 = tt6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new s37((byte) 3)));
                    return true;
                }
                break;
            case 3027:
                po5 a24 = tt6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new sq6(new im8(bundle5.getFloat(im8.e, 1.0f), bundle5.getFloat(im8.f, 1.0f)), (byte) 5)));
                        break;
                    } catch (RuntimeException e3) {
                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                po5 a25 = tt6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new n84(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                po5 a26 = tt6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new v37(new ir6(new d47() {
                        @Override
                        public final Object m(m27 m27Var4, l17 l17Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return m27Var4.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return yve.b(e4);
                                    }
                                case 1:
                                    try {
                                        return m27Var4.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return yve.b(e5);
                                    }
                                case 2:
                                    try {
                                        return m27Var4.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return yve.b(e6);
                                    }
                                default:
                                    try {
                                        by6 b2 = by6.b(l17Var2.c, bundle7);
                                        m27Var4.t();
                                        m27Var4.t.j0(b2);
                                        return yve.c(new lha(0));
                                    } catch (RuntimeException e7) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return yve.b(e7);
                                    }
                            }
                        }
                    }, new eg6((byte) 28), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                po5 a27 = tt6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new v37(new ir6(new d47() {
                        @Override
                        public final Object m(m27 m27Var4, l17 l17Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return m27Var4.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return yve.b(e4);
                                    }
                                case 1:
                                    try {
                                        return m27Var4.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return yve.b(e5);
                                    }
                                case 2:
                                    try {
                                        return m27Var4.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return yve.b(e6);
                                    }
                                default:
                                    try {
                                        by6 b2 = by6.b(l17Var2.c, bundle72);
                                        m27Var4.t();
                                        m27Var4.t.j0(b2);
                                        return yve.c(new lha(0));
                                    } catch (RuntimeException e7) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return yve.b(e7);
                                    }
                            }
                        }
                    }, new o37(this, readInt36, (byte) 1), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                po5 a28 = tt6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new v37(new ir6(new d47() {
                        @Override
                        public final Object m(m27 m27Var4, l17 l17Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        ys5 a29 = j41.a(iBinder);
                                        vs5 p = ys5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(tx6.a(l17Var2.c, bundle8));
                                            i6++;
                                        }
                                        return m27Var4.k(l17Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return yve.b(e4);
                                    }
                                case 1:
                                    try {
                                        ys5 a30 = j41.a(iBinder);
                                        vs5 p2 = ys5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(tx6.a(l17Var2.c, bundle9));
                                            i6++;
                                        }
                                        return m27Var4.k(l17Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return yve.b(e5);
                                    }
                                default:
                                    try {
                                        ys5 a31 = j41.a(iBinder);
                                        vs5 p3 = ys5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(tx6.a(l17Var2.c, bundle10));
                                            i6++;
                                        }
                                        return m27Var4.k(l17Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return yve.b(e6);
                                    }
                            }
                        }
                    }, new eg6((byte) 27), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                po5 a29 = tt6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new v37(new ir6(new d47() {
                        @Override
                        public final Object m(m27 m27Var4, l17 l17Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        ys5 a292 = j41.a(iBinder);
                                        vs5 p = ys5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(tx6.a(l17Var2.c, bundle8));
                                            i6++;
                                        }
                                        return m27Var4.k(l17Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return yve.b(e4);
                                    }
                                case 1:
                                    try {
                                        ys5 a30 = j41.a(iBinder);
                                        vs5 p2 = ys5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(tx6.a(l17Var2.c, bundle9));
                                            i6++;
                                        }
                                        return m27Var4.k(l17Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return yve.b(e5);
                                    }
                                default:
                                    try {
                                        ys5 a31 = j41.a(iBinder);
                                        vs5 p3 = ys5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(tx6.a(l17Var2.c, bundle10));
                                            i6++;
                                        }
                                        return m27Var4.k(l17Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return yve.b(e6);
                                    }
                            }
                        }
                    }, new o37(this, readInt39, (byte) 3), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                po5 a30 = tt6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new v37(new d47() {
                        @Override
                        public final Object m(m27 m27Var4, l17 l17Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return m27Var4.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return yve.b(e4);
                                    }
                                case 1:
                                    try {
                                        return m27Var4.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return yve.b(e5);
                                    }
                                case 2:
                                    try {
                                        return m27Var4.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return yve.b(e6);
                                    }
                                default:
                                    try {
                                        by6 b2 = by6.b(l17Var2.c, bundle72);
                                        m27Var4.t();
                                        m27Var4.t.j0(b2);
                                        return yve.c(new lha(0));
                                    } catch (RuntimeException e7) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return yve.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                po5 a31 = tt6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new c47(this) {
                        public final g47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l17 l17Var2, int i5) {
                            byte b = r2;
                            g47 g47Var = this.b;
                            switch (b) {
                                case 0:
                                    g47Var.S(l17Var2, i5, 11, g47.X(new s37((byte) 8)));
                                    return;
                                case 1:
                                    g47Var.Q(l17Var2, i5);
                                    return;
                                case 2:
                                    g47Var.S(l17Var2, i5, 3, g47.X(new s37((byte) 13)));
                                    return;
                                case 3:
                                    g47Var.S(l17Var2, i5, 12, g47.X(new s37((byte) 11)));
                                    return;
                                case 4:
                                    g47Var.S(l17Var2, i5, 1, g47.X(new s37((byte) 7)));
                                    return;
                                case 5:
                                    g47Var.S(l17Var2, i5, 9, g47.X(new s37((byte) 12)));
                                    return;
                                default:
                                    g47Var.S(l17Var2, i5, 7, g47.X(new s37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                po5 a32 = tt6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        m27 m27Var4 = (m27) this.a.get();
                        if (m27Var4 != null && !m27Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final g47 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    g47 g47Var = this.b;
                                    switch (b) {
                                        case 0:
                                            f27 f27Var = g47Var.b;
                                            f27Var.E0();
                                            l17 N = f27Var.N(iBinder);
                                            if (N != null) {
                                                f27Var.j0(N);
                                                return;
                                            }
                                            return;
                                        default:
                                            f27 f27Var2 = g47Var.b;
                                            l17 N2 = f27Var2.N(iBinder);
                                            if (N2 != null) {
                                                f27Var2.G(N2);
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
                po5 a33 = tt6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new s37((byte) 2)));
                    return true;
                }
                break;
            case 3037:
                po5 a34 = tt6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new sq6(new o37(this, readInt44, (byte) 0), (byte) 6));
                    return true;
                }
                break;
            case 3038:
                po5 a35 = tt6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new j50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                po5 a36 = tt6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new sq6(new zf(this, readInt47, readLong4, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3040:
                po5 a37 = tt6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new c47(this) {
                        public final g47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l17 l17Var2, int i5) {
                            byte b = r2;
                            g47 g47Var = this.b;
                            switch (b) {
                                case 0:
                                    g47Var.S(l17Var2, i5, 11, g47.X(new s37((byte) 8)));
                                    return;
                                case 1:
                                    g47Var.Q(l17Var2, i5);
                                    return;
                                case 2:
                                    g47Var.S(l17Var2, i5, 3, g47.X(new s37((byte) 13)));
                                    return;
                                case 3:
                                    g47Var.S(l17Var2, i5, 12, g47.X(new s37((byte) 11)));
                                    return;
                                case 4:
                                    g47Var.S(l17Var2, i5, 1, g47.X(new s37((byte) 7)));
                                    return;
                                case 5:
                                    g47Var.S(l17Var2, i5, 9, g47.X(new s37((byte) 12)));
                                    return;
                                default:
                                    g47Var.S(l17Var2, i5, 7, g47.X(new s37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                po5 a38 = tt6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new c47(this) {
                        public final g47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l17 l17Var2, int i5) {
                            byte b = r2;
                            g47 g47Var = this.b;
                            switch (b) {
                                case 0:
                                    g47Var.S(l17Var2, i5, 11, g47.X(new s37((byte) 8)));
                                    return;
                                case 1:
                                    g47Var.Q(l17Var2, i5);
                                    return;
                                case 2:
                                    g47Var.S(l17Var2, i5, 3, g47.X(new s37((byte) 13)));
                                    return;
                                case 3:
                                    g47Var.S(l17Var2, i5, 12, g47.X(new s37((byte) 11)));
                                    return;
                                case 4:
                                    g47Var.S(l17Var2, i5, 1, g47.X(new s37((byte) 7)));
                                    return;
                                case 5:
                                    g47Var.S(l17Var2, i5, 9, g47.X(new s37((byte) 12)));
                                    return;
                                default:
                                    g47Var.S(l17Var2, i5, 7, g47.X(new s37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                po5 a39 = tt6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new eg6((byte) 23)));
                    return true;
                }
                break;
            case 3043:
                po5 a40 = tt6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new eg6((byte) 20)));
                    return true;
                }
                break;
            case 3044:
                po5 a41 = tt6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) pxe.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new ir6(this, surface, (byte) 3)));
                    return true;
                }
                break;
            case 3045:
                po5 a42 = tt6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        m27 m27Var5 = (m27) this.a.get();
                        if (m27Var5 != null && !m27Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final g47 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    g47 g47Var = this.b;
                                    switch (b) {
                                        case 0:
                                            f27 f27Var = g47Var.b;
                                            f27Var.E0();
                                            l17 N = f27Var.N(iBinder);
                                            if (N != null) {
                                                f27Var.j0(N);
                                                return;
                                            }
                                            return;
                                        default:
                                            f27 f27Var2 = g47Var.b;
                                            l17 N2 = f27Var2.N(iBinder);
                                            if (N2 != null) {
                                                f27Var2.G(N2);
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
                po5 a43 = tt6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new c47(this) {
                        public final g47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l17 l17Var2, int i5) {
                            byte b = r2;
                            g47 g47Var = this.b;
                            switch (b) {
                                case 0:
                                    g47Var.S(l17Var2, i5, 11, g47.X(new s37((byte) 8)));
                                    return;
                                case 1:
                                    g47Var.Q(l17Var2, i5);
                                    return;
                                case 2:
                                    g47Var.S(l17Var2, i5, 3, g47.X(new s37((byte) 13)));
                                    return;
                                case 3:
                                    g47Var.S(l17Var2, i5, 12, g47.X(new s37((byte) 11)));
                                    return;
                                case 4:
                                    g47Var.S(l17Var2, i5, 1, g47.X(new s37((byte) 7)));
                                    return;
                                case 5:
                                    g47Var.S(l17Var2, i5, 9, g47.X(new s37((byte) 12)));
                                    return;
                                default:
                                    g47Var.S(l17Var2, i5, 7, g47.X(new s37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                po5 a44 = tt6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new c47(this) {
                        public final g47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(l17 l17Var2, int i5) {
                            byte b = r2;
                            g47 g47Var = this.b;
                            switch (b) {
                                case 0:
                                    g47Var.S(l17Var2, i5, 11, g47.X(new s37((byte) 8)));
                                    return;
                                case 1:
                                    g47Var.Q(l17Var2, i5);
                                    return;
                                case 2:
                                    g47Var.S(l17Var2, i5, 3, g47.X(new s37((byte) 13)));
                                    return;
                                case 3:
                                    g47Var.S(l17Var2, i5, 12, g47.X(new s37((byte) 11)));
                                    return;
                                case 4:
                                    g47Var.S(l17Var2, i5, 1, g47.X(new s37((byte) 7)));
                                    return;
                                case 5:
                                    g47Var.S(l17Var2, i5, 9, g47.X(new s37((byte) 12)));
                                    return;
                                default:
                                    g47Var.S(l17Var2, i5, 7, g47.X(new s37((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                po5 a45 = tt6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new ir6(this, u9c.b(bundle9), (byte) 2)));
                        break;
                    } catch (RuntimeException e4) {
                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                po5 a46 = tt6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        vnd.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new v37(new eg6(readString, u99.a(bundle10)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            vnd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                po5 a47 = tt6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new v37(new s37(u99.a(bundle11), (byte) 14), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                po5 a48 = tt6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new pm0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                po5 a49 = tt6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new me(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                po5 a50 = tt6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new me(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                po5 a51 = tt6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ov2() {
                        @Override
                        public final void accept(Object obj) {
                            ((in8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                po5 a52 = tt6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new v37(new ir6(new d47() {
                        @Override
                        public final Object m(m27 m27Var42, l17 l17Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return m27Var42.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return yve.b(e42);
                                    }
                                case 1:
                                    try {
                                        return m27Var42.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return yve.b(e52);
                                    }
                                case 2:
                                    try {
                                        return m27Var42.k(l17Var2, ys5.u(tx6.a(l17Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return yve.b(e62);
                                    }
                                default:
                                    try {
                                        by6 b2 = by6.b(l17Var2.c, bundle72);
                                        m27Var42.t();
                                        m27Var42.t.j0(b2);
                                        return yve.c(new lha(0));
                                    } catch (RuntimeException e7) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return yve.b(e7);
                                    }
                            }
                        }
                    }, new o37(this, readInt68, (byte) 2), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                po5 a53 = tt6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new v37(new ir6(new d47() {
                        @Override
                        public final Object m(m27 m27Var42, l17 l17Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        ys5 a292 = j41.a(iBinder);
                                        vs5 p = ys5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(tx6.a(l17Var2.c, bundle82));
                                            i6++;
                                        }
                                        return m27Var42.k(l17Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return yve.b(e42);
                                    }
                                case 1:
                                    try {
                                        ys5 a302 = j41.a(iBinder);
                                        vs5 p2 = ys5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(tx6.a(l17Var2.c, bundle92));
                                            i6++;
                                        }
                                        return m27Var42.k(l17Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return yve.b(e52);
                                    }
                                default:
                                    try {
                                        ys5 a312 = j41.a(iBinder);
                                        vs5 p3 = ys5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(tx6.a(l17Var2.c, bundle102));
                                            i6++;
                                        }
                                        return m27Var42.k(l17Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return yve.b(e62);
                                    }
                            }
                        }
                    }, new l37(this, readInt70, readInt71), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                po5 a54 = tt6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new x51((byte) 10, t00.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                po5 a55 = tt6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new eg6((byte) 19)));
                    return true;
                }
                break;
            case 3059:
                po5 a56 = tt6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new s37((byte) 0)));
                    return true;
                }
                break;
            case 3060:
                po5 a57 = tt6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) pxe.a(parcel, creator2);
                Bundle bundle15 = (Bundle) pxe.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    po5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    po5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(po5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                po5 a58 = tt6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) pxe.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new i01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                po5 a59 = tt6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new l37(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                vx6 vx6Var = null;
                switch (i) {
                    case 4001:
                        po5 a60 = tt6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    vx6Var = vx6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    vnd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new v37(new s37(vx6Var, (byte) 1), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        po5 a61 = tt6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                vnd.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new v37(new eg6(readString2, (byte) 24), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        po5 a62 = tt6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                vnd.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                vnd.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                vnd.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        vx6Var = vx6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new v37(new eg6(readString3, readInt85, readInt86, vx6Var, (byte) 18), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        po5 a63 = tt6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                vnd.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        vx6Var = vx6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new v37(new s37(readString4, vx6Var, (byte) 6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        po5 a64 = tt6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                vnd.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                vnd.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                vnd.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        vx6Var = vx6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new v37(new eg6(readString5, readInt89, readInt90, vx6Var, (byte) 29), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        po5 a65 = tt6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) pxe.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                vnd.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        vx6Var = vx6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        vnd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new v37(new s37(readString6, vx6Var, (byte) 4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        po5 a66 = tt6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                vnd.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new v37(new eg6(readString7, (byte) 17), (byte) 0));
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

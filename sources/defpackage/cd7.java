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
public final class cd7 extends Binder implements IInterface {
    public final WeakReference a;
    public final bb7 b;
    public final CopyOnWriteArraySet c;
    public yq9 d;
    public er9 e;
    public int f;
    public s06 i;
    public s06 j;
    public int k;
    public wcc l;
    public bd7 m;
    public ad7 n;

    public cd7(ib7 ib7Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(ib7Var);
        this.b = new bb7(ib7Var);
        this.c = new CopyOnWriteArraySet();
        yq9 yq9Var = yq9.r;
        this.d = yq9Var;
        this.e = er9.h;
        this.i = yq9Var;
        this.j = yq9Var;
        this.k = 0;
    }

    public static void W(ib7 ib7Var, ha7 ha7Var, int i, cta ctaVar) {
        try {
            ga7 ga7Var = ha7Var.e;
            ga7Var.getClass();
            ga7Var.h(i, ctaVar);
            ib7Var.c.a(true, true);
        } catch (RemoteException e) {
            j3e.h("MediaSessionStub", "Failed to send result to controller " + ha7Var, e);
        }
    }

    public static xs6 X(ny2 ny2Var) {
        return new xs6(new xs6(ny2Var, (byte) 11), (byte) 10);
    }

    public static dl6 e(ib7 ib7Var, ha7 ha7Var, int i, zc7 zc7Var, ny2 ny2Var) {
        if (ib7Var.i()) {
            return q06.b;
        }
        dl6 dl6Var = (dl6) zc7Var.n(ib7Var, ha7Var, i);
        ?? obj = new Object();
        dl6Var.b(new yb7(ib7Var, obj, ny2Var, dl6Var, (byte) 3), iv3.a);
        return obj;
    }

    public final void P(rw5 rw5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        dsa dsaVar;
        Bundle p = ayc.p(bundle2);
        if (rw5Var != null && bundle != null && p != null) {
            try {
                int i2 = bundle.getInt(dsa.h, 0);
                if (i2 != 0) {
                    dsaVar = new dsa(i2);
                } else {
                    String string = bundle.getString(dsa.i);
                    string.getClass();
                    Bundle p2 = ayc.p(bundle.getBundle(dsa.j));
                    if (p2 == null) {
                        p2 = Bundle.EMPTY;
                    }
                    dsaVar = new dsa(string, p2);
                }
                if (ur2.i(dsaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        ib7 ib7Var = (ib7) this.a.get();
                        if (ib7Var != null && !ib7Var.i()) {
                            R(new pg(this, rw5Var.asBinder(), dsaVar, ib7Var, i, rw5Var, (byte) 7));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(rw5Var, i, dsaVar, 0, new rc7(new wo6(z, dsaVar, p), (byte) 1));
            } catch (RuntimeException e) {
                j3e.h("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(ha7 ha7Var, int i) {
        S(ha7Var, i, 1, X(new wu6(this, ha7Var, (byte) 9)));
    }

    public final void R(Runnable runnable) {
        ib7 ib7Var = (ib7) this.a.get();
        if (ib7Var != null) {
            ayc.c0(ib7Var.l, runnable);
        }
    }

    public final void S(final ha7 ha7Var, final int i, int i2, final zc7 zc7Var) {
        boolean z;
        WeakReference weakReference = this.a;
        ib7 ib7Var = (ib7) weakReference.get();
        if (ib7Var != null) {
            if (Looper.myLooper() == ib7Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
        }
        final ib7 ib7Var2 = (ib7) weakReference.get();
        if (ib7Var2 != null && !ib7Var2.i()) {
            bb7 bb7Var = this.b;
            if (bb7Var.c0(ha7Var)) {
                if (!bb7Var.e0(ha7Var, i2)) {
                    W(ib7Var2, ha7Var, i, new cta(-4));
                    return;
                }
                q6g q6gVar = ib7Var2.e;
                ib7Var2.q(ha7Var);
                q6gVar.getClass();
                if (i2 == 27) {
                    zc7Var.n(ib7Var2, ha7Var, i);
                    bb7Var.i(ha7Var, i2, new Object());
                    return;
                }
                bb7Var.i(ha7Var, i2, new sx2() {
                    @Override
                    public final dl6 run() {
                        return (dl6) zc7.this.n(ib7Var2, ha7Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        bb7 bb7Var = this.b;
        ((WeakReference) bb7Var.d).clear();
        b16 P = bb7Var.P();
        int size = P.size();
        int i = 0;
        while (i < size) {
            Object obj = P.get(i);
            i++;
            ha7 ha7Var = (ha7) obj;
            bb7Var.n0(ha7Var);
            ga7 ga7Var = ha7Var.e;
            if (ga7Var != null) {
                ga7Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ga7 ga7Var2 = ((ha7) it.next()).e;
            if (ga7Var2 != null) {
                ga7Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(dx8 dx8Var, HashMap hashMap) {
        String str;
        Object obj = dx8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(dx8 dx8Var, HashMap hashMap) {
        String str;
        Object obj = dx8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(rw5 rw5Var, int i, Bundle bundle, boolean z) {
        if (rw5Var != null && bundle != null) {
            b(rw5Var, i, 31, new rc7(new wu6(new t71((byte) 9, bundle, z), new oc7((byte) 15), (byte) 7), (byte) 1));
        }
    }

    public final void Z(rw5 rw5Var, int i, IBinder iBinder, boolean z) {
        if (rw5Var != null && iBinder != null) {
            b(rw5Var, i, 20, new rc7(new wu6(new t71((byte) 11, iBinder, z), new oc7((byte) 15), (byte) 7), (byte) 1));
        }
    }

    public final dx8 a(dx8 dx8Var) {
        Object obj;
        Object obj2 = dx8Var.a;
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
        int i = dx8Var.b;
        Object obj3 = obj;
        s67 s67Var = dx8Var.c;
        Object obj4 = dx8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new dx8(obj2, i, s67Var, obj3, dx8Var.e, dx8Var.f, dx8Var.g, dx8Var.h, dx8Var.i);
    }

    public final lx8 a0(lx8 lx8Var) {
        bd7 bd7Var;
        anc ancVar;
        boolean z;
        wcc wccVar = lx8Var.j;
        dx8 dx8Var = lx8Var.d;
        dx8 dx8Var2 = lx8Var.e;
        zsa zsaVar = lx8Var.c;
        if (wccVar.p()) {
            return lx8Var;
        }
        if (!Objects.equals(this.l, wccVar) || (bd7Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            vcc vccVar = new vcc();
            for (int i = 0; i < wccVar.o(); i++) {
                wccVar.n(i, vccVar);
                Object obj = vccVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(vccVar.a);
                    Object obj2 = vccVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = ayc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            tcc tccVar = new tcc();
            for (int i3 = 0; i3 < wccVar.h(); i3++) {
                wccVar.f(i3, tccVar, true);
                Object obj3 = tccVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(tccVar.b);
                    Object obj4 = tccVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = ayc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = tccVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(tccVar.a);
                    Object obj6 = tccVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = ayc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(zsaVar.a, hashMap);
            V(dx8Var, hashMap);
            V(dx8Var2, hashMap);
            U(zsaVar.a, hashMap2);
            U(dx8Var, hashMap2);
            U(dx8Var2, hashMap2);
            this.i = s06.j(hashMap);
            this.j = s06.j(hashMap2);
            this.l = wccVar;
            bd7Var = new bd7(wccVar, this.i, this.j);
            this.m = bd7Var;
        }
        zsa zsaVar2 = new zsa(a(zsaVar.a), zsaVar.b, zsaVar.c, zsaVar.d, zsaVar.e, zsaVar.f, zsaVar.g, zsaVar.h, zsaVar.i, zsaVar.j);
        dx8 a = a(dx8Var);
        dx8 a2 = a(dx8Var2);
        jd4 jd4Var = lx8Var.a;
        int i6 = lx8Var.b;
        int i7 = lx8Var.f;
        ow8 ow8Var = lx8Var.g;
        int i8 = lx8Var.h;
        boolean z2 = lx8Var.i;
        int i9 = lx8Var.k;
        l3d l3dVar = lx8Var.l;
        a77 a77Var = lx8Var.m;
        float f = lx8Var.n;
        float f2 = lx8Var.o;
        int i10 = lx8Var.p;
        e20 e20Var = lx8Var.q;
        p93 p93Var = lx8Var.r;
        ll3 ll3Var = lx8Var.s;
        int i11 = lx8Var.t;
        boolean z3 = lx8Var.u;
        boolean z4 = lx8Var.v;
        int i12 = lx8Var.w;
        boolean z5 = lx8Var.x;
        boolean z6 = lx8Var.y;
        int i13 = lx8Var.z;
        int i14 = lx8Var.A;
        a77 a77Var2 = lx8Var.B;
        long j = lx8Var.C;
        long j2 = lx8Var.D;
        long j3 = lx8Var.E;
        cnc cncVar = lx8Var.F;
        anc ancVar2 = lx8Var.G;
        if (!bd7Var.p()) {
            ancVar = ancVar2;
            if (zsaVar2.a.b >= bd7Var.e.o()) {
                z = false;
                alf.q(z);
                return new lx8(jd4Var, i6, zsaVar2, a, a2, i7, ow8Var, i8, z2, l3dVar, bd7Var, i9, a77Var, f, f2, e20Var, i10, p93Var, ll3Var, i11, z3, z4, i12, i13, i14, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
            }
        } else {
            ancVar = ancVar2;
        }
        z = true;
        alf.q(z);
        return new lx8(jd4Var, i6, zsaVar2, a, a2, i7, ow8Var, i8, z2, l3dVar, bd7Var, i9, a77Var, f, f2, e20Var, i10, p93Var, ll3Var, i11, z3, z4, i12, i13, i14, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
    }

    public final void b(rw5 rw5Var, int i, int i2, zc7 zc7Var) {
        c(rw5Var, i, new sd4(this, i2, zc7Var));
    }

    public final lx8 b0(lx8 lx8Var) {
        b16 b16Var = lx8Var.F.a;
        ?? lrVar = new lr(4);
        lr lrVar2 = new lr(4);
        for (int i = 0; i < b16Var.size(); i++) {
            rmc rmcVar = ((bnc) b16Var.get(i)).b;
            String str = rmcVar.b;
            String str2 = (String) this.d.get(rmcVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = ayc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            lrVar.E(rmcVar, str2);
            lrVar2.x(str, str2);
        }
        this.d = lrVar.D();
        this.e = lrVar2.e(false);
        z06 p = b16.p();
        for (int i3 = 0; i3 < b16Var.size(); i3++) {
            bnc bncVar = (bnc) b16Var.get(i3);
            p.c(new bnc(c0(bncVar.b), bncVar.c, bncVar.d, bncVar.e));
        }
        lx8 a = lx8Var.a(new cnc(p.g()));
        anc ancVar = a.G;
        if (ancVar.H.isEmpty()) {
            return a;
        }
        zmc c = ancVar.a().c();
        fvc n = ancVar.H.values().n();
        while (n.hasNext()) {
            xmc xmcVar = (xmc) n.next();
            c.a(new xmc(c0(xmcVar.a), xmcVar.b));
        }
        return a.d(c.b());
    }

    public final void c(rw5 rw5Var, int i, yc7 yc7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            ib7 ib7Var = (ib7) this.a.get();
            if (ib7Var != null && !ib7Var.i()) {
                R(new dh6(this, rw5Var.asBinder(), yc7Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final rmc c0(rmc rmcVar) {
        String str;
        String str2 = (String) this.d.get(rmcVar);
        if (str2 == null) {
            str2 = rmcVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = rmcVar.a;
            ix4[] ix4VarArr = rmcVar.d;
            if (i < i2) {
                if (ix4VarArr[i].n != null) {
                    ix4[] ix4VarArr2 = new ix4[i2];
                    for (int i3 = 0; i3 < rmcVar.a; i3++) {
                        ix4 ix4Var = ix4VarArr[i3];
                        String str3 = ix4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            hx4 a = ix4Var.a();
                            a.m = str;
                            ix4VarArr2[i3] = new ix4(a);
                        } else {
                            ix4VarArr2[i3] = ix4Var;
                        }
                    }
                    return new rmc(str2, ix4VarArr2);
                }
                i++;
            } else {
                return new rmc(str2, ix4VarArr);
            }
        }
    }

    public final void d(rw5 rw5Var, final int i, final dsa dsaVar, final int i2, final zc7 zc7Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final ib7 ib7Var = (ib7) this.a.get();
            if (ib7Var != null && !ib7Var.i()) {
                final IBinder asBinder = rw5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        bb7 bb7Var = cd7.this.b;
                        ha7 R = bb7Var.R(asBinder);
                        if (R == null || !bb7Var.c0(R)) {
                            return;
                        }
                        dsa dsaVar2 = dsaVar;
                        ib7 ib7Var2 = ib7Var;
                        int i3 = i;
                        if (dsaVar2 != null) {
                            if (!bb7Var.g0(R, dsaVar2)) {
                                cd7.W(ib7Var2, R, i3, new cta(-4));
                                return;
                            }
                        } else if (!bb7Var.f0(R, i2)) {
                            cd7.W(ib7Var2, R, i3, new cta(-4));
                            return;
                        }
                        zc7Var.n(ib7Var2, R, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(ha7 ha7Var, px8 px8Var, int i) {
        if (px8Var.m0(17)) {
            bb7 bb7Var = this.b;
            if (!bb7Var.e0(ha7Var, 17) && bb7Var.e0(ha7Var, 16)) {
                return px8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        rw5 rw5Var;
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
                rw5 a = r27.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new tc(readFloat, (byte) 4)));
                    break;
                }
                break;
            case 3003:
                rw5 a2 = r27.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new vf(readInt3, (byte) 10)));
                    return true;
                }
                break;
            case 3004:
                rw5 a3 = r27.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new wo6((byte) 27)));
                    return true;
                }
                break;
            case 3005:
                rw5 a4 = r27.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new oc7((byte) 1)));
                    return true;
                }
                break;
            case 3006:
                rw5 a5 = r27.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new rd4((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(r27.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) rdf.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                rw5 a6 = r27.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new rc7(new wu6(new l32(bundle2, readLong, (byte) 10), new oc7((byte) 15), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(r27.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) rdf.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(r27.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(r27.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                rw5 a7 = r27.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new rc7(new wu6(new gh(readStrongBinder, readInt9, readLong2, (byte) 5), new oc7((byte) 15), (byte) 7), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                rw5 a8 = r27.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new rd4((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                rw5 a9 = r27.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        cta a10 = cta.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            ib7 ib7Var = (ib7) this.a.get();
                            if (ib7Var != null && !ib7Var.i()) {
                                R(new dh6(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                rw5 a11 = r27.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                ib7 ib7Var2 = (ib7) weakReference.get();
                if (a11 != null && bundle4 != null && ib7Var2 != null) {
                    try {
                        Context context = ib7Var2.f;
                        ux2 a12 = ux2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            j3e.g("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            gnf.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            bc7 bc7Var = new bc7(str, callingPid, callingUid);
                            boolean X = n4a.W(context).X(bc7Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            ha7 ha7Var = new ha7(bc7Var, i3, i4, X, new vc7(a11, i4), a12.e);
                            ib7 ib7Var3 = (ib7) weakReference.get();
                            if (ib7Var3 != null && !ib7Var3.i()) {
                                this.c.add(ha7Var);
                                ayc.c0(ib7Var3.l, new yb7(this, ib7Var3, ha7Var, a11, (byte) 2));
                            } else {
                                gnf.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    gnf.a(a11);
                    break;
                }
                break;
            case 3016:
                rw5 a13 = r27.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) rdf.a(parcel, creator), (Bundle) rdf.a(parcel, creator), false);
                return true;
            case 3017:
                rw5 a14 = r27.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new vf(readInt14, (byte) 9)));
                    return true;
                }
                break;
            case 3018:
                rw5 a15 = r27.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new rd4((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                rw5 a16 = r27.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new xs6(new kc7(this, readInt17, (byte) 4), (byte) 10));
                    return true;
                }
                break;
            case 3020:
                rw5 a17 = r27.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new xs6(new hc7(this, readInt19, readInt20), (byte) 10));
                    return true;
                }
                break;
            case 3021:
                rw5 a18 = r27.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new oc7((byte) 10)));
                    return true;
                }
                break;
            case 3022:
                rw5 a19 = r27.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new lo0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                rw5 a20 = r27.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ny2() {
                        @Override
                        public final void accept(Object obj) {
                            ((px8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                rw5 a21 = r27.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new yc7(this) {
                        public final cd7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(ha7 ha7Var2, int i5) {
                            byte b = r2;
                            cd7 cd7Var = this.b;
                            switch (b) {
                                case 0:
                                    cd7Var.S(ha7Var2, i5, 11, cd7.X(new oc7((byte) 13)));
                                    return;
                                case 1:
                                    cd7Var.Q(ha7Var2, i5);
                                    return;
                                case 2:
                                    cd7Var.S(ha7Var2, i5, 3, cd7.X(new oc7((byte) 18)));
                                    return;
                                case 3:
                                    cd7Var.S(ha7Var2, i5, 12, cd7.X(new oc7((byte) 16)));
                                    return;
                                case 4:
                                    cd7Var.S(ha7Var2, i5, 1, cd7.X(new oc7((byte) 12)));
                                    return;
                                case 5:
                                    cd7Var.S(ha7Var2, i5, 9, cd7.X(new oc7((byte) 17)));
                                    return;
                                default:
                                    cd7Var.S(ha7Var2, i5, 7, cd7.X(new oc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                rw5 a22 = r27.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new yc7(this) {
                        public final cd7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(ha7 ha7Var2, int i5) {
                            byte b = r2;
                            cd7 cd7Var = this.b;
                            switch (b) {
                                case 0:
                                    cd7Var.S(ha7Var2, i5, 11, cd7.X(new oc7((byte) 13)));
                                    return;
                                case 1:
                                    cd7Var.Q(ha7Var2, i5);
                                    return;
                                case 2:
                                    cd7Var.S(ha7Var2, i5, 3, cd7.X(new oc7((byte) 18)));
                                    return;
                                case 3:
                                    cd7Var.S(ha7Var2, i5, 12, cd7.X(new oc7((byte) 16)));
                                    return;
                                case 4:
                                    cd7Var.S(ha7Var2, i5, 1, cd7.X(new oc7((byte) 12)));
                                    return;
                                case 5:
                                    cd7Var.S(ha7Var2, i5, 9, cd7.X(new oc7((byte) 17)));
                                    return;
                                default:
                                    cd7Var.S(ha7Var2, i5, 7, cd7.X(new oc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                rw5 a23 = r27.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new oc7((byte) 8)));
                    return true;
                }
                break;
            case 3027:
                rw5 a24 = r27.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new xs6(new ow8(bundle5.getFloat(ow8.e, 1.0f), bundle5.getFloat(ow8.f, 1.0f)), (byte) 9)));
                        break;
                    } catch (RuntimeException e3) {
                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                rw5 a25 = r27.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new tc(readFloat2, (byte) 3)));
                    return true;
                }
                break;
            case 3029:
                rw5 a26 = r27.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new rc7(new wu6(new zc7() {
                        @Override
                        public final Object n(ib7 ib7Var4, ha7 ha7Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return ib7Var4.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return ybf.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ib7Var4.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return ybf.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ib7Var4.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return ybf.b(e6);
                                    }
                                default:
                                    try {
                                        a77 b2 = a77.b(ha7Var2.c, bundle7);
                                        ib7Var4.t();
                                        ib7Var4.t.j0(b2);
                                        return ybf.c(new cta(0));
                                    } catch (RuntimeException e7) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return ybf.b(e7);
                                    }
                            }
                        }
                    }, new oc7((byte) 3), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                rw5 a27 = r27.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new rc7(new wu6(new zc7() {
                        @Override
                        public final Object n(ib7 ib7Var4, ha7 ha7Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return ib7Var4.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return ybf.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ib7Var4.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return ybf.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ib7Var4.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return ybf.b(e6);
                                    }
                                default:
                                    try {
                                        a77 b2 = a77.b(ha7Var2.c, bundle72);
                                        ib7Var4.t();
                                        ib7Var4.t.j0(b2);
                                        return ybf.c(new cta(0));
                                    } catch (RuntimeException e7) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return ybf.b(e7);
                                    }
                            }
                        }
                    }, new kc7(this, readInt36, (byte) 1), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                rw5 a28 = r27.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new rc7(new wu6(new zc7() {
                        @Override
                        public final Object n(ib7 ib7Var4, ha7 ha7Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        b16 a29 = f61.a(iBinder);
                                        z06 p = b16.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(s67.a(ha7Var2.c, bundle8));
                                            i6++;
                                        }
                                        return ib7Var4.k(ha7Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return ybf.b(e4);
                                    }
                                case 1:
                                    try {
                                        b16 a30 = f61.a(iBinder);
                                        z06 p2 = b16.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(s67.a(ha7Var2.c, bundle9));
                                            i6++;
                                        }
                                        return ib7Var4.k(ha7Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return ybf.b(e5);
                                    }
                                default:
                                    try {
                                        b16 a31 = f61.a(iBinder);
                                        z06 p3 = b16.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(s67.a(ha7Var2.c, bundle10));
                                            i6++;
                                        }
                                        return ib7Var4.k(ha7Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return ybf.b(e6);
                                    }
                            }
                        }
                    }, new oc7((byte) 2), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                rw5 a29 = r27.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new rc7(new wu6(new zc7() {
                        @Override
                        public final Object n(ib7 ib7Var4, ha7 ha7Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        b16 a292 = f61.a(iBinder);
                                        z06 p = b16.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(s67.a(ha7Var2.c, bundle8));
                                            i6++;
                                        }
                                        return ib7Var4.k(ha7Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return ybf.b(e4);
                                    }
                                case 1:
                                    try {
                                        b16 a30 = f61.a(iBinder);
                                        z06 p2 = b16.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(s67.a(ha7Var2.c, bundle9));
                                            i6++;
                                        }
                                        return ib7Var4.k(ha7Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return ybf.b(e5);
                                    }
                                default:
                                    try {
                                        b16 a31 = f61.a(iBinder);
                                        z06 p3 = b16.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(s67.a(ha7Var2.c, bundle10));
                                            i6++;
                                        }
                                        return ib7Var4.k(ha7Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return ybf.b(e6);
                                    }
                            }
                        }
                    }, new kc7(this, readInt39, (byte) 3), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                rw5 a30 = r27.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new rc7(new zc7() {
                        @Override
                        public final Object n(ib7 ib7Var4, ha7 ha7Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return ib7Var4.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return ybf.b(e4);
                                    }
                                case 1:
                                    try {
                                        return ib7Var4.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return ybf.b(e5);
                                    }
                                case 2:
                                    try {
                                        return ib7Var4.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return ybf.b(e6);
                                    }
                                default:
                                    try {
                                        a77 b2 = a77.b(ha7Var2.c, bundle72);
                                        ib7Var4.t();
                                        ib7Var4.t.j0(b2);
                                        return ybf.c(new cta(0));
                                    } catch (RuntimeException e7) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return ybf.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                rw5 a31 = r27.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new yc7(this) {
                        public final cd7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(ha7 ha7Var2, int i5) {
                            byte b = r2;
                            cd7 cd7Var = this.b;
                            switch (b) {
                                case 0:
                                    cd7Var.S(ha7Var2, i5, 11, cd7.X(new oc7((byte) 13)));
                                    return;
                                case 1:
                                    cd7Var.Q(ha7Var2, i5);
                                    return;
                                case 2:
                                    cd7Var.S(ha7Var2, i5, 3, cd7.X(new oc7((byte) 18)));
                                    return;
                                case 3:
                                    cd7Var.S(ha7Var2, i5, 12, cd7.X(new oc7((byte) 16)));
                                    return;
                                case 4:
                                    cd7Var.S(ha7Var2, i5, 1, cd7.X(new oc7((byte) 12)));
                                    return;
                                case 5:
                                    cd7Var.S(ha7Var2, i5, 9, cd7.X(new oc7((byte) 17)));
                                    return;
                                default:
                                    cd7Var.S(ha7Var2, i5, 7, cd7.X(new oc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                rw5 a32 = r27.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        ib7 ib7Var4 = (ib7) this.a.get();
                        if (ib7Var4 != null && !ib7Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final cd7 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    cd7 cd7Var = this.b;
                                    switch (b) {
                                        case 0:
                                            bb7 bb7Var = cd7Var.b;
                                            bb7Var.I0();
                                            ha7 R = bb7Var.R(iBinder);
                                            if (R != null) {
                                                bb7Var.n0(R);
                                                return;
                                            }
                                            return;
                                        default:
                                            bb7 bb7Var2 = cd7Var.b;
                                            ha7 R2 = bb7Var2.R(iBinder);
                                            if (R2 != null) {
                                                bb7Var2.E(R2);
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
                rw5 a33 = r27.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new oc7((byte) 7)));
                    return true;
                }
                break;
            case 3037:
                rw5 a34 = r27.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new xs6(new kc7(this, readInt44, (byte) 0), (byte) 10));
                    return true;
                }
                break;
            case 3038:
                rw5 a35 = r27.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new a70((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                rw5 a36 = r27.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new xs6(new gh(this, readInt47, readLong4, (byte) 4), (byte) 10));
                    return true;
                }
                break;
            case 3040:
                rw5 a37 = r27.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new yc7(this) {
                        public final cd7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(ha7 ha7Var2, int i5) {
                            byte b = r2;
                            cd7 cd7Var = this.b;
                            switch (b) {
                                case 0:
                                    cd7Var.S(ha7Var2, i5, 11, cd7.X(new oc7((byte) 13)));
                                    return;
                                case 1:
                                    cd7Var.Q(ha7Var2, i5);
                                    return;
                                case 2:
                                    cd7Var.S(ha7Var2, i5, 3, cd7.X(new oc7((byte) 18)));
                                    return;
                                case 3:
                                    cd7Var.S(ha7Var2, i5, 12, cd7.X(new oc7((byte) 16)));
                                    return;
                                case 4:
                                    cd7Var.S(ha7Var2, i5, 1, cd7.X(new oc7((byte) 12)));
                                    return;
                                case 5:
                                    cd7Var.S(ha7Var2, i5, 9, cd7.X(new oc7((byte) 17)));
                                    return;
                                default:
                                    cd7Var.S(ha7Var2, i5, 7, cd7.X(new oc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                rw5 a38 = r27.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new yc7(this) {
                        public final cd7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(ha7 ha7Var2, int i5) {
                            byte b = r2;
                            cd7 cd7Var = this.b;
                            switch (b) {
                                case 0:
                                    cd7Var.S(ha7Var2, i5, 11, cd7.X(new oc7((byte) 13)));
                                    return;
                                case 1:
                                    cd7Var.Q(ha7Var2, i5);
                                    return;
                                case 2:
                                    cd7Var.S(ha7Var2, i5, 3, cd7.X(new oc7((byte) 18)));
                                    return;
                                case 3:
                                    cd7Var.S(ha7Var2, i5, 12, cd7.X(new oc7((byte) 16)));
                                    return;
                                case 4:
                                    cd7Var.S(ha7Var2, i5, 1, cd7.X(new oc7((byte) 12)));
                                    return;
                                case 5:
                                    cd7Var.S(ha7Var2, i5, 9, cd7.X(new oc7((byte) 17)));
                                    return;
                                default:
                                    cd7Var.S(ha7Var2, i5, 7, cd7.X(new oc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                rw5 a39 = r27.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new wo6((byte) 28)));
                    return true;
                }
                break;
            case 3043:
                rw5 a40 = r27.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new wo6((byte) 25)));
                    return true;
                }
                break;
            case 3044:
                rw5 a41 = r27.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) rdf.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new wu6(this, surface, (byte) 6)));
                    return true;
                }
                break;
            case 3045:
                rw5 a42 = r27.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        ib7 ib7Var5 = (ib7) this.a.get();
                        if (ib7Var5 != null && !ib7Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final cd7 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    cd7 cd7Var = this.b;
                                    switch (b) {
                                        case 0:
                                            bb7 bb7Var = cd7Var.b;
                                            bb7Var.I0();
                                            ha7 R = bb7Var.R(iBinder);
                                            if (R != null) {
                                                bb7Var.n0(R);
                                                return;
                                            }
                                            return;
                                        default:
                                            bb7 bb7Var2 = cd7Var.b;
                                            ha7 R2 = bb7Var2.R(iBinder);
                                            if (R2 != null) {
                                                bb7Var2.E(R2);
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
                rw5 a43 = r27.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new yc7(this) {
                        public final cd7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(ha7 ha7Var2, int i5) {
                            byte b = r2;
                            cd7 cd7Var = this.b;
                            switch (b) {
                                case 0:
                                    cd7Var.S(ha7Var2, i5, 11, cd7.X(new oc7((byte) 13)));
                                    return;
                                case 1:
                                    cd7Var.Q(ha7Var2, i5);
                                    return;
                                case 2:
                                    cd7Var.S(ha7Var2, i5, 3, cd7.X(new oc7((byte) 18)));
                                    return;
                                case 3:
                                    cd7Var.S(ha7Var2, i5, 12, cd7.X(new oc7((byte) 16)));
                                    return;
                                case 4:
                                    cd7Var.S(ha7Var2, i5, 1, cd7.X(new oc7((byte) 12)));
                                    return;
                                case 5:
                                    cd7Var.S(ha7Var2, i5, 9, cd7.X(new oc7((byte) 17)));
                                    return;
                                default:
                                    cd7Var.S(ha7Var2, i5, 7, cd7.X(new oc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                rw5 a44 = r27.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new yc7(this) {
                        public final cd7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(ha7 ha7Var2, int i5) {
                            byte b = r2;
                            cd7 cd7Var = this.b;
                            switch (b) {
                                case 0:
                                    cd7Var.S(ha7Var2, i5, 11, cd7.X(new oc7((byte) 13)));
                                    return;
                                case 1:
                                    cd7Var.Q(ha7Var2, i5);
                                    return;
                                case 2:
                                    cd7Var.S(ha7Var2, i5, 3, cd7.X(new oc7((byte) 18)));
                                    return;
                                case 3:
                                    cd7Var.S(ha7Var2, i5, 12, cd7.X(new oc7((byte) 16)));
                                    return;
                                case 4:
                                    cd7Var.S(ha7Var2, i5, 1, cd7.X(new oc7((byte) 12)));
                                    return;
                                case 5:
                                    cd7Var.S(ha7Var2, i5, 9, cd7.X(new oc7((byte) 17)));
                                    return;
                                default:
                                    cd7Var.S(ha7Var2, i5, 7, cd7.X(new oc7((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                rw5 a45 = r27.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new wu6(this, anc.b(bundle9), (byte) 5)));
                        break;
                    } catch (RuntimeException e4) {
                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                rw5 a46 = r27.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        j3e.g("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new rc7(new oc7((byte) 0, ok9.a(bundle10), readString), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            j3e.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                rw5 a47 = r27.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new rc7(new oc7(ok9.a(bundle11), (byte) 19), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                rw5 a48 = r27.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new lo0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                rw5 a49 = r27.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new vf(readInt62, (byte) 8)));
                    return true;
                }
                break;
            case 3053:
                rw5 a50 = r27.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new vf(readInt64, (byte) 7)));
                    return true;
                }
                break;
            case 3054:
                rw5 a51 = r27.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ny2() {
                        @Override
                        public final void accept(Object obj) {
                            ((px8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                rw5 a52 = r27.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new rc7(new wu6(new zc7() {
                        @Override
                        public final Object n(ib7 ib7Var42, ha7 ha7Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return ib7Var42.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return ybf.b(e42);
                                    }
                                case 1:
                                    try {
                                        return ib7Var42.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return ybf.b(e52);
                                    }
                                case 2:
                                    try {
                                        return ib7Var42.k(ha7Var2, b16.u(s67.a(ha7Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return ybf.b(e62);
                                    }
                                default:
                                    try {
                                        a77 b2 = a77.b(ha7Var2.c, bundle72);
                                        ib7Var42.t();
                                        ib7Var42.t.j0(b2);
                                        return ybf.c(new cta(0));
                                    } catch (RuntimeException e7) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return ybf.b(e7);
                                    }
                            }
                        }
                    }, new kc7(this, readInt68, (byte) 2), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                rw5 a53 = r27.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new rc7(new wu6(new zc7() {
                        @Override
                        public final Object n(ib7 ib7Var42, ha7 ha7Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        b16 a292 = f61.a(iBinder);
                                        z06 p = b16.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(s67.a(ha7Var2.c, bundle82));
                                            i6++;
                                        }
                                        return ib7Var42.k(ha7Var2, p.g());
                                    } catch (RuntimeException e42) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return ybf.b(e42);
                                    }
                                case 1:
                                    try {
                                        b16 a302 = f61.a(iBinder);
                                        z06 p2 = b16.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(s67.a(ha7Var2.c, bundle92));
                                            i6++;
                                        }
                                        return ib7Var42.k(ha7Var2, p2.g());
                                    } catch (RuntimeException e52) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return ybf.b(e52);
                                    }
                                default:
                                    try {
                                        b16 a312 = f61.a(iBinder);
                                        z06 p3 = b16.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(s67.a(ha7Var2.c, bundle102));
                                            i6++;
                                        }
                                        return ib7Var42.k(ha7Var2, p3.g());
                                    } catch (RuntimeException e62) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return ybf.b(e62);
                                    }
                            }
                        }
                    }, new hc7(this, readInt70, readInt71), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                rw5 a54 = r27.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new t71((byte) 10, e20.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                rw5 a55 = r27.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new wo6((byte) 24)));
                    return true;
                }
                break;
            case 3059:
                rw5 a56 = r27.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new oc7((byte) 5)));
                    return true;
                }
                break;
            case 3060:
                rw5 a57 = r27.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) rdf.a(parcel, creator2);
                Bundle bundle15 = (Bundle) rdf.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    rw5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    rw5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(rw5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                rw5 a58 = r27.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) rdf.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new d21(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                rw5 a59 = r27.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new hc7(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                u67 u67Var = null;
                switch (i) {
                    case 4001:
                        rw5 a60 = r27.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    u67Var = u67.a(bundle16);
                                } catch (RuntimeException e8) {
                                    j3e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new rc7(new oc7(u67Var, (byte) 6), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        rw5 a61 = r27.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                j3e.g("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new rc7(new wo6(readString2, (byte) 29), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        rw5 a62 = r27.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                j3e.g("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                j3e.g("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                j3e.g("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        u67Var = u67.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new rc7(new wo6(readString3, readInt85, readInt86, u67Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        rw5 a63 = r27.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                j3e.g("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        u67Var = u67.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new rc7(new oc7((byte) 11, u67Var, readString4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        rw5 a64 = r27.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                j3e.g("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                j3e.g("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                j3e.g("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        u67Var = u67.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new rc7(new oc7(readString5, readInt89, readInt90, u67Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        rw5 a65 = r27.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) rdf.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                j3e.g("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        u67Var = u67.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        j3e.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new rc7(new oc7((byte) 9, u67Var, readString6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        rw5 a66 = r27.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                j3e.g("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new rc7(new wo6(readString7, (byte) 22), (byte) 0));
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

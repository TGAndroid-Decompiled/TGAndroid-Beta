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
public final class k57 extends Binder implements IInterface {
    public final WeakReference a;
    public final j37 b;
    public final CopyOnWriteArraySet c;
    public lh9 d;
    public rh9 e;
    public int f;
    public st5 i;
    public st5 j;
    public int k;
    public o0c l;
    public j57 m;
    public i57 n;

    public k57(q37 q37Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(q37Var);
        this.b = new j37(q37Var);
        this.c = new CopyOnWriteArraySet();
        lh9 lh9Var = lh9.r;
        this.d = lh9Var;
        this.e = rh9.h;
        this.i = lh9Var;
        this.j = lh9Var;
        this.k = 0;
    }

    public static void W(q37 q37Var, p27 p27Var, int i, gia giaVar) {
        try {
            o27 o27Var = p27Var.e;
            o27Var.getClass();
            o27Var.g(i, giaVar);
            q37Var.c.a(true, true);
        } catch (RemoteException e) {
            ood.g("MediaSessionStub", "Failed to send result to controller " + p27Var, e);
        }
    }

    public static dp6 X(uv2 uv2Var) {
        return new dp6(new dp6(uv2Var, (byte) 8), (byte) 7);
    }

    public static qd6 e(q37 q37Var, p27 p27Var, int i, h57 h57Var, uv2 uv2Var) {
        if (q37Var.i()) {
            return qt5.b;
        }
        qd6 qd6Var = (qd6) h57Var.n(q37Var, p27Var, i);
        ?? obj = new Object();
        qd6Var.b(new g47(q37Var, obj, uv2Var, qd6Var, (byte) 3), wq3.a);
        return obj;
    }

    public final void P(tp5 tp5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        hha hhaVar;
        Bundle o = wkc.o(bundle2);
        if (tp5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(hha.h, 0);
                if (i2 != 0) {
                    hhaVar = new hha(i2);
                } else {
                    String string = bundle.getString(hha.i);
                    string.getClass();
                    Bundle o2 = wkc.o(bundle.getBundle(hha.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    hhaVar = new hha(string, o2);
                }
                if (bp2.i(hhaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        q37 q37Var = (q37) this.a.get();
                        if (q37Var != null && !q37Var.i()) {
                            R(new of(this, tp5Var.asBinder(), hhaVar, q37Var, i, tp5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(tp5Var, i, hhaVar, 0, new z47(new jh6(z, hhaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                ood.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(p27 p27Var, int i) {
        S(p27Var, i, 1, X(new ns6(this, p27Var, (byte) 6)));
    }

    public final void R(Runnable runnable) {
        q37 q37Var = (q37) this.a.get();
        if (q37Var != null) {
            wkc.X(q37Var.l, runnable);
        }
    }

    public final void S(final p27 p27Var, final int i, int i2, final h57 h57Var) {
        boolean z;
        WeakReference weakReference = this.a;
        q37 q37Var = (q37) weakReference.get();
        if (q37Var != null) {
            if (Looper.myLooper() == q37Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
        }
        final q37 q37Var2 = (q37) weakReference.get();
        if (q37Var2 != null && !q37Var2.i()) {
            j37 j37Var = this.b;
            if (j37Var.b0(p27Var)) {
                if (!j37Var.d0(p27Var, i2)) {
                    W(q37Var2, p27Var, i, new gia(-4));
                    return;
                }
                xsf xsfVar = q37Var2.e;
                q37Var2.q(p27Var);
                xsfVar.getClass();
                if (i2 == 27) {
                    h57Var.n(q37Var2, p27Var, i);
                    j37Var.h(p27Var, i2, new Object());
                    return;
                }
                j37Var.h(p27Var, i2, new yu2() {
                    @Override
                    public final qd6 run() {
                        return (qd6) h57.this.n(q37Var2, p27Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        j37 j37Var = this.b;
        ((WeakReference) j37Var.d).clear();
        cu5 P = j37Var.P();
        int size = P.size();
        int i = 0;
        while (i < size) {
            Object obj = P.get(i);
            i++;
            p27 p27Var = (p27) obj;
            j37Var.l0(p27Var);
            o27 o27Var = p27Var.e;
            if (o27Var != null) {
                o27Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            o27 o27Var2 = ((p27) it.next()).e;
            if (o27Var2 != null) {
                o27Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(do8 do8Var, HashMap hashMap) {
        String str;
        Object obj = do8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(do8 do8Var, HashMap hashMap) {
        String str;
        Object obj = do8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(tp5 tp5Var, int i, Bundle bundle, boolean z) {
        if (tp5Var != null && bundle != null) {
            b(tp5Var, i, 31, new z47(new ns6(new c61((byte) 9, bundle, z), new w47((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final void Z(tp5 tp5Var, int i, IBinder iBinder, boolean z) {
        if (tp5Var != null && iBinder != null) {
            b(tp5Var, i, 20, new z47(new ns6(new c61((byte) 11, iBinder, z), new w47((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final do8 a(do8 do8Var) {
        Object obj;
        Object obj2 = do8Var.a;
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
        int i = do8Var.b;
        Object obj3 = obj;
        yy6 yy6Var = do8Var.c;
        Object obj4 = do8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new do8(obj2, i, yy6Var, obj3, do8Var.e, do8Var.f, do8Var.g, do8Var.h, do8Var.i);
    }

    public final lo8 a0(lo8 lo8Var) {
        j57 j57Var;
        oac oacVar;
        boolean z;
        o0c o0cVar = lo8Var.j;
        do8 do8Var = lo8Var.d;
        do8 do8Var2 = lo8Var.e;
        dia diaVar = lo8Var.c;
        if (o0cVar.p()) {
            return lo8Var;
        }
        if (!Objects.equals(this.l, o0cVar) || (j57Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            n0c n0cVar = new n0c();
            for (int i = 0; i < o0cVar.o(); i++) {
                o0cVar.n(i, n0cVar);
                Object obj = n0cVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(n0cVar.a);
                    Object obj2 = n0cVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = wkc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            l0c l0cVar = new l0c();
            for (int i3 = 0; i3 < o0cVar.h(); i3++) {
                o0cVar.f(i3, l0cVar, true);
                Object obj3 = l0cVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(l0cVar.b);
                    Object obj4 = l0cVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = wkc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = l0cVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(l0cVar.a);
                    Object obj6 = l0cVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = wkc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(diaVar.a, hashMap);
            V(do8Var, hashMap);
            V(do8Var2, hashMap);
            U(diaVar.a, hashMap2);
            U(do8Var, hashMap2);
            U(do8Var2, hashMap2);
            this.i = st5.g(hashMap);
            this.j = st5.g(hashMap2);
            this.l = o0cVar;
            j57Var = new j57(o0cVar, this.i, this.j);
            this.m = j57Var;
        }
        dia diaVar2 = new dia(a(diaVar.a), diaVar.b, diaVar.c, diaVar.d, diaVar.e, diaVar.f, diaVar.g, diaVar.h, diaVar.i, diaVar.j);
        do8 a = a(do8Var);
        do8 a2 = a(do8Var2);
        n84 n84Var = lo8Var.a;
        int i6 = lo8Var.b;
        int i7 = lo8Var.f;
        pn8 pn8Var = lo8Var.g;
        int i8 = lo8Var.h;
        boolean z2 = lo8Var.i;
        int i9 = lo8Var.k;
        zoc zocVar = lo8Var.l;
        gz6 gz6Var = lo8Var.m;
        float f = lo8Var.n;
        float f2 = lo8Var.o;
        int i10 = lo8Var.p;
        y00 y00Var = lo8Var.q;
        w63 w63Var = lo8Var.r;
        gh3 gh3Var = lo8Var.s;
        int i11 = lo8Var.t;
        boolean z3 = lo8Var.u;
        boolean z4 = lo8Var.v;
        int i12 = lo8Var.w;
        boolean z5 = lo8Var.x;
        boolean z6 = lo8Var.y;
        int i13 = lo8Var.z;
        int i14 = lo8Var.A;
        gz6 gz6Var2 = lo8Var.B;
        long j = lo8Var.C;
        long j2 = lo8Var.D;
        long j3 = lo8Var.E;
        rac racVar = lo8Var.F;
        oac oacVar2 = lo8Var.G;
        if (!j57Var.p()) {
            oacVar = oacVar2;
            if (diaVar2.a.b >= j57Var.e.o()) {
                z = false;
                p5f.p(z);
                return new lo8(n84Var, i6, diaVar2, a, a2, i7, pn8Var, i8, z2, zocVar, j57Var, i9, gz6Var, f, f2, y00Var, i10, w63Var, gh3Var, i11, z3, z4, i12, i13, i14, z5, z6, gz6Var2, j, j2, j3, racVar, oacVar);
            }
        } else {
            oacVar = oacVar2;
        }
        z = true;
        p5f.p(z);
        return new lo8(n84Var, i6, diaVar2, a, a2, i7, pn8Var, i8, z2, zocVar, j57Var, i9, gz6Var, f, f2, y00Var, i10, w63Var, gh3Var, i11, z3, z4, i12, i13, i14, z5, z6, gz6Var2, j, j2, j3, racVar, oacVar);
    }

    public final void b(tp5 tp5Var, int i, int i2, h57 h57Var) {
        c(tp5Var, i, new u84(this, i2, h57Var));
    }

    public final lo8 b0(lo8 lo8Var) {
        cu5 cu5Var = lo8Var.F.a;
        ?? jqVar = new jq(4);
        jq jqVar2 = new jq(4);
        for (int i = 0; i < cu5Var.size(); i++) {
            fac facVar = ((qac) cu5Var.get(i)).b;
            String str = facVar.b;
            String str2 = (String) this.d.get(facVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = wkc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            jqVar.E(facVar, str2);
            jqVar2.x(str, str2);
        }
        this.d = jqVar.D();
        this.e = jqVar2.e(false);
        zt5 p = cu5.p();
        for (int i3 = 0; i3 < cu5Var.size(); i3++) {
            qac qacVar = (qac) cu5Var.get(i3);
            p.c(new qac(c0(qacVar.b), qacVar.c, qacVar.d, qacVar.e));
        }
        lo8 a = lo8Var.a(new rac(p.f()));
        oac oacVar = a.G;
        if (oacVar.H.isEmpty()) {
            return a;
        }
        nac c = oacVar.a().c();
        lic n = oacVar.H.values().n();
        while (n.hasNext()) {
            lac lacVar = (lac) n.next();
            c.a(new lac(c0(lacVar.a), lacVar.b));
        }
        return a.d(c.b());
    }

    public final void c(tp5 tp5Var, int i, g57 g57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            q37 q37Var = (q37) this.a.get();
            if (q37Var != null && !q37Var.i()) {
                R(new r96(this, tp5Var.asBinder(), g57Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final fac c0(fac facVar) {
        String str;
        String str2 = (String) this.d.get(facVar);
        if (str2 == null) {
            str2 = facVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = facVar.a;
            ur4[] ur4VarArr = facVar.d;
            if (i < i2) {
                if (ur4VarArr[i].n != null) {
                    ur4[] ur4VarArr2 = new ur4[i2];
                    for (int i3 = 0; i3 < facVar.a; i3++) {
                        ur4 ur4Var = ur4VarArr[i3];
                        String str3 = ur4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            tr4 a = ur4Var.a();
                            a.m = str;
                            ur4VarArr2[i3] = new ur4(a);
                        } else {
                            ur4VarArr2[i3] = ur4Var;
                        }
                    }
                    return new fac(str2, ur4VarArr2);
                }
                i++;
            } else {
                return new fac(str2, ur4VarArr);
            }
        }
    }

    public final void d(tp5 tp5Var, final int i, final hha hhaVar, final int i2, final h57 h57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final q37 q37Var = (q37) this.a.get();
            if (q37Var != null && !q37Var.i()) {
                final IBinder asBinder = tp5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        j37 j37Var = k57.this.b;
                        p27 Q = j37Var.Q(asBinder);
                        if (Q == null || !j37Var.b0(Q)) {
                            return;
                        }
                        hha hhaVar2 = hhaVar;
                        q37 q37Var2 = q37Var;
                        int i3 = i;
                        if (hhaVar2 != null) {
                            if (!j37Var.f0(Q, hhaVar2)) {
                                k57.W(q37Var2, Q, i3, new gia(-4));
                                return;
                            }
                        } else if (!j37Var.e0(Q, i2)) {
                            k57.W(q37Var2, Q, i3, new gia(-4));
                            return;
                        }
                        h57Var.n(q37Var2, Q, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(p27 p27Var, po8 po8Var, int i) {
        if (po8Var.m0(17)) {
            j37 j37Var = this.b;
            if (!j37Var.d0(p27Var, 17) && j37Var.d0(p27Var, 16)) {
                return po8Var.l0() + i;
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
                tp5 a = yu6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new r84(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                tp5 a2 = yu6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new te(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                tp5 a3 = yu6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new jh6((byte) 22)));
                    return true;
                }
                break;
            case 3005:
                tp5 a4 = yu6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new jh6((byte) 26)));
                    return true;
                }
                break;
            case 3006:
                tp5 a5 = yu6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new t84((byte) 4, z)));
                    return true;
                }
                break;
            case 3007:
                Y(yu6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) oye.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                tp5 a6 = yu6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle = (Bundle) oye.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle != null) {
                    b(a6, readInt7, 31, new z47(new ns6(new q12(bundle, readLong, (byte) 9), new w47((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(yu6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) oye.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(yu6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(yu6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                tp5 a7 = yu6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new z47(new ns6(new fg(readStrongBinder, readInt9, readLong2, (byte) 5), new w47((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                tp5 a8 = yu6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new t84((byte) 3, z2)));
                    return true;
                }
                break;
            case 3014:
                tp5 a9 = yu6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle2 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle2 != null) {
                    try {
                        gia a10 = gia.a(bundle2);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            q37 q37Var = (q37) this.a.get();
                            if (q37Var != null && !q37Var.i()) {
                                R(new r96(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                tp5 a11 = yu6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle3 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                q37 q37Var2 = (q37) weakReference.get();
                if (a11 != null && bundle3 != null && q37Var2 != null) {
                    try {
                        Context context = q37Var2.f;
                        av2 a12 = av2.a(bundle3);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            ood.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            d8f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            j47 j47Var = new j47(str, callingPid, callingUid);
                            boolean K = xu9.J(context).K(j47Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            p27 p27Var = new p27(j47Var, i3, i4, K, new d57(a11, i4), a12.e);
                            q37 q37Var3 = (q37) weakReference.get();
                            if (q37Var3 != null && !q37Var3.i()) {
                                this.c.add(p27Var);
                                wkc.X(q37Var3.l, new g47(this, q37Var3, p27Var, a11, (byte) 2));
                            } else {
                                d8f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    d8f.a(a11);
                    break;
                }
                break;
            case 3016:
                tp5 a13 = yu6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) oye.a(parcel, creator), (Bundle) oye.a(parcel, creator), false);
                return true;
            case 3017:
                tp5 a14 = yu6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new te(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                tp5 a15 = yu6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new t84((byte) 5, z3)));
                    return true;
                }
                break;
            case 3019:
                tp5 a16 = yu6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new dp6(new s47(this, readInt17, (byte) 4), (byte) 7));
                    return true;
                }
                break;
            case 3020:
                tp5 a17 = yu6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new dp6(new p47(this, readInt19, readInt20), (byte) 7));
                    return true;
                }
                break;
            case 3021:
                tp5 a18 = yu6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new w47((byte) 5)));
                    return true;
                }
                break;
            case 3022:
                tp5 a19 = yu6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new um0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                tp5 a20 = yu6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new uv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((po8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                tp5 a21 = yu6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new g57(this) {
                        public final k57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(p27 p27Var2, int i5) {
                            byte b = r2;
                            k57 k57Var = this.b;
                            switch (b) {
                                case 0:
                                    k57Var.S(p27Var2, i5, 11, k57.X(new w47((byte) 8)));
                                    return;
                                case 1:
                                    k57Var.Q(p27Var2, i5);
                                    return;
                                case 2:
                                    k57Var.S(p27Var2, i5, 3, k57.X(new w47((byte) 13)));
                                    return;
                                case 3:
                                    k57Var.S(p27Var2, i5, 12, k57.X(new w47((byte) 11)));
                                    return;
                                case 4:
                                    k57Var.S(p27Var2, i5, 1, k57.X(new w47((byte) 7)));
                                    return;
                                case 5:
                                    k57Var.S(p27Var2, i5, 9, k57.X(new w47((byte) 12)));
                                    return;
                                default:
                                    k57Var.S(p27Var2, i5, 7, k57.X(new w47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                tp5 a22 = yu6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new g57(this) {
                        public final k57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(p27 p27Var2, int i5) {
                            byte b = r2;
                            k57 k57Var = this.b;
                            switch (b) {
                                case 0:
                                    k57Var.S(p27Var2, i5, 11, k57.X(new w47((byte) 8)));
                                    return;
                                case 1:
                                    k57Var.Q(p27Var2, i5);
                                    return;
                                case 2:
                                    k57Var.S(p27Var2, i5, 3, k57.X(new w47((byte) 13)));
                                    return;
                                case 3:
                                    k57Var.S(p27Var2, i5, 12, k57.X(new w47((byte) 11)));
                                    return;
                                case 4:
                                    k57Var.S(p27Var2, i5, 1, k57.X(new w47((byte) 7)));
                                    return;
                                case 5:
                                    k57Var.S(p27Var2, i5, 9, k57.X(new w47((byte) 12)));
                                    return;
                                default:
                                    k57Var.S(p27Var2, i5, 7, k57.X(new w47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                tp5 a23 = yu6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new w47((byte) 3)));
                    return true;
                }
                break;
            case 3027:
                tp5 a24 = yu6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle4 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle4 != null) {
                    try {
                        b(a24, readInt32, 13, X(new dp6(new pn8(bundle4.getFloat(pn8.e, 1.0f), bundle4.getFloat(pn8.f, 1.0f)), (byte) 6)));
                        break;
                    } catch (RuntimeException e3) {
                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                tp5 a25 = yu6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new r84(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                tp5 a26 = yu6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle5 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle5 != null) {
                    b(a26, readInt34, 20, new z47(new ns6(new h57() {
                        @Override
                        public final Object n(q37 q37Var4, p27 p27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle6 = bundle5;
                            switch (b) {
                                case 0:
                                    try {
                                        return q37Var4.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle6)));
                                    } catch (RuntimeException e4) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return rwe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return q37Var4.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle6)));
                                    } catch (RuntimeException e5) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return rwe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return q37Var4.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle6)));
                                    } catch (RuntimeException e6) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return rwe.b(e6);
                                    }
                                default:
                                    try {
                                        gz6 b2 = gz6.b(p27Var2.c, bundle6);
                                        q37Var4.t();
                                        q37Var4.t.j0(b2);
                                        return rwe.c(new gia(0));
                                    } catch (RuntimeException e7) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return rwe.b(e7);
                                    }
                            }
                        }
                    }, new jh6((byte) 28), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                tp5 a27 = yu6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle6 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle6 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new z47(new ns6(new h57() {
                        @Override
                        public final Object n(q37 q37Var4, p27 p27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle62 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return q37Var4.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle62)));
                                    } catch (RuntimeException e4) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return rwe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return q37Var4.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle62)));
                                    } catch (RuntimeException e5) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return rwe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return q37Var4.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle62)));
                                    } catch (RuntimeException e6) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return rwe.b(e6);
                                    }
                                default:
                                    try {
                                        gz6 b2 = gz6.b(p27Var2.c, bundle62);
                                        q37Var4.t();
                                        q37Var4.t.j0(b2);
                                        return rwe.c(new gia(0));
                                    } catch (RuntimeException e7) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return rwe.b(e7);
                                    }
                            }
                        }
                    }, new s47(this, readInt36, (byte) 1), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                tp5 a28 = yu6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new z47(new ns6(new h57() {
                        @Override
                        public final Object n(q37 q37Var4, p27 p27Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        cu5 a29 = o41.a(iBinder);
                                        zt5 p = cu5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle7 = (Bundle) a29.get(i6);
                                            bundle7.getClass();
                                            p.c(yy6.a(p27Var2.c, bundle7));
                                            i6++;
                                        }
                                        return q37Var4.k(p27Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return rwe.b(e4);
                                    }
                                case 1:
                                    try {
                                        cu5 a30 = o41.a(iBinder);
                                        zt5 p2 = cu5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle8 = (Bundle) a30.get(i6);
                                            bundle8.getClass();
                                            p2.c(yy6.a(p27Var2.c, bundle8));
                                            i6++;
                                        }
                                        return q37Var4.k(p27Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return rwe.b(e5);
                                    }
                                default:
                                    try {
                                        cu5 a31 = o41.a(iBinder);
                                        zt5 p3 = cu5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle9 = (Bundle) a31.get(i6);
                                            bundle9.getClass();
                                            p3.c(yy6.a(p27Var2.c, bundle9));
                                            i6++;
                                        }
                                        return q37Var4.k(p27Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return rwe.b(e6);
                                    }
                            }
                        }
                    }, new jh6((byte) 27), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                tp5 a29 = yu6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new z47(new ns6(new h57() {
                        @Override
                        public final Object n(q37 q37Var4, p27 p27Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        cu5 a292 = o41.a(iBinder);
                                        zt5 p = cu5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle7 = (Bundle) a292.get(i6);
                                            bundle7.getClass();
                                            p.c(yy6.a(p27Var2.c, bundle7));
                                            i6++;
                                        }
                                        return q37Var4.k(p27Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return rwe.b(e4);
                                    }
                                case 1:
                                    try {
                                        cu5 a30 = o41.a(iBinder);
                                        zt5 p2 = cu5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle8 = (Bundle) a30.get(i6);
                                            bundle8.getClass();
                                            p2.c(yy6.a(p27Var2.c, bundle8));
                                            i6++;
                                        }
                                        return q37Var4.k(p27Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return rwe.b(e5);
                                    }
                                default:
                                    try {
                                        cu5 a31 = o41.a(iBinder);
                                        zt5 p3 = cu5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle9 = (Bundle) a31.get(i6);
                                            bundle9.getClass();
                                            p3.c(yy6.a(p27Var2.c, bundle9));
                                            i6++;
                                        }
                                        return q37Var4.k(p27Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return rwe.b(e6);
                                    }
                            }
                        }
                    }, new s47(this, readInt39, (byte) 3), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                tp5 a30 = yu6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle7 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle7 != null) {
                    b(a30, readInt40, 19, new z47(new h57() {
                        @Override
                        public final Object n(q37 q37Var4, p27 p27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle62 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return q37Var4.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle62)));
                                    } catch (RuntimeException e4) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return rwe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return q37Var4.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle62)));
                                    } catch (RuntimeException e5) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return rwe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return q37Var4.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle62)));
                                    } catch (RuntimeException e6) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return rwe.b(e6);
                                    }
                                default:
                                    try {
                                        gz6 b2 = gz6.b(p27Var2.c, bundle62);
                                        q37Var4.t();
                                        q37Var4.t.j0(b2);
                                        return rwe.c(new gia(0));
                                    } catch (RuntimeException e7) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return rwe.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                tp5 a31 = yu6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new g57(this) {
                        public final k57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(p27 p27Var2, int i5) {
                            byte b = r2;
                            k57 k57Var = this.b;
                            switch (b) {
                                case 0:
                                    k57Var.S(p27Var2, i5, 11, k57.X(new w47((byte) 8)));
                                    return;
                                case 1:
                                    k57Var.Q(p27Var2, i5);
                                    return;
                                case 2:
                                    k57Var.S(p27Var2, i5, 3, k57.X(new w47((byte) 13)));
                                    return;
                                case 3:
                                    k57Var.S(p27Var2, i5, 12, k57.X(new w47((byte) 11)));
                                    return;
                                case 4:
                                    k57Var.S(p27Var2, i5, 1, k57.X(new w47((byte) 7)));
                                    return;
                                case 5:
                                    k57Var.S(p27Var2, i5, 9, k57.X(new w47((byte) 12)));
                                    return;
                                default:
                                    k57Var.S(p27Var2, i5, 7, k57.X(new w47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                tp5 a32 = yu6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        q37 q37Var4 = (q37) this.a.get();
                        if (q37Var4 != null && !q37Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final k57 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    k57 k57Var = this.b;
                                    switch (b) {
                                        case 0:
                                            j37 j37Var = k57Var.b;
                                            j37Var.F0();
                                            p27 Q = j37Var.Q(iBinder);
                                            if (Q != null) {
                                                j37Var.l0(Q);
                                                return;
                                            }
                                            return;
                                        default:
                                            j37 j37Var2 = k57Var.b;
                                            p27 Q2 = j37Var2.Q(iBinder);
                                            if (Q2 != null) {
                                                j37Var2.G(Q2);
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
                tp5 a33 = yu6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new w47((byte) 2)));
                    return true;
                }
                break;
            case 3037:
                tp5 a34 = yu6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new dp6(new s47(this, readInt44, (byte) 0), (byte) 7));
                    return true;
                }
                break;
            case 3038:
                tp5 a35 = yu6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new o50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                tp5 a36 = yu6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new dp6(new fg(this, readInt47, readLong4, (byte) 4), (byte) 7));
                    return true;
                }
                break;
            case 3040:
                tp5 a37 = yu6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new g57(this) {
                        public final k57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(p27 p27Var2, int i5) {
                            byte b = r2;
                            k57 k57Var = this.b;
                            switch (b) {
                                case 0:
                                    k57Var.S(p27Var2, i5, 11, k57.X(new w47((byte) 8)));
                                    return;
                                case 1:
                                    k57Var.Q(p27Var2, i5);
                                    return;
                                case 2:
                                    k57Var.S(p27Var2, i5, 3, k57.X(new w47((byte) 13)));
                                    return;
                                case 3:
                                    k57Var.S(p27Var2, i5, 12, k57.X(new w47((byte) 11)));
                                    return;
                                case 4:
                                    k57Var.S(p27Var2, i5, 1, k57.X(new w47((byte) 7)));
                                    return;
                                case 5:
                                    k57Var.S(p27Var2, i5, 9, k57.X(new w47((byte) 12)));
                                    return;
                                default:
                                    k57Var.S(p27Var2, i5, 7, k57.X(new w47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                tp5 a38 = yu6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new g57(this) {
                        public final k57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(p27 p27Var2, int i5) {
                            byte b = r2;
                            k57 k57Var = this.b;
                            switch (b) {
                                case 0:
                                    k57Var.S(p27Var2, i5, 11, k57.X(new w47((byte) 8)));
                                    return;
                                case 1:
                                    k57Var.Q(p27Var2, i5);
                                    return;
                                case 2:
                                    k57Var.S(p27Var2, i5, 3, k57.X(new w47((byte) 13)));
                                    return;
                                case 3:
                                    k57Var.S(p27Var2, i5, 12, k57.X(new w47((byte) 11)));
                                    return;
                                case 4:
                                    k57Var.S(p27Var2, i5, 1, k57.X(new w47((byte) 7)));
                                    return;
                                case 5:
                                    k57Var.S(p27Var2, i5, 9, k57.X(new w47((byte) 12)));
                                    return;
                                default:
                                    k57Var.S(p27Var2, i5, 7, k57.X(new w47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                tp5 a39 = yu6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new jh6((byte) 23)));
                    return true;
                }
                break;
            case 3043:
                tp5 a40 = yu6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new jh6((byte) 20)));
                    return true;
                }
                break;
            case 3044:
                tp5 a41 = yu6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) oye.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new ns6(this, surface, (byte) 3)));
                    return true;
                }
                break;
            case 3045:
                tp5 a42 = yu6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        q37 q37Var5 = (q37) this.a.get();
                        if (q37Var5 != null && !q37Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final k57 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    k57 k57Var = this.b;
                                    switch (b) {
                                        case 0:
                                            j37 j37Var = k57Var.b;
                                            j37Var.F0();
                                            p27 Q = j37Var.Q(iBinder);
                                            if (Q != null) {
                                                j37Var.l0(Q);
                                                return;
                                            }
                                            return;
                                        default:
                                            j37 j37Var2 = k57Var.b;
                                            p27 Q2 = j37Var2.Q(iBinder);
                                            if (Q2 != null) {
                                                j37Var2.G(Q2);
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
                tp5 a43 = yu6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new g57(this) {
                        public final k57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(p27 p27Var2, int i5) {
                            byte b = r2;
                            k57 k57Var = this.b;
                            switch (b) {
                                case 0:
                                    k57Var.S(p27Var2, i5, 11, k57.X(new w47((byte) 8)));
                                    return;
                                case 1:
                                    k57Var.Q(p27Var2, i5);
                                    return;
                                case 2:
                                    k57Var.S(p27Var2, i5, 3, k57.X(new w47((byte) 13)));
                                    return;
                                case 3:
                                    k57Var.S(p27Var2, i5, 12, k57.X(new w47((byte) 11)));
                                    return;
                                case 4:
                                    k57Var.S(p27Var2, i5, 1, k57.X(new w47((byte) 7)));
                                    return;
                                case 5:
                                    k57Var.S(p27Var2, i5, 9, k57.X(new w47((byte) 12)));
                                    return;
                                default:
                                    k57Var.S(p27Var2, i5, 7, k57.X(new w47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                tp5 a44 = yu6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new g57(this) {
                        public final k57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(p27 p27Var2, int i5) {
                            byte b = r2;
                            k57 k57Var = this.b;
                            switch (b) {
                                case 0:
                                    k57Var.S(p27Var2, i5, 11, k57.X(new w47((byte) 8)));
                                    return;
                                case 1:
                                    k57Var.Q(p27Var2, i5);
                                    return;
                                case 2:
                                    k57Var.S(p27Var2, i5, 3, k57.X(new w47((byte) 13)));
                                    return;
                                case 3:
                                    k57Var.S(p27Var2, i5, 12, k57.X(new w47((byte) 11)));
                                    return;
                                case 4:
                                    k57Var.S(p27Var2, i5, 1, k57.X(new w47((byte) 7)));
                                    return;
                                case 5:
                                    k57Var.S(p27Var2, i5, 9, k57.X(new w47((byte) 12)));
                                    return;
                                default:
                                    k57Var.S(p27Var2, i5, 7, k57.X(new w47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                tp5 a45 = yu6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle8 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle8 != null) {
                    try {
                        b(a45, readInt55, 29, X(new ns6(this, oac.b(bundle8), (byte) 2)));
                        break;
                    } catch (RuntimeException e4) {
                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                tp5 a46 = yu6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle9 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle9 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        ood.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new z47(new jh6(readString, za9.a(bundle9)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            ood.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                tp5 a47 = yu6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle10 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle10 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new z47(new w47(za9.a(bundle10), (byte) 14), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                tp5 a48 = yu6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new um0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                tp5 a49 = yu6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new te(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                tp5 a50 = yu6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new te(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                tp5 a51 = yu6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z4 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new uv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((po8) obj).G(readInt66, z4);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                tp5 a52 = yu6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle11 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle11 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new z47(new ns6(new h57() {
                        @Override
                        public final Object n(q37 q37Var42, p27 p27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle62 = bundle11;
                            switch (b) {
                                case 0:
                                    try {
                                        return q37Var42.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle62)));
                                    } catch (RuntimeException e42) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return rwe.b(e42);
                                    }
                                case 1:
                                    try {
                                        return q37Var42.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle62)));
                                    } catch (RuntimeException e52) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return rwe.b(e52);
                                    }
                                case 2:
                                    try {
                                        return q37Var42.k(p27Var2, cu5.u(yy6.a(p27Var2.c, bundle62)));
                                    } catch (RuntimeException e62) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return rwe.b(e62);
                                    }
                                default:
                                    try {
                                        gz6 b2 = gz6.b(p27Var2.c, bundle62);
                                        q37Var42.t();
                                        q37Var42.t.j0(b2);
                                        return rwe.c(new gia(0));
                                    } catch (RuntimeException e7) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return rwe.b(e7);
                                    }
                            }
                        }
                    }, new s47(this, readInt68, (byte) 2), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                tp5 a53 = yu6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new z47(new ns6(new h57() {
                        @Override
                        public final Object n(q37 q37Var42, p27 p27Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        cu5 a292 = o41.a(iBinder);
                                        zt5 p = cu5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle72 = (Bundle) a292.get(i6);
                                            bundle72.getClass();
                                            p.c(yy6.a(p27Var2.c, bundle72));
                                            i6++;
                                        }
                                        return q37Var42.k(p27Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return rwe.b(e42);
                                    }
                                case 1:
                                    try {
                                        cu5 a302 = o41.a(iBinder);
                                        zt5 p2 = cu5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle82 = (Bundle) a302.get(i6);
                                            bundle82.getClass();
                                            p2.c(yy6.a(p27Var2.c, bundle82));
                                            i6++;
                                        }
                                        return q37Var42.k(p27Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return rwe.b(e52);
                                    }
                                default:
                                    try {
                                        cu5 a312 = o41.a(iBinder);
                                        zt5 p3 = cu5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle92 = (Bundle) a312.get(i6);
                                            bundle92.getClass();
                                            p3.c(yy6.a(p27Var2.c, bundle92));
                                            i6++;
                                        }
                                        return q37Var42.k(p27Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return rwe.b(e62);
                                    }
                            }
                        }
                    }, new p47(this, readInt70, readInt71), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                tp5 a54 = yu6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle12 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                boolean z5 = parcel.readInt() != 0;
                if (a54 != null && bundle12 != null) {
                    try {
                        b(a54, readInt72, 35, X(new c61((byte) 10, y00.a(bundle12), z5)));
                        break;
                    } catch (RuntimeException e7) {
                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                tp5 a55 = yu6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new jh6((byte) 19)));
                    return true;
                }
                break;
            case 3059:
                tp5 a56 = yu6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new w47((byte) 0)));
                    return true;
                }
                break;
            case 3060:
                tp5 a57 = yu6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                P(a57, readInt75, (Bundle) oye.a(parcel, creator2), (Bundle) oye.a(parcel, creator2), parcel.readInt() != 0);
                return true;
            case 3061:
                tp5 a58 = yu6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) oye.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new n01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                tp5 a59 = yu6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new p47(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                az6 az6Var = null;
                switch (i) {
                    case 4001:
                        tp5 a60 = yu6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle13 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle13 != null) {
                                try {
                                    az6Var = az6.a(bundle13);
                                } catch (RuntimeException e8) {
                                    ood.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new z47(new w47(az6Var, (byte) 1), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        tp5 a61 = yu6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                ood.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new z47(new jh6(readString2, (byte) 24), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        tp5 a62 = yu6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle14 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                ood.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                ood.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                ood.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle14 != null) {
                                    try {
                                        az6Var = az6.a(bundle14);
                                    } catch (RuntimeException e9) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new z47(new jh6(readString3, readInt85, readInt86, az6Var, (byte) 18), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        tp5 a63 = yu6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle15 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                ood.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle15 != null) {
                                    try {
                                        az6Var = az6.a(bundle15);
                                    } catch (RuntimeException e10) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new z47(new w47(readString4, az6Var, (byte) 6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        tp5 a64 = yu6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle16 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                ood.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                ood.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                ood.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle16 != null) {
                                    try {
                                        az6Var = az6.a(bundle16);
                                    } catch (RuntimeException e11) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new z47(new jh6(readString5, readInt89, readInt90, az6Var, (byte) 29), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        tp5 a65 = yu6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle17 = (Bundle) oye.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                ood.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        az6Var = az6.a(bundle17);
                                    } catch (RuntimeException e12) {
                                        ood.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new z47(new w47(readString6, az6Var, (byte) 4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        tp5 a66 = yu6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                ood.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new z47(new jh6(readString7, (byte) 17), (byte) 0));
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

package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
public final class qgc implements h7a, ar3, tob, pb4, ri9, zod, OnCompleteListener, vyd, qkd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public qgc(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new s68();
                this.c = new mad();
                return;
            case 6:
            default:
                this.b = new lva(0);
                this.c = new to6();
                return;
            case 7:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    private final void n(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qgc.n(java.lang.Object, java.lang.Object):void");
    }

    public final void A(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new bp(status));
            }
        }
    }

    public final void B(vwe vweVar) {
        try {
            J(vweVar, (b1f) this.b);
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(vwe vweVar, int i, long j) {
        try {
            q0f q0fVar = (q0f) ((b1f) this.b).g();
            q0fVar.b();
            b1f.p((b1f) q0fVar.b, i);
            b1f b1fVar = (b1f) q0fVar.a();
            this.b = b1fVar;
            if (j != 0) {
                q0f q0fVar2 = (q0f) b1fVar.g();
                q0fVar2.b();
                b1f.r((b1f) q0fVar2.b, j);
                b1fVar = (b1f) q0fVar2.a();
            }
            J(vweVar, b1fVar);
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(vwe vweVar, long j, boolean z) {
        try {
            jwe jweVar = (jwe) vweVar.g();
            v2f v2fVar = (v2f) vweVar.o().g();
            v2fVar.b();
            v3f.n((v3f) v2fVar.b, z);
            jweVar.b();
            vwe.r((vwe) jweVar.b, (v3f) v2fVar.a());
            vwe vweVar2 = (vwe) jweVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            b1f b1fVar = (b1f) this.b;
            if (i != 0) {
                q0f q0fVar = (q0f) b1fVar.g();
                q0fVar.b();
                b1f.r((b1f) q0fVar.b, j);
                b1fVar = (b1f) q0fVar.a();
            }
            J(vweVar2, b1fVar);
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void E(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qgc.E(float, int):void");
    }

    public final void F(vwe vweVar, int i, long j, boolean z) {
        try {
            q0f q0fVar = (q0f) ((b1f) this.b).g();
            q0fVar.b();
            b1f.p((b1f) q0fVar.b, i);
            this.b = (b1f) q0fVar.a();
            jwe jweVar = (jwe) vweVar.g();
            v2f v2fVar = (v2f) vweVar.o().g();
            v2fVar.b();
            v3f.n((v3f) v2fVar.b, z);
            jweVar.b();
            vwe.r((vwe) jweVar.b, (v3f) v2fVar.a());
            vwe vweVar2 = (vwe) jweVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            b1f b1fVar = (b1f) this.b;
            if (i2 != 0) {
                q0f q0fVar2 = (q0f) b1fVar.g();
                q0fVar2.b();
                b1f.r((b1f) q0fVar2.b, j);
                b1fVar = (b1f) q0fVar2.a();
            }
            J(vweVar2, b1fVar);
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(lze lzeVar) {
        try {
            b4f t = j4f.t();
            t.c((b1f) this.b);
            t.b();
            j4f.p((j4f) t.b, lzeVar);
            ((w41) this.c).r((j4f) t.a());
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(p5f p5fVar) {
        try {
            b4f t = j4f.t();
            t.c((b1f) this.b);
            t.b();
            j4f.r((j4f) t.b, p5fVar);
            ((w41) this.c).r((j4f) t.a());
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(e6f e6fVar) {
        if (e6fVar == null) {
            return;
        }
        try {
            b4f t = j4f.t();
            t.c((b1f) this.b);
            t.b();
            j4f.s((j4f) t.b, e6fVar);
            ((w41) this.c).r((j4f) t.a());
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(vwe vweVar, b1f b1fVar) {
        if (vweVar == null) {
            return;
        }
        try {
            b4f t = j4f.t();
            t.c(b1fVar);
            t.b();
            j4f.n((j4f) t.b, vweVar);
            ((w41) this.c).r((j4f) t.a());
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(vxe vxeVar, b1f b1fVar) {
        try {
            b4f t = j4f.t();
            t.c(b1fVar);
            t.b();
            j4f.o((j4f) t.b, vxeVar);
            ((w41) this.c).r((j4f) t.a());
        } catch (Throwable th) {
            owd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void a(String str, String str2) {
        String str3;
        fyc fycVar = (fyc) this.c;
        br3 br3Var = (br3) this.b;
        if (br3Var != null && br3Var == fycVar.H) {
            if (!str.isEmpty()) {
                fycVar.y(br3Var, str);
            }
            if (str2 != null) {
                str3 = " error=".concat(str2);
            } else {
                str3 = "";
            }
            bg4.b("VoiceLive: field: sent voice's last words in".concat(str3));
            fycVar.i(false);
        } else if (!fycVar.N) {
            if (br3Var == fycVar.f) {
                fycVar.a(str, str2);
            }
        } else if (br3Var == fycVar.Y) {
            fycVar.Y = null;
            if (!str.isEmpty()) {
                fycVar.y(br3Var, str);
            }
            fycVar.f();
            bg4.b("VoiceLive: field: final words in (" + fycVar.P.size() + " words)");
            fycVar.r();
        } else if (br3Var != fycVar.f) {
        } else {
            bg4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                fycVar.y(br3Var, str);
            }
            fycVar.f = null;
            if (bef.a == fycVar) {
                bef.a = null;
            }
            fycVar.d = null;
            fycVar.e = null;
            fycVar.f();
            fycVar.r();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 9:
                pid pidVar = new pid((pe4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                gid gidVar = (gid) ((fjd) obj).k();
                Parcel c = gidVar.c();
                uhd.c(c, pidVar);
                uhd.b(c, (fp) this.c);
                gidVar.d(c, 1);
                return;
            case 12:
                n(obj, obj2);
                return;
            default:
                sud sudVar = (sud) this.b;
                String str = (String) this.c;
                bxf bxfVar = (bxf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (sudVar.G == 2) {
                    z = true;
                }
                j7f.j("Not connected to device", z);
                qmd qmdVar = (qmd) bxfVar.k();
                Parcel R = qmdVar.R();
                R.writeString(str);
                qmdVar.W(R, 5);
                synchronized (sudVar.t) {
                    if (sudVar.q != null) {
                        taskCompletionSource.setException(z1e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        sudVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(s68 s68Var) {
        rgc rgcVar = (rgc) this.c;
        SparseArray sparseArray = rgcVar.h;
        nf1 nf1Var = (nf1) this.b;
        if (s68Var.A() == 0 && (s68Var.A() & 128) != 0) {
            s68Var.O(6);
            int a = s68Var.a() / 4;
            for (int i = 0; i < a; i++) {
                s68Var.k(0, 4, nf1Var.b);
                nf1Var.l(0);
                int f = nf1Var.f(16);
                nf1Var.n(3);
                if (f == 0) {
                    nf1Var.n(13);
                } else {
                    int f2 = nf1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new i7a(new jcc(rgcVar, f2)));
                        rgcVar.n++;
                    }
                }
            }
            if (rgcVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        br3 br3Var = (br3) this.b;
        fyc fycVar = (fyc) this.c;
        if (br3Var == fycVar.f) {
            String[] g = zp3.g(strArr, fArr, i);
            fycVar.M = g;
            iyc iycVar = fycVar.h;
            if (iycVar != null) {
                iycVar.setDetected(g);
            }
            vxc vxcVar = fycVar.O;
            if (vxcVar != null) {
                vxcVar.setDetected(fycVar.M);
            }
        }
    }

    @Override
    public final void e(float f) {
        br3 br3Var = (br3) this.b;
        fyc fycVar = (fyc) this.c;
        if (br3Var == fycVar.f) {
            fycVar.e(f);
        }
    }

    @Override
    public final void f(Bitmap bitmap) {
        eza ezaVar = (eza) this.b;
        ezaVar.b = bitmap;
        skf skfVar = (skf) this.c;
        skfVar.l = ezaVar;
        skfVar.b();
    }

    @Override
    public final void g(String str, long j, int i, kod kodVar, long j2, long j3) {
        ((sod) this.c).g = null;
        zod zodVar = (zod) this.b;
        if (zodVar != null) {
            zodVar.g(str, j, i, kodVar, j2, j3);
        }
    }

    @Override
    public final void h(String str) {
        ((fyc) this.c).q((br3) this.b, str, -1);
    }

    @Override
    public final void i(String str, long j, long j2, long j3) {
        zod zodVar = (zod) this.b;
        if (zodVar != null) {
            zodVar.i(str, j, j2, j3);
        }
    }

    @Override
    public final job j(int i, int i2, byte[] bArr) {
        return ps9.c(this, bArr, i2);
    }

    @Override
    public final void k(int i, String str) {
        ((fyc) this.c).q((br3) this.b, str, i);
    }

    @Override
    public final void l(String str) {
        br3 br3Var = (br3) this.b;
        fyc fycVar = (fyc) this.c;
        if (br3Var == fycVar.f) {
            fycVar.l(str);
        }
    }

    @Override
    public final void m(byte[] r19, int r20, int r21, defpackage.sob r22, defpackage.ew2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qgc.m(byte[], int, int, sob, ew2):void");
    }

    public final void o(eh9 eh9Var, o99 o99Var) {
        pt ptVar = (pt) this.b;
        vrc vrcVar = (vrc) ptVar.get(eh9Var);
        if (vrcVar == null) {
            vrcVar = vrc.a();
            ptVar.put(eh9Var, vrcVar);
        }
        vrcVar.c = o99Var;
        vrcVar.a |= 8;
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        ze1 ze1Var;
        boolean z3;
        String str;
        isd isdVar = (isd) this.b;
        ze1 ze1Var2 = (ze1) this.c;
        o27 o27Var = isdVar.b;
        bl6 bl6Var = isd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            if (bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED")) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (true != z3) {
                str = "not existed";
            } else {
                str = "existed";
            }
            bl6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(bl6Var.a, bl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
                if (!z && ze1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (o27Var == null && (ze1Var = isdVar.c) != null) {
                    boolean z4 = ze1Var.w;
                    boolean z5 = ze1Var.s;
                    p27 p27Var = new p27();
                    if (Build.VERSION.SDK_INT >= 30) {
                        p27Var.b = z2;
                        p27Var.d = z4;
                        p27Var.c = z5;
                    }
                    o27.i(new q27(p27Var));
                    Log.i(bl6Var.a, bl6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(isdVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        qtd qtdVar = isdVar.e;
                        j7f.h(qtdVar);
                        prd prdVar = new prd(qtdVar);
                        o27.b();
                        o27.c().f = prdVar;
                        ykf.a(ahf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(bl6Var.a, bl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (o27Var == null) {
        }
    }

    @Override
    public final int p() {
        return 1;
    }

    public final void q(kc3 kc3Var) {
        synchronized (kc3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new eqc(this, kc3Var, (byte) 1));
        }
    }

    public final boolean r() {
        i1d i1dVar = (i1d) this.c;
        if (i1dVar.R0 <= 0.0f && !i1dVar.v0()) {
            return false;
        }
        return true;
    }

    public final o99 s(eh9 eh9Var, int i) {
        vrc vrcVar;
        o99 o99Var;
        pt ptVar = (pt) this.b;
        int d = ptVar.d(eh9Var);
        if (d >= 0 && (vrcVar = (vrc) ptVar.i(d)) != null) {
            int i2 = vrcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                vrcVar.a = i3;
                if (i == 4) {
                    o99Var = vrcVar.b;
                } else if (i == 8) {
                    o99Var = vrcVar.c;
                } else {
                    gi6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ptVar.g(d);
                    vrcVar.a = 0;
                    vrcVar.b = null;
                    vrcVar.c = null;
                    vrc.d.q0(vrcVar);
                }
                return o99Var;
            }
        }
        return null;
    }

    public final void t(eh9 eh9Var) {
        vrc vrcVar = (vrc) ((pt) this.b).get(eh9Var);
        if (vrcVar == null) {
            return;
        }
        vrcVar.a &= -2;
    }

    @Override
    public final Object then(Task task) {
        sy9 sy9Var = (sy9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return sy9Var.d(bundle).onSuccessTask(mr3.d, xld.a);
        }
        return task;
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        vdd vddVar = (vdd) this.c;
        vddVar.c.a(f);
        vddVar.d.a(f);
        vddVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void v(eh9 eh9Var) {
        pt ptVar = (pt) this.b;
        to6 to6Var = (to6) this.c;
        int m = to6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (eh9Var == to6Var.n(m)) {
                Object[] objArr = to6Var.c;
                Object obj = objArr[m];
                Object obj2 = kqd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    to6Var.a = true;
                }
            } else {
                m--;
            }
        }
        vrc vrcVar = (vrc) ptVar.get(eh9Var);
        if (vrcVar != null) {
            ptVar.remove(eh9Var);
            vrcVar.a = 0;
            vrcVar.b = null;
            vrcVar.c = null;
            vrc.d.q0(vrcVar);
        }
    }

    public final void w(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ifb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void x(qqc qqcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new hlc(this, qqcVar, (byte) 15));
        }
    }

    public final int y(Context context, y55 y55Var) {
        j7f.h(context);
        j7f.h(y55Var);
        int i = 0;
        if (!y55Var.v()) {
            return 0;
        }
        int i2 = y55Var.i();
        int z = z(i2);
        if (z != -1) {
            return z;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 < sparseIntArray.size()) {
                    int keyAt = sparseIntArray.keyAt(i3);
                    if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                        break;
                    }
                    i3++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                i = ((e65) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int z(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override
    public final void reset() {
    }

    public qgc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void c(c3c c3cVar, db4 db4Var, tgc tgcVar) {
    }

    public qgc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qgc(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new c65(context, pe4.o, new nub("mlkit:vision"), b65.c);
    }

    public qgc(Context context, b1f b1fVar) {
        this.a = (byte) 15;
        w41 w41Var = new w41((byte) 12);
        try {
            pfc.b(context);
            w41Var.c = pfc.a().c(c71.e).a("PLAY_BILLING_LIBRARY", new n64("proto"), new Object());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = b1fVar;
    }

    public qgc(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new z2e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public qgc(zxd zxdVar) {
        this.a = (byte) 20;
        this.c = new Object();
        this.b = zxdVar;
        yhf.M3();
    }

    public qgc(e65 e65Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        j7f.h(e65Var);
        this.c = e65Var;
    }

    public qgc(byte b, boolean z) {
        this.a = b;
    }

    public qgc(Handler handler, fqc fqcVar) {
        this.a = (byte) 1;
        if (fqcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = fqcVar;
    }

    public qgc(fyc fycVar) {
        this.a = (byte) 3;
        this.c = fycVar;
    }

    public qgc(rgc rgcVar) {
        this.a = (byte) 0;
        this.c = rgcVar;
        this.b = new nf1(4, new byte[4]);
    }
}

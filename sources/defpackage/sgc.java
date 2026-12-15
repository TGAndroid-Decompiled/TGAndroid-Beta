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
public final class sgc implements i7a, br3, wob, qb4, si9, bpd, OnCompleteListener, xyd, skd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public sgc(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new t68();
                this.c = new oad();
                return;
            case 6:
            default:
                this.b = new mva(0);
                this.c = new uo6();
                return;
            case 7:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    private final void n(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sgc.n(java.lang.Object, java.lang.Object):void");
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

    public final void B(xwe xweVar) {
        try {
            J(xweVar, (d1f) this.b);
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(xwe xweVar, int i, long j) {
        try {
            s0f s0fVar = (s0f) ((d1f) this.b).g();
            s0fVar.b();
            d1f.p((d1f) s0fVar.b, i);
            d1f d1fVar = (d1f) s0fVar.a();
            this.b = d1fVar;
            if (j != 0) {
                s0f s0fVar2 = (s0f) d1fVar.g();
                s0fVar2.b();
                d1f.r((d1f) s0fVar2.b, j);
                d1fVar = (d1f) s0fVar2.a();
            }
            J(xweVar, d1fVar);
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(xwe xweVar, long j, boolean z) {
        try {
            lwe lweVar = (lwe) xweVar.g();
            x2f x2fVar = (x2f) xweVar.o().g();
            x2fVar.b();
            x3f.n((x3f) x2fVar.b, z);
            lweVar.b();
            xwe.r((xwe) lweVar.b, (x3f) x2fVar.a());
            xwe xweVar2 = (xwe) lweVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            d1f d1fVar = (d1f) this.b;
            if (i != 0) {
                s0f s0fVar = (s0f) d1fVar.g();
                s0fVar.b();
                d1f.r((d1f) s0fVar.b, j);
                d1fVar = (d1f) s0fVar.a();
            }
            J(xweVar2, d1fVar);
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void E(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sgc.E(float, int):void");
    }

    public final void F(xwe xweVar, int i, long j, boolean z) {
        try {
            s0f s0fVar = (s0f) ((d1f) this.b).g();
            s0fVar.b();
            d1f.p((d1f) s0fVar.b, i);
            this.b = (d1f) s0fVar.a();
            lwe lweVar = (lwe) xweVar.g();
            x2f x2fVar = (x2f) xweVar.o().g();
            x2fVar.b();
            x3f.n((x3f) x2fVar.b, z);
            lweVar.b();
            xwe.r((xwe) lweVar.b, (x3f) x2fVar.a());
            xwe xweVar2 = (xwe) lweVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            d1f d1fVar = (d1f) this.b;
            if (i2 != 0) {
                s0f s0fVar2 = (s0f) d1fVar.g();
                s0fVar2.b();
                d1f.r((d1f) s0fVar2.b, j);
                d1fVar = (d1f) s0fVar2.a();
            }
            J(xweVar2, d1fVar);
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(nze nzeVar) {
        try {
            d4f t = l4f.t();
            t.c((d1f) this.b);
            t.b();
            l4f.p((l4f) t.b, nzeVar);
            ((w41) this.c).r((l4f) t.a());
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(r5f r5fVar) {
        try {
            d4f t = l4f.t();
            t.c((d1f) this.b);
            t.b();
            l4f.r((l4f) t.b, r5fVar);
            ((w41) this.c).r((l4f) t.a());
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(g6f g6fVar) {
        if (g6fVar == null) {
            return;
        }
        try {
            d4f t = l4f.t();
            t.c((d1f) this.b);
            t.b();
            l4f.s((l4f) t.b, g6fVar);
            ((w41) this.c).r((l4f) t.a());
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(xwe xweVar, d1f d1fVar) {
        if (xweVar == null) {
            return;
        }
        try {
            d4f t = l4f.t();
            t.c(d1fVar);
            t.b();
            l4f.n((l4f) t.b, xweVar);
            ((w41) this.c).r((l4f) t.a());
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(xxe xxeVar, d1f d1fVar) {
        try {
            d4f t = l4f.t();
            t.c(d1fVar);
            t.b();
            l4f.o((l4f) t.b, xxeVar);
            ((w41) this.c).r((l4f) t.a());
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void a(String str, String str2) {
        String str3;
        hyc hycVar = (hyc) this.c;
        cr3 cr3Var = (cr3) this.b;
        if (cr3Var != null && cr3Var == hycVar.H) {
            if (!str.isEmpty()) {
                hycVar.y(cr3Var, str);
            }
            if (str2 != null) {
                str3 = " error=".concat(str2);
            } else {
                str3 = "";
            }
            cg4.b("VoiceLive: field: sent voice's last words in".concat(str3));
            hycVar.i(false);
        } else if (!hycVar.N) {
            if (cr3Var == hycVar.f) {
                hycVar.a(str, str2);
            }
        } else if (cr3Var == hycVar.Y) {
            hycVar.Y = null;
            if (!str.isEmpty()) {
                hycVar.y(cr3Var, str);
            }
            hycVar.f();
            cg4.b("VoiceLive: field: final words in (" + hycVar.P.size() + " words)");
            hycVar.r();
        } else if (cr3Var != hycVar.f) {
        } else {
            cg4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                hycVar.y(cr3Var, str);
            }
            hycVar.f = null;
            if (def.a == hycVar) {
                def.a = null;
            }
            hycVar.d = null;
            hycVar.e = null;
            hycVar.f();
            hycVar.r();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 9:
                rid ridVar = new rid((qe4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                iid iidVar = (iid) ((hjd) obj).k();
                Parcel c = iidVar.c();
                whd.c(c, ridVar);
                whd.b(c, (fp) this.c);
                iidVar.d(c, 1);
                return;
            case 12:
                n(obj, obj2);
                return;
            default:
                uud uudVar = (uud) this.b;
                String str = (String) this.c;
                dxf dxfVar = (dxf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (uudVar.G == 2) {
                    z = true;
                }
                l7f.j("Not connected to device", z);
                smd smdVar = (smd) dxfVar.k();
                Parcel R = smdVar.R();
                R.writeString(str);
                smdVar.W(R, 5);
                synchronized (uudVar.t) {
                    if (uudVar.q != null) {
                        taskCompletionSource.setException(b2e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        uudVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(t68 t68Var) {
        tgc tgcVar = (tgc) this.c;
        SparseArray sparseArray = tgcVar.h;
        nf1 nf1Var = (nf1) this.b;
        if (t68Var.A() == 0 && (t68Var.A() & 128) != 0) {
            t68Var.O(6);
            int a = t68Var.a() / 4;
            for (int i = 0; i < a; i++) {
                t68Var.k(0, 4, nf1Var.b);
                nf1Var.l(0);
                int f = nf1Var.f(16);
                nf1Var.n(3);
                if (f == 0) {
                    nf1Var.n(13);
                } else {
                    int f2 = nf1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new j7a(new lcc(tgcVar, f2)));
                        tgcVar.n++;
                    }
                }
            }
            if (tgcVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        cr3 cr3Var = (cr3) this.b;
        hyc hycVar = (hyc) this.c;
        if (cr3Var == hycVar.f) {
            String[] g = zp3.g(strArr, fArr, i);
            hycVar.M = g;
            kyc kycVar = hycVar.h;
            if (kycVar != null) {
                kycVar.setDetected(g);
            }
            yxc yxcVar = hycVar.O;
            if (yxcVar != null) {
                yxcVar.setDetected(hycVar.M);
            }
        }
    }

    @Override
    public final void e(float f) {
        cr3 cr3Var = (cr3) this.b;
        hyc hycVar = (hyc) this.c;
        if (cr3Var == hycVar.f) {
            hycVar.e(f);
        }
    }

    @Override
    public final void f(Bitmap bitmap) {
        fza fzaVar = (fza) this.b;
        fzaVar.b = bitmap;
        ukf ukfVar = (ukf) this.c;
        ukfVar.l = fzaVar;
        ukfVar.b();
    }

    @Override
    public final void g(String str, long j, int i, mod modVar, long j2, long j3) {
        ((uod) this.c).g = null;
        bpd bpdVar = (bpd) this.b;
        if (bpdVar != null) {
            bpdVar.g(str, j, i, modVar, j2, j3);
        }
    }

    @Override
    public final void h(String str) {
        ((hyc) this.c).q((cr3) this.b, str, -1);
    }

    @Override
    public final void i(String str, long j, long j2, long j3) {
        bpd bpdVar = (bpd) this.b;
        if (bpdVar != null) {
            bpdVar.i(str, j, j2, j3);
        }
    }

    @Override
    public final mob j(int i, int i2, byte[] bArr) {
        return qs9.c(this, bArr, i2);
    }

    @Override
    public final void k(int i, String str) {
        ((hyc) this.c).q((cr3) this.b, str, i);
    }

    @Override
    public final void l(String str) {
        cr3 cr3Var = (cr3) this.b;
        hyc hycVar = (hyc) this.c;
        if (cr3Var == hycVar.f) {
            hycVar.l(str);
        }
    }

    @Override
    public final void m(byte[] r19, int r20, int r21, defpackage.vob r22, defpackage.ew2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sgc.m(byte[], int, int, vob, ew2):void");
    }

    public final void o(fh9 fh9Var, p99 p99Var) {
        pt ptVar = (pt) this.b;
        xrc xrcVar = (xrc) ptVar.get(fh9Var);
        if (xrcVar == null) {
            xrcVar = xrc.a();
            ptVar.put(fh9Var, xrcVar);
        }
        xrcVar.c = p99Var;
        xrcVar.a |= 8;
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        ze1 ze1Var;
        boolean z3;
        String str;
        ksd ksdVar = (ksd) this.b;
        ze1 ze1Var2 = (ze1) this.c;
        p27 p27Var = ksdVar.b;
        cl6 cl6Var = ksd.i;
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
            cl6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(cl6Var.a, cl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
                if (!z && ze1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (p27Var == null && (ze1Var = ksdVar.c) != null) {
                    boolean z4 = ze1Var.w;
                    boolean z5 = ze1Var.s;
                    q27 q27Var = new q27();
                    if (Build.VERSION.SDK_INT >= 30) {
                        q27Var.b = z2;
                        q27Var.d = z4;
                        q27Var.c = z5;
                    }
                    p27.i(new r27(q27Var));
                    Log.i(cl6Var.a, cl6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(ksdVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        std stdVar = ksdVar.e;
                        l7f.h(stdVar);
                        rrd rrdVar = new rrd(stdVar);
                        p27.b();
                        p27.c().f = rrdVar;
                        alf.a(chf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(cl6Var.a, cl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (p27Var == null) {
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
            handler.post(new gqc(this, kc3Var, (byte) 1));
        }
    }

    public final boolean r() {
        k1d k1dVar = (k1d) this.c;
        if (k1dVar.R0 <= 0.0f && !k1dVar.v0()) {
            return false;
        }
        return true;
    }

    public final p99 s(fh9 fh9Var, int i) {
        xrc xrcVar;
        p99 p99Var;
        pt ptVar = (pt) this.b;
        int d = ptVar.d(fh9Var);
        if (d >= 0 && (xrcVar = (xrc) ptVar.i(d)) != null) {
            int i2 = xrcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                xrcVar.a = i3;
                if (i == 4) {
                    p99Var = xrcVar.b;
                } else if (i == 8) {
                    p99Var = xrcVar.c;
                } else {
                    hi6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ptVar.g(d);
                    xrcVar.a = 0;
                    xrcVar.b = null;
                    xrcVar.c = null;
                    xrc.d.q0(xrcVar);
                }
                return p99Var;
            }
        }
        return null;
    }

    public final void t(fh9 fh9Var) {
        xrc xrcVar = (xrc) ((pt) this.b).get(fh9Var);
        if (xrcVar == null) {
            return;
        }
        xrcVar.a &= -2;
    }

    @Override
    public final Object then(Task task) {
        ty9 ty9Var = (ty9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return ty9Var.d(bundle).onSuccessTask(nr3.d, zld.a);
        }
        return task;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        xdd xddVar = (xdd) this.c;
        xddVar.c.a(f);
        xddVar.d.a(f);
        xddVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void v(fh9 fh9Var) {
        pt ptVar = (pt) this.b;
        uo6 uo6Var = (uo6) this.c;
        int m = uo6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (fh9Var == uo6Var.n(m)) {
                Object[] objArr = uo6Var.c;
                Object obj = objArr[m];
                Object obj2 = mqd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    uo6Var.a = true;
                }
            } else {
                m--;
            }
        }
        xrc xrcVar = (xrc) ptVar.get(fh9Var);
        if (xrcVar != null) {
            ptVar.remove(fh9Var);
            xrcVar.a = 0;
            xrcVar.b = null;
            xrcVar.c = null;
            xrc.d.q0(xrcVar);
        }
    }

    public final void w(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new jfb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void x(sqc sqcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new flc(this, sqcVar, (byte) 16));
        }
    }

    public final int y(Context context, z55 z55Var) {
        l7f.h(context);
        l7f.h(z55Var);
        int i = 0;
        if (!z55Var.v()) {
            return 0;
        }
        int i2 = z55Var.i();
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
                i = ((f65) this.c).c(context, i2);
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

    public sgc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public sgc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void c(e3c e3cVar, eb4 eb4Var, vgc vgcVar) {
    }

    public sgc(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new d65(context, qe4.o, new pub("mlkit:vision"), c65.c);
    }

    public sgc(Context context, d1f d1fVar) {
        this.a = (byte) 15;
        w41 w41Var = new w41((byte) 12);
        try {
            rfc.b(context);
            w41Var.c = rfc.a().c(c71.e).a("PLAY_BILLING_LIBRARY", new o64("proto"), new Object());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = d1fVar;
    }

    public sgc(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new b3e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public sgc(byd bydVar) {
        this.a = (byte) 20;
        this.c = new Object();
        this.b = bydVar;
        aif.M3();
    }

    public sgc(f65 f65Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        l7f.h(f65Var);
        this.c = f65Var;
    }

    public sgc(byte b, boolean z) {
        this.a = b;
    }

    public sgc(Handler handler, hqc hqcVar) {
        this.a = (byte) 1;
        if (hqcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = hqcVar;
    }

    public sgc(hyc hycVar) {
        this.a = (byte) 3;
        this.c = hycVar;
    }

    public sgc(tgc tgcVar) {
        this.a = (byte) 0;
        this.c = tgcVar;
        this.b = new nf1(4, new byte[4]);
    }
}

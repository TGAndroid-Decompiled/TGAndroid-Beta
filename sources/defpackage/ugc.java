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
public final class ugc implements k7a, br3, yob, qb4, ui9, dpd, OnCompleteListener, zyd, ukd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public ugc(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new v68();
                this.c = new qad();
                return;
            case 6:
            default:
                this.b = new ova(0);
                this.c = new wo6();
                return;
            case 7:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    private final void n(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugc.n(java.lang.Object, java.lang.Object):void");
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

    public final void B(zwe zweVar) {
        try {
            J(zweVar, (f1f) this.b);
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(zwe zweVar, int i, long j) {
        try {
            u0f u0fVar = (u0f) ((f1f) this.b).g();
            u0fVar.b();
            f1f.p((f1f) u0fVar.b, i);
            f1f f1fVar = (f1f) u0fVar.a();
            this.b = f1fVar;
            if (j != 0) {
                u0f u0fVar2 = (u0f) f1fVar.g();
                u0fVar2.b();
                f1f.r((f1f) u0fVar2.b, j);
                f1fVar = (f1f) u0fVar2.a();
            }
            J(zweVar, f1fVar);
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(zwe zweVar, long j, boolean z) {
        try {
            nwe nweVar = (nwe) zweVar.g();
            z2f z2fVar = (z2f) zweVar.o().g();
            z2fVar.b();
            z3f.n((z3f) z2fVar.b, z);
            nweVar.b();
            zwe.r((zwe) nweVar.b, (z3f) z2fVar.a());
            zwe zweVar2 = (zwe) nweVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            f1f f1fVar = (f1f) this.b;
            if (i != 0) {
                u0f u0fVar = (u0f) f1fVar.g();
                u0fVar.b();
                f1f.r((f1f) u0fVar.b, j);
                f1fVar = (f1f) u0fVar.a();
            }
            J(zweVar2, f1fVar);
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void E(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugc.E(float, int):void");
    }

    public final void F(zwe zweVar, int i, long j, boolean z) {
        try {
            u0f u0fVar = (u0f) ((f1f) this.b).g();
            u0fVar.b();
            f1f.p((f1f) u0fVar.b, i);
            this.b = (f1f) u0fVar.a();
            nwe nweVar = (nwe) zweVar.g();
            z2f z2fVar = (z2f) zweVar.o().g();
            z2fVar.b();
            z3f.n((z3f) z2fVar.b, z);
            nweVar.b();
            zwe.r((zwe) nweVar.b, (z3f) z2fVar.a());
            zwe zweVar2 = (zwe) nweVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            f1f f1fVar = (f1f) this.b;
            if (i2 != 0) {
                u0f u0fVar2 = (u0f) f1fVar.g();
                u0fVar2.b();
                f1f.r((f1f) u0fVar2.b, j);
                f1fVar = (f1f) u0fVar2.a();
            }
            J(zweVar2, f1fVar);
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(pze pzeVar) {
        try {
            f4f t = n4f.t();
            t.c((f1f) this.b);
            t.b();
            n4f.p((n4f) t.b, pzeVar);
            ((w41) this.c).r((n4f) t.a());
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(t5f t5fVar) {
        try {
            f4f t = n4f.t();
            t.c((f1f) this.b);
            t.b();
            n4f.r((n4f) t.b, t5fVar);
            ((w41) this.c).r((n4f) t.a());
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(i6f i6fVar) {
        if (i6fVar == null) {
            return;
        }
        try {
            f4f t = n4f.t();
            t.c((f1f) this.b);
            t.b();
            n4f.s((n4f) t.b, i6fVar);
            ((w41) this.c).r((n4f) t.a());
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(zwe zweVar, f1f f1fVar) {
        if (zweVar == null) {
            return;
        }
        try {
            f4f t = n4f.t();
            t.c(f1fVar);
            t.b();
            n4f.n((n4f) t.b, zweVar);
            ((w41) this.c).r((n4f) t.a());
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(zxe zxeVar, f1f f1fVar) {
        try {
            f4f t = n4f.t();
            t.c(f1fVar);
            t.b();
            n4f.o((n4f) t.b, zxeVar);
            ((w41) this.c).r((n4f) t.a());
        } catch (Throwable th) {
            swd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void a(String str, String str2) {
        String str3;
        jyc jycVar = (jyc) this.c;
        cr3 cr3Var = (cr3) this.b;
        if (cr3Var != null && cr3Var == jycVar.H) {
            if (!str.isEmpty()) {
                jycVar.y(cr3Var, str);
            }
            if (str2 != null) {
                str3 = " error=".concat(str2);
            } else {
                str3 = "";
            }
            cg4.b("VoiceLive: field: sent voice's last words in".concat(str3));
            jycVar.i(false);
        } else if (!jycVar.N) {
            if (cr3Var == jycVar.f) {
                jycVar.a(str, str2);
            }
        } else if (cr3Var == jycVar.Y) {
            jycVar.Y = null;
            if (!str.isEmpty()) {
                jycVar.y(cr3Var, str);
            }
            jycVar.f();
            cg4.b("VoiceLive: field: final words in (" + jycVar.P.size() + " words)");
            jycVar.r();
        } else if (cr3Var != jycVar.f) {
        } else {
            cg4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                jycVar.y(cr3Var, str);
            }
            jycVar.f = null;
            if (fef.a == jycVar) {
                fef.a = null;
            }
            jycVar.d = null;
            jycVar.e = null;
            jycVar.f();
            jycVar.r();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 9:
                tid tidVar = new tid((qe4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                kid kidVar = (kid) ((jjd) obj).k();
                Parcel c = kidVar.c();
                yhd.c(c, tidVar);
                yhd.b(c, (fp) this.c);
                kidVar.d(c, 1);
                return;
            case 12:
                n(obj, obj2);
                return;
            default:
                wud wudVar = (wud) this.b;
                String str = (String) this.c;
                fxf fxfVar = (fxf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (wudVar.G == 2) {
                    z = true;
                }
                n7f.j("Not connected to device", z);
                umd umdVar = (umd) fxfVar.k();
                Parcel R = umdVar.R();
                R.writeString(str);
                umdVar.W(R, 5);
                synchronized (wudVar.t) {
                    if (wudVar.q != null) {
                        taskCompletionSource.setException(d2e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        wudVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(v68 v68Var) {
        vgc vgcVar = (vgc) this.c;
        SparseArray sparseArray = vgcVar.h;
        nf1 nf1Var = (nf1) this.b;
        if (v68Var.A() == 0 && (v68Var.A() & 128) != 0) {
            v68Var.O(6);
            int a = v68Var.a() / 4;
            for (int i = 0; i < a; i++) {
                v68Var.k(0, 4, nf1Var.b);
                nf1Var.l(0);
                int f = nf1Var.f(16);
                nf1Var.n(3);
                if (f == 0) {
                    nf1Var.n(13);
                } else {
                    int f2 = nf1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new l7a(new ncc(vgcVar, f2)));
                        vgcVar.n++;
                    }
                }
            }
            if (vgcVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        cr3 cr3Var = (cr3) this.b;
        jyc jycVar = (jyc) this.c;
        if (cr3Var == jycVar.f) {
            String[] g = zp3.g(strArr, fArr, i);
            jycVar.M = g;
            myc mycVar = jycVar.h;
            if (mycVar != null) {
                mycVar.setDetected(g);
            }
            ayc aycVar = jycVar.O;
            if (aycVar != null) {
                aycVar.setDetected(jycVar.M);
            }
        }
    }

    @Override
    public final void e(float f) {
        cr3 cr3Var = (cr3) this.b;
        jyc jycVar = (jyc) this.c;
        if (cr3Var == jycVar.f) {
            jycVar.e(f);
        }
    }

    @Override
    public final void f(Bitmap bitmap) {
        hza hzaVar = (hza) this.b;
        hzaVar.b = bitmap;
        wkf wkfVar = (wkf) this.c;
        wkfVar.l = hzaVar;
        wkfVar.b();
    }

    @Override
    public final void g(String str, long j, int i, ood oodVar, long j2, long j3) {
        ((wod) this.c).g = null;
        dpd dpdVar = (dpd) this.b;
        if (dpdVar != null) {
            dpdVar.g(str, j, i, oodVar, j2, j3);
        }
    }

    @Override
    public final void h(String str) {
        ((jyc) this.c).q((cr3) this.b, str, -1);
    }

    @Override
    public final void i(String str, long j, long j2, long j3) {
        dpd dpdVar = (dpd) this.b;
        if (dpdVar != null) {
            dpdVar.i(str, j, j2, j3);
        }
    }

    @Override
    public final oob j(int i, int i2, byte[] bArr) {
        return ss9.c(this, bArr, i2);
    }

    @Override
    public final void k(int i, String str) {
        ((jyc) this.c).q((cr3) this.b, str, i);
    }

    @Override
    public final void l(String str) {
        cr3 cr3Var = (cr3) this.b;
        jyc jycVar = (jyc) this.c;
        if (cr3Var == jycVar.f) {
            jycVar.l(str);
        }
    }

    @Override
    public final void m(byte[] r19, int r20, int r21, defpackage.xob r22, defpackage.ew2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugc.m(byte[], int, int, xob, ew2):void");
    }

    public final void o(hh9 hh9Var, r99 r99Var) {
        pt ptVar = (pt) this.b;
        zrc zrcVar = (zrc) ptVar.get(hh9Var);
        if (zrcVar == null) {
            zrcVar = zrc.a();
            ptVar.put(hh9Var, zrcVar);
        }
        zrcVar.c = r99Var;
        zrcVar.a |= 8;
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        ze1 ze1Var;
        boolean z3;
        String str;
        msd msdVar = (msd) this.b;
        ze1 ze1Var2 = (ze1) this.c;
        r27 r27Var = msdVar.b;
        el6 el6Var = msd.i;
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
            el6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(el6Var.a, el6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
                if (!z && ze1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (r27Var == null && (ze1Var = msdVar.c) != null) {
                    boolean z4 = ze1Var.w;
                    boolean z5 = ze1Var.s;
                    s27 s27Var = new s27();
                    if (Build.VERSION.SDK_INT >= 30) {
                        s27Var.b = z2;
                        s27Var.d = z4;
                        s27Var.c = z5;
                    }
                    r27.i(new t27(s27Var));
                    Log.i(el6Var.a, el6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(msdVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        utd utdVar = msdVar.e;
                        n7f.h(utdVar);
                        trd trdVar = new trd(utdVar);
                        r27.b();
                        r27.c().f = trdVar;
                        clf.a(ehf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(el6Var.a, el6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (r27Var == null) {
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
            handler.post(new iqc(this, kc3Var, (byte) 1));
        }
    }

    public final boolean r() {
        m1d m1dVar = (m1d) this.c;
        if (m1dVar.R0 <= 0.0f && !m1dVar.v0()) {
            return false;
        }
        return true;
    }

    public final r99 s(hh9 hh9Var, int i) {
        zrc zrcVar;
        r99 r99Var;
        pt ptVar = (pt) this.b;
        int d = ptVar.d(hh9Var);
        if (d >= 0 && (zrcVar = (zrc) ptVar.i(d)) != null) {
            int i2 = zrcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                zrcVar.a = i3;
                if (i == 4) {
                    r99Var = zrcVar.b;
                } else if (i == 8) {
                    r99Var = zrcVar.c;
                } else {
                    ji6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ptVar.g(d);
                    zrcVar.a = 0;
                    zrcVar.b = null;
                    zrcVar.c = null;
                    zrc.d.q0(zrcVar);
                }
                return r99Var;
            }
        }
        return null;
    }

    public final void t(hh9 hh9Var) {
        zrc zrcVar = (zrc) ((pt) this.b).get(hh9Var);
        if (zrcVar == null) {
            return;
        }
        zrcVar.a &= -2;
    }

    @Override
    public final Object then(Task task) {
        vy9 vy9Var = (vy9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return vy9Var.d(bundle).onSuccessTask(nr3.d, bmd.a);
        }
        return task;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        zdd zddVar = (zdd) this.c;
        zddVar.c.a(f);
        zddVar.d.a(f);
        zddVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void v(hh9 hh9Var) {
        pt ptVar = (pt) this.b;
        wo6 wo6Var = (wo6) this.c;
        int m = wo6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (hh9Var == wo6Var.n(m)) {
                Object[] objArr = wo6Var.c;
                Object obj = objArr[m];
                Object obj2 = oqd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    wo6Var.a = true;
                }
            } else {
                m--;
            }
        }
        zrc zrcVar = (zrc) ptVar.get(hh9Var);
        if (zrcVar != null) {
            ptVar.remove(hh9Var);
            zrcVar.a = 0;
            zrcVar.b = null;
            zrcVar.c = null;
            zrc.d.q0(zrcVar);
        }
    }

    public final void w(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new lfb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void x(uqc uqcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new hlc(this, uqcVar, (byte) 16));
        }
    }

    public final int y(Context context, b65 b65Var) {
        n7f.h(context);
        n7f.h(b65Var);
        int i = 0;
        if (!b65Var.v()) {
            return 0;
        }
        int i2 = b65Var.i();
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
                i = ((h65) this.c).c(context, i2);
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

    public ugc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ugc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void c(g3c g3cVar, eb4 eb4Var, xgc xgcVar) {
    }

    public ugc(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new f65(context, qe4.o, new rub("mlkit:vision"), e65.c);
    }

    public ugc(Context context, f1f f1fVar) {
        this.a = (byte) 15;
        w41 w41Var = new w41((byte) 12);
        try {
            tfc.b(context);
            w41Var.c = tfc.a().c(c71.e).a("PLAY_BILLING_LIBRARY", new o64("proto"), new Object());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = f1fVar;
    }

    public ugc(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new d3e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public ugc(dyd dydVar) {
        this.a = (byte) 20;
        this.c = new Object();
        this.b = dydVar;
        cif.M3();
    }

    public ugc(h65 h65Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        n7f.h(h65Var);
        this.c = h65Var;
    }

    public ugc(byte b, boolean z) {
        this.a = b;
    }

    public ugc(Handler handler, jqc jqcVar) {
        this.a = (byte) 1;
        if (jqcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = jqcVar;
    }

    public ugc(jyc jycVar) {
        this.a = (byte) 3;
        this.c = jycVar;
    }

    public ugc(vgc vgcVar) {
        this.a = (byte) 0;
        this.c = vgcVar;
        this.b = new nf1(4, new byte[4]);
    }
}

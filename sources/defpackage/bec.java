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
public final class bec implements o5a, iq3, jmb, wa4, rg9, lmd, OnCompleteListener, hwd, cid, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public bec(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new r48();
                this.c = new x7d();
                return;
            case 6:
            default:
                this.b = new kta(0);
                this.c = new qm6();
                return;
            case 7:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    private final void j(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bec.j(java.lang.Object, java.lang.Object):void");
    }

    public final void A(hue hueVar, int i, long j) {
        try {
            cye cyeVar = (cye) ((nye) this.b).g();
            cyeVar.b();
            nye.p((nye) cyeVar.b, i);
            nye nyeVar = (nye) cyeVar.a();
            this.b = nyeVar;
            if (j != 0) {
                cye cyeVar2 = (cye) nyeVar.g();
                cyeVar2.b();
                nye.r((nye) cyeVar2.b, j);
                nyeVar = (nye) cyeVar2.a();
            }
            G(hueVar, nyeVar);
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void B(hue hueVar, long j, boolean z) {
        try {
            vte vteVar = (vte) hueVar.g();
            h0f h0fVar = (h0f) hueVar.o().g();
            h0fVar.b();
            h1f.n((h1f) h0fVar.b, z);
            vteVar.b();
            hue.r((hue) vteVar.b, (h1f) h0fVar.a());
            hue hueVar2 = (hue) vteVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            nye nyeVar = (nye) this.b;
            if (i != 0) {
                cye cyeVar = (cye) nyeVar.g();
                cyeVar.b();
                nye.r((nye) cyeVar.b, j);
                nyeVar = (nye) cyeVar.a();
            }
            G(hueVar2, nyeVar);
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(hue hueVar, int i, long j, boolean z) {
        try {
            cye cyeVar = (cye) ((nye) this.b).g();
            cyeVar.b();
            nye.p((nye) cyeVar.b, i);
            this.b = (nye) cyeVar.a();
            vte vteVar = (vte) hueVar.g();
            h0f h0fVar = (h0f) hueVar.o().g();
            h0fVar.b();
            h1f.n((h1f) h0fVar.b, z);
            vteVar.b();
            hue.r((hue) vteVar.b, (h1f) h0fVar.a());
            hue hueVar2 = (hue) vteVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            nye nyeVar = (nye) this.b;
            if (i2 != 0) {
                cye cyeVar2 = (cye) nyeVar.g();
                cyeVar2.b();
                nye.r((nye) cyeVar2.b, j);
                nyeVar = (nye) cyeVar2.a();
            }
            G(hueVar2, nyeVar);
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(xwe xweVar) {
        try {
            n1f t = v1f.t();
            t.c((nye) this.b);
            t.b();
            v1f.p((v1f) t.b, xweVar);
            ((r41) this.c).q((v1f) t.a());
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void E(b3f b3fVar) {
        try {
            n1f t = v1f.t();
            t.c((nye) this.b);
            t.b();
            v1f.r((v1f) t.b, b3fVar);
            ((r41) this.c).q((v1f) t.a());
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void F(q3f q3fVar) {
        if (q3fVar == null) {
            return;
        }
        try {
            n1f t = v1f.t();
            t.c((nye) this.b);
            t.b();
            v1f.s((v1f) t.b, q3fVar);
            ((r41) this.c).q((v1f) t.a());
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(hue hueVar, nye nyeVar) {
        if (hueVar == null) {
            return;
        }
        try {
            n1f t = v1f.t();
            t.c(nyeVar);
            t.b();
            v1f.n((v1f) t.b, hueVar);
            ((r41) this.c).q((v1f) t.a());
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(hve hveVar, nye nyeVar) {
        try {
            n1f t = v1f.t();
            t.c(nyeVar);
            t.b();
            v1f.o((v1f) t.b, hveVar);
            ((r41) this.c).q((v1f) t.a());
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void J(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bec.J(float, int):void");
    }

    @Override
    public final void a(String str, String str2) {
        svc svcVar = (svc) this.c;
        jq3 jq3Var = (jq3) this.b;
        if (!svcVar.K) {
            if (jq3Var == svcVar.f) {
                svcVar.a(str, str2);
            }
        } else if (jq3Var == svcVar.V) {
            svcVar.V = null;
            if (!str.isEmpty()) {
                svcVar.v(jq3Var, str);
            }
            svcVar.h();
            if4.b("VoiceLive: field: final words in (" + svcVar.M.size() + " words)");
            svcVar.p();
        } else if (jq3Var != svcVar.f) {
        } else {
            if4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                svcVar.v(jq3Var, str);
            }
            svcVar.f = null;
            if (kbf.a == svcVar) {
                kbf.a = null;
            }
            svcVar.d = null;
            svcVar.e = null;
            svcVar.h();
            svcVar.p();
        }
    }

    @Override
    public final void a0(String str, long j, int i, wld wldVar, long j2, long j3) {
        ((emd) this.c).g = null;
        lmd lmdVar = (lmd) this.b;
        if (lmdVar != null) {
            lmdVar.a0(str, j, i, wldVar, j2, j3);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 9:
                cgd cgdVar = new cgd((wd4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                tfd tfdVar = (tfd) ((qgd) obj).k();
                Parcel c = tfdVar.c();
                hfd.c(c, cgdVar);
                hfd.b(c, (xo) this.c);
                tfdVar.d(c, 1);
                return;
            case 12:
                j(obj, obj2);
                return;
            default:
                fsd fsdVar = (fsd) this.b;
                String str = (String) this.c;
                ouf oufVar = (ouf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (fsdVar.G == 2) {
                    z = true;
                }
                r4f.j("Not connected to device", z);
                ckd ckdVar = (ckd) oufVar.k();
                Parcel R = ckdVar.R();
                R.writeString(str);
                ckdVar.W(R, 5);
                synchronized (fsdVar.t) {
                    if (fsdVar.q != null) {
                        taskCompletionSource.setException(kzd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        fsdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(r48 r48Var) {
        cec cecVar = (cec) this.c;
        SparseArray sparseArray = cecVar.h;
        ef1 ef1Var = (ef1) this.b;
        if (r48Var.A() == 0 && (r48Var.A() & 128) != 0) {
            r48Var.O(6);
            int a = r48Var.a() / 4;
            for (int i = 0; i < a; i++) {
                r48Var.k(0, 4, ef1Var.b);
                ef1Var.l(0);
                int f = ef1Var.f(16);
                ef1Var.n(3);
                if (f == 0) {
                    ef1Var.n(13);
                } else {
                    int f2 = ef1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new p5a(new v9c(cecVar, f2)));
                        cecVar.n++;
                    }
                }
            }
            if (cecVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        jq3 jq3Var = (jq3) this.b;
        svc svcVar = (svc) this.c;
        if (jq3Var == svcVar.f) {
            String[] j = ip3.j(strArr, fArr, i);
            svcVar.J = j;
            vvc vvcVar = svcVar.h;
            if (vvcVar != null) {
                vvcVar.setDetected(j);
            }
            kvc kvcVar = svcVar.L;
            if (kvcVar != null) {
                kvcVar.setDetected(svcVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        jq3 jq3Var = (jq3) this.b;
        svc svcVar = (svc) this.c;
        if (jq3Var == svcVar.f) {
            svcVar.e(f);
        }
    }

    @Override
    public final void f(String str) {
        ((svc) this.c).o((jq3) this.b, str, -1);
    }

    @Override
    public final void g(int i, String str) {
        ((svc) this.c).o((jq3) this.b, str, i);
    }

    @Override
    public final void h(Bitmap bitmap) {
        cxa cxaVar = (cxa) this.b;
        cxaVar.b = bitmap;
        fif fifVar = (fif) this.c;
        fifVar.l = cxaVar;
        fifVar.b();
    }

    @Override
    public final void i(String str) {
        jq3 jq3Var = (jq3) this.b;
        svc svcVar = (svc) this.c;
        if (jq3Var == svcVar.f) {
            svcVar.i(str);
        }
    }

    public final void k(ef9 ef9Var, n79 n79Var) {
        ht htVar = (ht) this.b;
        kpc kpcVar = (kpc) htVar.get(ef9Var);
        if (kpcVar == null) {
            kpcVar = kpc.a();
            htVar.put(ef9Var, kpcVar);
        }
        kpcVar.c = n79Var;
        kpcVar.a |= 8;
    }

    public final void l(tb3 tb3Var) {
        synchronized (tb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new snc(this, tb3Var, (byte) 1));
        }
    }

    public final boolean m() {
        wyc wycVar = (wyc) this.c;
        if (wycVar.R0 <= 0.0f && !wycVar.u0()) {
            return false;
        }
        return true;
    }

    public final n79 n(ef9 ef9Var, int i) {
        kpc kpcVar;
        n79 n79Var;
        ht htVar = (ht) this.b;
        int d = htVar.d(ef9Var);
        if (d >= 0 && (kpcVar = (kpc) htVar.i(d)) != null) {
            int i2 = kpcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                kpcVar.a = i3;
                if (i == 4) {
                    n79Var = kpcVar.b;
                } else if (i == 8) {
                    n79Var = kpcVar.c;
                } else {
                    eg6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    htVar.g(d);
                    kpcVar.a = 0;
                    kpcVar.b = null;
                    kpcVar.c = null;
                    kpc.d.r0(kpcVar);
                }
                return n79Var;
            }
        }
        return null;
    }

    @Override
    public final zlb o(int i, int i2, byte[] bArr) {
        return to9.c(this, bArr, i2);
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        re1 re1Var;
        boolean z3;
        String str;
        upd updVar = (upd) this.b;
        re1 re1Var2 = (re1) this.c;
        z07 z07Var = updVar.b;
        zi6 zi6Var = upd.i;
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
            zi6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(zi6Var.a, zi6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(re1Var2.y)));
                if (!z && re1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z07Var == null && (re1Var = updVar.c) != null) {
                    boolean z4 = re1Var.w;
                    boolean z5 = re1Var.s;
                    a17 a17Var = new a17();
                    if (Build.VERSION.SDK_INT >= 30) {
                        a17Var.b = z2;
                        a17Var.d = z4;
                        a17Var.c = z5;
                    }
                    z07.i(new b17(a17Var));
                    Log.i(zi6Var.a, zi6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(updVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        drd drdVar = updVar.e;
                        r4f.h(drdVar);
                        bpd bpdVar = new bpd(drdVar);
                        z07.b();
                        z07.c().f = bpdVar;
                        lif.a(nef.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(zi6Var.a, zi6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(re1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (z07Var == null) {
        }
    }

    public final void p(ef9 ef9Var) {
        kpc kpcVar = (kpc) ((ht) this.b).get(ef9Var);
        if (kpcVar == null) {
            return;
        }
        kpcVar.a &= -2;
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        ibd ibdVar = (ibd) this.c;
        ibdVar.c.a(f);
        ibdVar.d.a(f);
        ibdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void r(ef9 ef9Var) {
        ht htVar = (ht) this.b;
        qm6 qm6Var = (qm6) this.c;
        int m = qm6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (ef9Var == qm6Var.n(m)) {
                Object[] objArr = qm6Var.c;
                Object obj = objArr[m];
                Object obj2 = wnd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    qm6Var.a = true;
                }
            } else {
                m--;
            }
        }
        kpc kpcVar = (kpc) htVar.get(ef9Var);
        if (kpcVar != null) {
            htVar.remove(ef9Var);
            kpcVar.a = 0;
            kpcVar.b = null;
            kpcVar.c = null;
            kpc.d.r0(kpcVar);
        }
    }

    @Override
    public final void s(byte[] r19, int r20, int r21, defpackage.imb r22, defpackage.ov2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bec.s(byte[], int, int, imb, ov2):void");
    }

    @Override
    public final void s0(String str, long j, long j2, long j3) {
        lmd lmdVar = (lmd) this.b;
        if (lmdVar != null) {
            lmdVar.s0(str, j, j2, j3);
        }
    }

    public final void t(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new cdb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    @Override
    public final Object then(Task task) {
        ww9 ww9Var = (ww9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return ww9Var.d(bundle).onSuccessTask(uq3.d, jjd.a);
        }
        return task;
    }

    @Override
    public final int u() {
        return 1;
    }

    public final void v(foc focVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new bnc(this, focVar, (byte) 5));
        }
    }

    public final int w(Context context, c45 c45Var) {
        r4f.h(context);
        r4f.h(c45Var);
        int i = 0;
        if (!c45Var.v()) {
            return 0;
        }
        int i2 = c45Var.i();
        int x = x(i2);
        if (x != -1) {
            return x;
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
                i = ((i45) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int x(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void y(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new to(status));
            }
        }
    }

    public final void z(hue hueVar) {
        try {
            G(hueVar, (nye) this.b);
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void reset() {
    }

    public bec(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public bec(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void c(o0c o0cVar, ka4 ka4Var, eec eecVar) {
    }

    public bec(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new g45(context, wd4.o, new bsb("mlkit:vision"), f45.c);
    }

    public bec(Context context, nye nyeVar) {
        this.a = (byte) 15;
        r41 r41Var = new r41((byte) 12);
        try {
            adc.b(context);
            r41Var.c = adc.a().c(u61.e).a("PLAY_BILLING_LIBRARY", new v54("proto"), new Object());
        } catch (Throwable unused) {
            r41Var.b = true;
        }
        this.c = r41Var;
        this.b = nyeVar;
    }

    public bec(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new l0e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public bec(g0e g0eVar) {
        this.a = (byte) 20;
        this.c = new Object();
        this.b = g0eVar;
        lff.L3();
    }

    public bec(i45 i45Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        r4f.h(i45Var);
        this.c = i45Var;
    }

    public bec(byte b, boolean z) {
        this.a = b;
    }

    public bec(Handler handler, tnc tncVar) {
        this.a = (byte) 1;
        if (tncVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = tncVar;
    }

    public bec(svc svcVar) {
        this.a = (byte) 3;
        this.c = svcVar;
    }

    public bec(cec cecVar) {
        this.a = (byte) 0;
        this.c = cecVar;
        this.b = new ef1(4, new byte[4]);
    }
}

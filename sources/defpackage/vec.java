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
public final class vec implements i6a, lq3, fnb, ab4, vh9, end, OnCompleteListener, axd, vid, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public vec(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new z58();
                this.c = new r8d();
                return;
            case 6:
            default:
                this.b = new hua(0);
                this.c = new wn6();
                return;
            case 7:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    private final void k(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vec.k(java.lang.Object, java.lang.Object):void");
    }

    public final void A(ave aveVar, int i, long j) {
        try {
            wye wyeVar = (wye) ((hze) this.b).g();
            wyeVar.b();
            hze.p((hze) wyeVar.b, i);
            hze hzeVar = (hze) wyeVar.a();
            this.b = hzeVar;
            if (j != 0) {
                wye wyeVar2 = (wye) hzeVar.g();
                wyeVar2.b();
                hze.r((hze) wyeVar2.b, j);
                hzeVar = (hze) wyeVar2.a();
            }
            H(aveVar, hzeVar);
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void B(ave aveVar, long j, boolean z) {
        try {
            oue oueVar = (oue) aveVar.g();
            b1f b1fVar = (b1f) aveVar.o().g();
            b1fVar.b();
            b2f.n((b2f) b1fVar.b, z);
            oueVar.b();
            ave.r((ave) oueVar.b, (b2f) b1fVar.a());
            ave aveVar2 = (ave) oueVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            hze hzeVar = (hze) this.b;
            if (i != 0) {
                wye wyeVar = (wye) hzeVar.g();
                wyeVar.b();
                hze.r((hze) wyeVar.b, j);
                hzeVar = (hze) wyeVar.a();
            }
            H(aveVar2, hzeVar);
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(ave aveVar, int i, long j, boolean z) {
        try {
            wye wyeVar = (wye) ((hze) this.b).g();
            wyeVar.b();
            hze.p((hze) wyeVar.b, i);
            this.b = (hze) wyeVar.a();
            oue oueVar = (oue) aveVar.g();
            b1f b1fVar = (b1f) aveVar.o().g();
            b1fVar.b();
            b2f.n((b2f) b1fVar.b, z);
            oueVar.b();
            ave.r((ave) oueVar.b, (b2f) b1fVar.a());
            ave aveVar2 = (ave) oueVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            hze hzeVar = (hze) this.b;
            if (i2 != 0) {
                wye wyeVar2 = (wye) hzeVar.g();
                wyeVar2.b();
                hze.r((hze) wyeVar2.b, j);
                hzeVar = (hze) wyeVar2.a();
            }
            H(aveVar2, hzeVar);
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void D(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vec.D(float, int):void");
    }

    public final void E(qxe qxeVar) {
        try {
            h2f t = p2f.t();
            t.c((hze) this.b);
            t.b();
            p2f.p((p2f) t.b, qxeVar);
            ((w41) this.c).p((p2f) t.a());
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void F(v3f v3fVar) {
        try {
            h2f t = p2f.t();
            t.c((hze) this.b);
            t.b();
            p2f.r((p2f) t.b, v3fVar);
            ((w41) this.c).p((p2f) t.a());
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(k4f k4fVar) {
        if (k4fVar == null) {
            return;
        }
        try {
            h2f t = p2f.t();
            t.c((hze) this.b);
            t.b();
            p2f.s((p2f) t.b, k4fVar);
            ((w41) this.c).p((p2f) t.a());
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(ave aveVar, hze hzeVar) {
        if (aveVar == null) {
            return;
        }
        try {
            h2f t = p2f.t();
            t.c(hzeVar);
            t.b();
            p2f.n((p2f) t.b, aveVar);
            ((w41) this.c).p((p2f) t.a());
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(awe aweVar, hze hzeVar) {
        try {
            h2f t = p2f.t();
            t.c(hzeVar);
            t.b();
            p2f.o((p2f) t.b, aweVar);
            ((w41) this.c).p((p2f) t.a());
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void a(String str, String str2) {
        mwc mwcVar = (mwc) this.c;
        mq3 mq3Var = (mq3) this.b;
        if (!mwcVar.K) {
            if (mq3Var == mwcVar.f) {
                mwcVar.a(str, str2);
            }
        } else if (mq3Var == mwcVar.V) {
            mwcVar.V = null;
            if (!str.isEmpty()) {
                mwcVar.v(mq3Var, str);
            }
            mwcVar.f();
            mf4.b("VoiceLive: field: final words in (" + mwcVar.M.size() + " words)");
            mwcVar.p();
        } else if (mq3Var != mwcVar.f) {
        } else {
            mf4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                mwcVar.v(mq3Var, str);
            }
            mwcVar.f = null;
            if (gcf.a == mwcVar) {
                gcf.a = null;
            }
            mwcVar.d = null;
            mwcVar.e = null;
            mwcVar.f();
            mwcVar.p();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 9:
                vgd vgdVar = new vgd((ae4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                mgd mgdVar = (mgd) ((khd) obj).k();
                Parcel c = mgdVar.c();
                agd.c(c, vgdVar);
                agd.b(c, (ep) this.c);
                mgdVar.d(c, 1);
                return;
            case 12:
                k(obj, obj2);
                return;
            default:
                xsd xsdVar = (xsd) this.b;
                String str = (String) this.c;
                hvf hvfVar = (hvf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (xsdVar.G == 2) {
                    z = true;
                }
                o5f.j("Not connected to device", z);
                vkd vkdVar = (vkd) hvfVar.k();
                Parcel R = vkdVar.R();
                R.writeString(str);
                vkdVar.W(R, 5);
                synchronized (xsdVar.t) {
                    if (xsdVar.q != null) {
                        taskCompletionSource.setException(d0e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        xsdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(z58 z58Var) {
        wec wecVar = (wec) this.c;
        SparseArray sparseArray = wecVar.h;
        kf1 kf1Var = (kf1) this.b;
        if (z58Var.A() == 0 && (z58Var.A() & 128) != 0) {
            z58Var.O(6);
            int a = z58Var.a() / 4;
            for (int i = 0; i < a; i++) {
                z58Var.k(0, 4, kf1Var.b);
                kf1Var.l(0);
                int f = kf1Var.f(16);
                kf1Var.n(3);
                if (f == 0) {
                    kf1Var.n(13);
                } else {
                    int f2 = kf1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new j6a(new pac(wecVar, f2)));
                        wecVar.n++;
                    }
                }
            }
            if (wecVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void b0(String str, long j, int i, pmd pmdVar, long j2, long j3) {
        ((xmd) this.c).g = null;
        end endVar = (end) this.b;
        if (endVar != null) {
            endVar.b0(str, j, i, pmdVar, j2, j3);
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        mq3 mq3Var = (mq3) this.b;
        mwc mwcVar = (mwc) this.c;
        if (mq3Var == mwcVar.f) {
            String[] h = lp3.h(strArr, fArr, i);
            mwcVar.J = h;
            pwc pwcVar = mwcVar.h;
            if (pwcVar != null) {
                pwcVar.setDetected(h);
            }
            dwc dwcVar = mwcVar.L;
            if (dwcVar != null) {
                dwcVar.setDetected(mwcVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        mq3 mq3Var = (mq3) this.b;
        mwc mwcVar = (mwc) this.c;
        if (mq3Var == mwcVar.f) {
            mwcVar.e(f);
        }
    }

    @Override
    public final void f(Bitmap bitmap) {
        yxa yxaVar = (yxa) this.b;
        yxaVar.b = bitmap;
        yif yifVar = (yif) this.c;
        yifVar.l = yxaVar;
        yifVar.b();
    }

    @Override
    public final void g(String str) {
        ((mwc) this.c).o((mq3) this.b, str, -1);
    }

    @Override
    public final vmb h(int i, int i2, byte[] bArr) {
        return op9.c(this, bArr, i2);
    }

    @Override
    public final void i(int i, String str) {
        ((mwc) this.c).o((mq3) this.b, str, i);
    }

    @Override
    public final void j(String str) {
        mq3 mq3Var = (mq3) this.b;
        mwc mwcVar = (mwc) this.c;
        if (mq3Var == mwcVar.f) {
            mwcVar.j(str);
        }
    }

    public final void l(ig9 ig9Var, t89 t89Var) {
        ot otVar = (ot) this.b;
        eqc eqcVar = (eqc) otVar.get(ig9Var);
        if (eqcVar == null) {
            eqcVar = eqc.a();
            otVar.put(ig9Var, eqcVar);
        }
        eqcVar.c = t89Var;
        eqcVar.a |= 8;
    }

    @Override
    public final void m(byte[] r19, int r20, int r21, defpackage.enb r22, defpackage.uv2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vec.m(byte[], int, int, enb, uv2):void");
    }

    public final void n(yb3 yb3Var) {
        synchronized (yb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new noc(this, yb3Var, (byte) 1));
        }
    }

    public final boolean o() {
        ozc ozcVar = (ozc) this.c;
        if (ozcVar.R0 <= 0.0f && !ozcVar.u0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        we1 we1Var;
        boolean z3;
        String str;
        nqd nqdVar = (nqd) this.b;
        we1 we1Var2 = (we1) this.c;
        d27 d27Var = nqdVar.b;
        ek6 ek6Var = nqd.i;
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
            ek6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ek6Var.a, ek6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(we1Var2.y)));
                if (!z && we1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (d27Var == null && (we1Var = nqdVar.c) != null) {
                    boolean z4 = we1Var.w;
                    boolean z5 = we1Var.s;
                    e27 e27Var = new e27();
                    if (Build.VERSION.SDK_INT >= 30) {
                        e27Var.b = z2;
                        e27Var.d = z4;
                        e27Var.c = z5;
                    }
                    d27.i(new f27(e27Var));
                    Log.i(ek6Var.a, ek6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(nqdVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        vrd vrdVar = nqdVar.e;
                        o5f.h(vrdVar);
                        upd updVar = new upd(vrdVar);
                        d27.b();
                        d27.c().f = updVar;
                        ejf.a(gff.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(ek6Var.a, ek6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(we1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (d27Var == null) {
        }
    }

    public final t89 p(ig9 ig9Var, int i) {
        eqc eqcVar;
        t89 t89Var;
        ot otVar = (ot) this.b;
        int d = otVar.d(ig9Var);
        if (d >= 0 && (eqcVar = (eqc) otVar.i(d)) != null) {
            int i2 = eqcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                eqcVar.a = i3;
                if (i == 4) {
                    t89Var = eqcVar.b;
                } else if (i == 8) {
                    t89Var = eqcVar.c;
                } else {
                    jh6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    otVar.g(d);
                    eqcVar.a = 0;
                    eqcVar.b = null;
                    eqcVar.c = null;
                    eqc.d.r0(eqcVar);
                }
                return t89Var;
            }
        }
        return null;
    }

    public final void q(ig9 ig9Var) {
        eqc eqcVar = (eqc) ((ot) this.b).get(ig9Var);
        if (eqcVar == null) {
            return;
        }
        eqcVar.a &= -2;
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void s(ig9 ig9Var) {
        ot otVar = (ot) this.b;
        wn6 wn6Var = (wn6) this.c;
        int m = wn6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (ig9Var == wn6Var.n(m)) {
                Object[] objArr = wn6Var.c;
                Object obj = objArr[m];
                Object obj2 = pod.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    wn6Var.a = true;
                }
            } else {
                m--;
            }
        }
        eqc eqcVar = (eqc) otVar.get(ig9Var);
        if (eqcVar != null) {
            otVar.remove(ig9Var);
            eqcVar.a = 0;
            eqcVar.b = null;
            eqcVar.c = null;
            eqc.d.r0(eqcVar);
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        bcd bcdVar = (bcd) this.c;
        bcdVar.c.a(f);
        bcdVar.d.a(f);
        bcdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        end endVar = (end) this.b;
        if (endVar != null) {
            endVar.t0(str, j, j2, j3);
        }
    }

    @Override
    public final Object then(Task task) {
        sx9 sx9Var = (sx9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return sx9Var.d(bundle).onSuccessTask(xq3.d, ckd.a);
        }
        return task;
    }

    public final void u(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ydb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void v(zoc zocVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new rjc(this, zocVar, (byte) 15));
        }
    }

    public final int w(Context context, h55 h55Var) {
        o5f.h(context);
        o5f.h(h55Var);
        int i = 0;
        if (!h55Var.v()) {
            return 0;
        }
        int i2 = h55Var.i();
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
                i = ((m55) this.c).c(context, i2);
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new ap(status));
            }
        }
    }

    public final void z(ave aveVar) {
        try {
            H(aveVar, (hze) this.b);
        } catch (Throwable th) {
            tud.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void reset() {
    }

    public vec(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public vec(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void c(i1c i1cVar, oa4 oa4Var, yec yecVar) {
    }

    public vec(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new k55(context, ae4.o, new xsb("mlkit:vision"), j55.c);
    }

    public vec(Context context, hze hzeVar) {
        this.a = (byte) 15;
        w41 w41Var = new w41((byte) 12);
        try {
            udc.b(context);
            w41Var.c = udc.a().c(z61.e).a("PLAY_BILLING_LIBRARY", new z54("proto"), new Object());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = hzeVar;
    }

    public vec(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new e1e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public vec(z0e z0eVar) {
        this.a = (byte) 20;
        this.c = new Object();
        this.b = z0eVar;
        egf.L3();
    }

    public vec(m55 m55Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        o5f.h(m55Var);
        this.c = m55Var;
    }

    public vec(byte b, boolean z) {
        this.a = b;
    }

    public vec(Handler handler, ooc oocVar) {
        this.a = (byte) 1;
        if (oocVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = oocVar;
    }

    public vec(mwc mwcVar) {
        this.a = (byte) 3;
        this.c = mwcVar;
    }

    public vec(wec wecVar) {
        this.a = (byte) 0;
        this.c = wecVar;
        this.b = new kf1(4, new byte[4]);
    }
}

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
public final class qec implements a6a, kq3, bnb, za4, mh9, xmd, OnCompleteListener, twd, nid, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public qec(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new o58();
                this.c = new i8d();
                return;
            case 6:
            default:
                this.b = new aua(0);
                this.c = new vn6();
                return;
            case 7:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    private final void m(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qec.m(java.lang.Object, java.lang.Object):void");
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new ap(status));
            }
        }
    }

    public final void B(sue sueVar) {
        try {
            J(sueVar, (yye) this.b);
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(sue sueVar, int i, long j) {
        try {
            nye nyeVar = (nye) ((yye) this.b).g();
            nyeVar.b();
            yye.p((yye) nyeVar.b, i);
            yye yyeVar = (yye) nyeVar.a();
            this.b = yyeVar;
            if (j != 0) {
                nye nyeVar2 = (nye) yyeVar.g();
                nyeVar2.b();
                yye.r((yye) nyeVar2.b, j);
                yyeVar = (yye) nyeVar2.a();
            }
            J(sueVar, yyeVar);
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(sue sueVar, long j, boolean z) {
        try {
            gue gueVar = (gue) sueVar.g();
            s0f s0fVar = (s0f) sueVar.o().g();
            s0fVar.b();
            s1f.n((s1f) s0fVar.b, z);
            gueVar.b();
            sue.r((sue) gueVar.b, (s1f) s0fVar.a());
            sue sueVar2 = (sue) gueVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            yye yyeVar = (yye) this.b;
            if (i != 0) {
                nye nyeVar = (nye) yyeVar.g();
                nyeVar.b();
                yye.r((yye) nyeVar.b, j);
                yyeVar = (yye) nyeVar.a();
            }
            J(sueVar2, yyeVar);
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void E(sue sueVar, int i, long j, boolean z) {
        try {
            nye nyeVar = (nye) ((yye) this.b).g();
            nyeVar.b();
            yye.p((yye) nyeVar.b, i);
            this.b = (yye) nyeVar.a();
            gue gueVar = (gue) sueVar.g();
            s0f s0fVar = (s0f) sueVar.o().g();
            s0fVar.b();
            s1f.n((s1f) s0fVar.b, z);
            gueVar.b();
            sue.r((sue) gueVar.b, (s1f) s0fVar.a());
            sue sueVar2 = (sue) gueVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            yye yyeVar = (yye) this.b;
            if (i2 != 0) {
                nye nyeVar2 = (nye) yyeVar.g();
                nyeVar2.b();
                yye.r((yye) nyeVar2.b, j);
                yyeVar = (yye) nyeVar2.a();
            }
            J(sueVar2, yyeVar);
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void F(ixe ixeVar) {
        try {
            y1f t = g2f.t();
            t.c((yye) this.b);
            t.b();
            g2f.p((g2f) t.b, ixeVar);
            ((w41) this.c).o((g2f) t.a());
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(m3f m3fVar) {
        try {
            y1f t = g2f.t();
            t.c((yye) this.b);
            t.b();
            g2f.r((g2f) t.b, m3fVar);
            ((w41) this.c).o((g2f) t.a());
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(b4f b4fVar) {
        if (b4fVar == null) {
            return;
        }
        try {
            y1f t = g2f.t();
            t.c((yye) this.b);
            t.b();
            g2f.s((g2f) t.b, b4fVar);
            ((w41) this.c).o((g2f) t.a());
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void I(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qec.I(float, int):void");
    }

    public final void J(sue sueVar, yye yyeVar) {
        if (sueVar == null) {
            return;
        }
        try {
            y1f t = g2f.t();
            t.c(yyeVar);
            t.b();
            g2f.n((g2f) t.b, sueVar);
            ((w41) this.c).o((g2f) t.a());
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(sve sveVar, yye yyeVar) {
        try {
            y1f t = g2f.t();
            t.c(yyeVar);
            t.b();
            g2f.o((g2f) t.b, sveVar);
            ((w41) this.c).o((g2f) t.a());
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void a(String str, String str2) {
        dwc dwcVar = (dwc) this.c;
        lq3 lq3Var = (lq3) this.b;
        if (!dwcVar.K) {
            if (lq3Var == dwcVar.f) {
                dwcVar.a(str, str2);
            }
        } else if (lq3Var == dwcVar.V) {
            dwcVar.V = null;
            if (!str.isEmpty()) {
                dwcVar.v(lq3Var, str);
            }
            dwcVar.f();
            lf4.b("VoiceLive: field: final words in (" + dwcVar.M.size() + " words)");
            dwcVar.p();
        } else if (lq3Var != dwcVar.f) {
        } else {
            lf4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                dwcVar.v(lq3Var, str);
            }
            dwcVar.f = null;
            if (ybf.a == dwcVar) {
                ybf.a = null;
            }
            dwcVar.d = null;
            dwcVar.e = null;
            dwcVar.f();
            dwcVar.p();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 9:
                ogd ogdVar = new ogd((zd4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                fgd fgdVar = (fgd) ((chd) obj).k();
                Parcel c = fgdVar.c();
                tfd.c(c, ogdVar);
                tfd.b(c, (ep) this.c);
                fgdVar.d(c, 1);
                return;
            case 12:
                m(obj, obj2);
                return;
            default:
                rsd rsdVar = (rsd) this.b;
                String str = (String) this.c;
                zuf zufVar = (zuf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (rsdVar.G == 2) {
                    z = true;
                }
                f5f.j("Not connected to device", z);
                nkd nkdVar = (nkd) zufVar.k();
                Parcel R = nkdVar.R();
                R.writeString(str);
                nkdVar.W(R, 5);
                synchronized (rsdVar.t) {
                    if (rsdVar.q != null) {
                        taskCompletionSource.setException(wzd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        rsdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(o58 o58Var) {
        rec recVar = (rec) this.c;
        SparseArray sparseArray = recVar.h;
        jf1 jf1Var = (jf1) this.b;
        if (o58Var.A() == 0 && (o58Var.A() & 128) != 0) {
            o58Var.O(6);
            int a = o58Var.a() / 4;
            for (int i = 0; i < a; i++) {
                o58Var.k(0, 4, jf1Var.b);
                jf1Var.l(0);
                int f = jf1Var.f(16);
                jf1Var.n(3);
                if (f == 0) {
                    jf1Var.n(13);
                } else {
                    int f2 = jf1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new b6a(new jac(recVar, f2)));
                        recVar.n++;
                    }
                }
            }
            if (recVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        lq3 lq3Var = (lq3) this.b;
        dwc dwcVar = (dwc) this.c;
        if (lq3Var == dwcVar.f) {
            String[] h = kp3.h(strArr, fArr, i);
            dwcVar.J = h;
            gwc gwcVar = dwcVar.h;
            if (gwcVar != null) {
                gwcVar.setDetected(h);
            }
            uvc uvcVar = dwcVar.L;
            if (uvcVar != null) {
                uvcVar.setDetected(dwcVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        lq3 lq3Var = (lq3) this.b;
        dwc dwcVar = (dwc) this.c;
        if (lq3Var == dwcVar.f) {
            dwcVar.e(f);
        }
    }

    @Override
    public final void f(Bitmap bitmap) {
        sxa sxaVar = (sxa) this.b;
        sxaVar.b = bitmap;
        qif qifVar = (qif) this.c;
        qifVar.l = sxaVar;
        qifVar.b();
    }

    @Override
    public final void g(String str) {
        ((dwc) this.c).o((lq3) this.b, str, -1);
    }

    @Override
    public final void h(String str, long j, int i, imd imdVar, long j2, long j3) {
        ((qmd) this.c).g = null;
        xmd xmdVar = (xmd) this.b;
        if (xmdVar != null) {
            xmdVar.h(str, j, i, imdVar, j2, j3);
        }
    }

    @Override
    public final rmb i(int i, int i2, byte[] bArr) {
        return gp9.c(this, bArr, i2);
    }

    @Override
    public final void j(int i, String str) {
        ((dwc) this.c).o((lq3) this.b, str, i);
    }

    @Override
    public final void k(String str) {
        lq3 lq3Var = (lq3) this.b;
        dwc dwcVar = (dwc) this.c;
        if (lq3Var == dwcVar.f) {
            dwcVar.k(str);
        }
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        xmd xmdVar = (xmd) this.b;
        if (xmdVar != null) {
            xmdVar.l(str, j, j2, j3);
        }
    }

    public final void n(zf9 zf9Var, k89 k89Var) {
        ot otVar = (ot) this.b;
        upc upcVar = (upc) otVar.get(zf9Var);
        if (upcVar == null) {
            upcVar = upc.a();
            otVar.put(zf9Var, upcVar);
        }
        upcVar.c = k89Var;
        upcVar.a |= 8;
    }

    public final void o(wb3 wb3Var) {
        synchronized (wb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new doc(this, wb3Var, (byte) 1));
        }
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        ve1 ve1Var;
        boolean z3;
        String str;
        gqd gqdVar = (gqd) this.b;
        ve1 ve1Var2 = (ve1) this.c;
        r17 r17Var = gqdVar.b;
        dk6 dk6Var = gqd.i;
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
            dk6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(dk6Var.a, dk6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ve1Var2.y)));
                if (!z && ve1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (r17Var == null && (ve1Var = gqdVar.c) != null) {
                    boolean z4 = ve1Var.w;
                    boolean z5 = ve1Var.s;
                    s17 s17Var = new s17();
                    if (Build.VERSION.SDK_INT >= 30) {
                        s17Var.b = z2;
                        s17Var.d = z4;
                        s17Var.c = z5;
                    }
                    r17.i(new t17(s17Var));
                    Log.i(dk6Var.a, dk6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(gqdVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        prd prdVar = gqdVar.e;
                        f5f.h(prdVar);
                        npd npdVar = new npd(prdVar);
                        r17.b();
                        r17.c().f = npdVar;
                        wif.a(yef.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(dk6Var.a, dk6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ve1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (r17Var == null) {
        }
    }

    public final boolean p() {
        hzc hzcVar = (hzc) this.c;
        if (hzcVar.R0 <= 0.0f && !hzcVar.v0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        tbd tbdVar = (tbd) this.c;
        tbdVar.c.a(f);
        tbdVar.d.a(f);
        tbdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override
    public final void r(byte[] r19, int r20, int r21, defpackage.anb r22, defpackage.sv2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qec.r(byte[], int, int, anb, sv2):void");
    }

    @Override
    public final int s() {
        return 1;
    }

    public final k89 t(zf9 zf9Var, int i) {
        upc upcVar;
        k89 k89Var;
        ot otVar = (ot) this.b;
        int d = otVar.d(zf9Var);
        if (d >= 0 && (upcVar = (upc) otVar.i(d)) != null) {
            int i2 = upcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                upcVar.a = i3;
                if (i == 4) {
                    k89Var = upcVar.b;
                } else if (i == 8) {
                    k89Var = upcVar.c;
                } else {
                    ih6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    otVar.g(d);
                    upcVar.a = 0;
                    upcVar.b = null;
                    upcVar.c = null;
                    upc.d.r0(upcVar);
                }
                return k89Var;
            }
        }
        return null;
    }

    @Override
    public final Object then(Task task) {
        jx9 jx9Var = (jx9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return jx9Var.d(bundle).onSuccessTask(wq3.d, ujd.a);
        }
        return task;
    }

    public final void u(zf9 zf9Var) {
        upc upcVar = (upc) ((ot) this.b).get(zf9Var);
        if (upcVar == null) {
            return;
        }
        upcVar.a &= -2;
    }

    public final void v(zf9 zf9Var) {
        ot otVar = (ot) this.b;
        vn6 vn6Var = (vn6) this.c;
        int m = vn6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (zf9Var == vn6Var.n(m)) {
                Object[] objArr = vn6Var.c;
                Object obj = objArr[m];
                Object obj2 = iod.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    vn6Var.a = true;
                }
            } else {
                m--;
            }
        }
        upc upcVar = (upc) otVar.get(zf9Var);
        if (upcVar != null) {
            otVar.remove(zf9Var);
            upcVar.a = 0;
            upcVar.b = null;
            upcVar.c = null;
            upc.d.r0(upcVar);
        }
    }

    public final void w(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new tdb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void x(poc pocVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new hjc(this, pocVar, (byte) 15));
        }
    }

    public final int y(Context context, h55 h55Var) {
        f5f.h(context);
        f5f.h(h55Var);
        int i = 0;
        if (!h55Var.v()) {
            return 0;
        }
        int i2 = h55Var.i();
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
                i = ((m55) this.c).c(context, i2);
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

    public qec(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public qec(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void c(d1c d1cVar, na4 na4Var, tec tecVar) {
    }

    public qec(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new k55(context, zd4.o, new ssb("mlkit:vision"), j55.c);
    }

    public qec(Context context, yye yyeVar) {
        this.a = (byte) 15;
        w41 w41Var = new w41((byte) 12);
        try {
            pdc.b(context);
            w41Var.c = pdc.a().c(z61.e).a("PLAY_BILLING_LIBRARY", new x54("proto"), new Object());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = yyeVar;
    }

    public qec(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new x0e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public qec(r0e r0eVar) {
        this.a = (byte) 20;
        this.c = new Object();
        this.b = r0eVar;
        wff.M3();
    }

    public qec(m55 m55Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        f5f.h(m55Var);
        this.c = m55Var;
    }

    public qec(byte b, boolean z) {
        this.a = b;
    }

    public qec(Handler handler, eoc eocVar) {
        this.a = (byte) 1;
        if (eocVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = eocVar;
    }

    public qec(dwc dwcVar) {
        this.a = (byte) 3;
        this.c = dwcVar;
    }

    public qec(rec recVar) {
        this.a = (byte) 0;
        this.c = recVar;
        this.b = new jf1(4, new byte[4]);
    }
}

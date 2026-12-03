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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.xml.sax.Attributes;
public final class qib implements w3a, dq3, okb, ta4, cf9, qkd, OnCompleteListener, mud, hgd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public qib(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = dmb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new bmb(k));
            return;
        }
        String k2 = dmb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                bmb bmbVar = (bmb) hashMap.get(str.trim());
                if (bmbVar != null) {
                    ((ArrayList) this.b).add(bmbVar);
                }
            }
        }
    }

    private final void j(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qib.j(java.lang.Object, java.lang.Object):void");
    }

    public final void A(mse mseVar, long j, boolean z) {
        try {
            ase aseVar = (ase) mseVar.g();
            mye myeVar = (mye) mseVar.o().g();
            myeVar.b();
            mze.n((mze) myeVar.b, z);
            aseVar.b();
            mse.r((mse) aseVar.b, (mze) myeVar.a());
            mse mseVar2 = (mse) aseVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            swe sweVar = (swe) this.b;
            if (i != 0) {
                hwe hweVar = (hwe) sweVar.g();
                hweVar.b();
                swe.r((swe) hweVar.b, j);
                sweVar = (swe) hweVar.a();
            }
            I(mseVar2, sweVar);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void B(mse mseVar, int i, long j, boolean z) {
        try {
            hwe hweVar = (hwe) ((swe) this.b).g();
            hweVar.b();
            swe.p((swe) hweVar.b, i);
            this.b = (swe) hweVar.a();
            ase aseVar = (ase) mseVar.g();
            mye myeVar = (mye) mseVar.o().g();
            myeVar.b();
            mze.n((mze) myeVar.b, z);
            aseVar.b();
            mse.r((mse) aseVar.b, (mze) myeVar.a());
            mse mseVar2 = (mse) aseVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            swe sweVar = (swe) this.b;
            if (i2 != 0) {
                hwe hweVar2 = (hwe) sweVar.g();
                hweVar2.b();
                swe.r((swe) hweVar2.b, j);
                sweVar = (swe) hweVar2.a();
            }
            I(mseVar2, sweVar);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(cve cveVar) {
        try {
            sze t = a0f.t();
            t.c((swe) this.b);
            t.b();
            a0f.p((a0f) t.b, cveVar);
            ((m41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        n9d n9dVar = (n9d) this.c;
        n9dVar.c.a(f);
        n9dVar.d.a(f);
        n9dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override
    public final void E(byte[] r19, int r20, int r21, defpackage.nkb r22, defpackage.lv2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qib.E(byte[], int, int, nkb, lv2):void");
    }

    public final void F(g1f g1fVar) {
        try {
            sze t = a0f.t();
            t.c((swe) this.b);
            t.b();
            a0f.r((a0f) t.b, g1fVar);
            ((m41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void G(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qib.G(float, int):void");
    }

    public final void H(v1f v1fVar) {
        if (v1fVar == null) {
            return;
        }
        try {
            sze t = a0f.t();
            t.c((swe) this.b);
            t.b();
            a0f.s((a0f) t.b, v1fVar);
            ((m41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(mse mseVar, swe sweVar) {
        if (mseVar == null) {
            return;
        }
        try {
            sze t = a0f.t();
            t.c(sweVar);
            t.b();
            a0f.n((a0f) t.b, mseVar);
            ((m41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(mte mteVar, swe sweVar) {
        try {
            sze t = a0f.t();
            t.c(sweVar);
            t.b();
            a0f.o((a0f) t.b, mteVar);
            ((m41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final int K() {
        return 1;
    }

    @Override
    public final void a(String str, String str2) {
        wtc wtcVar = (wtc) this.c;
        eq3 eq3Var = (eq3) this.b;
        if (!wtcVar.K) {
            if (eq3Var == wtcVar.f) {
                wtcVar.a(str, str2);
            }
        } else if (eq3Var == wtcVar.V) {
            wtcVar.V = null;
            if (!str.isEmpty()) {
                wtcVar.v(eq3Var, str);
            }
            wtcVar.g();
            ve4.b("VoiceLive: field: final words in (" + wtcVar.M.size() + " words)");
            wtcVar.p();
        } else if (eq3Var != wtcVar.f) {
        } else {
            ve4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                wtcVar.v(eq3Var, str);
            }
            wtcVar.f = null;
            if (m9f.a == wtcVar) {
                m9f.a = null;
            }
            wtcVar.d = null;
            wtcVar.e = null;
            wtcVar.g();
            wtcVar.p();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 11:
                hed hedVar = new hed((jd4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                ydd yddVar = (ydd) ((ved) obj).k();
                Parcel c = yddVar.c();
                mdd.c(c, hedVar);
                mdd.b(c, (so) this.c);
                yddVar.d(c, 1);
                return;
            case 14:
                j(obj, obj2);
                return;
            default:
                kqd kqdVar = (kqd) this.b;
                String str = (String) this.c;
                ssf ssfVar = (ssf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (kqdVar.G == 2) {
                    z = true;
                }
                u2f.j("Not connected to device", z);
                hid hidVar = (hid) ssfVar.k();
                Parcel R = hidVar.R();
                R.writeString(str);
                hidVar.W(R, 5);
                synchronized (kqdVar.t) {
                    if (kqdVar.q != null) {
                        taskCompletionSource.setException(qxd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        kqdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(d38 d38Var) {
        hcc hccVar = (hcc) this.c;
        SparseArray sparseArray = hccVar.h;
        af1 af1Var = (af1) this.b;
        if (d38Var.A() == 0 && (d38Var.A() & 128) != 0) {
            d38Var.O(6);
            int a = d38Var.a() / 4;
            for (int i = 0; i < a; i++) {
                d38Var.k(0, 4, af1Var.b);
                af1Var.l(0);
                int f = af1Var.f(16);
                af1Var.n(3);
                if (f == 0) {
                    af1Var.n(13);
                } else {
                    int f2 = af1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new x3a(new b8c(hccVar, f2)));
                        hccVar.n++;
                    }
                }
            }
            if (hccVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void b0(String str, long j, int i, bkd bkdVar, long j2, long j3) {
        ((jkd) this.c).g = null;
        qkd qkdVar = (qkd) this.b;
        if (qkdVar != null) {
            qkdVar.b0(str, j, i, bkdVar, j2, j3);
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        eq3 eq3Var = (eq3) this.b;
        wtc wtcVar = (wtc) this.c;
        if (eq3Var == wtcVar.f) {
            String[] j = dp3.j(strArr, fArr, i);
            wtcVar.J = j;
            ztc ztcVar = wtcVar.h;
            if (ztcVar != null) {
                ztcVar.setDetected(j);
            }
            otc otcVar = wtcVar.L;
            if (otcVar != null) {
                otcVar.setDetected(wtcVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        eq3 eq3Var = (eq3) this.b;
        wtc wtcVar = (wtc) this.c;
        if (eq3Var == wtcVar.f) {
            wtcVar.e(f);
        }
    }

    @Override
    public final void f(String str) {
        ((wtc) this.c).o((eq3) this.b, str, -1);
    }

    @Override
    public final void g(Bitmap bitmap) {
        jpb jpbVar = (jpb) this.b;
        jpbVar.c = bitmap;
        kgf kgfVar = (kgf) this.c;
        kgfVar.l = jpbVar;
        kgfVar.b();
    }

    @Override
    public final void h(int i, String str) {
        ((wtc) this.c).o((eq3) this.b, str, i);
    }

    @Override
    public final void i(String str) {
        eq3 eq3Var = (eq3) this.b;
        wtc wtcVar = (wtc) this.c;
        if (eq3Var == wtcVar.f) {
            wtcVar.i(str);
        }
    }

    public final void k(pd9 pd9Var, w59 w59Var) {
        ct ctVar = (ct) this.b;
        onc oncVar = (onc) ctVar.get(pd9Var);
        if (oncVar == null) {
            oncVar = onc.a();
            ctVar.put(pd9Var, oncVar);
        }
        oncVar.c = w59Var;
        oncVar.a |= 8;
    }

    public final void l(pb3 pb3Var) {
        synchronized (pb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new wlc(this, pb3Var, (byte) 1));
        }
    }

    public final String m(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((bmb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return dmb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final java.lang.Integer n(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qib.n(java.lang.String):java.lang.Integer");
    }

    public final boolean o() {
        ywc ywcVar = (ywc) this.c;
        if (ywcVar.R0 <= 0.0f && !ywcVar.u0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        me1 me1Var;
        boolean z3;
        String str;
        aod aodVar = (aod) this.b;
        me1 me1Var2 = (me1) this.c;
        i07 i07Var = aodVar.b;
        ki6 ki6Var = aod.i;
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
            ki6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ki6Var.a, ki6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(me1Var2.y)));
                if (!z && me1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i07Var == null && (me1Var = aodVar.c) != null) {
                    boolean z4 = me1Var.w;
                    boolean z5 = me1Var.s;
                    j07 j07Var = new j07();
                    if (Build.VERSION.SDK_INT >= 30) {
                        j07Var.b = z2;
                        j07Var.d = z4;
                        j07Var.c = z5;
                    }
                    i07.i(new k07(j07Var));
                    Log.i(ki6Var.a, ki6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(aodVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        ipd ipdVar = aodVar.e;
                        u2f.h(ipdVar);
                        gnd gndVar = new gnd(ipdVar);
                        i07.b();
                        i07.c().f = gndVar;
                        qgf.a(scf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(ki6Var.a, ki6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(me1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (i07Var == null) {
        }
    }

    public final w59 p(pd9 pd9Var, int i) {
        onc oncVar;
        w59 w59Var;
        ct ctVar = (ct) this.b;
        int d = ctVar.d(pd9Var);
        if (d >= 0 && (oncVar = (onc) ctVar.i(d)) != null) {
            int i2 = oncVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                oncVar.a = i3;
                if (i == 4) {
                    w59Var = oncVar.b;
                } else if (i == 8) {
                    w59Var = oncVar.c;
                } else {
                    pf6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ctVar.g(d);
                    oncVar.a = 0;
                    oncVar.b = null;
                    oncVar.c = null;
                    onc.d.r0(oncVar);
                }
                return w59Var;
            }
        }
        return null;
    }

    public final void q(pd9 pd9Var) {
        onc oncVar = (onc) ((ct) this.b).get(pd9Var);
        if (oncVar == null) {
            return;
        }
        oncVar.a &= -2;
    }

    public final void r(pd9 pd9Var) {
        ct ctVar = (ct) this.b;
        bm6 bm6Var = (bm6) this.c;
        int m = bm6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (pd9Var == bm6Var.n(m)) {
                Object[] objArr = bm6Var.c;
                Object obj = objArr[m];
                Object obj2 = bmd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    bm6Var.a = true;
                }
            } else {
                m--;
            }
        }
        onc oncVar = (onc) ctVar.get(pd9Var);
        if (oncVar != null) {
            ctVar.remove(pd9Var);
            oncVar.a = 0;
            oncVar.b = null;
            oncVar.c = null;
            onc.d.r0(oncVar);
        }
    }

    @Override
    public final ekb s(int i, int i2, byte[] bArr) {
        return ep9.c(this, bArr, i2);
    }

    public final void t(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ebb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        qkd qkdVar = (qkd) this.b;
        if (qkdVar != null) {
            qkdVar.t0(str, j, j2, j3);
        }
    }

    @Override
    public final Object then(Task task) {
        ev9 ev9Var = (ev9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return ev9Var.d(bundle).onSuccessTask(pq3.d, ohd.a);
        }
        return task;
    }

    public final void u(imc imcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new cac(this, imcVar, (byte) 24));
        }
    }

    public final int v(Context context, o35 o35Var) {
        u2f.h(context);
        u2f.h(o35Var);
        int i = 0;
        if (!o35Var.v()) {
            return 0;
        }
        int i2 = o35Var.i();
        int w = w(i2);
        if (w != -1) {
            return w;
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
                i = ((u35) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int w(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void x(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new oo(status));
            }
        }
    }

    public final void y(mse mseVar) {
        try {
            I(mseVar, (swe) this.b);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void z(mse mseVar, int i, long j) {
        try {
            hwe hweVar = (hwe) ((swe) this.b).g();
            hweVar.b();
            swe.p((swe) hweVar.b, i);
            swe sweVar = (swe) hweVar.a();
            this.b = sweVar;
            if (j != 0) {
                hwe hweVar2 = (hwe) sweVar.g();
                hweVar2.b();
                swe.r((swe) hweVar2.b, j);
                sweVar = (swe) hweVar2.a();
            }
            I(mseVar, sweVar);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void c(ryb rybVar, ha4 ha4Var, jcc jccVar) {
    }

    public qib(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public qib(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qib(Context context) {
        this.a = (byte) 25;
        this.c = new AtomicLong(-1L);
        this.b = new s35(context, jd4.o, new hqb("mlkit:vision"), r35.c);
    }

    public qib(Context context, swe sweVar) {
        this.a = (byte) 17;
        m41 m41Var = new m41((byte) 12);
        try {
            gbc.b(context);
            m41Var.c = gbc.a().c(p61.e).a("PLAY_BILLING_LIBRARY", new r54("proto"), new Object());
        } catch (Throwable unused) {
            m41Var.b = true;
        }
        this.c = m41Var;
        this.b = sweVar;
    }

    public qib(IBinder iBinder) {
        this.a = (byte) 24;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new ryd(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public qib(myd mydVar) {
        this.a = (byte) 22;
        this.c = new Object();
        this.b = mydVar;
        qdf.O3();
    }

    public qib(u35 u35Var) {
        this.a = (byte) 10;
        this.b = new SparseIntArray();
        u2f.h(u35Var);
        this.c = u35Var;
    }

    public qib(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new d38();
                this.c = new b6d();
                return;
            case 8:
            default:
                this.b = new lra(0);
                this.c = new bm6();
                return;
            case 9:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    public qib(Handler handler, xlc xlcVar) {
        this.a = (byte) 3;
        if (xlcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = xlcVar;
    }

    public qib(wtc wtcVar) {
        this.a = (byte) 5;
        this.c = wtcVar;
    }

    public qib(hcc hccVar) {
        this.a = (byte) 2;
        this.c = hccVar;
        this.b = new af1(4, new byte[4]);
    }

    public qib(byte b, boolean z) {
        this.a = b;
    }
}

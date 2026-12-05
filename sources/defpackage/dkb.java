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
public final class dkb implements e5a, dq3, bmb, sa4, hg9, gmd, OnCompleteListener, cwd, whd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public dkb(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = qnb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new onb(k));
            return;
        }
        String k2 = qnb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                onb onbVar = (onb) hashMap.get(str.trim());
                if (onbVar != null) {
                    ((ArrayList) this.b).add(onbVar);
                }
            }
        }
    }

    private final void n(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dkb.n(java.lang.Object, java.lang.Object):void");
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        cbd cbdVar = (cbd) this.c;
        cbdVar.c.a(f);
        cbdVar.d.a(f);
        cbdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final int B(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void C(Status status, boolean z) {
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

    public final void D(cue cueVar) {
        try {
            L(cueVar, (jye) this.b);
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void E(cue cueVar, int i, long j) {
        try {
            yxe yxeVar = (yxe) ((jye) this.b).g();
            yxeVar.b();
            jye.p((jye) yxeVar.b, i);
            jye jyeVar = (jye) yxeVar.a();
            this.b = jyeVar;
            if (j != 0) {
                yxe yxeVar2 = (yxe) jyeVar.g();
                yxeVar2.b();
                jye.r((jye) yxeVar2.b, j);
                jyeVar = (jye) yxeVar2.a();
            }
            L(cueVar, jyeVar);
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void F(cue cueVar, long j, boolean z) {
        try {
            qte qteVar = (qte) cueVar.g();
            d0f d0fVar = (d0f) cueVar.o().g();
            d0fVar.b();
            d1f.n((d1f) d0fVar.b, z);
            qteVar.b();
            cue.r((cue) qteVar.b, (d1f) d0fVar.a());
            cue cueVar2 = (cue) qteVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            jye jyeVar = (jye) this.b;
            if (i != 0) {
                yxe yxeVar = (yxe) jyeVar.g();
                yxeVar.b();
                jye.r((jye) yxeVar.b, j);
                jyeVar = (jye) yxeVar.a();
            }
            L(cueVar2, jyeVar);
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(cue cueVar, int i, long j, boolean z) {
        try {
            yxe yxeVar = (yxe) ((jye) this.b).g();
            yxeVar.b();
            jye.p((jye) yxeVar.b, i);
            this.b = (jye) yxeVar.a();
            qte qteVar = (qte) cueVar.g();
            d0f d0fVar = (d0f) cueVar.o().g();
            d0fVar.b();
            d1f.n((d1f) d0fVar.b, z);
            qteVar.b();
            cue.r((cue) qteVar.b, (d1f) d0fVar.a());
            cue cueVar2 = (cue) qteVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            jye jyeVar = (jye) this.b;
            if (i2 != 0) {
                yxe yxeVar2 = (yxe) jyeVar.g();
                yxeVar2.b();
                jye.r((jye) yxeVar2.b, j);
                jyeVar = (jye) yxeVar2.a();
            }
            L(cueVar2, jyeVar);
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(twe tweVar) {
        try {
            j1f t = r1f.t();
            t.c((jye) this.b);
            t.b();
            r1f.p((r1f) t.b, tweVar);
            ((m41) this.c).o((r1f) t.a());
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(x2f x2fVar) {
        try {
            j1f t = r1f.t();
            t.c((jye) this.b);
            t.b();
            r1f.r((r1f) t.b, x2fVar);
            ((m41) this.c).o((r1f) t.a());
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void J(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dkb.J(float, int):void");
    }

    public final void K(m3f m3fVar) {
        if (m3fVar == null) {
            return;
        }
        try {
            j1f t = r1f.t();
            t.c((jye) this.b);
            t.b();
            r1f.s((r1f) t.b, m3fVar);
            ((m41) this.c).o((r1f) t.a());
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(cue cueVar, jye jyeVar) {
        if (cueVar == null) {
            return;
        }
        try {
            j1f t = r1f.t();
            t.c(jyeVar);
            t.b();
            r1f.n((r1f) t.b, cueVar);
            ((m41) this.c).o((r1f) t.a());
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(cve cveVar, jye jyeVar) {
        try {
            j1f t = r1f.t();
            t.c(jyeVar);
            t.b();
            r1f.o((r1f) t.b, cveVar);
            ((m41) this.c).o((r1f) t.a());
        } catch (Throwable th) {
            wtd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void a(String str, String str2) {
        lvc lvcVar = (lvc) this.c;
        eq3 eq3Var = (eq3) this.b;
        if (!lvcVar.K) {
            if (eq3Var == lvcVar.f) {
                lvcVar.a(str, str2);
            }
        } else if (eq3Var == lvcVar.V) {
            lvcVar.V = null;
            if (!str.isEmpty()) {
                lvcVar.v(eq3Var, str);
            }
            lvcVar.f();
            ef4.b("VoiceLive: field: final words in (" + lvcVar.M.size() + " words)");
            lvcVar.p();
        } else if (eq3Var != lvcVar.f) {
        } else {
            ef4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                lvcVar.v(eq3Var, str);
            }
            lvcVar.f = null;
            if (ebf.a == lvcVar) {
                ebf.a = null;
            }
            lvcVar.d = null;
            lvcVar.e = null;
            lvcVar.f();
            lvcVar.p();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 11:
                wfd wfdVar = new wfd((sd4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                nfd nfdVar = (nfd) ((lgd) obj).k();
                Parcel c = nfdVar.c();
                bfd.c(c, wfdVar);
                bfd.b(c, (so) this.c);
                nfdVar.d(c, 1);
                return;
            case 14:
                n(obj, obj2);
                return;
            default:
                asd asdVar = (asd) this.b;
                String str = (String) this.c;
                iuf iufVar = (iuf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (asdVar.G == 2) {
                    z = true;
                }
                n4f.j("Not connected to device", z);
                wjd wjdVar = (wjd) iufVar.k();
                Parcel R = wjdVar.R();
                R.writeString(str);
                wjdVar.W(R, 5);
                synchronized (asdVar.t) {
                    if (asdVar.q != null) {
                        taskCompletionSource.setException(gzd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        asdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(l48 l48Var) {
        wdc wdcVar = (wdc) this.c;
        SparseArray sparseArray = wdcVar.h;
        af1 af1Var = (af1) this.b;
        if (l48Var.A() == 0 && (l48Var.A() & 128) != 0) {
            l48Var.O(6);
            int a = l48Var.a() / 4;
            for (int i = 0; i < a; i++) {
                l48Var.k(0, 4, af1Var.b);
                af1Var.l(0);
                int f = af1Var.f(16);
                af1Var.n(3);
                if (f == 0) {
                    af1Var.n(13);
                } else {
                    int f2 = af1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new f5a(new p9c(wdcVar, f2)));
                        wdcVar.n++;
                    }
                }
            }
            if (wdcVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        eq3 eq3Var = (eq3) this.b;
        lvc lvcVar = (lvc) this.c;
        if (eq3Var == lvcVar.f) {
            String[] g = dp3.g(strArr, fArr, i);
            lvcVar.J = g;
            ovc ovcVar = lvcVar.h;
            if (ovcVar != null) {
                ovcVar.setDetected(g);
            }
            dvc dvcVar = lvcVar.L;
            if (dvcVar != null) {
                dvcVar.setDetected(lvcVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        eq3 eq3Var = (eq3) this.b;
        lvc lvcVar = (lvc) this.c;
        if (eq3Var == lvcVar.f) {
            lvcVar.e(f);
        }
    }

    @Override
    public final void f(String str, long j, int i, rld rldVar, long j2, long j3) {
        ((zld) this.c).g = null;
        gmd gmdVar = (gmd) this.b;
        if (gmdVar != null) {
            gmdVar.f(str, j, i, rldVar, j2, j3);
        }
    }

    @Override
    public final void g(Bitmap bitmap) {
        wqb wqbVar = (wqb) this.b;
        wqbVar.c = bitmap;
        zhf zhfVar = (zhf) this.c;
        zhfVar.l = wqbVar;
        zhfVar.b();
    }

    @Override
    public final void h(String str) {
        ((lvc) this.c).o((eq3) this.b, str, -1);
    }

    @Override
    public final void i(String str, long j, long j2, long j3) {
        gmd gmdVar = (gmd) this.b;
        if (gmdVar != null) {
            gmdVar.i(str, j, j2, j3);
        }
    }

    @Override
    public final void j(int i, String str) {
        ((lvc) this.c).o((eq3) this.b, str, i);
    }

    @Override
    public final void k(String str) {
        eq3 eq3Var = (eq3) this.b;
        lvc lvcVar = (lvc) this.c;
        if (eq3Var == lvcVar.f) {
            lvcVar.k(str);
        }
    }

    @Override
    public final rlb l(int i, int i2, byte[] bArr) {
        return io9.c(this, bArr, i2);
    }

    @Override
    public final void m(byte[] r19, int r20, int r21, defpackage.amb r22, defpackage.kv2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dkb.m(byte[], int, int, amb, kv2):void");
    }

    public final void o(ue9 ue9Var, e79 e79Var) {
        ct ctVar = (ct) this.b;
        dpc dpcVar = (dpc) ctVar.get(ue9Var);
        if (dpcVar == null) {
            dpcVar = dpc.a();
            ctVar.put(ue9Var, dpcVar);
        }
        dpcVar.c = e79Var;
        dpcVar.a |= 8;
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        me1 me1Var;
        boolean z3;
        String str;
        qpd qpdVar = (qpd) this.b;
        me1 me1Var2 = (me1) this.c;
        t07 t07Var = qpdVar.b;
        ui6 ui6Var = qpd.i;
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
            ui6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ui6Var.a, ui6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(me1Var2.y)));
                if (!z && me1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (t07Var == null && (me1Var = qpdVar.c) != null) {
                    boolean z4 = me1Var.w;
                    boolean z5 = me1Var.s;
                    u07 u07Var = new u07();
                    if (Build.VERSION.SDK_INT >= 30) {
                        u07Var.b = z2;
                        u07Var.d = z4;
                        u07Var.c = z5;
                    }
                    t07.i(new v07(u07Var));
                    Log.i(ui6Var.a, ui6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(qpdVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        yqd yqdVar = qpdVar.e;
                        n4f.h(yqdVar);
                        wod wodVar = new wod(yqdVar);
                        t07.b();
                        t07.c().f = wodVar;
                        fif.a(hef.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(ui6Var.a, ui6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(me1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (t07Var == null) {
        }
    }

    @Override
    public final int p() {
        return 1;
    }

    public final void q(ob3 ob3Var) {
        synchronized (ob3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new lnc(this, ob3Var, (byte) 1));
        }
    }

    public final String r(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((onb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return qnb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final java.lang.Integer s(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dkb.s(java.lang.String):java.lang.Integer");
    }

    public final boolean t() {
        pyc pycVar = (pyc) this.c;
        if (pycVar.R0 <= 0.0f && !pycVar.u0()) {
            return false;
        }
        return true;
    }

    @Override
    public final Object then(Task task) {
        lw9 lw9Var = (lw9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return lw9Var.d(bundle).onSuccessTask(pq3.d, djd.a);
        }
        return task;
    }

    public final e79 u(ue9 ue9Var, int i) {
        dpc dpcVar;
        e79 e79Var;
        ct ctVar = (ct) this.b;
        int d = ctVar.d(ue9Var);
        if (d >= 0 && (dpcVar = (dpc) ctVar.i(d)) != null) {
            int i2 = dpcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                dpcVar.a = i3;
                if (i == 4) {
                    e79Var = dpcVar.b;
                } else if (i == 8) {
                    e79Var = dpcVar.c;
                } else {
                    zf6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ctVar.g(d);
                    dpcVar.a = 0;
                    dpcVar.b = null;
                    dpcVar.c = null;
                    dpc.d.s0(dpcVar);
                }
                return e79Var;
            }
        }
        return null;
    }

    public final void v(ue9 ue9Var) {
        dpc dpcVar = (dpc) ((ct) this.b).get(ue9Var);
        if (dpcVar == null) {
            return;
        }
        dpcVar.a &= -2;
    }

    public final void w(ue9 ue9Var) {
        ct ctVar = (ct) this.b;
        lm6 lm6Var = (lm6) this.c;
        int m = lm6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (ue9Var == lm6Var.n(m)) {
                Object[] objArr = lm6Var.c;
                Object obj = objArr[m];
                Object obj2 = rnd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    lm6Var.a = true;
                }
            } else {
                m--;
            }
        }
        dpc dpcVar = (dpc) ctVar.get(ue9Var);
        if (dpcVar != null) {
            ctVar.remove(ue9Var);
            dpcVar.a = 0;
            dpcVar.b = null;
            dpcVar.c = null;
            dpc.d.s0(dpcVar);
        }
    }

    public final void x(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new tcb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void y(ync yncVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new umc(this, yncVar, (byte) 5));
        }
    }

    public final int z(Context context, w35 w35Var) {
        n4f.h(context);
        n4f.h(w35Var);
        int i = 0;
        if (!w35Var.v()) {
            return 0;
        }
        int i2 = w35Var.i();
        int B = B(i2);
        if (B != -1) {
            return B;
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
                i = ((c45) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void c(h0c h0cVar, ga4 ga4Var, ydc ydcVar) {
    }

    public dkb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public dkb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public dkb(Context context) {
        this.a = (byte) 25;
        this.c = new AtomicLong(-1L);
        this.b = new a45(context, sd4.o, new urb("mlkit:vision"), z35.c);
    }

    public dkb(Context context, jye jyeVar) {
        this.a = (byte) 17;
        m41 m41Var = new m41((byte) 12);
        try {
            vcc.b(context);
            m41Var.c = vcc.a().c(p61.e).a("PLAY_BILLING_LIBRARY", new r54("proto"), new Object());
        } catch (Throwable unused) {
            m41Var.b = true;
        }
        this.c = m41Var;
        this.b = jyeVar;
    }

    public dkb(IBinder iBinder) {
        this.a = (byte) 24;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new h0e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public dkb(c0e c0eVar) {
        this.a = (byte) 22;
        this.c = new Object();
        this.b = c0eVar;
        fff.O3();
    }

    public dkb(c45 c45Var) {
        this.a = (byte) 10;
        this.b = new SparseIntArray();
        n4f.h(c45Var);
        this.c = c45Var;
    }

    public dkb(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new l48();
                this.c = new q7d();
                return;
            case 8:
            default:
                this.b = new xsa(0);
                this.c = new lm6();
                return;
            case 9:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    public dkb(Handler handler, mnc mncVar) {
        this.a = (byte) 3;
        if (mncVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = mncVar;
    }

    public dkb(lvc lvcVar) {
        this.a = (byte) 5;
        this.c = lvcVar;
    }

    public dkb(wdc wdcVar) {
        this.a = (byte) 2;
        this.c = wdcVar;
        this.b = new af1(4, new byte[4]);
    }

    public dkb(byte b, boolean z) {
        this.a = b;
    }
}

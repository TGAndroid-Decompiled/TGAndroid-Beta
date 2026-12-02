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
public final class qib implements w3a, cq3, okb, ta4, cf9, rkd, OnCompleteListener, nud, igd, Continuation {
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

    public final void A(nse nseVar, long j, boolean z) {
        try {
            bse bseVar = (bse) nseVar.g();
            nye nyeVar = (nye) nseVar.o().g();
            nyeVar.b();
            nze.n((nze) nyeVar.b, z);
            bseVar.b();
            nse.r((nse) bseVar.b, (nze) nyeVar.a());
            nse nseVar2 = (nse) bseVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            twe tweVar = (twe) this.b;
            if (i != 0) {
                iwe iweVar = (iwe) tweVar.g();
                iweVar.b();
                twe.r((twe) iweVar.b, j);
                tweVar = (twe) iweVar.a();
            }
            I(nseVar2, tweVar);
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void B(nse nseVar, int i, long j, boolean z) {
        try {
            iwe iweVar = (iwe) ((twe) this.b).g();
            iweVar.b();
            twe.p((twe) iweVar.b, i);
            this.b = (twe) iweVar.a();
            bse bseVar = (bse) nseVar.g();
            nye nyeVar = (nye) nseVar.o().g();
            nyeVar.b();
            nze.n((nze) nyeVar.b, z);
            bseVar.b();
            nse.r((nse) bseVar.b, (nze) nyeVar.a());
            nse nseVar2 = (nse) bseVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            twe tweVar = (twe) this.b;
            if (i2 != 0) {
                iwe iweVar2 = (iwe) tweVar.g();
                iweVar2.b();
                twe.r((twe) iweVar2.b, j);
                tweVar = (twe) iweVar2.a();
            }
            I(nseVar2, tweVar);
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(dve dveVar) {
        try {
            tze t = b0f.t();
            t.c((twe) this.b);
            t.b();
            b0f.p((b0f) t.b, dveVar);
            ((l41) this.c).o((b0f) t.a());
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        o9d o9dVar = (o9d) this.c;
        o9dVar.c.a(f);
        o9dVar.d.a(f);
        o9dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override
    public final void E(byte[] r19, int r20, int r21, defpackage.nkb r22, defpackage.kv2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qib.E(byte[], int, int, nkb, kv2):void");
    }

    public final void F(h1f h1fVar) {
        try {
            tze t = b0f.t();
            t.c((twe) this.b);
            t.b();
            b0f.r((b0f) t.b, h1fVar);
            ((l41) this.c).o((b0f) t.a());
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void G(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qib.G(float, int):void");
    }

    public final void H(w1f w1fVar) {
        if (w1fVar == null) {
            return;
        }
        try {
            tze t = b0f.t();
            t.c((twe) this.b);
            t.b();
            b0f.s((b0f) t.b, w1fVar);
            ((l41) this.c).o((b0f) t.a());
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(nse nseVar, twe tweVar) {
        if (nseVar == null) {
            return;
        }
        try {
            tze t = b0f.t();
            t.c(tweVar);
            t.b();
            b0f.n((b0f) t.b, nseVar);
            ((l41) this.c).o((b0f) t.a());
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(nte nteVar, twe tweVar) {
        try {
            tze t = b0f.t();
            t.c(tweVar);
            t.b();
            b0f.o((b0f) t.b, nteVar);
            ((l41) this.c).o((b0f) t.a());
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final int K() {
        return 1;
    }

    @Override
    public final void a(String str, String str2) {
        wtc wtcVar = (wtc) this.c;
        dq3 dq3Var = (dq3) this.b;
        if (!wtcVar.K) {
            if (dq3Var == wtcVar.f) {
                wtcVar.a(str, str2);
            }
        } else if (dq3Var == wtcVar.V) {
            wtcVar.V = null;
            if (!str.isEmpty()) {
                wtcVar.v(dq3Var, str);
            }
            wtcVar.g();
            ve4.b("VoiceLive: field: final words in (" + wtcVar.M.size() + " words)");
            wtcVar.p();
        } else if (dq3Var != wtcVar.f) {
        } else {
            ve4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                wtcVar.v(dq3Var, str);
            }
            wtcVar.f = null;
            if (n9f.a == wtcVar) {
                n9f.a = null;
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
                ied iedVar = new ied((jd4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                zdd zddVar = (zdd) ((wed) obj).k();
                Parcel c = zddVar.c();
                ndd.c(c, iedVar);
                ndd.b(c, (ro) this.c);
                zddVar.d(c, 1);
                return;
            case 14:
                j(obj, obj2);
                return;
            default:
                lqd lqdVar = (lqd) this.b;
                String str = (String) this.c;
                tsf tsfVar = (tsf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (lqdVar.G == 2) {
                    z = true;
                }
                v2f.j("Not connected to device", z);
                iid iidVar = (iid) tsfVar.k();
                Parcel R = iidVar.R();
                R.writeString(str);
                iidVar.W(R, 5);
                synchronized (lqdVar.t) {
                    if (lqdVar.q != null) {
                        taskCompletionSource.setException(rxd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        lqdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(d38 d38Var) {
        hcc hccVar = (hcc) this.c;
        SparseArray sparseArray = hccVar.h;
        ze1 ze1Var = (ze1) this.b;
        if (d38Var.A() == 0 && (d38Var.A() & 128) != 0) {
            d38Var.O(6);
            int a = d38Var.a() / 4;
            for (int i = 0; i < a; i++) {
                d38Var.k(0, 4, ze1Var.b);
                ze1Var.l(0);
                int f = ze1Var.f(16);
                ze1Var.n(3);
                if (f == 0) {
                    ze1Var.n(13);
                } else {
                    int f2 = ze1Var.f(13);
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
    public final void b0(String str, long j, int i, ckd ckdVar, long j2, long j3) {
        ((kkd) this.c).g = null;
        rkd rkdVar = (rkd) this.b;
        if (rkdVar != null) {
            rkdVar.b0(str, j, i, ckdVar, j2, j3);
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        dq3 dq3Var = (dq3) this.b;
        wtc wtcVar = (wtc) this.c;
        if (dq3Var == wtcVar.f) {
            String[] j = cp3.j(strArr, fArr, i);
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
        dq3 dq3Var = (dq3) this.b;
        wtc wtcVar = (wtc) this.c;
        if (dq3Var == wtcVar.f) {
            wtcVar.e(f);
        }
    }

    @Override
    public final void f(String str) {
        ((wtc) this.c).o((dq3) this.b, str, -1);
    }

    @Override
    public final void g(Bitmap bitmap) {
        jpb jpbVar = (jpb) this.b;
        jpbVar.c = bitmap;
        lgf lgfVar = (lgf) this.c;
        lgfVar.l = jpbVar;
        lgfVar.b();
    }

    @Override
    public final void h(int i, String str) {
        ((wtc) this.c).o((dq3) this.b, str, i);
    }

    @Override
    public final void i(String str) {
        dq3 dq3Var = (dq3) this.b;
        wtc wtcVar = (wtc) this.c;
        if (dq3Var == wtcVar.f) {
            wtcVar.i(str);
        }
    }

    public final void k(pd9 pd9Var, w59 w59Var) {
        bt btVar = (bt) this.b;
        onc oncVar = (onc) btVar.get(pd9Var);
        if (oncVar == null) {
            oncVar = onc.a();
            btVar.put(pd9Var, oncVar);
        }
        oncVar.c = w59Var;
        oncVar.a |= 8;
    }

    public final void l(ob3 ob3Var) {
        synchronized (ob3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new wlc(this, ob3Var, (byte) 1));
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
        le1 le1Var;
        boolean z3;
        String str;
        bod bodVar = (bod) this.b;
        le1 le1Var2 = (le1) this.c;
        i07 i07Var = bodVar.b;
        ji6 ji6Var = bod.i;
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
            ji6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ji6Var.a, ji6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(le1Var2.y)));
                if (!z && le1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i07Var == null && (le1Var = bodVar.c) != null) {
                    boolean z4 = le1Var.w;
                    boolean z5 = le1Var.s;
                    j07 j07Var = new j07();
                    if (Build.VERSION.SDK_INT >= 30) {
                        j07Var.b = z2;
                        j07Var.d = z4;
                        j07Var.c = z5;
                    }
                    i07.i(new k07(j07Var));
                    Log.i(ji6Var.a, ji6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(bodVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        jpd jpdVar = bodVar.e;
                        v2f.h(jpdVar);
                        hnd hndVar = new hnd(jpdVar);
                        i07.b();
                        i07.c().f = hndVar;
                        rgf.a(tcf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(ji6Var.a, ji6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(le1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (i07Var == null) {
        }
    }

    public final w59 p(pd9 pd9Var, int i) {
        onc oncVar;
        w59 w59Var;
        bt btVar = (bt) this.b;
        int d = btVar.d(pd9Var);
        if (d >= 0 && (oncVar = (onc) btVar.i(d)) != null) {
            int i2 = oncVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                oncVar.a = i3;
                if (i == 4) {
                    w59Var = oncVar.b;
                } else if (i == 8) {
                    w59Var = oncVar.c;
                } else {
                    of6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    btVar.g(d);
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
        onc oncVar = (onc) ((bt) this.b).get(pd9Var);
        if (oncVar == null) {
            return;
        }
        oncVar.a &= -2;
    }

    public final void r(pd9 pd9Var) {
        bt btVar = (bt) this.b;
        am6 am6Var = (am6) this.c;
        int m = am6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (pd9Var == am6Var.n(m)) {
                Object[] objArr = am6Var.c;
                Object obj = objArr[m];
                Object obj2 = cmd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    am6Var.a = true;
                }
            } else {
                m--;
            }
        }
        onc oncVar = (onc) btVar.get(pd9Var);
        if (oncVar != null) {
            btVar.remove(pd9Var);
            oncVar.a = 0;
            oncVar.b = null;
            oncVar.c = null;
            onc.d.r0(oncVar);
        }
    }

    @Override
    public final ekb s(int i, int i2, byte[] bArr) {
        return dn9.c(this, bArr, i2);
    }

    public final void t(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ebb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        rkd rkdVar = (rkd) this.b;
        if (rkdVar != null) {
            rkdVar.t0(str, j, j2, j3);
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
            return ev9Var.d(bundle).onSuccessTask(oq3.d, phd.a);
        }
        return task;
    }

    public final void u(imc imcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new cac(this, imcVar, (byte) 24));
        }
    }

    public final int v(Context context, n35 n35Var) {
        v2f.h(context);
        v2f.h(n35Var);
        int i = 0;
        if (!n35Var.v()) {
            return 0;
        }
        int i2 = n35Var.i();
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
                i = ((t35) this.c).c(context, i2);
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new no(status));
            }
        }
    }

    public final void y(nse nseVar) {
        try {
            I(nseVar, (twe) this.b);
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void z(nse nseVar, int i, long j) {
        try {
            iwe iweVar = (iwe) ((twe) this.b).g();
            iweVar.b();
            twe.p((twe) iweVar.b, i);
            twe tweVar = (twe) iweVar.a();
            this.b = tweVar;
            if (j != 0) {
                iwe iweVar2 = (iwe) tweVar.g();
                iweVar2.b();
                twe.r((twe) iweVar2.b, j);
                tweVar = (twe) iweVar2.a();
            }
            I(nseVar, tweVar);
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void c(syb sybVar, ha4 ha4Var, jcc jccVar) {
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
        this.b = new r35(context, jd4.o, new hqb("mlkit:vision"), q35.c);
    }

    public qib(Context context, twe tweVar) {
        this.a = (byte) 17;
        l41 l41Var = new l41((byte) 12);
        try {
            gbc.b(context);
            l41Var.c = gbc.a().c(o61.e).a("PLAY_BILLING_LIBRARY", new q54("proto"), new Object());
        } catch (Throwable unused) {
            l41Var.b = true;
        }
        this.c = l41Var;
        this.b = tweVar;
    }

    public qib(IBinder iBinder) {
        this.a = (byte) 24;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new syd(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public qib(nyd nydVar) {
        this.a = (byte) 22;
        this.c = new Object();
        this.b = nydVar;
        rdf.O3();
    }

    public qib(t35 t35Var) {
        this.a = (byte) 10;
        this.b = new SparseIntArray();
        v2f.h(t35Var);
        this.c = t35Var;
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
                this.c = new am6();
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
        this.b = new ze1(4, new byte[4]);
    }

    public qib(byte b, boolean z) {
        this.a = b;
    }
}

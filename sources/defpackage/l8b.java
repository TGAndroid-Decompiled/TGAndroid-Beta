package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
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
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.xml.sax.Attributes;
public final class l8b implements hrb, jga, qu3, uyb, ag4, cr9, glf, ia4, OnCompleteListener, cvf, dhf, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public l8b(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new te8();
                this.c = new s6f();
                return;
            case 11:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
            case 16:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            default:
                this.b = new x4b(0);
                this.c = new fv6();
                return;
        }
    }

    private final void n(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l8b.n(java.lang.Object, java.lang.Object):void");
    }

    public static l8b y(char c) {
        return new l8b(new qs8(new cn1(c, (byte) 0), (byte) 17));
    }

    public final void A(pp9 pp9Var) {
        wne wneVar = (wne) ((pu) this.b).get(pp9Var);
        if (wneVar == null) {
            return;
        }
        wneVar.a &= -2;
    }

    public final void B(pp9 pp9Var) {
        pu puVar = (pu) this.b;
        fv6 fv6Var = (fv6) this.c;
        int m = fv6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (pp9Var == fv6Var.n(m)) {
                Object[] objArr = fv6Var.c;
                Object obj = objArr[m];
                Object obj2 = umf.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    fv6Var.a = true;
                }
            } else {
                m--;
            }
        }
        wne wneVar = (wne) puVar.get(pp9Var);
        if (wneVar != null) {
            puVar.remove(pp9Var);
            wneVar.a = 0;
            wneVar.b = null;
            wneVar.c = null;
            wne.d.x0(wneVar);
        }
    }

    public final void C(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new nya(this, obj, SystemClock.elapsedRealtime(), (byte) 19));
        }
    }

    public final List D(CharSequence charSequence) {
        charSequence.getClass();
        k8b k8bVar = new k8b((qs8) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (k8bVar.hasNext()) {
            arrayList.add((String) k8bVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final void E(rme rmeVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new mge(this, rmeVar, (byte) 17));
        }
    }

    public final int F(Context context, sb5 sb5Var) {
        g4h.h(context);
        g4h.h(sb5Var);
        int i = 0;
        if (!sb5Var.v()) {
            return 0;
        }
        int i2 = sb5Var.i();
        int G = G(i2);
        if (G != -1) {
            return G;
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
                i = ((xb5) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int G(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void H(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new aq(status));
            }
        }
    }

    public final void I(zsg zsgVar) {
        try {
            Q(zsgVar, (fxg) this.b);
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(zsg zsgVar, int i, long j) {
        try {
            uwg uwgVar = (uwg) ((fxg) this.b).g();
            uwgVar.b();
            fxg.p((fxg) uwgVar.b, i);
            fxg fxgVar = (fxg) uwgVar.a();
            this.b = fxgVar;
            if (j != 0) {
                uwg uwgVar2 = (uwg) fxgVar.g();
                uwgVar2.b();
                fxg.r((fxg) uwgVar2.b, j);
                fxgVar = (fxg) uwgVar2.a();
            }
            Q(zsgVar, fxgVar);
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(zsg zsgVar, long j, boolean z) {
        try {
            nsg nsgVar = (nsg) zsgVar.g();
            zyg zygVar = (zyg) zsgVar.o().g();
            zygVar.b();
            zzg.n((zzg) zygVar.b, z);
            nsgVar.b();
            zsg.r((zsg) nsgVar.b, (zzg) zygVar.a());
            zsg zsgVar2 = (zsg) nsgVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            fxg fxgVar = (fxg) this.b;
            if (i != 0) {
                uwg uwgVar = (uwg) fxgVar.g();
                uwgVar.b();
                fxg.r((fxg) uwgVar.b, j);
                fxgVar = (fxg) uwgVar.a();
            }
            Q(zsgVar2, fxgVar);
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(zsg zsgVar, int i, long j, boolean z) {
        try {
            uwg uwgVar = (uwg) ((fxg) this.b).g();
            uwgVar.b();
            fxg.p((fxg) uwgVar.b, i);
            this.b = (fxg) uwgVar.a();
            nsg nsgVar = (nsg) zsgVar.g();
            zyg zygVar = (zyg) zsgVar.o().g();
            zygVar.b();
            zzg.n((zzg) zygVar.b, z);
            nsgVar.b();
            zsg.r((zsg) nsgVar.b, (zzg) zygVar.a());
            zsg zsgVar2 = (zsg) nsgVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            fxg fxgVar = (fxg) this.b;
            if (i2 != 0) {
                uwg uwgVar2 = (uwg) fxgVar.g();
                uwgVar2.b();
                fxg.r((fxg) uwgVar2.b, j);
                fxgVar = (fxg) uwgVar2.a();
            }
            Q(zsgVar2, fxgVar);
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(pvg pvgVar) {
        try {
            f0h t = o0h.t();
            t.c((fxg) this.b);
            t.b();
            o0h.p((o0h) t.b, pvgVar);
            ((h61) this.c).p((o0h) t.a());
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void N(t1h t1hVar) {
        try {
            f0h t = o0h.t();
            t.c((fxg) this.b);
            t.b();
            o0h.r((o0h) t.b, t1hVar);
            ((h61) this.c).p((o0h) t.a());
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void O(i2h i2hVar) {
        if (i2hVar == null) {
            return;
        }
        try {
            f0h t = o0h.t();
            t.c((fxg) this.b);
            t.b();
            o0h.s((o0h) t.b, i2hVar);
            ((h61) this.c).p((o0h) t.a());
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        eaf eafVar = (eaf) this.c;
        eafVar.c.a(f);
        eafVar.d.a(f);
        eafVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void Q(zsg zsgVar, fxg fxgVar) {
        if (zsgVar == null) {
            return;
        }
        try {
            f0h t = o0h.t();
            t.c(fxgVar);
            t.b();
            o0h.n((o0h) t.b, zsgVar);
            ((h61) this.c).p((o0h) t.a());
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void R(ztg ztgVar, fxg fxgVar) {
        try {
            f0h t = o0h.t();
            t.c(fxgVar);
            t.b();
            o0h.o((o0h) t.b, ztgVar);
            ((h61) this.c).p((o0h) t.a());
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void a(te8 te8Var) {
        tae taeVar = (tae) this.c;
        SparseArray sparseArray = taeVar.h;
        xg1 xg1Var = (xg1) this.b;
        if (te8Var.A() == 0 && (te8Var.A() & 128) != 0) {
            te8Var.O(6);
            int a = te8Var.a() / 4;
            for (int i = 0; i < a; i++) {
                te8Var.k(0, 4, xg1Var.b);
                xg1Var.l(0);
                int f = xg1Var.f(16);
                xg1Var.n(3);
                if (f == 0) {
                    xg1Var.n(13);
                } else {
                    int f2 = xg1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new kga(new wx6(taeVar, f2)));
                        taeVar.n++;
                    }
                }
            }
            if (taeVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 13:
                zef zefVar = new zef((aj4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                qef qefVar = (qef) ((pff) obj).k();
                Parcel c = qefVar.c();
                eef.c(c, zefVar);
                eef.b(c, (eq) this.c);
                qefVar.d(c, 1);
                return;
            case 17:
                n(obj, obj2);
                return;
            default:
                yqf yqfVar = (yqf) this.b;
                String str = (String) this.c;
                eth ethVar = (eth) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (yqfVar.G == 2) {
                    z = true;
                }
                g4h.j("Not connected to device", z);
                zif zifVar = (zif) ethVar.k();
                Parcel R = zifVar.R();
                R.writeString(str);
                zifVar.W(R, 5);
                synchronized (yqfVar.t) {
                    if (yqfVar.q != null) {
                        taskCompletionSource.setException(pyf.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        yqfVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final ia4 c(Class cls, t68 t68Var) {
        ((HashMap) this.b).put(cls, t68Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final void e(String str, String str2) {
        String str3;
        lue lueVar = (lue) this.c;
        ru3 ru3Var = (ru3) this.b;
        if (ru3Var != null && ru3Var == lueVar.K) {
            if (!str.isEmpty()) {
                lueVar.y(ru3Var, str);
            }
            if (str2 != null) {
                str3 = " error=".concat(str2);
            } else {
                str3 = "";
            }
            mk4.b("VoiceLive: field: sent voice's last words in".concat(str3));
            lueVar.h(false);
        } else if (!lueVar.Q) {
            if (ru3Var == lueVar.f) {
                lueVar.e(str, str2);
            }
        } else if (ru3Var == lueVar.b0) {
            lueVar.b0 = null;
            if (!str.isEmpty()) {
                lueVar.y(ru3Var, str);
            }
            lueVar.c();
            mk4.b("VoiceLive: field: final words in (" + lueVar.S.size() + " words)");
            lueVar.r();
        } else if (ru3Var != lueVar.f) {
        } else {
            mk4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                lueVar.y(ru3Var, str);
            }
            lueVar.f = null;
            if (zah.a == lueVar) {
                zah.a = null;
            }
            lueVar.d = null;
            lueVar.e = null;
            lueVar.c();
            lueVar.r();
        }
    }

    @Override
    public final void e0(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l8b.e0(float, int):void");
    }

    @Override
    public final void f(String[] strArr, float[] fArr, int i) {
        ru3 ru3Var = (ru3) this.b;
        lue lueVar = (lue) this.c;
        if (ru3Var == lueVar.f) {
            String[] d = nt3.d(strArr, fArr, i);
            lueVar.P = d;
            oue oueVar = lueVar.h;
            if (oueVar != null) {
                oueVar.setDetected(d);
            }
            bue bueVar = lueVar.R;
            if (bueVar != null) {
                bueVar.setDetected(lueVar.P);
            }
        }
    }

    @Override
    public final void g(float f) {
        ru3 ru3Var = (ru3) this.b;
        lue lueVar = (lue) this.c;
        if (ru3Var == lueVar.f) {
            lueVar.g(f);
        }
    }

    @Override
    public final void h(Bitmap bitmap) {
        x5b x5bVar = (x5b) this.b;
        x5bVar.c = bitmap;
        wgh wghVar = (wgh) this.c;
        wghVar.l = x5bVar;
        wghVar.b();
    }

    @Override
    public final void i(String str) {
        ((lue) this.c).q((ru3) this.b, str, -1);
    }

    @Override
    public final void j(int i, String str) {
        ((lue) this.c).q((ru3) this.b, str, i);
    }

    @Override
    public final String k() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        glf glfVar = (glf) this.b;
        if (glfVar != null) {
            glfVar.l(str, j, j2, j3);
        }
    }

    @Override
    public final void m(String str) {
        ru3 ru3Var = (ru3) this.b;
        lue lueVar = (lue) this.c;
        if (ru3Var == lueVar.f) {
            lueVar.m(str);
        }
    }

    @Override
    public final Closeable o(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        kg1 kg1Var;
        boolean z3;
        String str;
        oof oofVar = (oof) this.b;
        kg1 kg1Var2 = (kg1) this.c;
        n97 n97Var = oofVar.b;
        lr6 lr6Var = oof.i;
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
            lr6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(lr6Var.a, lr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(kg1Var2.y)));
                if (!z && kg1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (n97Var == null && (kg1Var = oofVar.c) != null) {
                    boolean z4 = kg1Var.w;
                    boolean z5 = kg1Var.s;
                    o97 o97Var = new o97();
                    if (Build.VERSION.SDK_INT >= 30) {
                        o97Var.b = z2;
                        o97Var.d = z4;
                        o97Var.c = z5;
                    }
                    n97.i(new p97(o97Var));
                    Log.i(lr6Var.a, lr6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(oofVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        wpf wpfVar = oofVar.e;
                        g4h.h(wpfVar);
                        vnf vnfVar = new vnf(wpfVar);
                        n97.b();
                        n97.c().f = vnfVar;
                        chh.a(edh.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(lr6Var.a, lr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(kg1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (n97Var == null) {
        }
    }

    @Override
    public final jyb p(int i, int i2, byte[] bArr) {
        return ayb.d(this, bArr, i2);
    }

    public final void q(pp9 pp9Var, ai9 ai9Var) {
        pu puVar = (pu) this.b;
        wne wneVar = (wne) puVar.get(pp9Var);
        if (wneVar == null) {
            wneVar = wne.a();
            puVar.put(pp9Var, wneVar);
        }
        wneVar.c = ai9Var;
        wneVar.a |= 8;
    }

    public final void r(qe3 qe3Var) {
        synchronized (qe3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new cme(this, qe3Var, (byte) 1));
        }
    }

    public final String s(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((i0c) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return k0c.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final java.lang.Integer t(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l8b.t(java.lang.String):java.lang.Integer");
    }

    @Override
    public final Object then(Task task) {
        p7a p7aVar = (p7a) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return p7aVar.d(bundle).onSuccessTask(dv3.d, kve.a);
        }
        return task;
    }

    @Override
    public final void u(byte[] r19, int r20, int r21, defpackage.tyb r22, defpackage.fy2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l8b.u(byte[], int, int, tyb, fy2):void");
    }

    public final boolean v() {
        pxe pxeVar = (pxe) this.c;
        if (pxeVar.U0 <= 0.0f && !pxeVar.C0()) {
            return false;
        }
        return true;
    }

    @Override
    public final int w() {
        return 1;
    }

    @Override
    public final void x(String str, long j, int i, s8f s8fVar, long j2, long j3) {
        ((zkf) this.c).g = null;
        glf glfVar = (glf) this.b;
        if (glfVar != null) {
            glfVar.x(str, j, i, s8fVar, j2, j3);
        }
    }

    public final ai9 z(pp9 pp9Var, int i) {
        wne wneVar;
        ai9 ai9Var;
        pu puVar = (pu) this.b;
        int d = puVar.d(pp9Var);
        if (d >= 0 && (wneVar = (wne) puVar.i(d)) != null) {
            int i2 = wneVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                wneVar.a = i3;
                if (i == 4) {
                    ai9Var = wneVar.b;
                } else if (i == 8) {
                    ai9Var = wneVar.c;
                } else {
                    po6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    puVar.g(d);
                    wneVar.a = 0;
                    wneVar.b = null;
                    wneVar.c = null;
                    wne.d.x0(wneVar);
                }
                return ai9Var;
            }
        }
        return null;
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void b(ywd ywdVar, of4 of4Var, vae vaeVar) {
    }

    public l8b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public l8b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public l8b(Context context) {
        this.a = (byte) 28;
        this.c = new AtomicLong(-1L);
        this.b = new vb5(context, aj4.o, new wnd("mlkit:vision"), ub5.c);
    }

    public l8b(Context context, fxg fxgVar) {
        this.a = (byte) 20;
        h61 h61Var = new h61((byte) 14);
        try {
            s9e.b(context);
            h61Var.c = s9e.a().c(n81.e).a("PLAY_BILLING_LIBRARY", new la4("proto"), new Object());
        } catch (Throwable unused) {
            h61Var.b = true;
        }
        this.c = h61Var;
        this.b = fxgVar;
    }

    public l8b(IBinder iBinder) {
        this.a = (byte) 27;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new fzf(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public l8b(nof nofVar) {
        this.a = (byte) 25;
        this.c = new Object();
        this.b = nofVar;
        ceh.I1();
    }

    public l8b(xb5 xb5Var) {
        this.a = (byte) 12;
        this.b = new SparseIntArray();
        g4h.h(xb5Var);
        this.c = xb5Var;
    }

    public l8b(byte b, boolean z) {
        this.a = b;
    }

    public l8b(qs8 qs8Var) {
        this.a = (byte) 0;
        zm1 zm1Var = zm1.f;
        this.c = qs8Var;
        this.b = zm1Var;
    }

    public l8b(Handler handler, dme dmeVar) {
        this.a = (byte) 5;
        if (dmeVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = dmeVar;
    }

    public l8b(lue lueVar) {
        this.a = (byte) 7;
        this.c = lueVar;
    }

    public l8b(tae taeVar) {
        this.a = (byte) 4;
        this.c = taeVar;
        this.b = new xg1(4, new byte[4]);
    }

    public l8b(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 3;
        this.c = attributes;
        String k = k0c.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new i0c(k));
            return;
        }
        String k2 = k0c.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                i0c i0cVar = (i0c) hashMap.get(str.trim());
                if (i0cVar != null) {
                    ((ArrayList) this.b).add(i0cVar);
                }
            }
        }
    }
}

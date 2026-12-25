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
public final class t7b implements pqb, rfa, uu3, uxb, fg4, iq9, q0e, ma4, OnCompleteListener, mae, nwd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public t7b(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new yd8();
                this.c = new emd();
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
                this.b = new f4b(0);
                this.c = new jv6();
                return;
        }
    }

    private final void q(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7b.q(java.lang.Object, java.lang.Object):void");
    }

    public static t7b z(char c) {
        return new t7b(new ap8(new gn1(c, (byte) 0), (byte) 22));
    }

    public final gh9 A(vo9 vo9Var, int i) {
        f3d f3dVar;
        gh9 gh9Var;
        ru ruVar = (ru) this.b;
        int d = ruVar.d(vo9Var);
        if (d >= 0 && (f3dVar = (f3d) ruVar.i(d)) != null) {
            int i2 = f3dVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                f3dVar.a = i3;
                if (i == 4) {
                    gh9Var = f3dVar.b;
                } else if (i == 8) {
                    gh9Var = f3dVar.c;
                } else {
                    to6.k("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ruVar.g(d);
                    f3dVar.a = 0;
                    f3dVar.b = null;
                    f3dVar.c = null;
                    f3d.d.x0(f3dVar);
                }
                return gh9Var;
            }
        }
        return null;
    }

    public final void B(vo9 vo9Var) {
        f3d f3dVar = (f3d) ((ru) this.b).get(vo9Var);
        if (f3dVar == null) {
            return;
        }
        f3dVar.a &= -2;
    }

    public final void C(vo9 vo9Var) {
        ru ruVar = (ru) this.b;
        jv6 jv6Var = (jv6) this.c;
        int m = jv6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (vo9Var == jv6Var.n(m)) {
                Object[] objArr = jv6Var.c;
                Object obj = objArr[m];
                Object obj2 = e2e.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    jv6Var.a = true;
                }
            } else {
                m--;
            }
        }
        f3d f3dVar = (f3d) ruVar.get(vo9Var);
        if (f3dVar != null) {
            ruVar.remove(vo9Var);
            f3dVar.a = 0;
            f3dVar.b = null;
            f3dVar.c = null;
            f3d.d.x0(f3dVar);
        }
    }

    public final void D(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new wxa(this, obj, SystemClock.elapsedRealtime(), (byte) 19));
        }
    }

    public final List E(CharSequence charSequence) {
        charSequence.getClass();
        s7b s7bVar = new s7b((ap8) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (s7bVar.hasNext()) {
            arrayList.add((String) s7bVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final void F(a2d a2dVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new yvc(this, a2dVar, (byte) 15));
        }
    }

    public final int G(Context context, vb5 vb5Var) {
        rjf.h(context);
        rjf.h(vb5Var);
        int i = 0;
        if (!vb5Var.v()) {
            return 0;
        }
        int i2 = vb5Var.i();
        int H = H(i2);
        if (H != -1) {
            return H;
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
                i = ((ac5) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int H(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void I(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new cq(status));
            }
        }
    }

    public final void J(k8f k8fVar) {
        try {
            Q(k8fVar, (qcf) this.b);
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(k8f k8fVar, int i, long j) {
        try {
            fcf fcfVar = (fcf) ((qcf) this.b).g();
            fcfVar.b();
            qcf.p((qcf) fcfVar.b, i);
            qcf qcfVar = (qcf) fcfVar.a();
            this.b = qcfVar;
            if (j != 0) {
                fcf fcfVar2 = (fcf) qcfVar.g();
                fcfVar2.b();
                qcf.r((qcf) fcfVar2.b, j);
                qcfVar = (qcf) fcfVar2.a();
            }
            Q(k8fVar, qcfVar);
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(k8f k8fVar, long j, boolean z) {
        try {
            y7f y7fVar = (y7f) k8fVar.g();
            kef kefVar = (kef) k8fVar.o().g();
            kefVar.b();
            kff.n((kff) kefVar.b, z);
            y7fVar.b();
            k8f.r((k8f) y7fVar.b, (kff) kefVar.a());
            k8f k8fVar2 = (k8f) y7fVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            qcf qcfVar = (qcf) this.b;
            if (i != 0) {
                fcf fcfVar = (fcf) qcfVar.g();
                fcfVar.b();
                qcf.r((qcf) fcfVar.b, j);
                qcfVar = (qcf) fcfVar.a();
            }
            Q(k8fVar2, qcfVar);
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(k8f k8fVar, int i, long j, boolean z) {
        try {
            fcf fcfVar = (fcf) ((qcf) this.b).g();
            fcfVar.b();
            qcf.p((qcf) fcfVar.b, i);
            this.b = (qcf) fcfVar.a();
            y7f y7fVar = (y7f) k8fVar.g();
            kef kefVar = (kef) k8fVar.o().g();
            kefVar.b();
            kff.n((kff) kefVar.b, z);
            y7fVar.b();
            k8f.r((k8f) y7fVar.b, (kff) kefVar.a());
            k8f k8fVar2 = (k8f) y7fVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            qcf qcfVar = (qcf) this.b;
            if (i2 != 0) {
                fcf fcfVar2 = (fcf) qcfVar.g();
                fcfVar2.b();
                qcf.r((qcf) fcfVar2.b, j);
                qcfVar = (qcf) fcfVar2.a();
            }
            Q(k8fVar2, qcfVar);
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void N(abf abfVar) {
        try {
            qff t = zff.t();
            t.c((qcf) this.b);
            t.b();
            zff.p((zff) t.b, abfVar);
            ((l61) this.c).p((zff) t.a());
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void O(ehf ehfVar) {
        try {
            qff t = zff.t();
            t.c((qcf) this.b);
            t.b();
            zff.r((zff) t.b, ehfVar);
            ((l61) this.c).p((zff) t.a());
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void P(thf thfVar) {
        if (thfVar == null) {
            return;
        }
        try {
            qff t = zff.t();
            t.c((qcf) this.b);
            t.b();
            zff.s((zff) t.b, thfVar);
            ((l61) this.c).p((zff) t.a());
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void Q(k8f k8fVar, qcf qcfVar) {
        if (k8fVar == null) {
            return;
        }
        try {
            qff t = zff.t();
            t.c(qcfVar);
            t.b();
            zff.n((zff) t.b, k8fVar);
            ((l61) this.c).p((zff) t.a());
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void R(k9f k9fVar, qcf qcfVar) {
        try {
            qff t = zff.t();
            t.c(qcfVar);
            t.b();
            zff.o((zff) t.b, k9fVar);
            ((l61) this.c).p((zff) t.a());
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void a(yd8 yd8Var) {
        gqc gqcVar = (gqc) this.c;
        SparseArray sparseArray = gqcVar.h;
        bh1 bh1Var = (bh1) this.b;
        if (yd8Var.A() == 0 && (yd8Var.A() & 128) != 0) {
            yd8Var.O(6);
            int a = yd8Var.a() / 4;
            for (int i = 0; i < a; i++) {
                yd8Var.k(0, 4, bh1Var.b);
                bh1Var.l(0);
                int f = bh1Var.f(16);
                bh1Var.n(3);
                if (f == 0) {
                    bh1Var.n(13);
                } else {
                    int f2 = bh1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new sfa(new rlc(gqcVar, f2)));
                        gqcVar.n++;
                    }
                }
            }
            if (gqcVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 13:
                kud kudVar = new kud((fj4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                bud budVar = (bud) ((avd) obj).k();
                Parcel c = budVar.c();
                ptd.c(c, kudVar);
                ptd.b(c, (gq) this.c);
                budVar.d(c, 1);
                return;
            case 17:
                q(obj, obj2);
                return;
            default:
                i6e i6eVar = (i6e) this.b;
                String str = (String) this.c;
                o8g o8gVar = (o8g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (i6eVar.G == 2) {
                    z = true;
                }
                rjf.j("Not connected to device", z);
                jyd jydVar = (jyd) o8gVar.k();
                Parcel R = jydVar.R();
                R.writeString(str);
                jydVar.W(R, 5);
                synchronized (i6eVar.t) {
                    if (i6eVar.q != null) {
                        taskCompletionSource.setException(aee.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        i6eVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final ma4 c(Class cls, k68 k68Var) {
        ((HashMap) this.b).put(cls, k68Var);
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
        u9d u9dVar = (u9d) this.c;
        vu3 vu3Var = (vu3) this.b;
        if (vu3Var != null && vu3Var == u9dVar.K) {
            if (!str.isEmpty()) {
                u9dVar.y(vu3Var, str);
            }
            if (str2 != null) {
                str3 = " error=".concat(str2);
            } else {
                str3 = "";
            }
            rk4.b("VoiceLive: field: sent voice's last words in".concat(str3));
            u9dVar.h(false);
        } else if (!u9dVar.Q) {
            if (vu3Var == u9dVar.f) {
                u9dVar.e(str, str2);
            }
        } else if (vu3Var == u9dVar.b0) {
            u9dVar.b0 = null;
            if (!str.isEmpty()) {
                u9dVar.y(vu3Var, str);
            }
            u9dVar.c();
            rk4.b("VoiceLive: field: final words in (" + u9dVar.S.size() + " words)");
            u9dVar.r();
        } else if (vu3Var != u9dVar.f) {
        } else {
            rk4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                u9dVar.y(vu3Var, str);
            }
            u9dVar.f = null;
            if (gqf.a == u9dVar) {
                gqf.a = null;
            }
            u9dVar.d = null;
            u9dVar.e = null;
            u9dVar.c();
            u9dVar.r();
        }
    }

    @Override
    public final void f(String[] strArr, float[] fArr, int i) {
        vu3 vu3Var = (vu3) this.b;
        u9d u9dVar = (u9d) this.c;
        if (vu3Var == u9dVar.f) {
            String[] d = st3.d(strArr, fArr, i);
            u9dVar.P = d;
            x9d x9dVar = u9dVar.h;
            if (x9dVar != null) {
                x9dVar.setDetected(d);
            }
            j9d j9dVar = u9dVar.R;
            if (j9dVar != null) {
                j9dVar.setDetected(u9dVar.P);
            }
        }
    }

    @Override
    public final void g(float f) {
        vu3 vu3Var = (vu3) this.b;
        u9d u9dVar = (u9d) this.c;
        if (vu3Var == u9dVar.f) {
            u9dVar.g(f);
        }
    }

    @Override
    public final void h(Bitmap bitmap) {
        f5b f5bVar = (f5b) this.b;
        f5bVar.c = bitmap;
        hwf hwfVar = (hwf) this.c;
        hwfVar.l = f5bVar;
        hwfVar.b();
    }

    @Override
    public final void i(String str) {
        ((u9d) this.c).q((vu3) this.b, str, -1);
    }

    @Override
    public final kxb j(int i, int i2, byte[] bArr) {
        return bxb.d(this, bArr, i2);
    }

    @Override
    public final void k(int i, String str) {
        ((u9d) this.c).q((vu3) this.b, str, i);
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        q0e q0eVar = (q0e) this.b;
        if (q0eVar != null) {
            q0eVar.l(str, j, j2, j3);
        }
    }

    @Override
    public final void m(String str, long j, int i, dod dodVar, long j2, long j3) {
        ((j0e) this.c).g = null;
        q0e q0eVar = (q0e) this.b;
        if (q0eVar != null) {
            q0eVar.m(str, j, i, dodVar, j2, j3);
        }
    }

    @Override
    public final String n() {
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
    public final void o(String str) {
        vu3 vu3Var = (vu3) this.b;
        u9d u9dVar = (u9d) this.c;
        if (vu3Var == u9dVar.f) {
            u9dVar.o(str);
        }
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        og1 og1Var;
        boolean z3;
        String str;
        y3e y3eVar = (y3e) this.b;
        og1 og1Var2 = (og1) this.c;
        g97 g97Var = y3eVar.b;
        pr6 pr6Var = y3e.i;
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
            pr6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(pr6Var.a, pr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(og1Var2.y)));
                if (!z && og1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (g97Var == null && (og1Var = y3eVar.c) != null) {
                    boolean z4 = og1Var.w;
                    boolean z5 = og1Var.s;
                    h97 h97Var = new h97();
                    if (Build.VERSION.SDK_INT >= 30) {
                        h97Var.b = z2;
                        h97Var.d = z4;
                        h97Var.c = z5;
                    }
                    g97.i(new i97(h97Var));
                    Log.i(pr6Var.a, pr6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(y3eVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        g5e g5eVar = y3eVar.e;
                        rjf.h(g5eVar);
                        f3e f3eVar = new f3e(g5eVar);
                        g97.b();
                        g97.c().f = f3eVar;
                        nwf.a(osf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(pr6Var.a, pr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(og1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (g97Var == null) {
        }
    }

    @Override
    public final Closeable p(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final void r(vo9 vo9Var, gh9 gh9Var) {
        ru ruVar = (ru) this.b;
        f3d f3dVar = (f3d) ruVar.get(vo9Var);
        if (f3dVar == null) {
            f3dVar = f3d.a();
            ruVar.put(vo9Var, f3dVar);
        }
        f3dVar.c = gh9Var;
        f3dVar.a |= 8;
    }

    @Override
    public final void s(byte[] r19, int r20, int r21, defpackage.txb r22, defpackage.ly2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7b.s(byte[], int, int, txb, ly2):void");
    }

    @Override
    public final int t() {
        return 1;
    }

    @Override
    public final Object then(Task task) {
        w6a w6aVar = (w6a) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return w6aVar.d(bundle).onSuccessTask(hv3.d, tad.a);
        }
        return task;
    }

    public final void u(we3 we3Var) {
        synchronized (we3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new k1d(this, we3Var, (byte) 1));
        }
    }

    @Override
    public final void u0(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7b.u0(float, int):void");
    }

    public final String v(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((izb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return kzb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        qpd qpdVar = (qpd) this.c;
        qpdVar.c.a(f);
        qpdVar.d.a(f);
        qpdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final java.lang.Integer x(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7b.x(java.lang.String):java.lang.Integer");
    }

    public final boolean y() {
        ycd ycdVar = (ycd) this.c;
        if (ycdVar.U0 <= 0.0f && !ycdVar.C0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void b(kcc kccVar, tf4 tf4Var, iqc iqcVar) {
    }

    public t7b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public t7b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public t7b(Context context) {
        this.a = (byte) 28;
        this.c = new AtomicLong(-1L);
        this.b = new yb5(context, fj4.o, new l3c("mlkit:vision"), xb5.c);
    }

    public t7b(Context context, qcf qcfVar) {
        this.a = (byte) 20;
        l61 l61Var = new l61((byte) 14);
        try {
            fpc.b(context);
            l61Var.c = fpc.a().c(r81.e).a("PLAY_BILLING_LIBRARY", new pa4("proto"), new Object());
        } catch (Throwable unused) {
            l61Var.b = true;
        }
        this.c = l61Var;
        this.b = qcfVar;
    }

    public t7b(IBinder iBinder) {
        this.a = (byte) 27;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new qee(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public t7b(x3e x3eVar) {
        this.a = (byte) 25;
        this.c = new Object();
        this.b = x3eVar;
        ntf.N1();
    }

    public t7b(ac5 ac5Var) {
        this.a = (byte) 12;
        this.b = new SparseIntArray();
        rjf.h(ac5Var);
        this.c = ac5Var;
    }

    public t7b(byte b, boolean z) {
        this.a = b;
    }

    public t7b(ap8 ap8Var) {
        this.a = (byte) 0;
        dn1 dn1Var = dn1.f;
        this.c = ap8Var;
        this.b = dn1Var;
    }

    public t7b(Handler handler, m1d m1dVar) {
        this.a = (byte) 5;
        if (m1dVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = m1dVar;
    }

    public t7b(u9d u9dVar) {
        this.a = (byte) 7;
        this.c = u9dVar;
    }

    public t7b(gqc gqcVar) {
        this.a = (byte) 4;
        this.c = gqcVar;
        this.b = new bh1(4, new byte[4]);
    }

    public t7b(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 3;
        this.c = attributes;
        String k = kzb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new izb(k));
            return;
        }
        String k2 = kzb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                izb izbVar = (izb) hashMap.get(str.trim());
                if (izbVar != null) {
                    ((ArrayList) this.b).add(izbVar);
                }
            }
        }
    }
}

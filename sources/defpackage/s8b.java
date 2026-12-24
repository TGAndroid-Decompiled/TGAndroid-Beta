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
public final class s8b implements orb, qga, wu3, azb, hg4, ir9, z1e, oa4, OnCompleteListener, ube, wxd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public s8b(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new ye8();
                this.c = new mnd();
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
                this.b = new f5b(0);
                this.c = new mv6();
                return;
        }
    }

    private final void q(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8b.q(java.lang.Object, java.lang.Object):void");
    }

    public static s8b z(char c) {
        return new s8b(new zp8(new in1(c, (byte) 0), (byte) 22));
    }

    public final gi9 A(vp9 vp9Var, int i) {
        q4d q4dVar;
        gi9 gi9Var;
        ru ruVar = (ru) this.b;
        int d = ruVar.d(vp9Var);
        if (d >= 0 && (q4dVar = (q4d) ruVar.i(d)) != null) {
            int i2 = q4dVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                q4dVar.a = i3;
                if (i == 4) {
                    gi9Var = q4dVar.b;
                } else if (i == 8) {
                    gi9Var = q4dVar.c;
                } else {
                    wo6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ruVar.g(d);
                    q4dVar.a = 0;
                    q4dVar.b = null;
                    q4dVar.c = null;
                    q4d.d.x0(q4dVar);
                }
                return gi9Var;
            }
        }
        return null;
    }

    public final void B(vp9 vp9Var) {
        q4d q4dVar = (q4d) ((ru) this.b).get(vp9Var);
        if (q4dVar == null) {
            return;
        }
        q4dVar.a &= -2;
    }

    public final void C(vp9 vp9Var) {
        ru ruVar = (ru) this.b;
        mv6 mv6Var = (mv6) this.c;
        int m = mv6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (vp9Var == mv6Var.n(m)) {
                Object[] objArr = mv6Var.c;
                Object obj = objArr[m];
                Object obj2 = k3e.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    mv6Var.a = true;
                }
            } else {
                m--;
            }
        }
        q4d q4dVar = (q4d) ruVar.get(vp9Var);
        if (q4dVar != null) {
            ruVar.remove(vp9Var);
            q4dVar.a = 0;
            q4dVar.b = null;
            q4dVar.c = null;
            q4d.d.x0(q4dVar);
        }
    }

    public final void D(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new wya(this, obj, SystemClock.elapsedRealtime(), (byte) 19));
        }
    }

    public final List E(CharSequence charSequence) {
        charSequence.getClass();
        r8b r8bVar = new r8b((zp8) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (r8bVar.hasNext()) {
            arrayList.add((String) r8bVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final void F(l3d l3dVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new fxc(this, l3dVar, (byte) 18));
        }
    }

    public final int G(Context context, yb5 yb5Var) {
        zkf.h(context);
        zkf.h(yb5Var);
        int i = 0;
        if (!yb5Var.v()) {
            return 0;
        }
        int i2 = yb5Var.i();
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
                i = ((dc5) this.c).c(context, i2);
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

    public final void J(t9f t9fVar) {
        try {
            Q(t9fVar, (zdf) this.b);
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(t9f t9fVar, int i, long j) {
        try {
            odf odfVar = (odf) ((zdf) this.b).g();
            odfVar.b();
            zdf.p((zdf) odfVar.b, i);
            zdf zdfVar = (zdf) odfVar.a();
            this.b = zdfVar;
            if (j != 0) {
                odf odfVar2 = (odf) zdfVar.g();
                odfVar2.b();
                zdf.r((zdf) odfVar2.b, j);
                zdfVar = (zdf) odfVar2.a();
            }
            Q(t9fVar, zdfVar);
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(t9f t9fVar, long j, boolean z) {
        try {
            h9f h9fVar = (h9f) t9fVar.g();
            tff tffVar = (tff) t9fVar.o().g();
            tffVar.b();
            tgf.n((tgf) tffVar.b, z);
            h9fVar.b();
            t9f.r((t9f) h9fVar.b, (tgf) tffVar.a());
            t9f t9fVar2 = (t9f) h9fVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            zdf zdfVar = (zdf) this.b;
            if (i != 0) {
                odf odfVar = (odf) zdfVar.g();
                odfVar.b();
                zdf.r((zdf) odfVar.b, j);
                zdfVar = (zdf) odfVar.a();
            }
            Q(t9fVar2, zdfVar);
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(t9f t9fVar, int i, long j, boolean z) {
        try {
            odf odfVar = (odf) ((zdf) this.b).g();
            odfVar.b();
            zdf.p((zdf) odfVar.b, i);
            this.b = (zdf) odfVar.a();
            h9f h9fVar = (h9f) t9fVar.g();
            tff tffVar = (tff) t9fVar.o().g();
            tffVar.b();
            tgf.n((tgf) tffVar.b, z);
            h9fVar.b();
            t9f.r((t9f) h9fVar.b, (tgf) tffVar.a());
            t9f t9fVar2 = (t9f) h9fVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            zdf zdfVar = (zdf) this.b;
            if (i2 != 0) {
                odf odfVar2 = (odf) zdfVar.g();
                odfVar2.b();
                zdf.r((zdf) odfVar2.b, j);
                zdfVar = (zdf) odfVar2.a();
            }
            Q(t9fVar2, zdfVar);
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void N(jcf jcfVar) {
        try {
            zgf t = ihf.t();
            t.c((zdf) this.b);
            t.b();
            ihf.p((ihf) t.b, jcfVar);
            ((n61) this.c).p((ihf) t.a());
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void O(nif nifVar) {
        try {
            zgf t = ihf.t();
            t.c((zdf) this.b);
            t.b();
            ihf.r((ihf) t.b, nifVar);
            ((n61) this.c).p((ihf) t.a());
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void P(cjf cjfVar) {
        if (cjfVar == null) {
            return;
        }
        try {
            zgf t = ihf.t();
            t.c((zdf) this.b);
            t.b();
            ihf.s((ihf) t.b, cjfVar);
            ((n61) this.c).p((ihf) t.a());
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void Q(t9f t9fVar, zdf zdfVar) {
        if (t9fVar == null) {
            return;
        }
        try {
            zgf t = ihf.t();
            t.c(zdfVar);
            t.b();
            ihf.n((ihf) t.b, t9fVar);
            ((n61) this.c).p((ihf) t.a());
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void R(taf tafVar, zdf zdfVar) {
        try {
            zgf t = ihf.t();
            t.c(zdfVar);
            t.b();
            ihf.o((ihf) t.b, tafVar);
            ((n61) this.c).p((ihf) t.a());
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void a(ye8 ye8Var) {
        prc prcVar = (prc) this.c;
        SparseArray sparseArray = prcVar.h;
        dh1 dh1Var = (dh1) this.b;
        if (ye8Var.A() == 0 && (ye8Var.A() & 128) != 0) {
            ye8Var.O(6);
            int a = ye8Var.a() / 4;
            for (int i = 0; i < a; i++) {
                ye8Var.k(0, 4, dh1Var.b);
                dh1Var.l(0);
                int f = dh1Var.f(16);
                dh1Var.n(3);
                if (f == 0) {
                    dh1Var.n(13);
                } else {
                    int f2 = dh1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new rga(new dy6(prcVar, f2)));
                        prcVar.n++;
                    }
                }
            }
            if (prcVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 13:
                tvd tvdVar = new tvd((hj4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                kvd kvdVar = (kvd) ((jwd) obj).k();
                Parcel c = kvdVar.c();
                yud.c(c, tvdVar);
                yud.b(c, (gq) this.c);
                kvdVar.d(c, 1);
                return;
            case 17:
                q(obj, obj2);
                return;
            default:
                r7e r7eVar = (r7e) this.b;
                String str = (String) this.c;
                x9g x9gVar = (x9g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (r7eVar.G == 2) {
                    z = true;
                }
                zkf.j("Not connected to device", z);
                szd szdVar = (szd) x9gVar.k();
                Parcel R = szdVar.R();
                R.writeString(str);
                szdVar.W(R, 5);
                synchronized (r7eVar.t) {
                    if (r7eVar.q != null) {
                        taskCompletionSource.setException(efe.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        r7eVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final oa4 c(Class cls, y68 y68Var) {
        ((HashMap) this.b).put(cls, y68Var);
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
        ebd ebdVar = (ebd) this.c;
        xu3 xu3Var = (xu3) this.b;
        if (xu3Var != null && xu3Var == ebdVar.K) {
            if (!str.isEmpty()) {
                ebdVar.y(xu3Var, str);
            }
            if (str2 != null) {
                str3 = " error=".concat(str2);
            } else {
                str3 = "";
            }
            tk4.b("VoiceLive: field: sent voice's last words in".concat(str3));
            ebdVar.h(false);
        } else if (!ebdVar.Q) {
            if (xu3Var == ebdVar.f) {
                ebdVar.e(str, str2);
            }
        } else if (xu3Var == ebdVar.b0) {
            ebdVar.b0 = null;
            if (!str.isEmpty()) {
                ebdVar.y(xu3Var, str);
            }
            ebdVar.c();
            tk4.b("VoiceLive: field: final words in (" + ebdVar.S.size() + " words)");
            ebdVar.r();
        } else if (xu3Var != ebdVar.f) {
        } else {
            tk4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                ebdVar.y(xu3Var, str);
            }
            ebdVar.f = null;
            if (orf.a == ebdVar) {
                orf.a = null;
            }
            ebdVar.d = null;
            ebdVar.e = null;
            ebdVar.c();
            ebdVar.r();
        }
    }

    @Override
    public final void f(String[] strArr, float[] fArr, int i) {
        xu3 xu3Var = (xu3) this.b;
        ebd ebdVar = (ebd) this.c;
        if (xu3Var == ebdVar.f) {
            String[] d = ut3.d(strArr, fArr, i);
            ebdVar.P = d;
            hbd hbdVar = ebdVar.h;
            if (hbdVar != null) {
                hbdVar.setDetected(d);
            }
            vad vadVar = ebdVar.R;
            if (vadVar != null) {
                vadVar.setDetected(ebdVar.P);
            }
        }
    }

    @Override
    public final void g(float f) {
        xu3 xu3Var = (xu3) this.b;
        ebd ebdVar = (ebd) this.c;
        if (xu3Var == ebdVar.f) {
            ebdVar.g(f);
        }
    }

    @Override
    public final void h(Bitmap bitmap) {
        e6b e6bVar = (e6b) this.b;
        e6bVar.c = bitmap;
        qxf qxfVar = (qxf) this.c;
        qxfVar.l = e6bVar;
        qxfVar.b();
    }

    @Override
    public final void i(String str) {
        ((ebd) this.c).q((xu3) this.b, str, -1);
    }

    @Override
    public final pyb j(int i, int i2, byte[] bArr) {
        return xyb.d(this, bArr, i2);
    }

    @Override
    public final void k(int i, String str) {
        ((ebd) this.c).q((xu3) this.b, str, i);
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        z1e z1eVar = (z1e) this.b;
        if (z1eVar != null) {
            z1eVar.l(str, j, j2, j3);
        }
    }

    @Override
    public final void m(String str, long j, int i, npd npdVar, long j2, long j3) {
        ((s1e) this.c).g = null;
        z1e z1eVar = (z1e) this.b;
        if (z1eVar != null) {
            z1eVar.m(str, j, i, npdVar, j2, j3);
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
        xu3 xu3Var = (xu3) this.b;
        ebd ebdVar = (ebd) this.c;
        if (xu3Var == ebdVar.f) {
            ebdVar.o(str);
        }
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        qg1 qg1Var;
        boolean z3;
        String str;
        h5e h5eVar = (h5e) this.b;
        qg1 qg1Var2 = (qg1) this.c;
        v97 v97Var = h5eVar.b;
        sr6 sr6Var = h5e.i;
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
            sr6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(sr6Var.a, sr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(qg1Var2.y)));
                if (!z && qg1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (v97Var == null && (qg1Var = h5eVar.c) != null) {
                    boolean z4 = qg1Var.w;
                    boolean z5 = qg1Var.s;
                    w97 w97Var = new w97();
                    if (Build.VERSION.SDK_INT >= 30) {
                        w97Var.b = z2;
                        w97Var.d = z4;
                        w97Var.c = z5;
                    }
                    v97.i(new x97(w97Var));
                    Log.i(sr6Var.a, sr6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(h5eVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        p6e p6eVar = h5eVar.e;
                        zkf.h(p6eVar);
                        o4e o4eVar = new o4e(p6eVar);
                        v97.b();
                        v97.c().f = o4eVar;
                        wxf.a(xtf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(sr6Var.a, sr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(qg1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (v97Var == null) {
        }
    }

    @Override
    public final Closeable p(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final void r(vp9 vp9Var, gi9 gi9Var) {
        ru ruVar = (ru) this.b;
        q4d q4dVar = (q4d) ruVar.get(vp9Var);
        if (q4dVar == null) {
            q4dVar = q4d.a();
            ruVar.put(vp9Var, q4dVar);
        }
        q4dVar.c = gi9Var;
        q4dVar.a |= 8;
    }

    @Override
    public final void s(byte[] r19, int r20, int r21, defpackage.zyb r22, defpackage.ny2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8b.s(byte[], int, int, zyb, ny2):void");
    }

    @Override
    public final int t() {
        return 1;
    }

    @Override
    public final Object then(Task task) {
        w7a w7aVar = (w7a) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return w7aVar.d(bundle).onSuccessTask(jv3.d, dcd.a);
        }
        return task;
    }

    public final void u(ye3 ye3Var) {
        synchronized (ye3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new w2d(this, ye3Var, (byte) 1));
        }
    }

    public final String v(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((p0c) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return r0c.k(str, (Attributes) this.c);
        }
        return str2;
    }

    @Override
    public final void v0(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8b.v0(float, int):void");
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        zqd zqdVar = (zqd) this.c;
        zqdVar.c.a(f);
        zqdVar.d.a(f);
        zqdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final java.lang.Integer x(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8b.x(java.lang.String):java.lang.Integer");
    }

    public final boolean y() {
        ied iedVar = (ied) this.c;
        if (iedVar.U0 <= 0.0f && !iedVar.C0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void b(udc udcVar, vf4 vf4Var, rrc rrcVar) {
    }

    public s8b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public s8b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public s8b(Context context) {
        this.a = (byte) 28;
        this.c = new AtomicLong(-1L);
        this.b = new bc5(context, hj4.o, new r4c("mlkit:vision"), ac5.c);
    }

    public s8b(Context context, zdf zdfVar) {
        this.a = (byte) 20;
        n61 n61Var = new n61((byte) 14);
        try {
            oqc.b(context);
            n61Var.c = oqc.a().c(t81.e).a("PLAY_BILLING_LIBRARY", new ra4("proto"), new Object());
        } catch (Throwable unused) {
            n61Var.b = true;
        }
        this.c = n61Var;
        this.b = zdfVar;
    }

    public s8b(IBinder iBinder) {
        this.a = (byte) 27;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new zfe(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public s8b(g5e g5eVar) {
        this.a = (byte) 25;
        this.c = new Object();
        this.b = g5eVar;
        wuf.N1();
    }

    public s8b(dc5 dc5Var) {
        this.a = (byte) 12;
        this.b = new SparseIntArray();
        zkf.h(dc5Var);
        this.c = dc5Var;
    }

    public s8b(byte b, boolean z) {
        this.a = b;
    }

    public s8b(zp8 zp8Var) {
        this.a = (byte) 0;
        fn1 fn1Var = fn1.f;
        this.c = zp8Var;
        this.b = fn1Var;
    }

    public s8b(Handler handler, x2d x2dVar) {
        this.a = (byte) 5;
        if (x2dVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = x2dVar;
    }

    public s8b(ebd ebdVar) {
        this.a = (byte) 7;
        this.c = ebdVar;
    }

    public s8b(prc prcVar) {
        this.a = (byte) 4;
        this.c = prcVar;
        this.b = new dh1(4, new byte[4]);
    }

    public s8b(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 3;
        this.c = attributes;
        String k = r0c.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new p0c(k));
            return;
        }
        String k2 = r0c.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                p0c p0cVar = (p0c) hashMap.get(str.trim());
                if (p0cVar != null) {
                    ((ArrayList) this.b).add(p0cVar);
                }
            }
        }
    }
}

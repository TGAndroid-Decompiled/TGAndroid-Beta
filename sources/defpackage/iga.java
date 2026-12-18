package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.xml.sax.Attributes;
public final class iga implements tc9, SuccessContinuation, npb, afa, pt3, ywb, df4, qp9, lzd, h94, OnCompleteListener, f9e, ivd {
    public final byte a;
    public Object b;
    public Object c;

    public iga(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = new jd8();
                this.c = new xkd();
                return;
            case 14:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
            case 19:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            default:
                this.b = new j3b(0);
                this.c = new cu6();
                return;
        }
    }

    public static iga A(char c) {
        return new iga(new pf9(new km1(c, (byte) 0), (byte) 13));
    }

    private final void p(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iga.p(java.lang.Object, java.lang.Object):void");
    }

    public final mg9 B(co9 co9Var, int i) {
        g2d g2dVar;
        mg9 mg9Var;
        rt rtVar = (rt) this.b;
        int d = rtVar.d(co9Var);
        if (d >= 0 && (g2dVar = (g2d) rtVar.i(d)) != null) {
            int i2 = g2dVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                g2dVar.a = i3;
                if (i == 4) {
                    mg9Var = g2dVar.b;
                } else if (i == 8) {
                    mg9Var = g2dVar.c;
                } else {
                    nn6.k("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    rtVar.g(d);
                    g2dVar.a = 0;
                    g2dVar.b = null;
                    g2dVar.c = null;
                    g2d.d.w0(g2dVar);
                }
                return mg9Var;
            }
        }
        return null;
    }

    public final void C(int i) {
        q11[] q11VarArr = (q11[]) this.b;
        q11 q11Var = q11VarArr[i];
        Integer num = (Integer) q11Var.e;
        if (num != null) {
            int i2 = i << 1;
            u(q11VarArr[i2], num.intValue());
            u(q11VarArr[i2 + 1], ((Integer) q11Var.e).intValue());
            q11Var.e = null;
        }
    }

    public final long D(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MIN_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 > j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return E(1, i, i2);
    }

    public final long E(int i, int i2, int i3) {
        q11 q11Var = ((q11[]) this.b)[i];
        Integer num = (Integer) q11Var.e;
        if (num != null) {
            int i4 = q11Var.c;
            int i5 = q11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = q11Var.c;
        int i7 = q11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return q11Var.a;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            C(i);
            int i8 = i << 1;
            return Math.max(E(i8, i2, i3), E(i8 + 1, i2, i3));
        }
        return 0L;
    }

    public final long F(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MAX_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 < j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return G(1, i, i2);
    }

    public final long G(int i, int i2, int i3) {
        q11 q11Var = ((q11[]) this.b)[i];
        Integer num = (Integer) q11Var.e;
        if (num != null) {
            int i4 = q11Var.c;
            int i5 = q11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = q11Var.c;
        int i7 = q11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return q11Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            C(i);
            int i8 = i << 1;
            return Math.min(G(i8, i2, i3), G(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    public final void H(co9 co9Var) {
        g2d g2dVar = (g2d) ((rt) this.b).get(co9Var);
        if (g2dVar == null) {
            return;
        }
        g2dVar.a &= -2;
    }

    public final void I(co9 co9Var) {
        rt rtVar = (rt) this.b;
        cu6 cu6Var = (cu6) this.c;
        int m = cu6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (co9Var == cu6Var.n(m)) {
                Object[] objArr = cu6Var.c;
                Object obj = objArr[m];
                Object obj2 = w0e.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    cu6Var.a = true;
                }
            } else {
                m--;
            }
        }
        g2d g2dVar = (g2d) rtVar.get(co9Var);
        if (g2dVar != null) {
            rtVar.remove(co9Var);
            g2dVar.a = 0;
            g2dVar.b = null;
            g2dVar.c = null;
            g2d.d.w0(g2dVar);
        }
    }

    public final void J(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new exa(this, obj, SystemClock.elapsedRealtime(), (byte) 19));
        }
    }

    public final List K(CharSequence charSequence) {
        charSequence.getClass();
        v6b v6bVar = new v6b((pf9) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (v6bVar.hasNext()) {
            arrayList.add((String) v6bVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        kod kodVar = (kod) this.c;
        kodVar.c.a(f);
        kodVar.d.a(f);
        kodVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void M(b1d b1dVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new gyc(this, b1dVar, (byte) 7));
        }
    }

    public final int N(Context context, oa5 oa5Var) {
        mif.h(context);
        mif.h(oa5Var);
        int i = 0;
        if (!oa5Var.v()) {
            return 0;
        }
        int i2 = oa5Var.i();
        int O = O(i2);
        if (O != -1) {
            return O;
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
                i = ((va5) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int O(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void P(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new cp(status));
            }
        }
    }

    public final void Q(g7f g7fVar) {
        try {
            X(g7fVar, (mbf) this.b);
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void R(g7f g7fVar, int i, long j) {
        try {
            bbf bbfVar = (bbf) ((mbf) this.b).g();
            bbfVar.b();
            mbf.p((mbf) bbfVar.b, i);
            mbf mbfVar = (mbf) bbfVar.a();
            this.b = mbfVar;
            if (j != 0) {
                bbf bbfVar2 = (bbf) mbfVar.g();
                bbfVar2.b();
                mbf.r((mbf) bbfVar2.b, j);
                mbfVar = (mbf) bbfVar2.a();
            }
            X(g7fVar, mbfVar);
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void S(g7f g7fVar, long j, boolean z) {
        try {
            u6f u6fVar = (u6f) g7fVar.g();
            gdf gdfVar = (gdf) g7fVar.o().g();
            gdfVar.b();
            gef.n((gef) gdfVar.b, z);
            u6fVar.b();
            g7f.r((g7f) u6fVar.b, (gef) gdfVar.a());
            g7f g7fVar2 = (g7f) u6fVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            mbf mbfVar = (mbf) this.b;
            if (i != 0) {
                bbf bbfVar = (bbf) mbfVar.g();
                bbfVar.b();
                mbf.r((mbf) bbfVar.b, j);
                mbfVar = (mbf) bbfVar.a();
            }
            X(g7fVar2, mbfVar);
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void T(g7f g7fVar, int i, long j, boolean z) {
        try {
            bbf bbfVar = (bbf) ((mbf) this.b).g();
            bbfVar.b();
            mbf.p((mbf) bbfVar.b, i);
            this.b = (mbf) bbfVar.a();
            u6f u6fVar = (u6f) g7fVar.g();
            gdf gdfVar = (gdf) g7fVar.o().g();
            gdfVar.b();
            gef.n((gef) gdfVar.b, z);
            u6fVar.b();
            g7f.r((g7f) u6fVar.b, (gef) gdfVar.a());
            g7f g7fVar2 = (g7f) u6fVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            mbf mbfVar = (mbf) this.b;
            if (i2 != 0) {
                bbf bbfVar2 = (bbf) mbfVar.g();
                bbfVar2.b();
                mbf.r((mbf) bbfVar2.b, j);
                mbfVar = (mbf) bbfVar2.a();
            }
            X(g7fVar2, mbfVar);
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void U(w9f w9fVar) {
        try {
            mef t = vef.t();
            t.c((mbf) this.b);
            t.b();
            vef.p((vef) t.b, w9fVar);
            ((n51) this.c).p((vef) t.a());
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void V(agf agfVar) {
        try {
            mef t = vef.t();
            t.c((mbf) this.b);
            t.b();
            vef.r((vef) t.b, agfVar);
            ((n51) this.c).p((vef) t.a());
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void W(pgf pgfVar) {
        if (pgfVar == null) {
            return;
        }
        try {
            mef t = vef.t();
            t.c((mbf) this.b);
            t.b();
            vef.s((vef) t.b, pgfVar);
            ((n51) this.c).p((vef) t.a());
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void X(g7f g7fVar, mbf mbfVar) {
        if (g7fVar == null) {
            return;
        }
        try {
            mef t = vef.t();
            t.c(mbfVar);
            t.b();
            vef.n((vef) t.b, g7fVar);
            ((n51) this.c).p((vef) t.a());
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void Y(g8f g8fVar, mbf mbfVar) {
        try {
            mef t = vef.t();
            t.c(mbfVar);
            t.b();
            vef.o((vef) t.b, g8fVar);
            ((n51) this.c).p((vef) t.a());
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final h94 a(Class cls, j58 j58Var) {
        ((HashMap) this.b).put(cls, j58Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 16:
                gtd gtdVar = new gtd((di4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                xsd xsdVar = (xsd) ((wtd) obj).k();
                Parcel c = xsdVar.c();
                lsd.c(c, gtdVar);
                lsd.b(c, (gp) this.c);
                xsdVar.d(c, 1);
                return;
            case 20:
                p(obj, obj2);
                return;
            default:
                c5e c5eVar = (c5e) this.b;
                String str = (String) this.c;
                l7g l7gVar = (l7g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (c5eVar.G == 2) {
                    z = true;
                }
                mif.j("Not connected to device", z);
                exd exdVar = (exd) l7gVar.k();
                Parcel R = exdVar.R();
                R.writeString(str);
                exdVar.W(R, 5);
                synchronized (c5eVar.t) {
                    if (c5eVar.q != null) {
                        taskCompletionSource.setException(nce.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        c5eVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(jd8 jd8Var) {
        kpc kpcVar = (kpc) this.c;
        SparseArray sparseArray = kpcVar.h;
        eg1 eg1Var = (eg1) this.b;
        if (jd8Var.A() == 0 && (jd8Var.A() & 128) != 0) {
            jd8Var.O(6);
            int a = jd8Var.a() / 4;
            for (int i = 0; i < a; i++) {
                jd8Var.k(0, 4, eg1Var.b);
                eg1Var.l(0);
                int f = eg1Var.f(16);
                eg1Var.n(3);
                if (f == 0) {
                    eg1Var.n(13);
                } else {
                    int f2 = eg1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new bfa(new sw6(kpcVar, f2)));
                        kpcVar.n++;
                    }
                }
            }
            if (kpcVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final void e(String str, String str2) {
        String str3;
        s8d s8dVar = (s8d) this.c;
        qt3 qt3Var = (qt3) this.b;
        if (qt3Var != null && qt3Var == s8dVar.K) {
            if (!str.isEmpty()) {
                s8dVar.y(qt3Var, str);
            }
            if (str2 != null) {
                str3 = " error=".concat(str2);
            } else {
                str3 = "";
            }
            pj4.b("VoiceLive: field: sent voice's last words in".concat(str3));
            s8dVar.h(false);
        } else if (!s8dVar.Q) {
            if (qt3Var == s8dVar.f) {
                s8dVar.e(str, str2);
            }
        } else if (qt3Var == s8dVar.b0) {
            s8dVar.b0 = null;
            if (!str.isEmpty()) {
                s8dVar.y(qt3Var, str);
            }
            s8dVar.c();
            pj4.b("VoiceLive: field: final words in (" + s8dVar.S.size() + " words)");
            s8dVar.r();
        } else if (qt3Var != s8dVar.f) {
        } else {
            pj4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                s8dVar.y(qt3Var, str);
            }
            s8dVar.f = null;
            if (bpf.a == s8dVar) {
                bpf.a = null;
            }
            s8dVar.d = null;
            s8dVar.e = null;
            s8dVar.c();
            s8dVar.r();
        }
    }

    @Override
    public final void f(String[] strArr, float[] fArr, int i) {
        qt3 qt3Var = (qt3) this.b;
        s8d s8dVar = (s8d) this.c;
        if (qt3Var == s8dVar.f) {
            String[] d = ns3.d(strArr, fArr, i);
            s8dVar.P = d;
            v8d v8dVar = s8dVar.h;
            if (v8dVar != null) {
                v8dVar.setDetected(d);
            }
            j8d j8dVar = s8dVar.R;
            if (j8dVar != null) {
                j8dVar.setDetected(s8dVar.P);
            }
        }
    }

    @Override
    public final void g(float f) {
        qt3 qt3Var = (qt3) this.b;
        s8d s8dVar = (s8d) this.c;
        if (qt3Var == s8dVar.f) {
            s8dVar.g(f);
        }
    }

    @Override
    public final Object mo4get() {
        return new era((lac) ((tc9) this.b).mo4get(), (ewc) ((tc9) this.c).mo4get());
    }

    @Override
    public final void h(Bitmap bitmap) {
        hsa hsaVar = (hsa) this.b;
        hsaVar.c = bitmap;
        dvf dvfVar = (dvf) this.c;
        dvfVar.l = hsaVar;
        dvfVar.b();
    }

    @Override
    public final void i(String str) {
        ((s8d) this.c).q((qt3) this.b, str, -1);
    }

    @Override
    public final void j(String str, long j, long j2, long j3) {
        lzd lzdVar = (lzd) this.b;
        if (lzdVar != null) {
            lzdVar.j(str, j, j2, j3);
        }
    }

    @Override
    public final owb k(int i, int i2, byte[] bArr) {
        return le9.a(this, bArr, i2);
    }

    @Override
    public final String l() {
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
    public final void m(int i, String str) {
        ((s8d) this.c).q((qt3) this.b, str, i);
    }

    @Override
    public final void n(String str) {
        qt3 qt3Var = (qt3) this.b;
        s8d s8dVar = (s8d) this.c;
        if (qt3Var == s8dVar.f) {
            s8dVar.n(str);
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
        qf1 qf1Var;
        boolean z3;
        String str;
        s2e s2eVar = (s2e) this.b;
        qf1 qf1Var2 = (qf1) this.c;
        j87 j87Var = s2eVar.b;
        jq6 jq6Var = s2e.i;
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
            jq6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(jq6Var.a, jq6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(qf1Var2.y)));
                if (!z && qf1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (j87Var == null && (qf1Var = s2eVar.c) != null) {
                    boolean z4 = qf1Var.w;
                    boolean z5 = qf1Var.s;
                    k87 k87Var = new k87();
                    if (Build.VERSION.SDK_INT >= 30) {
                        k87Var.b = z2;
                        k87Var.d = z4;
                        k87Var.c = z5;
                    }
                    j87.i(new l87(k87Var));
                    Log.i(jq6Var.a, jq6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(s2eVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        a4e a4eVar = s2eVar.e;
                        mif.h(a4eVar);
                        a2e a2eVar = new a2e(a4eVar);
                        j87.b();
                        j87.c().f = a2eVar;
                        jvf.a(krf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(jq6Var.a, jq6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(qf1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (j87Var == null) {
        }
    }

    @Override
    public final void q(byte[] r19, int r20, int r21, defpackage.xwb r22, defpackage.kx2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iga.q(byte[], int, int, xwb, kx2):void");
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void s(co9 co9Var, mg9 mg9Var) {
        rt rtVar = (rt) this.b;
        g2d g2dVar = (g2d) rtVar.get(co9Var);
        if (g2dVar == null) {
            g2dVar = g2d.a();
            rtVar.put(co9Var, g2dVar);
        }
        g2dVar.c = mg9Var;
        g2dVar.a |= 8;
    }

    public final void t(int i, int i2, int i3) {
        q11[] q11VarArr = (q11[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        q11VarArr[i] = obj;
        obj.c = i2;
        obj.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            obj.a = j;
            obj.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        t(i4, i2, i5);
        int i6 = i4 + 1;
        t(i6, i2 + i5, i3 - i5);
        q11 q11Var = q11VarArr[i];
        q11 q11Var2 = q11VarArr[i4];
        q11Var2.getClass();
        q11 q11Var3 = q11VarArr[i6];
        q11Var3.getClass();
        q11Var.getClass();
        q11Var.a = Math.max(q11Var2.a, q11Var3.a);
        q11VarArr[i].b = Math.min(q11VarArr[i4].b, q11VarArr[i6].b);
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        le1 le1Var = (le1) this.c;
        JSONObject jSONObject = (JSONObject) ((d43) ((p97) this.b).d).a.submit(new hl(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            nsa r2 = ((it8) le1Var.c).r2(jSONObject);
            uu6 uu6Var = (uu6) le1Var.d;
            long j = r2.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) uu6Var.a);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        yq2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    yq2.b(closeable, "Failed to close settings writer.");
                    le1.f("Loaded settings: ", jSONObject);
                    String str = ((ita) le1Var.b).f;
                    SharedPreferences.Editor edit = ((Context) le1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) le1Var.g).set(r2);
                    ((TaskCompletionSource) ((AtomicReference) le1Var.h).get()).trySetResult(r2);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                yq2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            yq2.b(closeable, "Failed to close settings writer.");
            le1.f("Loaded settings: ", jSONObject);
            String str2 = ((ita) le1Var.b).f;
            SharedPreferences.Editor edit2 = ((Context) le1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) le1Var.g).set(r2);
            ((TaskCompletionSource) ((AtomicReference) le1Var.h).get()).trySetResult(r2);
        }
        return Tasks.forResult(null);
    }

    public final void u(q11 q11Var, int i) {
        q11Var.e = Integer.valueOf(i);
        int i2 = q11Var.c;
        long j = i;
        q11Var.a = j;
        q11Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final void v(ud3 ud3Var) {
        synchronized (ud3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new m0d(this, ud3Var, (byte) 1));
        }
    }

    public final String w(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((nyb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return pyb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    @Override
    public final void x(String str, long j, int i, ymd ymdVar, long j2, long j3) {
        ((ezd) this.c).g = null;
        lzd lzdVar = (lzd) this.b;
        if (lzdVar != null) {
            lzdVar.x(str, j, i, ymdVar, j2, j3);
        }
    }

    public final java.lang.Integer y(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iga.y(java.lang.String):java.lang.Integer");
    }

    public final boolean z() {
        vbd vbdVar = (vbd) this.c;
        if (vbdVar.U0 <= 0.0f && !vbdVar.C0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void z0(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iga.z0(float, int):void");
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void c(pbc pbcVar, re4 re4Var, mpc mpcVar) {
    }

    public iga(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public iga(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public iga(Context context, mbf mbfVar) {
        this.a = (byte) 23;
        n51 n51Var = new n51((byte) 14);
        try {
            ioc.b(context);
            n51Var.c = ioc.a().c(t71.e).a("PLAY_BILLING_LIBRARY", new k94("proto"), new Object());
        } catch (Throwable unused) {
            n51Var.b = true;
        }
        this.c = n51Var;
        this.b = mbfVar;
    }

    public iga(r2e r2eVar) {
        this.a = (byte) 28;
        this.c = new Object();
        this.b = r2eVar;
        jsf.g2();
    }

    public iga(va5 va5Var) {
        this.a = (byte) 15;
        this.b = new SparseIntArray();
        mif.h(va5Var);
        this.c = va5Var;
    }

    public iga(long[] jArr) {
        this.a = (byte) 0;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new q11[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            t(1, 0, jArr.length);
        }
    }

    public iga(byte b, boolean z) {
        this.a = b;
    }

    public iga(pf9 pf9Var) {
        this.a = (byte) 3;
        hm1 hm1Var = hm1.f;
        this.c = pf9Var;
        this.b = hm1Var;
    }

    public iga(Handler handler, n0d n0dVar) {
        this.a = (byte) 8;
        if (n0dVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = n0dVar;
    }

    public iga(s8d s8dVar) {
        this.a = (byte) 10;
        this.c = s8dVar;
    }

    public iga(kpc kpcVar) {
        this.a = (byte) 7;
        this.c = kpcVar;
        this.b = new eg1(4, new byte[4]);
    }

    public iga(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 6;
        this.c = attributes;
        String k = pyb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new nyb(k));
            return;
        }
        String k2 = pyb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                nyb nybVar = (nyb) hashMap.get(str.trim());
                if (nybVar != null) {
                    ((ArrayList) this.b).add(nybVar);
                }
            }
        }
    }
}

package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class h1f {
    public static final short u;
    public final Context a;
    public final d1f b;
    public final gj9 c;
    public final boolean d;
    public final short e;
    public final df6 f;
    public final wki g;
    public final vg3 h;
    public final pd3 i;
    public final cf3 j;
    public final Looper k;
    public final krb l;
    public final hj8 m = new hj8(this, (byte) 28);
    public final cl0 n;
    public sd3 o;
    public ht2 p;
    public ht2 q;
    public String r;
    public oy3 s;
    public a89 t;

    static {
        long j;
        v07.a("media3.transformer");
        if (lbf.S()) {
            j = 25000;
        } else {
            j = 10000;
        }
        u = (int) j;
    }

    public h1f(Context context, d1f d1fVar, gj9 gj9Var, boolean z, long j, df6 df6Var, wki wkiVar, vg3 vg3Var, pd3 pd3Var, cf3 cf3Var, Looper looper, cl0 cl0Var) {
        this.a = context;
        this.b = d1fVar;
        this.c = gj9Var;
        this.d = z;
        this.e = (int) j;
        this.f = df6Var;
        this.g = wkiVar;
        this.h = vg3Var;
        this.i = pd3Var;
        this.j = cf3Var;
        this.k = looper;
        this.n = cl0Var;
        this.l = new krb(new Handler(looper, null));
    }

    public final boolean a() {
        if (Build.VERSION.SDK_INT >= 35 && this.d) {
            return true;
        }
        return false;
    }

    public final void b() {
        Looper myLooper;
        Looper myLooper2 = Looper.myLooper();
        Looper looper = this.k;
        if (myLooper2 == looper) {
            sd3 sd3Var = this.o;
            if (sd3Var == null) {
                c();
                return;
            }
            int i = 0;
            int i2 = -1;
            try {
                sd3Var.a();
                if (myLooper == looper) {
                    return;
                }
            } finally {
                ?? obj = new Object();
                if (Looper.myLooper() == looper) {
                    sd3 sd3Var2 = this.o;
                    if (sd3Var2 != 0) {
                        i = sd3Var2.b(obj);
                    }
                    if (a()) {
                        if (i == 2) {
                            i2 = obj.a;
                        }
                        if (this.s == null) {
                            d();
                        }
                        oy3 oy3Var = this.s;
                        oy3Var.getClass();
                        oy3Var.e(i2);
                    }
                    this.o = null;
                    c();
                }
                rfe.b("Transformer is accessed on the wrong thread.");
                return;
            }
            rfe.b("Transformer is accessed on the wrong thread.");
            return;
        }
        rfe.b("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        a89 a89Var = this.t;
        if (a89Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) a89Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) a89Var.b).shutdownNow();
            this.t = null;
        }
    }

    public final android.media.metrics.LogSessionId d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1f.d():android.media.metrics.LogSessionId");
    }

    public final void e(ky3 ky3Var, String str) {
        boolean z;
        ly3 ly3Var;
        krb krbVar = this.l;
        rv5 rv5Var = ly3.e;
        c57 c57Var = new c57((byte) 27);
        ((dv5) c57Var.b).c(ky3Var);
        ly3 ly3Var2 = new ly3(c57Var);
        ?? yu5Var = new yu5(4);
        yu5Var.c(ly3Var2);
        yu5Var.f(new ly3[0]);
        gj9 g = yu5Var.g();
        ht2 ht2Var = new ht2();
        wyh.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        ht2Var.b = fv5.q(g);
        ht2Var.c = d8i.e;
        ht2Var.d = ry3.c;
        ht2 a = ht2Var.a();
        if (Looper.myLooper() == this.k) {
            if (this.o == null) {
                z = true;
            } else {
                z = false;
            }
            wyh.p("There is already an export in progress.", z);
            long j = this.e;
            if (j != -9223372036854775807L) {
                tlb tlbVar = new tlb(this, (byte) 12);
                a89 a89Var = new a89(j, tlbVar);
                this.t = a89Var;
                a89Var.d = ((ScheduledExecutorService) a89Var.b).schedule(new wvf(tlbVar, (byte) 4), a89Var.a, TimeUnit.MILLISECONDS);
            }
            this.q = a;
            ArrayList arrayList = new ArrayList();
            yr4 listIterator = a.b.listIterator(0);
            while (listIterator.hasNext()) {
                ly3 ly3Var3 = (ly3) listIterator.next();
                ArrayList arrayList2 = new ArrayList();
                yr4 listIterator2 = ly3Var3.a.listIterator(0);
                while (listIterator2.hasNext()) {
                    ky3 ky3Var2 = (ky3) listIterator2.next();
                    wyh.q(ky3Var2.h.isEmpty());
                    jy3 a2 = ky3Var2.a();
                    a2.h = fv5.q(fv5.u(new ire((byte) 1)));
                    arrayList2.add(new ky3(a2));
                }
                wyh.f(!arrayList2.isEmpty());
                rv5 rv5Var2 = ly3Var3.b;
                if (rv5Var2.contains(-2)) {
                    c57 c57Var2 = new c57(arrayList2);
                    boolean z2 = ly3Var3.c;
                    wyh.q(((rv5) c57Var2.c).contains(-2));
                    if (z2) {
                        ?? yu5Var2 = new yu5(4);
                        yu5Var2.g((rv5) c57Var2.c);
                        yu5Var2.c(1);
                        c57Var2.c = yu5Var2.h();
                    } else {
                        rv5 rv5Var3 = (rv5) c57Var2.c;
                        int i = rv5.c;
                        mwa mwaVar = new mwa(1);
                        wyh.l(rv5Var3, "set1");
                        c57Var2.c = rv5.q(new dla(rv5Var3, mwaVar, (byte) 1));
                    }
                    boolean z3 = ly3Var3.d;
                    wyh.q(((rv5) c57Var2.c).contains(-2));
                    if (z3) {
                        ?? yu5Var3 = new yu5(4);
                        yu5Var3.g((rv5) c57Var2.c);
                        yu5Var3.c(2);
                        c57Var2.c = yu5Var3.h();
                    } else {
                        rv5 rv5Var4 = (rv5) c57Var2.c;
                        int i2 = rv5.c;
                        mwa mwaVar2 = new mwa(2);
                        wyh.l(rv5Var4, "set1");
                        c57Var2.c = rv5.q(new dla(rv5Var4, mwaVar2, (byte) 1));
                    }
                    ly3Var = new ly3(c57Var2);
                } else {
                    c57 c57Var3 = new c57(rv5Var2);
                    ((dv5) c57Var3.b).d(arrayList2);
                    ly3Var = new ly3(c57Var3);
                }
                arrayList.add(ly3Var);
            }
            ht2 ht2Var2 = new ht2();
            ht2Var2.b = a.b;
            ht2Var2.c = a.c;
            ht2Var2.d = a.d;
            ht2Var2.e = a.e;
            ht2Var2.f = a.f;
            wyh.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
            ht2Var2.b = fv5.q(arrayList);
            this.p = ht2Var2.a();
            this.r = str;
            d1f d1fVar = this.b;
            LogSessionId d = d();
            ht2 ht2Var3 = this.q;
            ht2Var3.getClass();
            vn2 vn2Var = new vn2(ht2Var3, this.f, krbVar, d1fVar);
            nb3.d();
            Context context = this.a;
            ht2 ht2Var4 = this.p;
            ht2Var4.getClass();
            wki wkiVar = this.g;
            vg3 vg3Var = this.h;
            pd3 pd3Var = this.i;
            gj9 gj9Var = this.c;
            hj8 hj8Var = this.m;
            cf3 cf3Var = this.j;
            String str2 = this.r;
            str2.getClass();
            sd3 sd3Var = new sd3(context, ht2Var4, d1fVar, wkiVar, vg3Var, pd3Var, gj9Var, hj8Var, vn2Var, krbVar, d, false, cf3Var, str2);
            this.o = sd3Var;
            String str3 = sd3Var.n;
            cf3 cf3Var2 = sd3Var.m;
            sw9 sw9Var = sd3Var.p;
            l1f l1fVar = new l1f(sd3Var.a, sd3Var.b, sd3Var.c, sd3Var.d, sd3Var.e, sd3Var.f, sd3Var.g, new yr7(str3, cf3Var2, sw9Var, 0, null), sw9Var, sd3Var.i, sd3Var.j, 0L, sd3Var.k, sd3Var.l);
            sd3Var.q = l1fVar;
            l1fVar.e();
            l1fVar.i.j(1);
            synchronized (l1fVar.q) {
                l1fVar.z = 1;
                l1fVar.A = 0;
            }
            String str4 = lbf.a;
            nb3.b();
            return;
        }
        rfe.b("Transformer is accessed on the wrong thread.");
    }
}

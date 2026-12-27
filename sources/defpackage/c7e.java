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
public final class c7e {
    public static final short u;
    public final Context a;
    public final y6e b;
    public final tq9 c;
    public final boolean d;
    public final short e;
    public final el6 f;
    public final ihh g;
    public final pj3 h;
    public final lg3 i;
    public final kb5 j;
    public final Looper k;
    public final a1c l;
    public final qs8 m = new qs8(this, (byte) 23);
    public final qa3 n;
    public og3 o;
    public vv2 p;
    public vv2 q;
    public String r;
    public p14 s;
    public hf9 t;

    static {
        long j;
        m67.a("media3.transformer");
        if (ghe.S()) {
            j = 25000;
        } else {
            j = 10000;
        }
        u = (int) j;
    }

    public c7e(Context context, y6e y6eVar, tq9 tq9Var, boolean z, long j, el6 el6Var, ihh ihhVar, pj3 pj3Var, lg3 lg3Var, kb5 kb5Var, Looper looper, qa3 qa3Var) {
        this.a = context;
        this.b = y6eVar;
        this.c = tq9Var;
        this.d = z;
        this.e = (int) j;
        this.f = el6Var;
        this.g = ihhVar;
        this.h = pj3Var;
        this.i = lg3Var;
        this.j = kb5Var;
        this.k = looper;
        this.n = qa3Var;
        this.l = new a1c(new Handler(looper, null));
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
            og3 og3Var = this.o;
            if (og3Var == null) {
                c();
                return;
            }
            int i = 0;
            int i2 = -1;
            try {
                og3Var.a();
                if (myLooper == looper) {
                    return;
                }
            } finally {
                ?? obj = new Object();
                if (Looper.myLooper() == looper) {
                    og3 og3Var2 = this.o;
                    if (og3Var2 != 0) {
                        i = og3Var2.b(obj);
                    }
                    if (a()) {
                        if (i == 2) {
                            i2 = obj.a;
                        }
                        if (this.s == null) {
                            d();
                        }
                        p14 p14Var = this.s;
                        p14Var.getClass();
                        p14Var.e(i2);
                    }
                    this.o = null;
                    c();
                }
                dld.b("Transformer is accessed on the wrong thread.");
                return;
            }
            dld.b("Transformer is accessed on the wrong thread.");
            return;
        }
        dld.b("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        hf9 hf9Var = this.t;
        if (hf9Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) hf9Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) hf9Var.b).shutdownNow();
            this.t = null;
        }
    }

    public final android.media.metrics.LogSessionId d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7e.d():android.media.metrics.LogSessionId");
    }

    public final void e(l14 l14Var, String str) {
        boolean z;
        m14 m14Var;
        a1c a1cVar = this.l;
        f16 f16Var = m14.e;
        sl2 sl2Var = new sl2((byte) 25);
        ((r06) sl2Var.b).c(l14Var);
        m14 m14Var2 = new m14(sl2Var);
        ?? m06Var = new m06(4);
        m06Var.c(m14Var2);
        m06Var.f(new m14[0]);
        tq9 g = m06Var.g();
        vv2 vv2Var = new vv2();
        i4h.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        vv2Var.b = t06.q(g);
        vv2Var.c = ceh.e;
        vv2Var.d = s14.c;
        vv2 a = vv2Var.a();
        if (Looper.myLooper() == this.k) {
            if (this.o == null) {
                z = true;
            } else {
                z = false;
            }
            i4h.p("There is already an export in progress.", z);
            long j = this.e;
            if (j != -9223372036854775807L) {
                ryb rybVar = new ryb(this, (byte) 11);
                hf9 hf9Var = new hf9(j, rybVar);
                this.t = hf9Var;
                hf9Var.d = ((ScheduledExecutorService) hf9Var.b).schedule(new mre(rybVar, (byte) 23), hf9Var.a, TimeUnit.MILLISECONDS);
            }
            this.q = a;
            ArrayList arrayList = new ArrayList();
            vv4 listIterator = a.b.listIterator(0);
            while (listIterator.hasNext()) {
                m14 m14Var3 = (m14) listIterator.next();
                ArrayList arrayList2 = new ArrayList();
                vv4 listIterator2 = m14Var3.a.listIterator(0);
                while (listIterator2.hasNext()) {
                    l14 l14Var2 = (l14) listIterator2.next();
                    i4h.q(l14Var2.h.isEmpty());
                    k14 a2 = l14Var2.a();
                    a2.h = t06.q(t06.u(new gxd((byte) 1)));
                    arrayList2.add(new l14(a2));
                }
                i4h.f(!arrayList2.isEmpty());
                f16 f16Var2 = m14Var3.b;
                if (f16Var2.contains(-2)) {
                    sl2 sl2Var2 = new sl2(arrayList2);
                    boolean z2 = m14Var3.c;
                    i4h.q(((f16) sl2Var2.c).contains(-2));
                    if (z2) {
                        ?? m06Var2 = new m06(4);
                        m06Var2.g((f16) sl2Var2.c);
                        m06Var2.c(1);
                        sl2Var2.c = m06Var2.h();
                    } else {
                        f16 f16Var3 = (f16) sl2Var2.c;
                        int i = f16.c;
                        t5b t5bVar = new t5b(1);
                        i4h.l(f16Var3, "set1");
                        sl2Var2.c = f16.q(new sta(f16Var3, t5bVar, (byte) 1));
                    }
                    boolean z3 = m14Var3.d;
                    i4h.q(((f16) sl2Var2.c).contains(-2));
                    if (z3) {
                        ?? m06Var3 = new m06(4);
                        m06Var3.g((f16) sl2Var2.c);
                        m06Var3.c(2);
                        sl2Var2.c = m06Var3.h();
                    } else {
                        f16 f16Var4 = (f16) sl2Var2.c;
                        int i2 = f16.c;
                        t5b t5bVar2 = new t5b(2);
                        i4h.l(f16Var4, "set1");
                        sl2Var2.c = f16.q(new sta(f16Var4, t5bVar2, (byte) 1));
                    }
                    m14Var = new m14(sl2Var2);
                } else {
                    sl2 sl2Var3 = new sl2(f16Var2);
                    ((r06) sl2Var3.b).d(arrayList2);
                    m14Var = new m14(sl2Var3);
                }
                arrayList.add(m14Var);
            }
            vv2 vv2Var2 = new vv2();
            vv2Var2.b = a.b;
            vv2Var2.c = a.c;
            vv2Var2.d = a.d;
            vv2Var2.e = a.e;
            vv2Var2.f = a.f;
            i4h.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
            vv2Var2.b = t06.q(arrayList);
            this.p = vv2Var2.a();
            this.r = str;
            y6e y6eVar = this.b;
            LogSessionId d = d();
            vv2 vv2Var3 = this.q;
            vv2Var3.getClass();
            jq2 jq2Var = new jq2(vv2Var3, this.f, a1cVar, y6eVar);
            je3.d();
            Context context = this.a;
            vv2 vv2Var4 = this.p;
            vv2Var4.getClass();
            ihh ihhVar = this.g;
            pj3 pj3Var = this.h;
            lg3 lg3Var = this.i;
            tq9 tq9Var = this.c;
            qs8 qs8Var = this.m;
            kb5 kb5Var = this.j;
            String str2 = this.r;
            str2.getClass();
            og3 og3Var = new og3(context, vv2Var4, y6eVar, ihhVar, pj3Var, lg3Var, tq9Var, qs8Var, jq2Var, a1cVar, d, false, kb5Var, str2);
            this.o = og3Var;
            String str3 = og3Var.n;
            kb5 kb5Var2 = og3Var.m;
            kb5 kb5Var3 = og3Var.p;
            g7e g7eVar = new g7e(og3Var.a, og3Var.b, og3Var.c, og3Var.d, og3Var.e, og3Var.f, og3Var.g, new xx7(str3, kb5Var2, kb5Var3, 0, null), kb5Var3, og3Var.i, og3Var.j, 0L, og3Var.k, og3Var.l);
            og3Var.q = g7eVar;
            g7eVar.e();
            g7eVar.i.j(1);
            synchronized (g7eVar.q) {
                g7eVar.z = 1;
                g7eVar.A = 0;
            }
            String str4 = ghe.a;
            je3.b();
            return;
        }
        dld.b("Transformer is accessed on the wrong thread.");
    }
}

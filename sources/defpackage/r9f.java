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
public final class r9f {
    public static final short u;
    public final Context a;
    public final n9f b;
    public final wd9 c;
    public final boolean d;
    public final short e;
    public final pb6 f;
    public final hsi g;
    public final ef3 h;
    public final ac3 i;
    public final dig j;
    public final Looper k;
    public final zjb l;
    public final w6b m = new w6b(this, (byte) 6);
    public final ml0 n;
    public dc3 o;
    public rr2 p;
    public rr2 q;
    public String r;
    public xw3 s;
    public r29 t;

    static {
        long j;
        xw6.a("media3.transformer");
        if (pjf.S()) {
            j = 25000;
        } else {
            j = 10000;
        }
        u = (int) j;
    }

    public r9f(Context context, n9f n9fVar, wd9 wd9Var, boolean z, long j, pb6 pb6Var, hsi hsiVar, ef3 ef3Var, ac3 ac3Var, dig digVar, Looper looper, ml0 ml0Var) {
        this.a = context;
        this.b = n9fVar;
        this.c = wd9Var;
        this.d = z;
        this.e = (int) j;
        this.f = pb6Var;
        this.g = hsiVar;
        this.h = ef3Var;
        this.i = ac3Var;
        this.j = digVar;
        this.k = looper;
        this.n = ml0Var;
        this.l = new zjb(new Handler(looper, null));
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
            dc3 dc3Var = this.o;
            if (dc3Var == null) {
                c();
                return;
            }
            int i = 0;
            int i2 = -1;
            try {
                dc3Var.a();
                if (myLooper == looper) {
                    return;
                }
            } finally {
                ?? obj = new Object();
                if (Looper.myLooper() == looper) {
                    dc3 dc3Var2 = this.o;
                    if (dc3Var2 != 0) {
                        i = dc3Var2.b(obj);
                    }
                    if (a()) {
                        if (i == 2) {
                            i2 = obj.a;
                        }
                        if (this.s == null) {
                            d();
                        }
                        xw3 xw3Var = this.s;
                        xw3Var.getClass();
                        xw3Var.e(i2);
                    }
                    this.o = null;
                    c();
                }
                une.b("Transformer is accessed on the wrong thread.");
                return;
            }
            une.b("Transformer is accessed on the wrong thread.");
            return;
        }
        une.b("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        r29 r29Var = this.t;
        if (r29Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) r29Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) r29Var.b).shutdownNow();
            this.t = null;
        }
    }

    public final android.media.metrics.LogSessionId d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r9f.d():android.media.metrics.LogSessionId");
    }

    public final void e(tw3 tw3Var, String str) {
        boolean z;
        uw3 uw3Var;
        zjb zjbVar = this.l;
        hs5 hs5Var = uw3.e;
        oj3 oj3Var = new oj3((byte) 2);
        ((tr5) oj3Var.b).c(tw3Var);
        uw3 uw3Var2 = new uw3(oj3Var);
        ?? pr5Var = new pr5(4);
        pr5Var.c(uw3Var2);
        pr5Var.f(new uw3[0]);
        wd9 g = pr5Var.g();
        rr2 rr2Var = new rr2();
        a7i.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        rr2Var.b = vr5.q(g);
        rr2Var.c = rfi.d;
        rr2Var.d = ax3.c;
        rr2 a = rr2Var.a();
        if (Looper.myLooper() == this.k) {
            if (this.o == null) {
                z = true;
            } else {
                z = false;
            }
            a7i.p("There is already an export in progress.", z);
            long j = this.e;
            if (j != -9223372036854775807L) {
                i9b i9bVar = new i9b(this, (byte) 13);
                r29 r29Var = new r29(j, i9bVar);
                this.t = r29Var;
                r29Var.d = ((ScheduledExecutorService) r29Var.b).schedule(new b5g(i9bVar, (byte) 1), r29Var.a, TimeUnit.MILLISECONDS);
            }
            this.q = a;
            ArrayList arrayList = new ArrayList();
            mp4 listIterator = a.b.listIterator(0);
            while (listIterator.hasNext()) {
                uw3 uw3Var3 = (uw3) listIterator.next();
                ArrayList arrayList2 = new ArrayList();
                mp4 listIterator2 = uw3Var3.a.listIterator(0);
                while (listIterator2.hasNext()) {
                    tw3 tw3Var2 = (tw3) listIterator2.next();
                    a7i.q(tw3Var2.h.isEmpty());
                    sw3 a2 = tw3Var2.a();
                    a2.h = vr5.q(vr5.u(new e0f((byte) 1)));
                    arrayList2.add(new tw3(a2));
                }
                a7i.f(!arrayList2.isEmpty());
                hs5 hs5Var2 = uw3Var3.b;
                if (hs5Var2.contains(-2)) {
                    oj3 oj3Var2 = new oj3(arrayList2);
                    boolean z2 = uw3Var3.c;
                    a7i.q(((hs5) oj3Var2.c).contains(-2));
                    if (z2) {
                        ?? pr5Var2 = new pr5(4);
                        pr5Var2.g((hs5) oj3Var2.c);
                        pr5Var2.f(1);
                        oj3Var2.c = pr5Var2.h();
                    } else {
                        hs5 hs5Var3 = (hs5) oj3Var2.c;
                        int i = hs5.c;
                        vpa vpaVar = new vpa(1);
                        a7i.l(hs5Var3, "set1");
                        oj3Var2.c = new sea(hs5Var3, vpaVar, (byte) 1).c();
                    }
                    boolean z3 = uw3Var3.d;
                    a7i.q(((hs5) oj3Var2.c).contains(-2));
                    if (z3) {
                        ?? pr5Var3 = new pr5(4);
                        pr5Var3.g((hs5) oj3Var2.c);
                        pr5Var3.f(2);
                        oj3Var2.c = pr5Var3.h();
                    } else {
                        hs5 hs5Var4 = (hs5) oj3Var2.c;
                        int i2 = hs5.c;
                        vpa vpaVar2 = new vpa(2);
                        a7i.l(hs5Var4, "set1");
                        oj3Var2.c = new sea(hs5Var4, vpaVar2, (byte) 1).c();
                    }
                    uw3Var = new uw3(oj3Var2);
                } else {
                    oj3 oj3Var3 = new oj3(hs5Var2);
                    ((tr5) oj3Var3.b).d(arrayList2);
                    uw3Var = new uw3(oj3Var3);
                }
                arrayList.add(uw3Var);
            }
            rr2 rr2Var2 = new rr2();
            rr2Var2.b = a.b;
            rr2Var2.c = a.c;
            rr2Var2.d = a.d;
            rr2Var2.e = a.e;
            rr2Var2.f = a.f;
            a7i.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
            rr2Var2.b = vr5.q(arrayList);
            this.p = rr2Var2.a();
            this.r = str;
            n9f n9fVar = this.b;
            LogSessionId d = d();
            rr2 rr2Var3 = this.q;
            rr2Var3.getClass();
            hm2 hm2Var = new hm2(rr2Var3, this.f, zjbVar, n9fVar);
            y93.d();
            Context context = this.a;
            rr2 rr2Var4 = this.p;
            rr2Var4.getClass();
            hsi hsiVar = this.g;
            ef3 ef3Var = this.h;
            ac3 ac3Var = this.i;
            wd9 wd9Var = this.c;
            w6b w6bVar = this.m;
            dig digVar = this.j;
            String str2 = this.r;
            str2.getClass();
            dc3 dc3Var = new dc3(context, rr2Var4, n9fVar, hsiVar, ef3Var, ac3Var, wd9Var, w6bVar, hm2Var, zjbVar, d, false, digVar, str2);
            this.o = dc3Var;
            String str3 = dc3Var.n;
            dig digVar2 = dc3Var.m;
            dig digVar3 = dc3Var.p;
            v9f v9fVar = new v9f(dc3Var.a, dc3Var.b, dc3Var.c, dc3Var.d, dc3Var.e, dc3Var.f, dc3Var.g, new tn7(str3, digVar2, digVar3, 0, null), digVar3, dc3Var.i, dc3Var.j, 0L, dc3Var.k, dc3Var.l);
            dc3Var.q = v9fVar;
            v9fVar.e();
            v9fVar.i.j(1);
            synchronized (v9fVar.q) {
                v9fVar.z = 1;
                v9fVar.A = 0;
            }
            String str4 = pjf.a;
            y93.b();
            return;
        }
        une.b("Transformer is accessed on the wrong thread.");
    }
}

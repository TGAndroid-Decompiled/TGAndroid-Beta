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
public final class eye {
    public static final short u;
    public final Context a;
    public final aye b;
    public final oh9 c;
    public final boolean d;
    public final short e;
    public final ze6 f;
    public final chi g;
    public final ug3 h;
    public final od3 i;
    public final bf3 j;
    public final Looper k;
    public final cpb l;
    public final ph8 m = new ph8(this, (byte) 28);
    public final cl0 n;
    public rd3 o;
    public gt2 p;
    public gt2 q;
    public String r;
    public ny3 s;
    public h69 t;

    static {
        long j;
        oz6.a("media3.transformer");
        if (t7f.S()) {
            j = 25000;
        } else {
            j = 10000;
        }
        u = (int) j;
    }

    public eye(Context context, aye ayeVar, oh9 oh9Var, boolean z, long j, ze6 ze6Var, chi chiVar, ug3 ug3Var, od3 od3Var, bf3 bf3Var, Looper looper, cl0 cl0Var) {
        this.a = context;
        this.b = ayeVar;
        this.c = oh9Var;
        this.d = z;
        this.e = (int) j;
        this.f = ze6Var;
        this.g = chiVar;
        this.h = ug3Var;
        this.i = od3Var;
        this.j = bf3Var;
        this.k = looper;
        this.n = cl0Var;
        this.l = new cpb(new Handler(looper, null));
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
            rd3 rd3Var = this.o;
            if (rd3Var == null) {
                c();
                return;
            }
            int i = 0;
            int i2 = -1;
            try {
                rd3Var.a();
                if (myLooper == looper) {
                    return;
                }
            } finally {
                ?? obj = new Object();
                if (Looper.myLooper() == looper) {
                    rd3 rd3Var2 = this.o;
                    if (rd3Var2 != 0) {
                        i = rd3Var2.b(obj);
                    }
                    if (a()) {
                        if (i == 2) {
                            i2 = obj.a;
                        }
                        if (this.s == null) {
                            d();
                        }
                        ny3 ny3Var = this.s;
                        ny3Var.getClass();
                        ny3Var.e(i2);
                    }
                    this.o = null;
                    c();
                }
                vce.b("Transformer is accessed on the wrong thread.");
                return;
            }
            vce.b("Transformer is accessed on the wrong thread.");
            return;
        }
        vce.b("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        h69 h69Var = this.t;
        if (h69Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) h69Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) h69Var.b).shutdownNow();
            this.t = null;
        }
    }

    public final android.media.metrics.LogSessionId d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eye.d():android.media.metrics.LogSessionId");
    }

    public final void e(jy3 jy3Var, String str) {
        boolean z;
        ky3 ky3Var;
        cpb cpbVar = this.l;
        pv5 pv5Var = ky3.e;
        v37 v37Var = new v37((byte) 27);
        ((bv5) v37Var.b).c(jy3Var);
        ky3 ky3Var2 = new ky3(v37Var);
        ?? wu5Var = new wu5(4);
        wu5Var.c(ky3Var2);
        wu5Var.f(new ky3[0]);
        oh9 g = wu5Var.g();
        gt2 gt2Var = new gt2();
        evh.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        gt2Var.b = dv5.q(g);
        gt2Var.c = k4i.e;
        gt2Var.d = qy3.c;
        gt2 a = gt2Var.a();
        if (Looper.myLooper() == this.k) {
            if (this.o == null) {
                z = true;
            } else {
                z = false;
            }
            evh.p("There is already an export in progress.", z);
            long j = this.e;
            if (j != -9223372036854775807L) {
                uce uceVar = new uce(this, (byte) 9);
                h69 h69Var = new h69(j, uceVar);
                this.t = h69Var;
                h69Var.d = ((ScheduledExecutorService) h69Var.b).schedule(new ehf(uceVar, (byte) 26), h69Var.a, TimeUnit.MILLISECONDS);
            }
            this.q = a;
            ArrayList arrayList = new ArrayList();
            xr4 listIterator = a.b.listIterator(0);
            while (listIterator.hasNext()) {
                ky3 ky3Var3 = (ky3) listIterator.next();
                ArrayList arrayList2 = new ArrayList();
                xr4 listIterator2 = ky3Var3.a.listIterator(0);
                while (listIterator2.hasNext()) {
                    jy3 jy3Var2 = (jy3) listIterator2.next();
                    evh.q(jy3Var2.h.isEmpty());
                    iy3 a2 = jy3Var2.a();
                    a2.h = dv5.q(dv5.u(new hoe((byte) 1)));
                    arrayList2.add(new jy3(a2));
                }
                evh.f(!arrayList2.isEmpty());
                pv5 pv5Var2 = ky3Var3.b;
                if (pv5Var2.contains(-2)) {
                    v37 v37Var2 = new v37(arrayList2);
                    boolean z2 = ky3Var3.c;
                    evh.q(((pv5) v37Var2.c).contains(-2));
                    if (z2) {
                        ?? wu5Var2 = new wu5(4);
                        wu5Var2.g((pv5) v37Var2.c);
                        wu5Var2.c(1);
                        v37Var2.c = wu5Var2.h();
                    } else {
                        pv5 pv5Var3 = (pv5) v37Var2.c;
                        int i = pv5.c;
                        sua suaVar = new sua(1);
                        evh.l(pv5Var3, "set1");
                        v37Var2.c = pv5.q(new ija(pv5Var3, suaVar, (byte) 1));
                    }
                    boolean z3 = ky3Var3.d;
                    evh.q(((pv5) v37Var2.c).contains(-2));
                    if (z3) {
                        ?? wu5Var3 = new wu5(4);
                        wu5Var3.g((pv5) v37Var2.c);
                        wu5Var3.c(2);
                        v37Var2.c = wu5Var3.h();
                    } else {
                        pv5 pv5Var4 = (pv5) v37Var2.c;
                        int i2 = pv5.c;
                        sua suaVar2 = new sua(2);
                        evh.l(pv5Var4, "set1");
                        v37Var2.c = pv5.q(new ija(pv5Var4, suaVar2, (byte) 1));
                    }
                    ky3Var = new ky3(v37Var2);
                } else {
                    v37 v37Var3 = new v37(pv5Var2);
                    ((bv5) v37Var3.b).d(arrayList2);
                    ky3Var = new ky3(v37Var3);
                }
                arrayList.add(ky3Var);
            }
            gt2 gt2Var2 = new gt2();
            gt2Var2.b = a.b;
            gt2Var2.c = a.c;
            gt2Var2.d = a.d;
            gt2Var2.e = a.e;
            gt2Var2.f = a.f;
            evh.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
            gt2Var2.b = dv5.q(arrayList);
            this.p = gt2Var2.a();
            this.r = str;
            aye ayeVar = this.b;
            LogSessionId d = d();
            gt2 gt2Var3 = this.q;
            gt2Var3.getClass();
            un2 un2Var = new un2(gt2Var3, this.f, cpbVar, ayeVar);
            mb3.d();
            Context context = this.a;
            gt2 gt2Var4 = this.p;
            gt2Var4.getClass();
            chi chiVar = this.g;
            ug3 ug3Var = this.h;
            od3 od3Var = this.i;
            oh9 oh9Var = this.c;
            ph8 ph8Var = this.m;
            bf3 bf3Var = this.j;
            String str2 = this.r;
            str2.getClass();
            rd3 rd3Var = new rd3(context, gt2Var4, ayeVar, chiVar, ug3Var, od3Var, oh9Var, ph8Var, un2Var, cpbVar, d, false, bf3Var, str2);
            this.o = rd3Var;
            String str3 = rd3Var.n;
            bf3 bf3Var2 = rd3Var.m;
            yu9 yu9Var = rd3Var.p;
            iye iyeVar = new iye(rd3Var.a, rd3Var.b, rd3Var.c, rd3Var.d, rd3Var.e, rd3Var.f, rd3Var.g, new tq7(str3, bf3Var2, yu9Var, 0, null), yu9Var, rd3Var.i, rd3Var.j, 0L, rd3Var.k, rd3Var.l);
            rd3Var.q = iyeVar;
            iyeVar.e();
            iyeVar.i.j(1);
            synchronized (iyeVar.q) {
                iyeVar.z = 1;
                iyeVar.A = 0;
            }
            String str4 = t7f.a;
            mb3.b();
            return;
        }
        vce.b("Transformer is accessed on the wrong thread.");
    }
}

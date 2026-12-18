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
public final class ulc {
    public static final short u;
    public final Context a;
    public final qlc b;
    public final hp9 c;
    public final boolean d;
    public final short e;
    public final bk6 f;
    public final pvf g;
    public final ui3 h;
    public final pf3 i;
    public final ah3 j;
    public final Looper k;
    public final fzb l;
    public final d99 m = new d99(this, (byte) 18);
    public final zk0 n;
    public sf3 o;
    public av2 p;
    public av2 q;
    public String r;
    public n04 s;
    public sd9 t;

    static {
        long j;
        h57.a("media3.transformer");
        if (ovc.S()) {
            j = 25000;
        } else {
            j = 10000;
        }
        u = (int) j;
    }

    public ulc(Context context, qlc qlcVar, hp9 hp9Var, boolean z, long j, bk6 bk6Var, pvf pvfVar, ui3 ui3Var, pf3 pf3Var, ah3 ah3Var, Looper looper, zk0 zk0Var) {
        this.a = context;
        this.b = qlcVar;
        this.c = hp9Var;
        this.d = z;
        this.e = (int) j;
        this.f = bk6Var;
        this.g = pvfVar;
        this.h = ui3Var;
        this.i = pf3Var;
        this.j = ah3Var;
        this.k = looper;
        this.n = zk0Var;
        this.l = new fzb(new Handler(looper, null));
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
            sf3 sf3Var = this.o;
            if (sf3Var == null) {
                c();
                return;
            }
            int i = 0;
            int i2 = -1;
            try {
                sf3Var.a();
                if (myLooper == looper) {
                    return;
                }
            } finally {
                ?? obj = new Object();
                if (Looper.myLooper() == looper) {
                    sf3 sf3Var2 = this.o;
                    if (sf3Var2 != 0) {
                        i = sf3Var2.b(obj);
                    }
                    if (a()) {
                        if (i == 2) {
                            i2 = obj.a;
                        }
                        if (this.s == null) {
                            d();
                        }
                        n04 n04Var = this.s;
                        n04Var.getClass();
                        n04Var.e(i2);
                    }
                    this.o = null;
                    c();
                }
                wzb.b("Transformer is accessed on the wrong thread.");
                return;
            }
            wzb.b("Transformer is accessed on the wrong thread.");
            return;
        }
        wzb.b("Transformer is accessed on the wrong thread.");
    }

    public final void c() {
        sd9 sd9Var = this.t;
        if (sd9Var != null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) sd9Var.d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            ((ScheduledExecutorService) sd9Var.b).shutdownNow();
            this.t = null;
        }
    }

    public final android.media.metrics.LogSessionId d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulc.d():android.media.metrics.LogSessionId");
    }

    public final void e(j04 j04Var, String str) {
        boolean z;
        k04 k04Var;
        fzb fzbVar = this.l;
        g06 g06Var = k04.e;
        o97 o97Var = new o97((byte) 24);
        ((sz5) o97Var.a).c(j04Var);
        k04 k04Var2 = new k04(o97Var);
        ?? nz5Var = new nz5(4);
        nz5Var.c(k04Var2);
        nz5Var.f(new k04[0]);
        hp9 g = nz5Var.g();
        av2 av2Var = new av2();
        nif.e("The composition must contain at least one EditedMediaItemSequence.", !g.isEmpty());
        av2Var.b = uz5.q(g);
        av2Var.c = jsf.e;
        av2Var.d = q04.c;
        av2 a = av2Var.a();
        if (Looper.myLooper() == this.k) {
            if (this.o == null) {
                z = true;
            } else {
                z = false;
            }
            nif.p("There is already an export in progress.", z);
            long j = this.e;
            if (j != -9223372036854775807L) {
                t6c t6cVar = new t6c(this, (byte) 5);
                sd9 sd9Var = new sd9(j, t6cVar);
                this.t = sd9Var;
                sd9Var.d = ((ScheduledExecutorService) sd9Var.b).schedule(new m6d(t6cVar, (byte) 19), sd9Var.a, TimeUnit.MILLISECONDS);
            }
            this.q = a;
            ArrayList arrayList = new ArrayList();
            xu4 listIterator = a.b.listIterator(0);
            while (listIterator.hasNext()) {
                k04 k04Var3 = (k04) listIterator.next();
                ArrayList arrayList2 = new ArrayList();
                xu4 listIterator2 = k04Var3.a.listIterator(0);
                while (listIterator2.hasNext()) {
                    j04 j04Var2 = (j04) listIterator2.next();
                    nif.q(j04Var2.h.isEmpty());
                    i04 a2 = j04Var2.a();
                    a2.h = uz5.q(uz5.u(new wbc((byte) 1)));
                    arrayList2.add(new j04(a2));
                }
                nif.f(!arrayList2.isEmpty());
                g06 g06Var2 = k04Var3.b;
                if (g06Var2.contains(-2)) {
                    ?? obj = new Object();
                    int i = g06.c;
                    obj.b = new e4b(-2);
                    nz5 nz5Var2 = new nz5(4);
                    nz5Var2.d(arrayList2);
                    obj.a = nz5Var2;
                    boolean z2 = k04Var3.c;
                    nif.q(((g06) obj.b).contains(-2));
                    if (z2) {
                        ?? nz5Var3 = new nz5(4);
                        nz5Var3.g((g06) obj.b);
                        nz5Var3.c(1);
                        obj.b = nz5Var3.h();
                    } else {
                        g06 g06Var3 = (g06) obj.b;
                        int i2 = g06.c;
                        e4b e4bVar = new e4b(1);
                        nif.l(g06Var3, "set1");
                        obj.b = g06.q(new isa(g06Var3, e4bVar, (byte) 1));
                    }
                    boolean z3 = k04Var3.d;
                    nif.q(((g06) obj.b).contains(-2));
                    if (z3) {
                        ?? nz5Var4 = new nz5(4);
                        nz5Var4.g((g06) obj.b);
                        nz5Var4.c(2);
                        obj.b = nz5Var4.h();
                    } else {
                        g06 g06Var4 = (g06) obj.b;
                        int i3 = g06.c;
                        e4b e4bVar2 = new e4b(2);
                        nif.l(g06Var4, "set1");
                        obj.b = g06.q(new isa(g06Var4, e4bVar2, (byte) 1));
                    }
                    k04Var = new k04(obj);
                } else {
                    ?? obj2 = new Object();
                    nif.q(!g06Var2.isEmpty());
                    nif.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", k04.e.containsAll(g06Var2));
                    obj2.b = g06.q(g06Var2);
                    obj2.a = new nz5(4);
                    ((sz5) obj2.a).d(arrayList2);
                    k04Var = new k04(obj2);
                }
                arrayList.add(k04Var);
            }
            av2 av2Var2 = new av2();
            av2Var2.b = a.b;
            av2Var2.c = a.c;
            av2Var2.d = a.d;
            av2Var2.e = a.e;
            av2Var2.f = a.f;
            nif.e("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
            av2Var2.b = uz5.q(arrayList);
            this.p = av2Var2.a();
            this.r = str;
            qlc qlcVar = this.b;
            LogSessionId d = d();
            av2 av2Var3 = this.q;
            av2Var3.getClass();
            pp2 pp2Var = new pp2(av2Var3, this.f, fzbVar, qlcVar);
            nd3.d();
            Context context = this.a;
            av2 av2Var4 = this.p;
            av2Var4.getClass();
            pvf pvfVar = this.g;
            ui3 ui3Var = this.h;
            pf3 pf3Var = this.i;
            hp9 hp9Var = this.c;
            d99 d99Var = this.m;
            ah3 ah3Var = this.j;
            String str2 = this.r;
            str2.getClass();
            sf3 sf3Var = new sf3(context, av2Var4, qlcVar, pvfVar, ui3Var, pf3Var, hp9Var, d99Var, pp2Var, fzbVar, d, false, ah3Var, str2);
            this.o = sf3Var;
            String str3 = sf3Var.n;
            ah3 ah3Var2 = sf3Var.m;
            y2a y2aVar = sf3Var.p;
            ylc ylcVar = new ylc(sf3Var.a, sf3Var.b, sf3Var.c, sf3Var.d, sf3Var.e, sf3Var.f, sf3Var.g, new qw7(str3, ah3Var2, y2aVar, 0, null), y2aVar, sf3Var.i, sf3Var.j, 0L, sf3Var.k, sf3Var.l);
            sf3Var.q = ylcVar;
            ylcVar.e();
            ylcVar.i.j(1);
            synchronized (ylcVar.q) {
                ylcVar.z = 1;
                ylcVar.A = 0;
            }
            String str4 = ovc.a;
            nd3.b();
            return;
        }
        wzb.b("Transformer is accessed on the wrong thread.");
    }
}

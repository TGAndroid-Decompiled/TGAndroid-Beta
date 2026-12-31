package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
public final class v9f {
    public int A;
    public boolean B;
    public final Context a;
    public final rr2 b;
    public final boolean c;
    public final f17 d;
    public final dig e;
    public final zjb f;
    public final long g;
    public final HandlerThread h;
    public final zjb i;
    public final ArrayList j;
    public final Object k;
    public final sca l;
    public final ArrayList m;
    public final tn7 n;
    public final bs2 o;
    public final Object p;
    public final Object q;
    public final d50 r;
    public final Object s;
    public final wd9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public v9f(Context context, rr2 rr2Var, n9f n9fVar, hsi hsiVar, ef3 ef3Var, ac3 ac3Var, wd9 wd9Var, tn7 tn7Var, dig digVar, hm2 hm2Var, zjb zjbVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = rr2Var;
        this.d = new f17(ac3Var, (byte) 18);
        this.t = wd9Var;
        this.e = digVar;
        this.f = zjbVar;
        this.g = j;
        this.n = tn7Var;
        this.u = z;
        StringBuilder p = qp8.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(pjf.a);
        p.append("]");
        log.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        sca scaVar = new sca(rr2Var);
        vr5 vr5Var = rr2Var.b;
        this.l = scaVar;
        LogSessionId logSessionId2 = logSessionId;
        va3 va3Var = new va3(context, new wk0(new uh2(context)), logSessionId2);
        int i = 0;
        while (i < vr5Var.size()) {
            u9f u9fVar = new u9f(this, i, rr2Var, n9fVar, hsiVar, ef3Var, hm2Var, logSessionId2);
            uw3 uw3Var = (uw3) vr5Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = n9fVar.d;
            boolean z2 = rr2Var.f;
            ?? obj = new Object();
            obj.a = i2;
            obj.b = z2;
            va3 va3Var2 = va3Var;
            arrayList.add(new yba(uw3Var, va3Var2, obj, u9fVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            va3Var = va3Var2;
        }
        this.c = this.x != vr5Var.size();
        this.p = new Object();
        this.o = new bs2();
        this.q = new Object();
        this.r = new Object();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new zjb(new Handler(looper, new qq3(this, (byte) 3)));
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v9f.a():void");
    }

    public final void b(int i, b94 b94Var) {
        boolean z;
        tn7 tn7Var;
        int i2;
        pr5 pr5Var = new pr5(4);
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            yba ybaVar = (yba) this.j.get(i3);
            ybaVar.h();
            pr5Var.d(ybaVar.i.g());
        }
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.B;
        b94 b94Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            log.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + pjf.a + "] [" + xw6.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((vw9) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (b94Var2 == null) {
                        b94Var2 = b94.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((yba) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (b94Var2 == null) {
                        b94Var2 = b94.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                tn7Var = this.n;
            } catch (RuntimeException e3) {
                if (b94Var2 == null) {
                    b94 d = b94.d(e3);
                    this.y = e3;
                    b94Var2 = d;
                }
            } catch (qn7 e4) {
                if (b94Var2 == null) {
                    b94Var2 = new b94("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i == 1) {
                    i2 = 1;
                } else {
                    i2 = 2;
                    if (i != 2) {
                        une.b(loa.k(i, "Unexpected end reason "));
                    }
                }
                tn7Var.b(i2);
                zjb zjbVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                zjbVar.f(new u8f(handlerThread, (byte) 1));
            }
            i2 = 0;
            tn7Var.b(i2);
            zjb zjbVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            zjbVar2.f(new u8f(handlerThread2, (byte) 1));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (b94Var == null) {
            b94Var = b94Var2;
        }
        if (b94Var != null) {
            if (z2) {
                log.h("TransformerInternal", "Export error after export ended", b94Var);
                return;
            }
            a7i.q(this.f.a.post(new w7b(this, pr5Var, b94Var, (byte) 21)));
        } else if (!z2) {
            a7i.q(this.f.a.post(new mwe(this, pr5Var, (byte) 15)));
        }
    }

    public final void c(b94 b94Var) {
        synchronized (this.s) {
            if (this.B) {
                log.h("TransformerInternal", "Export error after export ended", b94Var);
                return;
            }
            e();
            this.i.d(b94Var, 4, 2, 0).b();
        }
    }

    public final void d() {
        if (this.B) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            ((uw3) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((yba) this.j.get(i3)).b(this.r);
            if (b != 2) {
                synchronized (this.q) {
                    this.z = b;
                    this.A = 0;
                }
                return;
            }
            i += this.r.a;
            i2++;
        }
        synchronized (this.q) {
            this.z = 2;
            this.A = i / i2;
        }
    }

    public final void e() {
        a7i.p("Internal thread is dead.", this.h.isAlive());
    }
}

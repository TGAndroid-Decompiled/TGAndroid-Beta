package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
public final class coc {
    public int A;
    public boolean B;
    public final Context a;
    public final dw2 b;
    public final boolean c;
    public final bb7 d;
    public final n4a e;
    public final h1c f;
    public final long g;
    public final HandlerThread h;
    public final h1c i;
    public final ArrayList j;
    public final Object k;
    public final qra l;
    public final ArrayList m;
    public final by7 n;
    public final nw2 o;
    public final Object p;
    public final Object q;
    public final z50 r;
    public final Object s;
    public final zq9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public coc(Context context, dw2 dw2Var, unc uncVar, cyf cyfVar, yj3 yj3Var, tg3 tg3Var, zq9 zq9Var, by7 by7Var, n4a n4aVar, rq2 rq2Var, h1c h1cVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = dw2Var;
        this.d = new bb7(tg3Var, (byte) 16);
        this.t = zq9Var;
        this.e = n4aVar;
        this.f = h1cVar;
        this.g = j;
        this.n = by7Var;
        this.u = z;
        StringBuilder p = j19.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(ayc.a);
        p.append("]");
        j3e.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        qra qraVar = new qra(dw2Var);
        b16 b16Var = dw2Var.b;
        this.l = qraVar;
        LogSessionId logSessionId2 = logSessionId;
        of3 of3Var = new of3(context, new j73(new bm2(context)), logSessionId2);
        int i = 0;
        while (i < b16Var.size()) {
            boc bocVar = new boc(this, i, dw2Var, uncVar, cyfVar, yj3Var, rq2Var, logSessionId2);
            r14 r14Var = (r14) b16Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = uncVar.d;
            boolean z2 = dw2Var.f;
            ?? obj = new Object();
            obj.a = i2;
            obj.b = z2;
            of3 of3Var2 = of3Var;
            arrayList.add(new wqa(r14Var, of3Var2, obj, bocVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            of3Var = of3Var2;
        }
        this.c = this.x != b16Var.size();
        this.p = new Object();
        this.o = new nw2();
        this.q = new Object();
        this.r = new Object();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new h1c(new Handler(looper, new mv3(this, (byte) 3)));
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.coc.a():void");
    }

    public final void b(int i, xe4 xe4Var) {
        boolean z;
        by7 by7Var;
        u06 u06Var = new u06(4);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            wqa wqaVar = (wqa) this.j.get(i2);
            wqaVar.h();
            u06Var.d(wqaVar.i.g());
        }
        int i3 = 1;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.B;
        xe4 xe4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            j3e.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ayc.a + "] [" + t67.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((xaa) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (xe4Var2 == null) {
                        xe4Var2 = xe4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((wqa) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (xe4Var2 == null) {
                        xe4Var2 = xe4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                by7Var = this.n;
            } catch (RuntimeException e3) {
                if (xe4Var2 == null) {
                    xe4 d = xe4.d(e3);
                    this.y = e3;
                    xe4Var2 = d;
                }
            } catch (yx7 e4) {
                if (xe4Var2 == null) {
                    xe4Var2 = new xe4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i != 1) {
                    i3 = 2;
                    if (i != 2) {
                        w5c.h(dg9.m(i, "Unexpected end reason "));
                    }
                }
                by7Var.b(i3);
                h1c h1cVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                h1cVar.f(new vub(handlerThread, (byte) 29));
            }
            i3 = 0;
            by7Var.b(i3);
            h1c h1cVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            h1cVar2.f(new vub(handlerThread2, (byte) 29));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (xe4Var == null) {
            xe4Var = xe4Var2;
        }
        if (xe4Var != null) {
            if (z2) {
                j3e.h("TransformerInternal", "Export error after export ended", xe4Var);
                return;
            }
            alf.q(this.f.a.post(new fpb(this, u06Var, xe4Var, (byte) 20)));
        } else if (!z2) {
            alf.q(this.f.a.post(new y9c(this, u06Var, (byte) 15)));
        }
    }

    public final void c(xe4 xe4Var) {
        synchronized (this.s) {
            if (this.B) {
                j3e.h("TransformerInternal", "Export error after export ended", xe4Var);
                return;
            }
            e();
            this.i.d(xe4Var, 4, 2, 0).b();
        }
    }

    public final void d() {
        if (this.B) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            ((r14) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((wqa) this.j.get(i3)).b(this.r);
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
        alf.p("Internal thread is dead.", this.h.isAlive());
    }
}

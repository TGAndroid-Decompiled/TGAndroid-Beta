package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
public final class umc {
    public int A;
    public boolean B;
    public final Context a;
    public final bw2 b;
    public final boolean c;
    public final ma7 d;
    public final m3a e;
    public final a0c f;
    public final long g;
    public final HandlerThread h;
    public final a0c i;
    public final ArrayList j;
    public final Object k;
    public final qqa l;
    public final ArrayList m;
    public final nx7 n;
    public final lw2 o;
    public final Object p;
    public final Object q;
    public final z50 r;
    public final Object s;
    public final zp9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public umc(Context context, bw2 bw2Var, mmc mmcVar, twf twfVar, wj3 wj3Var, rg3 rg3Var, zp9 zp9Var, nx7 nx7Var, m3a m3aVar, pq2 pq2Var, a0c a0cVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = bw2Var;
        this.d = new ma7(rg3Var, (byte) 16);
        this.t = zp9Var;
        this.e = m3aVar;
        this.f = a0cVar;
        this.g = j;
        this.n = nx7Var;
        this.u = z;
        StringBuilder p = k09.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(swc.a);
        p.append("]");
        b2e.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        qqa qqaVar = new qqa(bw2Var);
        x06 x06Var = bw2Var.b;
        this.l = qqaVar;
        LogSessionId logSessionId2 = logSessionId;
        mf3 mf3Var = new mf3(context, new h73(new zl2(context)), logSessionId2);
        int i = 0;
        while (i < x06Var.size()) {
            tmc tmcVar = new tmc(this, i, bw2Var, mmcVar, twfVar, wj3Var, pq2Var, logSessionId2);
            p14 p14Var = (p14) x06Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = mmcVar.d;
            boolean z2 = bw2Var.f;
            ?? obj = new Object();
            obj.a = i2;
            obj.b = z2;
            mf3 mf3Var2 = mf3Var;
            arrayList.add(new wpa(p14Var, mf3Var2, obj, tmcVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            mf3Var = mf3Var2;
        }
        this.c = this.x != x06Var.size();
        this.p = new Object();
        this.o = new lw2();
        this.q = new Object();
        this.r = new Object();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new a0c(new Handler(looper, new kv3(this, (byte) 3)));
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.umc.a():void");
    }

    public final void b(int i, ve4 ve4Var) {
        boolean z;
        nx7 nx7Var;
        int i2;
        q06 q06Var = new q06(4);
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            wpa wpaVar = (wpa) this.j.get(i3);
            wpaVar.h();
            q06Var.d(wpaVar.i.g());
        }
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.B;
        ve4 ve4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            b2e.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + swc.a + "] [" + e67.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((x9a) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (ve4Var2 == null) {
                        ve4Var2 = ve4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((wpa) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (ve4Var2 == null) {
                        ve4Var2 = ve4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                nx7Var = this.n;
            } catch (RuntimeException e3) {
                if (ve4Var2 == null) {
                    ve4 d = ve4.d(e3);
                    this.y = e3;
                    ve4Var2 = d;
                }
            } catch (kx7 e4) {
                if (ve4Var2 == null) {
                    ve4Var2 = new ve4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i == 1) {
                    i2 = 1;
                } else {
                    i2 = 2;
                    if (i != 2) {
                        qac.g(bxb.i(i, "Unexpected end reason "));
                    }
                }
                nx7Var.b(i2);
                a0c a0cVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                a0cVar.f(new ulc(handlerThread, (byte) 1));
            }
            i2 = 0;
            nx7Var.b(i2);
            a0c a0cVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            a0cVar2.f(new ulc(handlerThread2, (byte) 1));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (ve4Var == null) {
            ve4Var = ve4Var2;
        }
        if (ve4Var != null) {
            if (z2) {
                b2e.h("TransformerInternal", "Export error after export ended", ve4Var);
                return;
            }
            tjf.q(this.f.a.post(new gob(this, q06Var, ve4Var, (byte) 19)));
        } else if (!z2) {
            tjf.q(this.f.a.post(new wbc(this, q06Var, (byte) 11)));
        }
    }

    public final void c(ve4 ve4Var) {
        synchronized (this.s) {
            if (this.B) {
                b2e.h("TransformerInternal", "Export error after export ended", ve4Var);
                return;
            }
            e();
            this.i.d(ve4Var, 4, 2, 0).b();
        }
    }

    public final void d() {
        if (this.B) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            ((p14) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((wpa) this.j.get(i3)).b(this.r);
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
        tjf.p("Internal thread is dead.", this.h.isAlive());
    }
}

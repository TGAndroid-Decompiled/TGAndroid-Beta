package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
public final class g7e {
    public int A;
    public boolean B;
    public final Context a;
    public final vv2 b;
    public final boolean c;
    public final ta7 d;
    public final kb5 e;
    public final a1c f;
    public final long g;
    public final HandlerThread h;
    public final a1c i;
    public final ArrayList j;
    public final Object k;
    public final t5f l;
    public final ArrayList m;
    public final xx7 n;
    public final fw2 o;
    public final Object p;
    public final Object q;
    public final x50 r;
    public final Object s;
    public final tq9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public g7e(Context context, vv2 vv2Var, y6e y6eVar, ihh ihhVar, pj3 pj3Var, lg3 lg3Var, tq9 tq9Var, xx7 xx7Var, kb5 kb5Var, jq2 jq2Var, a1c a1cVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = vv2Var;
        this.d = new ta7(lg3Var, (byte) 16);
        this.t = tq9Var;
        this.e = kb5Var;
        this.f = a1cVar;
        this.g = j;
        this.n = xx7Var;
        this.u = z;
        StringBuilder p = g19.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(ghe.a);
        p.append("]");
        rmf.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        t5f t5fVar = new t5f(vv2Var);
        t06 t06Var = vv2Var.b;
        this.l = t5fVar;
        LogSessionId logSessionId2 = logSessionId;
        gf3 gf3Var = new gf3(context, new om0(new sl2(context)), logSessionId2);
        int i = 0;
        while (i < t06Var.size()) {
            f7e f7eVar = new f7e(this, i, vv2Var, y6eVar, ihhVar, pj3Var, jq2Var, logSessionId2);
            m14 m14Var = (m14) t06Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = y6eVar.d;
            boolean z2 = vv2Var.f;
            ?? obj = new Object();
            obj.a = i2;
            obj.b = z2;
            gf3 gf3Var2 = gf3Var;
            arrayList.add(new oqa(m14Var, gf3Var2, obj, f7eVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            gf3Var = gf3Var2;
        }
        this.c = this.x != t06Var.size();
        this.p = new Object();
        this.o = new fw2();
        this.q = new Object();
        this.r = new Object();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new a1c(new Handler(looper, new gv3(this, (byte) 3)));
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g7e.a():void");
    }

    public final void b(int i, qe4 qe4Var) {
        boolean z;
        xx7 xx7Var;
        m06 m06Var = new m06(4);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            oqa oqaVar = (oqa) this.j.get(i2);
            oqaVar.h();
            m06Var.d(oqaVar.i.g());
        }
        int i3 = 1;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.B;
        qe4 qe4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            rmf.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ghe.a + "] [" + m67.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((paa) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (qe4Var2 == null) {
                        qe4Var2 = qe4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((oqa) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (qe4Var2 == null) {
                        qe4Var2 = qe4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                xx7Var = this.n;
            } catch (RuntimeException e3) {
                if (qe4Var2 == null) {
                    qe4 d = qe4.d(e3);
                    this.y = e3;
                    qe4Var2 = d;
                }
            } catch (ux7 e4) {
                if (qe4Var2 == null) {
                    qe4Var2 = new qe4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i != 1) {
                    i3 = 2;
                    if (i != 2) {
                        dld.b(ayb.i(i, "Unexpected end reason "));
                    }
                }
                xx7Var.b(i3);
                a1c a1cVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                a1cVar.f(new oub(handlerThread, (byte) 29));
            }
            i3 = 0;
            xx7Var.b(i3);
            a1c a1cVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            a1cVar2.f(new oub(handlerThread2, (byte) 29));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (qe4Var == null) {
            qe4Var = qe4Var2;
        }
        if (qe4Var != null) {
            if (z2) {
                rmf.h("TransformerInternal", "Export error after export ended", qe4Var);
                return;
            }
            i4h.q(this.f.a.post(new yob(this, m06Var, qe4Var, (byte) 20)));
        } else if (!z2) {
            i4h.q(this.f.a.post(new rud(this, m06Var, (byte) 13)));
        }
    }

    public final void c(qe4 qe4Var) {
        synchronized (this.s) {
            if (this.B) {
                rmf.h("TransformerInternal", "Export error after export ended", qe4Var);
                return;
            }
            e();
            this.i.d(qe4Var, 4, 2, 0).b();
        }
    }

    public final void d() {
        if (this.B) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            ((m14) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((oqa) this.j.get(i3)).b(this.r);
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
        i4h.p("Internal thread is dead.", this.h.isAlive());
    }
}

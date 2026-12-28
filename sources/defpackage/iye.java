package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
public final class iye {
    public int A;
    public boolean B;
    public final Context a;
    public final gt2 b;
    public final boolean c;
    public final w37 d;
    public final yu9 e;
    public final cpb f;
    public final long g;
    public final HandlerThread h;
    public final cpb i;
    public final ArrayList j;
    public final Object k;
    public final ewf l;
    public final ArrayList m;
    public final tq7 n;
    public final qt2 o;
    public final Object p;
    public final Object q;
    public final i50 r;
    public final Object s;
    public final oh9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public iye(Context context, gt2 gt2Var, aye ayeVar, chi chiVar, ug3 ug3Var, od3 od3Var, oh9 oh9Var, tq7 tq7Var, yu9 yu9Var, un2 un2Var, cpb cpbVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = gt2Var;
        this.d = new w37(od3Var, (byte) 17);
        this.t = oh9Var;
        this.e = yu9Var;
        this.f = cpbVar;
        this.g = j;
        this.n = tq7Var;
        this.u = z;
        StringBuilder p = vs8.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(t7f.a);
        p.append("]");
        cdg.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        ewf ewfVar = new ewf(gt2Var);
        dv5 dv5Var = gt2Var.b;
        this.l = ewfVar;
        LogSessionId logSessionId2 = logSessionId;
        jc3 jc3Var = new jc3(context, new d43(new v37(context, (byte) 22)), logSessionId2);
        int i = 0;
        while (i < dv5Var.size()) {
            hye hyeVar = new hye(this, i, gt2Var, ayeVar, chiVar, ug3Var, un2Var, logSessionId2);
            ky3 ky3Var = (ky3) dv5Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = ayeVar.d;
            boolean z2 = gt2Var.f;
            ?? obj = new Object();
            obj.a = i2;
            obj.b = z2;
            jc3 jc3Var2 = jc3Var;
            arrayList.add(new lga(ky3Var, jc3Var2, obj, hyeVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            jc3Var = jc3Var2;
        }
        this.c = this.x != dv5Var.size();
        this.p = new Object();
        this.o = new qt2();
        this.q = new Object();
        this.r = new Object();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new cpb(new Handler(looper, new fs3(this, (byte) 3)));
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iye.a():void");
    }

    public final void b(int i, bb4 bb4Var) {
        boolean z;
        tq7 tq7Var;
        wu5 wu5Var = new wu5(4);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            lga lgaVar = (lga) this.j.get(i2);
            lgaVar.h();
            wu5Var.d(lgaVar.i.g());
        }
        int i3 = 1;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.B;
        bb4 bb4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            cdg.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + t7f.a + "] [" + oz6.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((a1a) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (bb4Var2 == null) {
                        bb4Var2 = bb4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((lga) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (bb4Var2 == null) {
                        bb4Var2 = bb4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                tq7Var = this.n;
            } catch (RuntimeException e3) {
                if (bb4Var2 == null) {
                    bb4 d = bb4.d(e3);
                    this.y = e3;
                    bb4Var2 = d;
                }
            } catch (qq7 e4) {
                if (bb4Var2 == null) {
                    bb4Var2 = new bb4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        i3 = 2;
                    } else {
                        vce.b(emb.j(i, "Unexpected end reason "));
                    }
                }
                tq7Var.b(i3);
                cpb cpbVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                cpbVar.f(new dwe(handlerThread, (byte) 2));
            }
            i3 = 0;
            tq7Var.b(i3);
            cpb cpbVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            cpbVar2.f(new dwe(handlerThread2, (byte) 2));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (bb4Var == null) {
            bb4Var = bb4Var2;
        }
        if (bb4Var != null) {
            if (z2) {
                cdg.h("TransformerInternal", "Export error after export ended", bb4Var);
                return;
            }
            evh.q(this.f.a.post(new pdb(this, wu5Var, bb4Var, (byte) 19)));
        } else if (!z2) {
            evh.q(this.f.a.post(new joe(this, wu5Var, (byte) 10)));
        }
    }

    public final void c(bb4 bb4Var) {
        synchronized (this.s) {
            if (this.B) {
                cdg.h("TransformerInternal", "Export error after export ended", bb4Var);
                return;
            }
            e();
            this.i.d(bb4Var, 4, 2, 0).b();
        }
    }

    public final void d() {
        if (this.B) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            ((ky3) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((lga) this.j.get(i3)).b(this.r);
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
        evh.p("Internal thread is dead.", this.h.isAlive());
    }
}

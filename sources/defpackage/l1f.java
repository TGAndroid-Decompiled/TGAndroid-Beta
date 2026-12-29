package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
public final class l1f {
    public int A;
    public boolean B;
    public final Context a;
    public final ht2 b;
    public final boolean c;
    public final d57 d;
    public final sw9 e;
    public final krb f;
    public final long g;
    public final HandlerThread h;
    public final krb i;
    public final ArrayList j;
    public final Object k;
    public final zzf l;
    public final ArrayList m;
    public final yr7 n;
    public final rt2 o;
    public final Object p;
    public final Object q;
    public final i50 r;
    public final Object s;
    public final gj9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public l1f(Context context, ht2 ht2Var, d1f d1fVar, wki wkiVar, vg3 vg3Var, pd3 pd3Var, gj9 gj9Var, yr7 yr7Var, sw9 sw9Var, vn2 vn2Var, krb krbVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = ht2Var;
        this.d = new d57(pd3Var, (byte) 17);
        this.t = gj9Var;
        this.e = sw9Var;
        this.f = krbVar;
        this.g = j;
        this.n = yr7Var;
        this.u = z;
        StringBuilder p = nu8.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(lbf.a);
        p.append("]");
        tgg.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        zzf zzfVar = new zzf(ht2Var);
        fv5 fv5Var = ht2Var.b;
        this.l = zzfVar;
        LogSessionId logSessionId2 = logSessionId;
        kc3 kc3Var = new kc3(context, new e43(new c57(context, (byte) 22)), logSessionId2);
        int i = 0;
        while (i < fv5Var.size()) {
            k1f k1fVar = new k1f(this, i, ht2Var, d1fVar, wkiVar, vg3Var, vn2Var, logSessionId2);
            ly3 ly3Var = (ly3) fv5Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = d1fVar.d;
            boolean z2 = ht2Var.f;
            ?? obj = new Object();
            obj.a = i2;
            obj.b = z2;
            kc3 kc3Var2 = kc3Var;
            arrayList.add(new fia(ly3Var, kc3Var2, obj, k1fVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            kc3Var = kc3Var2;
        }
        this.c = this.x != fv5Var.size();
        this.p = new Object();
        this.o = new rt2();
        this.q = new Object();
        this.r = new Object();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new krb(new Handler(looper, new gs3(this, (byte) 3)));
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l1f.a():void");
    }

    public final void b(int i, cb4 cb4Var) {
        boolean z;
        yr7 yr7Var;
        yu5 yu5Var = new yu5(4);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            fia fiaVar = (fia) this.j.get(i2);
            fiaVar.h();
            yu5Var.d(fiaVar.i.g());
        }
        int i3 = 1;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.B;
        cb4 cb4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            tgg.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + lbf.a + "] [" + v07.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((t2a) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (cb4Var2 == null) {
                        cb4Var2 = cb4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((fia) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (cb4Var2 == null) {
                        cb4Var2 = cb4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                yr7Var = this.n;
            } catch (RuntimeException e3) {
                if (cb4Var2 == null) {
                    cb4 d = cb4.d(e3);
                    this.y = e3;
                    cb4Var2 = d;
                }
            } catch (vr7 e4) {
                if (cb4Var2 == null) {
                    cb4Var2 = new cb4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i != 1) {
                    i3 = 2;
                    if (i != 2) {
                        rfe.b(mob.j(i, "Unexpected end reason "));
                    }
                }
                yr7Var.b(i3);
                krb krbVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                krbVar.f(new axe(handlerThread, (byte) 4));
            }
            i3 = 0;
            yr7Var.b(i3);
            krb krbVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            krbVar2.f(new axe(handlerThread2, (byte) 4));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (cb4Var == null) {
            cb4Var = cb4Var2;
        }
        if (cb4Var != null) {
            if (z2) {
                tgg.h("TransformerInternal", "Export error after export ended", cb4Var);
                return;
            }
            wyh.q(this.f.a.post(new bfb(this, yu5Var, cb4Var, (byte) 21)));
        } else if (!z2) {
            wyh.q(this.f.a.post(new lne(this, yu5Var, (byte) 15)));
        }
    }

    public final void c(cb4 cb4Var) {
        synchronized (this.s) {
            if (this.B) {
                tgg.h("TransformerInternal", "Export error after export ended", cb4Var);
                return;
            }
            e();
            this.i.d(cb4Var, 4, 2, 0).b();
        }
    }

    public final void d() {
        if (this.B) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            ((ly3) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((fia) this.j.get(i3)).b(this.r);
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
        wyh.p("Internal thread is dead.", this.h.isAlive());
    }
}

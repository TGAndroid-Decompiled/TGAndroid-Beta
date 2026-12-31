package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.utils.twidget.z;
public final class fq9 extends bo9 implements aag {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final pkc c0;
    public w9g d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public bag j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final jj9 n0;
    public int o0;
    public int p0;
    public String q0;
    public mag r0;
    public kte[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    public fq9(defpackage.fp9 r4, android.graphics.Rect r5, int r6, defpackage.pkc r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fq9.<init>(fp9, android.graphics.Rect, int, pkc, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = oia.U0;
        if (i2 >= 15) {
            i = pm.M(2.0f);
        } else if (i2 >= 11) {
            i = pm.M(1.0f);
        } else {
            i = 0;
        }
        return (pm.M(9.0f) + i) - pm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / pm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = pm.M(6.0f) + i;
        if (oia.U0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (pm.M(f) << 1);
        if (z) {
            i2 = pm.M(20.0f);
        } else {
            i2 = 0;
        }
        return pm.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override
    public final kte[] M() {
        return this.s0;
    }

    @Override
    public final boolean Q() {
        bag bagVar = this.j0;
        if (bagVar != null && this.k0 && bagVar.w && (bagVar.L & 3) != 2) {
            if (bagVar.z || bagVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        w9g w9gVar = this.d0;
        pkc pkcVar = this.c0;
        if (w9gVar == null) {
            w9gVar = q9g.h(pkcVar.url);
            this.d0 = w9gVar;
        }
        if (w9gVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new bag(this, pm.p);
        }
        n9g n9gVar = (n9g) q9g.a.get(pkcVar.url);
        if (n9gVar != null) {
            ArrayList arrayList = n9gVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (q9g.p(arrayList) != this) {
                bag bagVar = this.j0;
                w9g w9gVar2 = this.d0;
                bagVar.r();
                bagVar.p = w9gVar2;
                if (w9gVar2 != null) {
                    z = true;
                }
                bagVar.r = z;
                return;
            }
            fq9 fq9Var = n9gVar.y;
            n9gVar.y = this;
            if (fq9Var != null && fq9Var != this && fq9Var.k0 && fq9Var.j0 != null) {
                fq9Var.t0();
                bag bagVar2 = fq9Var.j0;
                w9g w9gVar3 = fq9Var.d0;
                bagVar2.r();
                bagVar2.p = w9gVar3;
                if (w9gVar3 != null) {
                    z = true;
                }
                bagVar2.r = z;
                View view = fq9Var.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        bag bagVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            n9g n9gVar = (n9g) q9g.a.get(this.c0.url);
            if (n9gVar != null) {
                ArrayList arrayList = n9gVar.x;
                arrayList.remove(this);
                if (n9gVar.y == this) {
                    fq9 p = q9g.p(arrayList);
                    n9gVar.y = p;
                    if (p != null && !p.k0 && p.b0 != null && (bagVar = p.j0) != null && p.d0 != null) {
                        bagVar.r();
                        p.s0();
                        p.b0.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fq9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        n9g n9gVar;
        if (this.j0 != null && this.k0) {
            String str = this.c0.url;
            if (q9g.m(str)) {
                n9gVar = (n9g) q9g.a.get(str);
            } else {
                n9gVar = null;
            }
            if (n9gVar == null || !n9gVar.k) {
                motionEvent.offsetLocation(this.p0, 0.0f);
                try {
                    return this.j0.n(motionEvent);
                } finally {
                    motionEvent.offsetLocation(-this.p0, 0.0f);
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c() {
        hc2 hc2Var = this.a.E;
        if (hc2Var != null && hc2Var.Eb != null) {
            try {
                hc2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            hc2Var.Eb.w(hc2Var, hc2Var.k1, hc2Var.l1);
        }
    }

    @Override
    public final void d() {
        fag d;
        mag magVar;
        w9g w9gVar = this.d0;
        if (w9gVar == null) {
            d = null;
        } else {
            d = w9gVar.d();
        }
        if (d == null) {
            magVar = null;
        } else {
            magVar = d.g;
        }
        if (magVar != this.r0) {
            this.r0 = magVar;
            if (magVar == null) {
                this.s0 = null;
            } else {
                ArrayList arrayList = magVar.a;
                this.s0 = new kte[arrayList.size()];
                int i = 0;
                while (true) {
                    kte[] kteVarArr = this.s0;
                    if (i >= kteVarArr.length) {
                        break;
                    }
                    kteVarArr[i] = new hj9(this, (kag) arrayList.get(i));
                    i++;
                }
            }
            this.a.P();
        }
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    public final boolean j0() {
        n9g n9gVar;
        boolean z;
        String str = this.c0.url;
        w9g w9gVar = this.d0;
        ConcurrentHashMap concurrentHashMap = q9g.a;
        if (w9gVar != null && w9gVar.h > 0) {
            return w9gVar.k;
        }
        o9g o9gVar = null;
        if (q9g.m(str)) {
            n9gVar = (n9g) q9g.a.get(str);
        } else {
            n9gVar = null;
        }
        if (n9gVar != null) {
            o9gVar = (o9g) q9g.b.get(n9gVar.a());
        }
        if (o9gVar != null) {
            synchronized (o9gVar) {
                if (!o9gVar.a.isEmpty() && ((int[]) o9gVar.a.get(0)).length > 2) {
                    if (((int[]) o9gVar.a.get(0))[2] != 0) {
                        z = true;
                    }
                }
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void k() {
        jj9 jj9Var = this.n0;
        pm.r(jj9Var);
        if (!this.m0) {
            if (!this.d0.e()) {
                pm.i3(jj9Var, 1500L);
                return;
            }
            this.m0 = true;
            this.l0 = SystemClock.uptimeMillis();
            if (l0() != this.o0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.l0 < 1500) {
            pm.i3(jj9Var, 200L);
        } else if (l0() != this.o0) {
            r0("on screen", true);
        }
    }

    public final int l0() {
        return q9g.c(this.c0.url, this.d0, v0());
    }

    public final float n0() {
        return this.b.top + this.x0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.p0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        long j;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (!n21.a) {
            return;
        }
        long j2 = -1;
        if (this.k0) {
            j = SystemClock.uptimeMillis() - this.l0;
        } else {
            j = -1;
        }
        bag bagVar = this.j0;
        if (bagVar != null && bagVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - bagVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.c0.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / pm.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.o0 / pm.p));
        sb.append(" (");
        sb.append(this.q0);
        sb.append("), width ");
        sb.append(Math.round(v0() / pm.p));
        String str9 = "";
        if (!z) {
            str3 = "";
        } else {
            str3 = ", animated";
        }
        sb.append(str3);
        if (this.b0 != null) {
            str4 = ", on screen";
        } else {
            str4 = ", off screen";
        }
        sb.append(str4);
        if (j >= 0) {
            str5 = qp8.n(j, ", running ", " ms");
        } else {
            str5 = ", not running";
        }
        sb.append(str5);
        if (this.d0 != null) {
            StringBuilder sb2 = new StringBuilder(", session ");
            sb2.append(this.d0.p);
            if (this.d0.f == null) {
                str7 = "";
            } else {
                str7 = " (snapshot)";
            }
            sb2.append(str7);
            z zVar = this.d0.e;
            if (zVar != null && zVar.I) {
                str8 = "";
            } else {
                str8 = ", scripts held";
            }
            sb2.append(str8);
            str6 = sb2.toString();
        } else {
            str6 = ", no widget yet";
        }
        sb.append(str6);
        if (j2 >= 0 && j2 < 5000) {
            str9 = qp8.n(j2, ", touched ", " ms ago");
        }
        dd8.q(str9, sb);
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            w9g w9gVar = this.d0;
            if ((w9gVar == null || w9gVar.h <= 0) && l0() != this.o0) {
                r0("on screen: ".concat(str), false);
                return;
            }
            return;
        }
        int l0 = l0();
        int i = this.o0;
        if (l0 == i) {
            return;
        }
        String str2 = this.q0;
        this.o0 = l0;
        this.q0 = q9g.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        fp9 fp9Var = this.a;
        fp9Var.P();
        z77 z77Var = fp9Var.b;
        if (z77Var != null) {
            z77Var.M1 = true;
        }
        this.t0 = true;
    }

    public final void r0(String str, boolean z) {
        boolean z2;
        int l0 = l0();
        int i = this.o0;
        boolean z3 = false;
        if (l0 != i) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str2 = this.q0;
        this.o0 = l0;
        this.q0 = q9g.j(this.c0.url, this.d0, v0());
        fp9 fp9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            fp9Var.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        z77 z77Var = fp9Var.b;
        if (z77Var != null) {
            z77Var.M1 = true;
        }
        hc2 hc2Var = fp9Var.E;
        ac2 ac2Var = fp9Var.F;
        View view = this.b0;
        if (view != null && hc2Var != null && ac2Var != null) {
            if (z2 && !j0() && (hc2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) hc2Var.getParent();
                if (hc2Var.getBottom() > view2.getPaddingTop() && hc2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                ac2Var.r1(hc2Var, z3, z3);
            } else {
                ac2Var.c2(hc2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        wue wueVar;
        z77 z77Var;
        boolean z = true;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        fp9 fp9Var = this.a;
        hc2 hc2Var = fp9Var.E;
        if (hc2Var != null) {
            wueVar = hc2Var.getResourcesProvider();
        } else {
            wueVar = null;
        }
        this.f0 = hag.e(wueVar, fp9Var.D());
        this.d0.k(hag.a(wueVar, fp9Var.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        n9g n9gVar = (n9g) q9g.a.get(this.c0.url);
        if (n9gVar != null) {
            n9gVar.w = this;
        }
        q9g.u(this.d0);
        if (!this.t0 || (z77Var = fp9Var.b) == null || !z77Var.M1) {
            z = false;
        }
        this.t0 = false;
        if (!z && l0() == this.o0) {
            return;
        }
        pm.h3(new xw7(this, z, (byte) 8));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.b0;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            ej0.n(view, str);
        }
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            pm.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            w9g w9gVar = this.d0;
            if (w9gVar != null) {
                q9g.r(w9gVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

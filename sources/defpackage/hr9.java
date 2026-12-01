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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.utils.twidget.z;
public final class hr9 extends xo9 implements o6d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public k6d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public p6d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final v89 k0;
    public int l0;
    public int m0;
    public String n0;
    public b7d o0;
    public qrb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    public hr9(defpackage.bq9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hr9.<init>(bq9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = wja.U0;
        if (i2 >= 15) {
            i = gl.M(2.0f);
        } else if (i2 >= 11) {
            i = gl.M(1.0f);
        } else {
            i = 0;
        }
        return (gl.M(9.0f) + i) - gl.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / gl.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = gl.M(6.0f) + i;
        if (wja.U0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (gl.M(f) << 1);
        if (z) {
            i2 = gl.M(20.0f);
        } else {
            i2 = 0;
        }
        return gl.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override
    public final qrb[] M() {
        return this.p0;
    }

    @Override
    public final boolean R() {
        p6d p6dVar = this.g0;
        if (p6dVar != null && this.h0 && p6dVar.w && (p6dVar.L & 3) != 2) {
            if (p6dVar.z || p6dVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        k6d k6dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (k6dVar == null) {
            k6dVar = e6d.h(pageblockembed.url);
            this.a0 = k6dVar;
        }
        if (k6dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new p6d(this, gl.p);
        }
        b6d b6dVar = (b6d) e6d.a.get(pageblockembed.url);
        if (b6dVar != null) {
            ArrayList arrayList = b6dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (e6d.p(arrayList) != this) {
                p6d p6dVar = this.g0;
                k6d k6dVar2 = this.a0;
                p6dVar.r();
                p6dVar.p = k6dVar2;
                if (k6dVar2 != null) {
                    z = true;
                }
                p6dVar.r = z;
                return;
            }
            hr9 hr9Var = b6dVar.y;
            b6dVar.y = this;
            if (hr9Var != null && hr9Var != this && hr9Var.h0 && hr9Var.g0 != null) {
                hr9Var.t0();
                p6d p6dVar2 = hr9Var.g0;
                k6d k6dVar3 = hr9Var.a0;
                p6dVar2.r();
                p6dVar2.p = k6dVar3;
                if (k6dVar3 != null) {
                    z = true;
                }
                p6dVar2.r = z;
                View view = hr9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        p6d p6dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            b6d b6dVar = (b6d) e6d.a.get(this.Z.url);
            if (b6dVar != null) {
                ArrayList arrayList = b6dVar.x;
                arrayList.remove(this);
                if (b6dVar.y == this) {
                    hr9 p = e6d.p(arrayList);
                    b6dVar.y = p;
                    if (p != null && !p.h0 && p.Y != null && (p6dVar = p.g0) != null && p.a0 != null) {
                        p6dVar.r();
                        p.s0();
                        p.Y.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hr9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        b6d b6dVar;
        if (this.g0 != null && this.h0) {
            String str = this.Z.url;
            if (e6d.m(str)) {
                b6dVar = (b6d) e6d.a.get(str);
            } else {
                b6dVar = null;
            }
            if (b6dVar == null || !b6dVar.k) {
                motionEvent.offsetLocation(this.m0, 0.0f);
                try {
                    return this.g0.n(motionEvent);
                } finally {
                    motionEvent.offsetLocation(-this.m0, 0.0f);
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d() {
        yc2 yc2Var = this.a.E;
        if (yc2Var != null && yc2Var.fb != null) {
            try {
                yc2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            yc2Var.fb.u(yc2Var, yc2Var.h1, yc2Var.i1);
        }
    }

    @Override
    public final void i() {
        u6d d;
        b7d b7dVar;
        k6d k6dVar = this.a0;
        if (k6dVar == null) {
            d = null;
        } else {
            d = k6dVar.d();
        }
        if (d == null) {
            b7dVar = null;
        } else {
            b7dVar = d.g;
        }
        if (b7dVar != this.o0) {
            this.o0 = b7dVar;
            if (b7dVar == null) {
                this.p0 = null;
            } else {
                ArrayList arrayList = b7dVar.a;
                this.p0 = new qrb[arrayList.size()];
                int i = 0;
                while (true) {
                    qrb[] qrbVarArr = this.p0;
                    if (i >= qrbVarArr.length) {
                        break;
                    }
                    qrbVarArr[i] = new vj9(this, (z6d) arrayList.get(i));
                    i++;
                }
            }
            this.a.P();
        }
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    public final boolean j0() {
        b6d b6dVar;
        boolean z;
        String str = this.Z.url;
        k6d k6dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = e6d.a;
        if (k6dVar != null && k6dVar.h > 0) {
            return k6dVar.k;
        }
        c6d c6dVar = null;
        if (e6d.m(str)) {
            b6dVar = (b6d) e6d.a.get(str);
        } else {
            b6dVar = null;
        }
        if (b6dVar != null) {
            c6dVar = (c6d) e6d.b.get(b6dVar.a());
        }
        if (c6dVar != null) {
            synchronized (c6dVar) {
                if (!c6dVar.a.isEmpty() && ((int[]) c6dVar.a.get(0)).length > 2) {
                    if (((int[]) c6dVar.a.get(0))[2] != 0) {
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
        v89 v89Var = this.k0;
        gl.r(v89Var);
        if (!this.j0) {
            if (!this.a0.e()) {
                gl.e3(v89Var, 1500L);
                return;
            }
            this.j0 = true;
            this.i0 = SystemClock.uptimeMillis();
            if (l0() != this.l0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.i0 < 1500) {
            gl.e3(v89Var, 200L);
        } else if (l0() != this.l0) {
            r0("on screen", true);
        }
    }

    public final int l0() {
        return e6d.c(this.Z.url, this.a0, v0());
    }

    public final float n0() {
        return this.b.top + this.u0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.m0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        long j;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (!r11.a) {
            return;
        }
        long j2 = -1;
        if (this.h0) {
            j = SystemClock.uptimeMillis() - this.i0;
        } else {
            j = -1;
        }
        p6d p6dVar = this.g0;
        if (p6dVar != null && p6dVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - p6dVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.Z.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / gl.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.l0 / gl.p));
        sb.append(" (");
        sb.append(this.n0);
        sb.append("), width ");
        sb.append(Math.round(v0() / gl.p));
        String str9 = "";
        if (!z) {
            str3 = "";
        } else {
            str3 = ", animated";
        }
        sb.append(str3);
        if (this.Y != null) {
            str4 = ", on screen";
        } else {
            str4 = ", off screen";
        }
        sb.append(str4);
        if (j >= 0) {
            str5 = zo8.n(j, ", running ", " ms");
        } else {
            str5 = ", not running";
        }
        sb.append(str5);
        if (this.a0 != null) {
            StringBuilder sb2 = new StringBuilder(", session ");
            sb2.append(this.a0.p);
            if (this.a0.f == null) {
                str7 = "";
            } else {
                str7 = " (snapshot)";
            }
            sb2.append(str7);
            z zVar = this.a0.e;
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
            str9 = zo8.n(j2, ", touched ", " ms ago");
        }
        nm9.r(str9, sb);
    }

    public final void q0(String str) {
        if (this.Y != null) {
            k6d k6dVar = this.a0;
            if ((k6dVar == null || k6dVar.h <= 0) && l0() != this.l0) {
                r0("on screen: ".concat(str), false);
                return;
            }
            return;
        }
        int l0 = l0();
        int i = this.l0;
        if (l0 == i) {
            return;
        }
        String str2 = this.n0;
        this.l0 = l0;
        this.n0 = e6d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        bq9 bq9Var = this.a;
        bq9Var.P();
        z77 z77Var = bq9Var.b;
        if (z77Var != null) {
            z77Var.M1 = true;
        }
        this.q0 = true;
    }

    public final void r0(String str, boolean z) {
        boolean z2;
        int l0 = l0();
        int i = this.l0;
        boolean z3 = false;
        if (l0 != i) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str2 = this.n0;
        this.l0 = l0;
        this.n0 = e6d.j(this.Z.url, this.a0, v0());
        bq9 bq9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            bq9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        z77 z77Var = bq9Var.b;
        if (z77Var != null) {
            z77Var.M1 = true;
        }
        yc2 yc2Var = bq9Var.E;
        sc2 sc2Var = bq9Var.F;
        View view = this.Y;
        if (view != null && yc2Var != null && sc2Var != null) {
            if (z2 && !j0() && (yc2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) yc2Var.getParent();
                if (yc2Var.getBottom() > view2.getPaddingTop() && yc2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                sc2Var.u1(yc2Var, z3, z3);
            } else {
                sc2Var.l2(yc2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        atb atbVar;
        z77 z77Var;
        boolean z = true;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        bq9 bq9Var = this.a;
        yc2 yc2Var = bq9Var.E;
        if (yc2Var != null) {
            atbVar = yc2Var.getResourcesProvider();
        } else {
            atbVar = null;
        }
        this.c0 = w6d.e(atbVar, bq9Var.D());
        this.a0.k(w6d.a(atbVar, bq9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        b6d b6dVar = (b6d) e6d.a.get(this.Z.url);
        if (b6dVar != null) {
            b6dVar.w = this;
        }
        e6d.u(this.a0);
        if (!this.q0 || (z77Var = bq9Var.b) == null || !z77Var.M1) {
            z = false;
        }
        this.q0 = false;
        if (!z && l0() == this.l0) {
            return;
        }
        gl.d3(new b88((byte) 6, this, z));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.Y;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            vh0.l(view, str);
        }
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            gl.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            k6d k6dVar = this.a0;
            if (k6dVar != null) {
                e6d.r(k6dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

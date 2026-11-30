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
public final class dq9 extends sn9 implements j5d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public f5d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public k5d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final j99 k0;
    public int l0;
    public int m0;
    public String n0;
    public w5d o0;
    public iqb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    public dq9(defpackage.wo9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq9.<init>(wo9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = qia.U0;
        if (i2 >= 15) {
            i = hl.M(2.0f);
        } else if (i2 >= 11) {
            i = hl.M(1.0f);
        } else {
            i = 0;
        }
        return (hl.M(9.0f) + i) - hl.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / hl.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = hl.M(6.0f) + i;
        if (qia.U0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (hl.M(f) << 1);
        if (z) {
            i2 = hl.M(20.0f);
        } else {
            i2 = 0;
        }
        return hl.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override
    public final iqb[] N() {
        return this.p0;
    }

    @Override
    public final boolean R() {
        k5d k5dVar = this.g0;
        if (k5dVar != null && this.h0 && k5dVar.w && (k5dVar.L & 3) != 2) {
            if (k5dVar.z || k5dVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        f5d f5dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (f5dVar == null) {
            f5dVar = z4d.h(pageblockembed.url);
            this.a0 = f5dVar;
        }
        if (f5dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new k5d(this, hl.p);
        }
        w4d w4dVar = (w4d) z4d.a.get(pageblockembed.url);
        if (w4dVar != null) {
            ArrayList arrayList = w4dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (z4d.p(arrayList) != this) {
                k5d k5dVar = this.g0;
                f5d f5dVar2 = this.a0;
                k5dVar.r();
                k5dVar.p = f5dVar2;
                if (f5dVar2 != null) {
                    z = true;
                }
                k5dVar.r = z;
                return;
            }
            dq9 dq9Var = w4dVar.y;
            w4dVar.y = this;
            if (dq9Var != null && dq9Var != this && dq9Var.h0 && dq9Var.g0 != null) {
                dq9Var.t0();
                k5d k5dVar2 = dq9Var.g0;
                f5d f5dVar3 = dq9Var.a0;
                k5dVar2.r();
                k5dVar2.p = f5dVar3;
                if (f5dVar3 != null) {
                    z = true;
                }
                k5dVar2.r = z;
                View view = dq9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        k5d k5dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            w4d w4dVar = (w4d) z4d.a.get(this.Z.url);
            if (w4dVar != null) {
                ArrayList arrayList = w4dVar.x;
                arrayList.remove(this);
                if (w4dVar.y == this) {
                    dq9 p = z4d.p(arrayList);
                    w4dVar.y = p;
                    if (p != null && !p.h0 && p.Y != null && (k5dVar = p.g0) != null && p.a0 != null) {
                        k5dVar.r();
                        p.s0();
                        p.Y.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        w4d w4dVar;
        if (this.g0 != null && this.h0) {
            String str = this.Z.url;
            if (z4d.m(str)) {
                w4dVar = (w4d) z4d.a.get(str);
            } else {
                w4dVar = null;
            }
            if (w4dVar == null || !w4dVar.k) {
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
        fc2 fc2Var = this.a.E;
        if (fc2Var != null && fc2Var.fb != null) {
            try {
                fc2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            fc2Var.fb.u(fc2Var, fc2Var.h1, fc2Var.i1);
        }
    }

    @Override
    public final void i() {
        p5d d;
        w5d w5dVar;
        f5d f5dVar = this.a0;
        if (f5dVar == null) {
            d = null;
        } else {
            d = f5dVar.d();
        }
        if (d == null) {
            w5dVar = null;
        } else {
            w5dVar = d.g;
        }
        if (w5dVar != this.o0) {
            this.o0 = w5dVar;
            if (w5dVar == null) {
                this.p0 = null;
            } else {
                ArrayList arrayList = w5dVar.a;
                this.p0 = new iqb[arrayList.size()];
                int i = 0;
                while (true) {
                    iqb[] iqbVarArr = this.p0;
                    if (i >= iqbVarArr.length) {
                        break;
                    }
                    iqbVarArr[i] = new ri9(this, (u5d) arrayList.get(i));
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
        w4d w4dVar;
        boolean z;
        String str = this.Z.url;
        f5d f5dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = z4d.a;
        if (f5dVar != null && f5dVar.h > 0) {
            return f5dVar.k;
        }
        x4d x4dVar = null;
        if (z4d.m(str)) {
            w4dVar = (w4d) z4d.a.get(str);
        } else {
            w4dVar = null;
        }
        if (w4dVar != null) {
            x4dVar = (x4d) z4d.b.get(w4dVar.a());
        }
        if (x4dVar != null) {
            synchronized (x4dVar) {
                if (!x4dVar.a.isEmpty() && ((int[]) x4dVar.a.get(0)).length > 2) {
                    if (((int[]) x4dVar.a.get(0))[2] != 0) {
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
        j99 j99Var = this.k0;
        hl.r(j99Var);
        if (!this.j0) {
            if (!this.a0.e()) {
                hl.e3(j99Var, 1500L);
                return;
            }
            this.j0 = true;
            this.i0 = SystemClock.uptimeMillis();
            if (l0() != this.l0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.i0 < 1500) {
            hl.e3(j99Var, 200L);
        } else if (l0() != this.l0) {
            r0("on screen", true);
        }
    }

    public final int l0() {
        return z4d.c(this.Z.url, this.a0, v0());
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
        if (!g11.a) {
            return;
        }
        long j2 = -1;
        if (this.h0) {
            j = SystemClock.uptimeMillis() - this.i0;
        } else {
            j = -1;
        }
        k5d k5dVar = this.g0;
        if (k5dVar != null && k5dVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - k5dVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.Z.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / hl.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.l0 / hl.p));
        sb.append(" (");
        sb.append(this.n0);
        sb.append("), width ");
        sb.append(Math.round(v0() / hl.p));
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
            str5 = tn8.n(j, ", running ", " ms");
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
            str9 = tn8.n(j2, ", touched ", " ms ago");
        }
        jl9.r(str9, sb);
    }

    public final void q0(String str) {
        if (this.Y != null) {
            f5d f5dVar = this.a0;
            if ((f5dVar == null || f5dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = z4d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        wo9 wo9Var = this.a;
        wo9Var.P();
        a77 a77Var = wo9Var.b;
        if (a77Var != null) {
            a77Var.M1 = true;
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
        this.n0 = z4d.j(this.Z.url, this.a0, v0());
        wo9 wo9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            wo9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        a77 a77Var = wo9Var.b;
        if (a77Var != null) {
            a77Var.M1 = true;
        }
        fc2 fc2Var = wo9Var.E;
        zb2 zb2Var = wo9Var.F;
        View view = this.Y;
        if (view != null && fc2Var != null && zb2Var != null) {
            if (z2 && !j0() && (fc2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) fc2Var.getParent();
                if (fc2Var.getBottom() > view2.getPaddingTop() && fc2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                zb2Var.r1(fc2Var, z3, z3);
            } else {
                zb2Var.h2(fc2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        trb trbVar;
        a77 a77Var;
        boolean z = true;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        wo9 wo9Var = this.a;
        fc2 fc2Var = wo9Var.E;
        if (fc2Var != null) {
            trbVar = fc2Var.getResourcesProvider();
        } else {
            trbVar = null;
        }
        this.c0 = r5d.e(trbVar, wo9Var.D());
        this.a0.k(r5d.a(trbVar, wo9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        w4d w4dVar = (w4d) z4d.a.get(this.Z.url);
        if (w4dVar != null) {
            w4dVar.w = this;
        }
        z4d.u(this.a0);
        if (!this.q0 || (a77Var = wo9Var.b) == null || !a77Var.M1) {
            z = false;
        }
        this.q0 = false;
        if (!z && l0() == this.l0) {
            return;
        }
        hl.d3(new x68((byte) 6, this, z));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.Y;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            lh0.k(view, str);
        }
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            hl.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            f5d f5dVar = this.a0;
            if (f5dVar != null) {
                z4d.r(f5dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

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
public final class ew9 extends tt9 implements j2g {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public f2g d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public k2g j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final um9 n0;
    public int o0;
    public int p0;
    public String q0;
    public v2g r0;
    public ike[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    public ew9(defpackage.xu9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew9.<init>(xu9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = apa.U0;
        if (i2 >= 15) {
            i = nm.M(2.0f);
        } else if (i2 >= 11) {
            i = nm.M(1.0f);
        } else {
            i = 0;
        }
        return (nm.M(9.0f) + i) - nm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / nm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = nm.M(6.0f) + i;
        if (apa.U0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (nm.M(f) << 1);
        if (z) {
            i2 = nm.M(20.0f);
        } else {
            i2 = 0;
        }
        return nm.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override
    public final ike[] M() {
        return this.s0;
    }

    @Override
    public final boolean Q() {
        k2g k2gVar = this.j0;
        if (k2gVar != null && this.k0 && k2gVar.w && (k2gVar.L & 3) != 2) {
            if (k2gVar.z || k2gVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        f2g f2gVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (f2gVar == null) {
            f2gVar = z1g.h(pageblockembed.url);
            this.d0 = f2gVar;
        }
        if (f2gVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new k2g(this, nm.p);
        }
        w1g w1gVar = (w1g) z1g.a.get(pageblockembed.url);
        if (w1gVar != null) {
            ArrayList arrayList = w1gVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (z1g.p(arrayList) != this) {
                k2g k2gVar = this.j0;
                f2g f2gVar2 = this.d0;
                k2gVar.r();
                k2gVar.p = f2gVar2;
                if (f2gVar2 != null) {
                    z = true;
                }
                k2gVar.r = z;
                return;
            }
            ew9 ew9Var = w1gVar.y;
            w1gVar.y = this;
            if (ew9Var != null && ew9Var != this && ew9Var.k0 && ew9Var.j0 != null) {
                ew9Var.t0();
                k2g k2gVar2 = ew9Var.j0;
                f2g f2gVar3 = ew9Var.d0;
                k2gVar2.r();
                k2gVar2.p = f2gVar3;
                if (f2gVar3 != null) {
                    z = true;
                }
                k2gVar2.r = z;
                View view = ew9Var.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        k2g k2gVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            w1g w1gVar = (w1g) z1g.a.get(this.c0.url);
            if (w1gVar != null) {
                ArrayList arrayList = w1gVar.x;
                arrayList.remove(this);
                if (w1gVar.y == this) {
                    ew9 p = z1g.p(arrayList);
                    w1gVar.y = p;
                    if (p != null && !p.k0 && p.b0 != null && (k2gVar = p.j0) != null && p.d0 != null) {
                        k2gVar.r();
                        p.s0();
                        p.b0.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        w1g w1gVar;
        if (this.j0 != null && this.k0) {
            String str = this.c0.url;
            if (z1g.m(str)) {
                w1gVar = (w1g) z1g.a.get(str);
            } else {
                w1gVar = null;
            }
            if (w1gVar == null || !w1gVar.k) {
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
        pd2 pd2Var = this.a.E;
        if (pd2Var != null && pd2Var.Eb != null) {
            try {
                pd2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            pd2Var.Eb.z(pd2Var, pd2Var.k1, pd2Var.l1);
        }
    }

    @Override
    public final void d() {
        o2g d;
        v2g v2gVar;
        f2g f2gVar = this.d0;
        if (f2gVar == null) {
            d = null;
        } else {
            d = f2gVar.d();
        }
        if (d == null) {
            v2gVar = null;
        } else {
            v2gVar = d.g;
        }
        if (v2gVar != this.r0) {
            this.r0 = v2gVar;
            if (v2gVar == null) {
                this.s0 = null;
            } else {
                ArrayList arrayList = v2gVar.a;
                this.s0 = new ike[arrayList.size()];
                int i = 0;
                while (true) {
                    ike[] ikeVarArr = this.s0;
                    if (i >= ikeVarArr.length) {
                        break;
                    }
                    ikeVarArr[i] = new uo9(this, (t2g) arrayList.get(i));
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

    @Override
    public final void h() {
        um9 um9Var = this.n0;
        nm.r(um9Var);
        if (!this.m0) {
            if (!this.d0.e()) {
                nm.i3(um9Var, 1500L);
                return;
            }
            this.m0 = true;
            this.l0 = SystemClock.uptimeMillis();
            if (l0() != this.o0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.l0 < 1500) {
            nm.i3(um9Var, 200L);
        } else if (l0() != this.o0) {
            r0("on screen", true);
        }
    }

    public final boolean j0() {
        w1g w1gVar;
        boolean z;
        String str = this.c0.url;
        f2g f2gVar = this.d0;
        ConcurrentHashMap concurrentHashMap = z1g.a;
        if (f2gVar != null && f2gVar.h > 0) {
            return f2gVar.k;
        }
        x1g x1gVar = null;
        if (z1g.m(str)) {
            w1gVar = (w1g) z1g.a.get(str);
        } else {
            w1gVar = null;
        }
        if (w1gVar != null) {
            x1gVar = (x1g) z1g.b.get(w1gVar.a());
        }
        if (x1gVar != null) {
            synchronized (x1gVar) {
                if (!x1gVar.a.isEmpty() && ((int[]) x1gVar.a.get(0)).length > 2) {
                    if (((int[]) x1gVar.a.get(0))[2] != 0) {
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

    public final int l0() {
        return z1g.c(this.c0.url, this.d0, v0());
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
        if (!z21.a) {
            return;
        }
        long j2 = -1;
        if (this.k0) {
            j = SystemClock.uptimeMillis() - this.l0;
        } else {
            j = -1;
        }
        k2g k2gVar = this.j0;
        if (k2gVar != null && k2gVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - k2gVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.c0.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / nm.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.o0 / nm.p));
        sb.append(" (");
        sb.append(this.q0);
        sb.append("), width ");
        sb.append(Math.round(v0() / nm.p));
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
            str5 = nu8.n(j, ", running ", " ms");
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
            str9 = nu8.n(j2, ", touched ", " ms ago");
        }
        y69.r(str9, sb);
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            f2g f2gVar = this.d0;
            if ((f2gVar == null || f2gVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = z1g.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        xu9 xu9Var = this.a;
        xu9Var.P();
        dc7 dc7Var = xu9Var.b;
        if (dc7Var != null) {
            dc7Var.M1 = true;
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
        this.q0 = z1g.j(this.c0.url, this.d0, v0());
        xu9 xu9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            xu9Var.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        dc7 dc7Var = xu9Var.b;
        if (dc7Var != null) {
            dc7Var.M1 = true;
        }
        pd2 pd2Var = xu9Var.E;
        id2 id2Var = xu9Var.F;
        View view = this.b0;
        if (view != null && pd2Var != null && id2Var != null) {
            if (z2 && !j0() && (pd2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) pd2Var.getParent();
                if (pd2Var.getBottom() > view2.getPaddingTop() && pd2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                id2Var.y1(pd2Var, z3, z3);
            } else {
                id2Var.f2(pd2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        ule uleVar;
        dc7 dc7Var;
        boolean z = true;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        xu9 xu9Var = this.a;
        pd2 pd2Var = xu9Var.E;
        if (pd2Var != null) {
            uleVar = pd2Var.getResourcesProvider();
        } else {
            uleVar = null;
        }
        this.f0 = q2g.e(uleVar, xu9Var.D());
        this.d0.k(q2g.a(uleVar, xu9Var.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        w1g w1gVar = (w1g) z1g.a.get(this.c0.url);
        if (w1gVar != null) {
            w1gVar.w = this;
        }
        z1g.u(this.d0);
        if (!this.t0 || (dc7Var = xu9Var.b) == null || !dc7Var.M1) {
            z = false;
        }
        this.t0 = false;
        if (!z && l0() == this.o0) {
            return;
        }
        nm.h3(new f18(this, z, (byte) 8));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.b0;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            kj0.m(view, str);
        }
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            nm.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            f2g f2gVar = this.d0;
            if (f2gVar != null) {
                z1g.r(f2gVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

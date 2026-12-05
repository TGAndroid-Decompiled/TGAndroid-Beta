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
public final class ct9 extends rq9 implements d9d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public z8d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public e9d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final l79 k0;
    public int l0;
    public int m0;
    public String n0;
    public p9d o0;
    public wtb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    public ct9(defpackage.vr9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct9.<init>(vr9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = tla.T0;
        if (i2 >= 15) {
            i = pl.M(2.0f);
        } else if (i2 >= 11) {
            i = pl.M(1.0f);
        } else {
            i = 0;
        }
        return (pl.M(9.0f) + i) - pl.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / pl.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = pl.M(6.0f) + i;
        if (tla.T0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (pl.M(f) << 1);
        if (z) {
            i2 = pl.M(20.0f);
        } else {
            i2 = 0;
        }
        return pl.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override
    public final wtb[] M() {
        return this.p0;
    }

    @Override
    public final boolean R() {
        e9d e9dVar = this.g0;
        if (e9dVar != null && this.h0 && e9dVar.w && (e9dVar.L & 3) != 2) {
            if (e9dVar.z || e9dVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        z8d z8dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (z8dVar == null) {
            z8dVar = t8d.h(pageblockembed.url);
            this.a0 = z8dVar;
        }
        if (z8dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new e9d(this, pl.p);
        }
        q8d q8dVar = (q8d) t8d.a.get(pageblockembed.url);
        if (q8dVar != null) {
            ArrayList arrayList = q8dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (t8d.p(arrayList) != this) {
                e9d e9dVar = this.g0;
                z8d z8dVar2 = this.a0;
                e9dVar.r();
                e9dVar.p = z8dVar2;
                if (z8dVar2 != null) {
                    z = true;
                }
                e9dVar.r = z;
                return;
            }
            ct9 ct9Var = q8dVar.y;
            q8dVar.y = this;
            if (ct9Var != null && ct9Var != this && ct9Var.h0 && ct9Var.g0 != null) {
                ct9Var.t0();
                e9d e9dVar2 = ct9Var.g0;
                z8d z8dVar3 = ct9Var.a0;
                e9dVar2.r();
                e9dVar2.p = z8dVar3;
                if (z8dVar3 != null) {
                    z = true;
                }
                e9dVar2.r = z;
                View view = ct9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        e9d e9dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            q8d q8dVar = (q8d) t8d.a.get(this.Z.url);
            if (q8dVar != null) {
                ArrayList arrayList = q8dVar.x;
                arrayList.remove(this);
                if (q8dVar.y == this) {
                    ct9 p = t8d.p(arrayList);
                    q8dVar.y = p;
                    if (p != null && !p.h0 && p.Y != null && (e9dVar = p.g0) != null && p.a0 != null) {
                        e9dVar.r();
                        p.s0();
                        p.Y.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        q8d q8dVar;
        if (this.g0 != null && this.h0) {
            String str = this.Z.url;
            if (t8d.m(str)) {
                q8dVar = (q8d) t8d.a.get(str);
            } else {
                q8dVar = null;
            }
            if (q8dVar == null || !q8dVar.k) {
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
        ld2 ld2Var = this.a.E;
        if (ld2Var != null && ld2Var.ib != null) {
            try {
                ld2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            ld2Var.ib.u(ld2Var, ld2Var.h1, ld2Var.i1);
        }
    }

    @Override
    public final void h() {
        i9d d;
        p9d p9dVar;
        z8d z8dVar = this.a0;
        if (z8dVar == null) {
            d = null;
        } else {
            d = z8dVar.d();
        }
        if (d == null) {
            p9dVar = null;
        } else {
            p9dVar = d.g;
        }
        if (p9dVar != this.o0) {
            this.o0 = p9dVar;
            if (p9dVar == null) {
                this.p0 = null;
            } else {
                ArrayList arrayList = p9dVar.a;
                this.p0 = new wtb[arrayList.size()];
                int i = 0;
                while (true) {
                    wtb[] wtbVarArr = this.p0;
                    if (i >= wtbVarArr.length) {
                        break;
                    }
                    wtbVarArr[i] = new rl9(this, (n9d) arrayList.get(i));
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
        q8d q8dVar;
        boolean z;
        String str = this.Z.url;
        z8d z8dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = t8d.a;
        if (z8dVar != null && z8dVar.h > 0) {
            return z8dVar.k;
        }
        r8d r8dVar = null;
        if (t8d.m(str)) {
            q8dVar = (q8d) t8d.a.get(str);
        } else {
            q8dVar = null;
        }
        if (q8dVar != null) {
            r8dVar = (r8d) t8d.b.get(q8dVar.a());
        }
        if (r8dVar != null) {
            synchronized (r8dVar) {
                if (!r8dVar.a.isEmpty() && ((int[]) r8dVar.a.get(0)).length > 2) {
                    if (((int[]) r8dVar.a.get(0))[2] != 0) {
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
        l79 l79Var = this.k0;
        pl.r(l79Var);
        if (!this.j0) {
            if (!this.a0.e()) {
                pl.f3(l79Var, 1500L);
                return;
            }
            this.j0 = true;
            this.i0 = SystemClock.uptimeMillis();
            if (l0() != this.l0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.i0 < 1500) {
            pl.f3(l79Var, 200L);
        } else if (l0() != this.l0) {
            r0("on screen", true);
        }
    }

    public final int l0() {
        return t8d.c(this.Z.url, this.a0, v0());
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
        if (!e21.a) {
            return;
        }
        long j2 = -1;
        if (this.h0) {
            j = SystemClock.uptimeMillis() - this.i0;
        } else {
            j = -1;
        }
        e9d e9dVar = this.g0;
        if (e9dVar != null && e9dVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - e9dVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.Z.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / pl.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.l0 / pl.p));
        sb.append(" (");
        sb.append(this.n0);
        sb.append("), width ");
        sb.append(Math.round(v0() / pl.p));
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
            str5 = xq8.n(j, ", running ", " ms");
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
            str9 = xq8.n(j2, ", touched ", " ms ago");
        }
        io9.r(str9, sb);
    }

    public final void q0(String str) {
        if (this.Y != null) {
            z8d z8dVar = this.a0;
            if ((z8dVar == null || z8dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = t8d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        vr9 vr9Var = this.a;
        vr9Var.P();
        e97 e97Var = vr9Var.b;
        if (e97Var != null) {
            e97Var.M1 = true;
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
        this.n0 = t8d.j(this.Z.url, this.a0, v0());
        vr9 vr9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            vr9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        e97 e97Var = vr9Var.b;
        if (e97Var != null) {
            e97Var.M1 = true;
        }
        ld2 ld2Var = vr9Var.E;
        fd2 fd2Var = vr9Var.F;
        View view = this.Y;
        if (view != null && ld2Var != null && fd2Var != null) {
            if (z2 && !j0() && (ld2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) ld2Var.getParent();
                if (ld2Var.getBottom() > view2.getPaddingTop() && ld2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                fd2Var.s1(ld2Var, z3, z3);
            } else {
                fd2Var.j2(ld2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        hvb hvbVar;
        e97 e97Var;
        boolean z = true;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        vr9 vr9Var = this.a;
        ld2 ld2Var = vr9Var.E;
        if (ld2Var != null) {
            hvbVar = ld2Var.getResourcesProvider();
        } else {
            hvbVar = null;
        }
        this.c0 = k9d.e(hvbVar, vr9Var.D());
        this.a0.k(k9d.a(hvbVar, vr9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        q8d q8dVar = (q8d) t8d.a.get(this.Z.url);
        if (q8dVar != null) {
            q8dVar.w = this;
        }
        t8d.u(this.a0);
        if (!this.q0 || (e97Var = vr9Var.b) == null || !e97Var.M1) {
            z = false;
        }
        this.q0 = false;
        if (!z && l0() == this.l0) {
            return;
        }
        pl.e3(new z98((byte) 6, this, z));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.Y;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            ji0.l(view, str);
        }
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            pl.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            z8d z8dVar = this.a0;
            if (z8dVar != null) {
                t8d.r(z8dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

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
public final class gr9 extends vo9 implements n6d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public j6d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public o6d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final ba9 k0;
    public int l0;
    public int m0;
    public String n0;
    public a7d o0;
    public orb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    public gr9(defpackage.zp9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr9.<init>(zp9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = vja.U0;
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
        if (vja.U0 < 10) {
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
    public final orb[] M() {
        return this.p0;
    }

    @Override
    public final boolean R() {
        o6d o6dVar = this.g0;
        if (o6dVar != null && this.h0 && o6dVar.w && (o6dVar.L & 3) != 2) {
            if (o6dVar.z || o6dVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        j6d j6dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (j6dVar == null) {
            j6dVar = d6d.h(pageblockembed.url);
            this.a0 = j6dVar;
        }
        if (j6dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new o6d(this, gl.p);
        }
        z5d z5dVar = (z5d) d6d.a.get(pageblockembed.url);
        if (z5dVar != null) {
            ArrayList arrayList = z5dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (d6d.p(arrayList) != this) {
                o6d o6dVar = this.g0;
                j6d j6dVar2 = this.a0;
                o6dVar.r();
                o6dVar.p = j6dVar2;
                if (j6dVar2 != null) {
                    z = true;
                }
                o6dVar.r = z;
                return;
            }
            gr9 gr9Var = z5dVar.y;
            z5dVar.y = this;
            if (gr9Var != null && gr9Var != this && gr9Var.h0 && gr9Var.g0 != null) {
                gr9Var.t0();
                o6d o6dVar2 = gr9Var.g0;
                j6d j6dVar3 = gr9Var.a0;
                o6dVar2.r();
                o6dVar2.p = j6dVar3;
                if (j6dVar3 != null) {
                    z = true;
                }
                o6dVar2.r = z;
                View view = gr9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        o6d o6dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            z5d z5dVar = (z5d) d6d.a.get(this.Z.url);
            if (z5dVar != null) {
                ArrayList arrayList = z5dVar.x;
                arrayList.remove(this);
                if (z5dVar.y == this) {
                    gr9 p = d6d.p(arrayList);
                    z5dVar.y = p;
                    if (p != null && !p.h0 && p.Y != null && (o6dVar = p.g0) != null && p.a0 != null) {
                        o6dVar.r();
                        p.s0();
                        p.Y.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        z5d z5dVar;
        if (this.g0 != null && this.h0) {
            String str = this.Z.url;
            if (d6d.m(str)) {
                z5dVar = (z5d) d6d.a.get(str);
            } else {
                z5dVar = null;
            }
            if (z5dVar == null || !z5dVar.k) {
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
        t6d d;
        a7d a7dVar;
        j6d j6dVar = this.a0;
        if (j6dVar == null) {
            d = null;
        } else {
            d = j6dVar.d();
        }
        if (d == null) {
            a7dVar = null;
        } else {
            a7dVar = d.g;
        }
        if (a7dVar != this.o0) {
            this.o0 = a7dVar;
            if (a7dVar == null) {
                this.p0 = null;
            } else {
                ArrayList arrayList = a7dVar.a;
                this.p0 = new orb[arrayList.size()];
                int i = 0;
                while (true) {
                    orb[] orbVarArr = this.p0;
                    if (i >= orbVarArr.length) {
                        break;
                    }
                    orbVarArr[i] = new uj9(this, (y6d) arrayList.get(i));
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
        z5d z5dVar;
        boolean z;
        String str = this.Z.url;
        j6d j6dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = d6d.a;
        if (j6dVar != null && j6dVar.h > 0) {
            return j6dVar.k;
        }
        a6d a6dVar = null;
        if (d6d.m(str)) {
            z5dVar = (z5d) d6d.a.get(str);
        } else {
            z5dVar = null;
        }
        if (z5dVar != null) {
            a6dVar = (a6d) d6d.b.get(z5dVar.a());
        }
        if (a6dVar != null) {
            synchronized (a6dVar) {
                if (!a6dVar.a.isEmpty() && ((int[]) a6dVar.a.get(0)).length > 2) {
                    if (((int[]) a6dVar.a.get(0))[2] != 0) {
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
        ba9 ba9Var = this.k0;
        gl.r(ba9Var);
        if (!this.j0) {
            if (!this.a0.e()) {
                gl.e3(ba9Var, 1500L);
                return;
            }
            this.j0 = true;
            this.i0 = SystemClock.uptimeMillis();
            if (l0() != this.l0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.i0 < 1500) {
            gl.e3(ba9Var, 200L);
        } else if (l0() != this.l0) {
            r0("on screen", true);
        }
    }

    public final int l0() {
        return d6d.c(this.Z.url, this.a0, v0());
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
        o6d o6dVar = this.g0;
        if (o6dVar != null && o6dVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - o6dVar.s;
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
            str5 = yo8.n(j, ", running ", " ms");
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
            str9 = yo8.n(j2, ", touched ", " ms ago");
        }
        mm9.r(str9, sb);
    }

    public final void q0(String str) {
        if (this.Y != null) {
            j6d j6dVar = this.a0;
            if ((j6dVar == null || j6dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = d6d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        zp9 zp9Var = this.a;
        zp9Var.P();
        a87 a87Var = zp9Var.b;
        if (a87Var != null) {
            a87Var.M1 = true;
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
        this.n0 = d6d.j(this.Z.url, this.a0, v0());
        zp9 zp9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            zp9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        a87 a87Var = zp9Var.b;
        if (a87Var != null) {
            a87Var.M1 = true;
        }
        yc2 yc2Var = zp9Var.E;
        sc2 sc2Var = zp9Var.F;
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
        ysb ysbVar;
        a87 a87Var;
        boolean z = true;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        zp9 zp9Var = this.a;
        yc2 yc2Var = zp9Var.E;
        if (yc2Var != null) {
            ysbVar = yc2Var.getResourcesProvider();
        } else {
            ysbVar = null;
        }
        this.c0 = v6d.e(ysbVar, zp9Var.D());
        this.a0.k(v6d.a(ysbVar, zp9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        z5d z5dVar = (z5d) d6d.a.get(this.Z.url);
        if (z5dVar != null) {
            z5dVar.w = this;
        }
        d6d.u(this.a0);
        if (!this.q0 || (a87Var = zp9Var.b) == null || !a87Var.M1) {
            z = false;
        }
        this.q0 = false;
        if (!z && l0() == this.l0) {
            return;
        }
        gl.d3(new a88((byte) 6, this, z));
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
            j6d j6dVar = this.a0;
            if (j6dVar != null) {
                d6d.r(j6dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

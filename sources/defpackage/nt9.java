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
public final class nt9 extends cr9 implements j9d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public f9d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public k9d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final u79 k0;
    public int l0;
    public int m0;
    public String n0;
    public v9d o0;
    public dub[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    public nt9(defpackage.gs9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt9.<init>(gs9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = fma.T0;
        if (i2 >= 15) {
            i = ul.M(2.0f);
        } else if (i2 >= 11) {
            i = ul.M(1.0f);
        } else {
            i = 0;
        }
        return (ul.M(9.0f) + i) - ul.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / ul.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = ul.M(6.0f) + i;
        if (fma.T0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (ul.M(f) << 1);
        if (z) {
            i2 = ul.M(20.0f);
        } else {
            i2 = 0;
        }
        return ul.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override
    public final dub[] M() {
        return this.p0;
    }

    @Override
    public final boolean R() {
        k9d k9dVar = this.g0;
        if (k9dVar != null && this.h0 && k9dVar.w && (k9dVar.L & 3) != 2) {
            if (k9dVar.z || k9dVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        f9d f9dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (f9dVar == null) {
            f9dVar = z8d.h(pageblockembed.url);
            this.a0 = f9dVar;
        }
        if (f9dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new k9d(this, ul.p);
        }
        w8d w8dVar = (w8d) z8d.a.get(pageblockembed.url);
        if (w8dVar != null) {
            ArrayList arrayList = w8dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (z8d.p(arrayList) != this) {
                k9d k9dVar = this.g0;
                f9d f9dVar2 = this.a0;
                k9dVar.r();
                k9dVar.p = f9dVar2;
                if (f9dVar2 != null) {
                    z = true;
                }
                k9dVar.r = z;
                return;
            }
            nt9 nt9Var = w8dVar.y;
            w8dVar.y = this;
            if (nt9Var != null && nt9Var != this && nt9Var.h0 && nt9Var.g0 != null) {
                nt9Var.t0();
                k9d k9dVar2 = nt9Var.g0;
                f9d f9dVar3 = nt9Var.a0;
                k9dVar2.r();
                k9dVar2.p = f9dVar3;
                if (f9dVar3 != null) {
                    z = true;
                }
                k9dVar2.r = z;
                View view = nt9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        k9d k9dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            w8d w8dVar = (w8d) z8d.a.get(this.Z.url);
            if (w8dVar != null) {
                ArrayList arrayList = w8dVar.x;
                arrayList.remove(this);
                if (w8dVar.y == this) {
                    nt9 p = z8d.p(arrayList);
                    w8dVar.y = p;
                    if (p != null && !p.h0 && p.Y != null && (k9dVar = p.g0) != null && p.a0 != null) {
                        k9dVar.r();
                        p.s0();
                        p.Y.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        w8d w8dVar;
        if (this.g0 != null && this.h0) {
            String str = this.Z.url;
            if (z8d.m(str)) {
                w8dVar = (w8d) z8d.a.get(str);
            } else {
                w8dVar = null;
            }
            if (w8dVar == null || !w8dVar.k) {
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
        qd2 qd2Var = this.a.E;
        if (qd2Var != null && qd2Var.hb != null) {
            try {
                qd2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            qd2Var.hb.u(qd2Var, qd2Var.g1, qd2Var.h1);
        }
    }

    @Override
    public final void i() {
        o9d d;
        v9d v9dVar;
        f9d f9dVar = this.a0;
        if (f9dVar == null) {
            d = null;
        } else {
            d = f9dVar.d();
        }
        if (d == null) {
            v9dVar = null;
        } else {
            v9dVar = d.g;
        }
        if (v9dVar != this.o0) {
            this.o0 = v9dVar;
            if (v9dVar == null) {
                this.p0 = null;
            } else {
                ArrayList arrayList = v9dVar.a;
                this.p0 = new dub[arrayList.size()];
                int i = 0;
                while (true) {
                    dub[] dubVarArr = this.p0;
                    if (i >= dubVarArr.length) {
                        break;
                    }
                    dubVarArr[i] = new cm9(this, (t9d) arrayList.get(i));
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

    @Override
    public final void j() {
        u79 u79Var = this.k0;
        ul.r(u79Var);
        if (!this.j0) {
            if (!this.a0.e()) {
                ul.f3(u79Var, 1500L);
                return;
            }
            this.j0 = true;
            this.i0 = SystemClock.uptimeMillis();
            if (l0() != this.l0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.i0 < 1500) {
            ul.f3(u79Var, 200L);
        } else if (l0() != this.l0) {
            r0("on screen", true);
        }
    }

    public final boolean j0() {
        w8d w8dVar;
        boolean z;
        String str = this.Z.url;
        f9d f9dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = z8d.a;
        if (f9dVar != null && f9dVar.h > 0) {
            return f9dVar.k;
        }
        x8d x8dVar = null;
        if (z8d.m(str)) {
            w8dVar = (w8d) z8d.a.get(str);
        } else {
            w8dVar = null;
        }
        if (w8dVar != null) {
            x8dVar = (x8d) z8d.b.get(w8dVar.a());
        }
        if (x8dVar != null) {
            synchronized (x8dVar) {
                if (!x8dVar.a.isEmpty() && ((int[]) x8dVar.a.get(0)).length > 2) {
                    if (((int[]) x8dVar.a.get(0))[2] != 0) {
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
        return z8d.c(this.Z.url, this.a0, v0());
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
        if (!j21.a) {
            return;
        }
        long j2 = -1;
        if (this.h0) {
            j = SystemClock.uptimeMillis() - this.i0;
        } else {
            j = -1;
        }
        k9d k9dVar = this.g0;
        if (k9dVar != null && k9dVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - k9dVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.Z.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / ul.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.l0 / ul.p));
        sb.append(" (");
        sb.append(this.n0);
        sb.append("), width ");
        sb.append(Math.round(v0() / ul.p));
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
            str5 = er8.n(j, ", running ", " ms");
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
            str9 = er8.n(j2, ", touched ", " ms ago");
        }
        to9.s(str9, sb);
    }

    public final void q0(String str) {
        if (this.Y != null) {
            f9d f9dVar = this.a0;
            if ((f9dVar == null || f9dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = z8d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        gs9 gs9Var = this.a;
        gs9Var.P();
        k97 k97Var = gs9Var.b;
        if (k97Var != null) {
            k97Var.M1 = true;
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
        this.n0 = z8d.j(this.Z.url, this.a0, v0());
        gs9 gs9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            gs9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        k97 k97Var = gs9Var.b;
        if (k97Var != null) {
            k97Var.M1 = true;
        }
        qd2 qd2Var = gs9Var.E;
        kd2 kd2Var = gs9Var.F;
        View view = this.Y;
        if (view != null && qd2Var != null && kd2Var != null) {
            if (z2 && !j0() && (qd2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) qd2Var.getParent();
                if (qd2Var.getBottom() > view2.getPaddingTop() && qd2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                kd2Var.u1(qd2Var, z3, z3);
            } else {
                kd2Var.g2(qd2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        nvb nvbVar;
        k97 k97Var;
        boolean z = true;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        gs9 gs9Var = this.a;
        qd2 qd2Var = gs9Var.E;
        if (qd2Var != null) {
            nvbVar = qd2Var.getResourcesProvider();
        } else {
            nvbVar = null;
        }
        this.c0 = q9d.e(nvbVar, gs9Var.D());
        this.a0.k(q9d.a(nvbVar, gs9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        w8d w8dVar = (w8d) z8d.a.get(this.Z.url);
        if (w8dVar != null) {
            w8dVar.w = this;
        }
        z8d.u(this.a0);
        if (!this.q0 || (k97Var = gs9Var.b) == null || !k97Var.M1) {
            z = false;
        }
        this.q0 = false;
        if (!z && l0() == this.l0) {
            return;
        }
        ul.e3(new ga8((byte) 6, this, z));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.Y;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            oi0.l(view, str);
        }
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            ul.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            f9d f9dVar = this.a0;
            if (f9dVar != null) {
                z8d.r(f9dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

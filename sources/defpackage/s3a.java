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
public final class s3a extends i1a implements f8f {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public b8f d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public g8f j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final ay9 n0;
    public int o0;
    public int p0;
    public String q0;
    public r8f r0;
    public aqd[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    public s3a(defpackage.m2a r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s3a.<init>(m2a, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = pxa.U0;
        if (i2 >= 15) {
            i = an.M(2.0f);
        } else if (i2 >= 11) {
            i = an.M(1.0f);
        } else {
            i = 0;
        }
        return (an.M(9.0f) + i) - an.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / an.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = an.M(6.0f) + i;
        if (pxa.U0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (an.M(f) << 1);
        if (z) {
            i2 = an.M(20.0f);
        } else {
            i2 = 0;
        }
        return an.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override
    public final aqd[] M() {
        return this.s0;
    }

    @Override
    public final boolean Q() {
        g8f g8fVar = this.j0;
        if (g8fVar != null && this.k0 && g8fVar.w && (g8fVar.L & 3) != 2) {
            if (g8fVar.z || g8fVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        b8f b8fVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (b8fVar == null) {
            b8fVar = v7f.h(pageblockembed.url);
            this.d0 = b8fVar;
        }
        if (b8fVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new g8f(this, an.p);
        }
        r7f r7fVar = (r7f) v7f.a.get(pageblockembed.url);
        if (r7fVar != null) {
            ArrayList arrayList = r7fVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (v7f.p(arrayList) != this) {
                g8f g8fVar = this.j0;
                b8f b8fVar2 = this.d0;
                g8fVar.r();
                g8fVar.p = b8fVar2;
                if (b8fVar2 != null) {
                    z = true;
                }
                g8fVar.r = z;
                return;
            }
            s3a s3aVar = r7fVar.y;
            r7fVar.y = this;
            if (s3aVar != null && s3aVar != this && s3aVar.k0 && s3aVar.j0 != null) {
                s3aVar.t0();
                g8f g8fVar2 = s3aVar.j0;
                b8f b8fVar3 = s3aVar.d0;
                g8fVar2.r();
                g8fVar2.p = b8fVar3;
                if (b8fVar3 != null) {
                    z = true;
                }
                g8fVar2.r = z;
                View view = s3aVar.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        g8f g8fVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            r7f r7fVar = (r7f) v7f.a.get(this.c0.url);
            if (r7fVar != null) {
                ArrayList arrayList = r7fVar.x;
                arrayList.remove(this);
                if (r7fVar.y == this) {
                    s3a p = v7f.p(arrayList);
                    r7fVar.y = p;
                    if (p != null && !p.k0 && p.b0 != null && (g8fVar = p.j0) != null && p.d0 != null) {
                        g8fVar.r();
                        p.s0();
                        p.b0.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s3a.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        r7f r7fVar;
        if (this.j0 != null && this.k0) {
            String str = this.c0.url;
            if (v7f.m(str)) {
                r7fVar = (r7f) v7f.a.get(str);
            } else {
                r7fVar = null;
            }
            if (r7fVar == null || !r7fVar.k) {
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
    public final void d() {
        wf2 wf2Var = this.a.E;
        if (wf2Var != null && wf2Var.rb != null) {
            try {
                wf2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            wf2Var.rb.w(wf2Var, wf2Var.k1, wf2Var.l1);
        }
    }

    @Override
    public final void h() {
        k8f d;
        r8f r8fVar;
        b8f b8fVar = this.d0;
        if (b8fVar == null) {
            d = null;
        } else {
            d = b8fVar.d();
        }
        if (d == null) {
            r8fVar = null;
        } else {
            r8fVar = d.g;
        }
        if (r8fVar != this.r0) {
            this.r0 = r8fVar;
            if (r8fVar == null) {
                this.s0 = null;
            } else {
                ArrayList arrayList = r8fVar.a;
                this.s0 = new aqd[arrayList.size()];
                int i = 0;
                while (true) {
                    aqd[] aqdVarArr = this.s0;
                    if (i >= aqdVarArr.length) {
                        break;
                    }
                    aqdVarArr[i] = new gw9(this, (p8f) arrayList.get(i));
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
        r7f r7fVar;
        boolean z;
        String str = this.c0.url;
        b8f b8fVar = this.d0;
        ConcurrentHashMap concurrentHashMap = v7f.a;
        if (b8fVar != null && b8fVar.h > 0) {
            return b8fVar.k;
        }
        s7f s7fVar = null;
        if (v7f.m(str)) {
            r7fVar = (r7f) v7f.a.get(str);
        } else {
            r7fVar = null;
        }
        if (r7fVar != null) {
            s7fVar = (s7f) v7f.b.get(r7fVar.a());
        }
        if (s7fVar != null) {
            synchronized (s7fVar) {
                if (!s7fVar.a.isEmpty() && ((int[]) s7fVar.a.get(0)).length > 2) {
                    if (((int[]) s7fVar.a.get(0))[2] != 0) {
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
        ay9 ay9Var = this.n0;
        an.r(ay9Var);
        if (!this.m0) {
            if (!this.d0.e()) {
                an.i3(ay9Var, 1500L);
                return;
            }
            this.m0 = true;
            this.l0 = SystemClock.uptimeMillis();
            if (l0() != this.o0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.l0 < 1500) {
            an.i3(ay9Var, 200L);
        } else if (l0() != this.o0) {
            r0("on screen", true);
        }
    }

    public final int l0() {
        return v7f.c(this.c0.url, this.d0, v0());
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
        if (!a41.a) {
            return;
        }
        long j2 = -1;
        if (this.k0) {
            j = SystemClock.uptimeMillis() - this.l0;
        } else {
            j = -1;
        }
        g8f g8fVar = this.j0;
        if (g8fVar != null && g8fVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - g8fVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.c0.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / an.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.o0 / an.p));
        sb.append(" (");
        sb.append(this.q0);
        sb.append("), width ");
        sb.append(Math.round(v0() / an.p));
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
            str5 = g19.n(j, ", running ", " ms");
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
            str9 = g19.n(j2, ", touched ", " ms ago");
        }
        de9.r(str9, sb);
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            b8f b8fVar = this.d0;
            if ((b8fVar == null || b8fVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = v7f.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        m2a m2aVar = this.a;
        m2aVar.P();
        vh7 vh7Var = m2aVar.b;
        if (vh7Var != null) {
            vh7Var.M1 = true;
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
        this.q0 = v7f.j(this.c0.url, this.d0, v0());
        m2a m2aVar = this.a;
        if (z2) {
            p0(i, str, str2, z);
            m2aVar.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        vh7 vh7Var = m2aVar.b;
        if (vh7Var != null) {
            vh7Var.M1 = true;
        }
        wf2 wf2Var = m2aVar.E;
        pf2 pf2Var = m2aVar.F;
        View view = this.b0;
        if (view != null && wf2Var != null && pf2Var != null) {
            if (z2 && !j0() && (wf2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) wf2Var.getParent();
                if (wf2Var.getBottom() > view2.getPaddingTop() && wf2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                pf2Var.s1(wf2Var, z3, z3);
            } else {
                pf2Var.h2(wf2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        krd krdVar;
        vh7 vh7Var;
        boolean z = true;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        m2a m2aVar = this.a;
        wf2 wf2Var = m2aVar.E;
        if (wf2Var != null) {
            krdVar = wf2Var.getResourcesProvider();
        } else {
            krdVar = null;
        }
        this.f0 = m8f.e(krdVar, m2aVar.D());
        this.d0.k(m8f.a(krdVar, m2aVar.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        r7f r7fVar = (r7f) v7f.a.get(this.c0.url);
        if (r7fVar != null) {
            r7fVar.w = this;
        }
        v7f.u(this.d0);
        if (!this.t0 || (vh7Var = m2aVar.b) == null || !vh7Var.M1) {
            z = false;
        }
        this.t0 = false;
        if (!z && l0() == this.o0) {
            return;
        }
        an.h3(new vc8((byte) 7, this, z));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.b0;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            dk0.m(view, str);
        }
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            an.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            b8f b8fVar = this.d0;
            if (b8fVar != null) {
                v7f.r(b8fVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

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
public final class j2a extends yz9 implements lmd {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public hmd d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public mmd j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final w0a n0;
    public int o0;
    public int p0;
    public String q0;
    public xmd r0;
    public u4c[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    public j2a(defpackage.d1a r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j2a.<init>(d1a, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = hwa.U0;
        if (i2 >= 15) {
            i = cm.M(2.0f);
        } else if (i2 >= 11) {
            i = cm.M(1.0f);
        } else {
            i = 0;
        }
        return (cm.M(9.0f) + i) - cm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / cm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = cm.M(6.0f) + i;
        if (hwa.U0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (cm.M(f) << 1);
        if (z) {
            i2 = cm.M(20.0f);
        } else {
            i2 = 0;
        }
        return cm.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override
    public final u4c[] M() {
        return this.s0;
    }

    @Override
    public final boolean Q() {
        mmd mmdVar = this.j0;
        if (mmdVar != null && this.k0 && mmdVar.w && (mmdVar.L & 3) != 2) {
            if (mmdVar.z || mmdVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        hmd hmdVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (hmdVar == null) {
            hmdVar = amd.h(pageblockembed.url);
            this.d0 = hmdVar;
        }
        if (hmdVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new mmd(this, cm.p);
        }
        xld xldVar = (xld) amd.a.get(pageblockembed.url);
        if (xldVar != null) {
            ArrayList arrayList = xldVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (amd.p(arrayList) != this) {
                mmd mmdVar = this.j0;
                hmd hmdVar2 = this.d0;
                mmdVar.r();
                mmdVar.p = hmdVar2;
                if (hmdVar2 != null) {
                    z = true;
                }
                mmdVar.r = z;
                return;
            }
            j2a j2aVar = xldVar.y;
            xldVar.y = this;
            if (j2aVar != null && j2aVar != this && j2aVar.k0 && j2aVar.j0 != null) {
                j2aVar.t0();
                mmd mmdVar2 = j2aVar.j0;
                hmd hmdVar3 = j2aVar.d0;
                mmdVar2.r();
                mmdVar2.p = hmdVar3;
                if (hmdVar3 != null) {
                    z = true;
                }
                mmdVar2.r = z;
                View view = j2aVar.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        mmd mmdVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            xld xldVar = (xld) amd.a.get(this.c0.url);
            if (xldVar != null) {
                ArrayList arrayList = xldVar.x;
                arrayList.remove(this);
                if (xldVar.y == this) {
                    j2a p = amd.p(arrayList);
                    xldVar.y = p;
                    if (p != null && !p.k0 && p.b0 != null && (mmdVar = p.j0) != null && p.d0 != null) {
                        mmdVar.r();
                        p.s0();
                        p.b0.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j2a.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        xld xldVar;
        if (this.j0 != null && this.k0) {
            String str = this.c0.url;
            if (amd.m(str)) {
                xldVar = (xld) amd.a.get(str);
            } else {
                xldVar = null;
            }
            if (xldVar == null || !xldVar.k) {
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
        bf2 bf2Var = this.a.E;
        if (bf2Var != null && bf2Var.rb != null) {
            try {
                bf2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            bf2Var.rb.v(bf2Var, bf2Var.k1, bf2Var.l1);
        }
    }

    @Override
    public final void h() {
        qmd d;
        xmd xmdVar;
        hmd hmdVar = this.d0;
        if (hmdVar == null) {
            d = null;
        } else {
            d = hmdVar.d();
        }
        if (d == null) {
            xmdVar = null;
        } else {
            xmdVar = d.g;
        }
        if (xmdVar != this.r0) {
            this.r0 = xmdVar;
            if (xmdVar == null) {
                this.s0 = null;
            } else {
                ArrayList arrayList = xmdVar.a;
                this.s0 = new u4c[arrayList.size()];
                int i = 0;
                while (true) {
                    u4c[] u4cVarArr = this.s0;
                    if (i >= u4cVarArr.length) {
                        break;
                    }
                    u4cVarArr[i] = new vu9(this, (vmd) arrayList.get(i));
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
    public final void j() {
        w0a w0aVar = this.n0;
        cm.r(w0aVar);
        if (!this.m0) {
            if (!this.d0.e()) {
                cm.g3(w0aVar, 1500L);
                return;
            }
            this.m0 = true;
            this.l0 = SystemClock.uptimeMillis();
            if (l0() != this.o0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.l0 < 1500) {
            cm.g3(w0aVar, 200L);
        } else if (l0() != this.o0) {
            r0("on screen", true);
        }
    }

    public final boolean j0() {
        xld xldVar;
        boolean z;
        String str = this.c0.url;
        hmd hmdVar = this.d0;
        ConcurrentHashMap concurrentHashMap = amd.a;
        if (hmdVar != null && hmdVar.h > 0) {
            return hmdVar.k;
        }
        yld yldVar = null;
        if (amd.m(str)) {
            xldVar = (xld) amd.a.get(str);
        } else {
            xldVar = null;
        }
        if (xldVar != null) {
            yldVar = (yld) amd.b.get(xldVar.a());
        }
        if (yldVar != null) {
            synchronized (yldVar) {
                if (!yldVar.a.isEmpty() && ((int[]) yldVar.a.get(0)).length > 2) {
                    if (((int[]) yldVar.a.get(0))[2] != 0) {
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
        return amd.c(this.c0.url, this.d0, v0());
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
        if (!g31.a) {
            return;
        }
        long j2 = -1;
        if (this.k0) {
            j = SystemClock.uptimeMillis() - this.l0;
        } else {
            j = -1;
        }
        mmd mmdVar = this.j0;
        if (mmdVar != null && mmdVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - mmdVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.c0.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / cm.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.o0 / cm.p));
        sb.append(" (");
        sb.append(this.q0);
        sb.append("), width ");
        sb.append(Math.round(v0() / cm.p));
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
            str5 = wz8.n(j, ", running ", " ms");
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
            str9 = wz8.n(j2, ", touched ", " ms ago");
        }
        le9.s(str9, sb);
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            hmd hmdVar = this.d0;
            if ((hmdVar == null || hmdVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = amd.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        d1a d1aVar = this.a;
        d1aVar.P();
        ug7 ug7Var = d1aVar.b;
        if (ug7Var != null) {
            ug7Var.M1 = true;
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
        this.q0 = amd.j(this.c0.url, this.d0, v0());
        d1a d1aVar = this.a;
        if (z2) {
            p0(i, str, str2, z);
            d1aVar.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        ug7 ug7Var = d1aVar.b;
        if (ug7Var != null) {
            ug7Var.M1 = true;
        }
        bf2 bf2Var = d1aVar.E;
        ve2 ve2Var = d1aVar.F;
        View view = this.b0;
        if (view != null && bf2Var != null && ve2Var != null) {
            if (z2 && !j0() && (bf2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) bf2Var.getParent();
                if (bf2Var.getBottom() > view2.getPaddingTop() && bf2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                ve2Var.q1(bf2Var, z3, z3);
            } else {
                ve2Var.a2(bf2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        f6c f6cVar;
        ug7 ug7Var;
        boolean z = true;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        d1a d1aVar = this.a;
        bf2 bf2Var = d1aVar.E;
        if (bf2Var != null) {
            f6cVar = bf2Var.getResourcesProvider();
        } else {
            f6cVar = null;
        }
        this.f0 = smd.e(f6cVar, d1aVar.D());
        this.d0.k(smd.a(f6cVar, d1aVar.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        xld xldVar = (xld) amd.a.get(this.c0.url);
        if (xldVar != null) {
            xldVar.w = this;
        }
        amd.u(this.d0);
        if (!this.t0 || (ug7Var = d1aVar.b) == null || !ug7Var.M1) {
            z = false;
        }
        this.t0 = false;
        if (!z && l0() == this.o0) {
            return;
        }
        cm.f3(new lb8((byte) 7, this, z));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.b0;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            gj0.l(view, str);
        }
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            cm.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            hmd hmdVar = this.d0;
            if (hmdVar != null) {
                amd.r(hmdVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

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
public final class hx9 extends wu9 implements jfd {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public ffd a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public kfd g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final gx9 k0;
    public int l0;
    public int m0;
    public String n0;
    public wfd o0;
    public azb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    public hx9(defpackage.aw9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx9.<init>(aw9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = hqa.V0;
        if (i2 >= 15) {
            i = bm.M(2.0f);
        } else if (i2 >= 11) {
            i = bm.M(1.0f);
        } else {
            i = 0;
        }
        return (bm.M(9.0f) + i) - bm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / bm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = bm.M(6.0f) + i;
        if (hqa.V0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (bm.M(f) << 1);
        if (z) {
            i2 = bm.M(20.0f);
        } else {
            i2 = 0;
        }
        return bm.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override
    public final azb[] M() {
        return this.p0;
    }

    @Override
    public final boolean R() {
        kfd kfdVar = this.g0;
        if (kfdVar != null && this.h0 && kfdVar.w && (kfdVar.L & 3) != 2) {
            if (kfdVar.z || kfdVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        ffd ffdVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (ffdVar == null) {
            ffdVar = zed.h(pageblockembed.url);
            this.a0 = ffdVar;
        }
        if (ffdVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new kfd(this, bm.p);
        }
        wed wedVar = (wed) zed.a.get(pageblockembed.url);
        if (wedVar != null) {
            ArrayList arrayList = wedVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (zed.p(arrayList) != this) {
                kfd kfdVar = this.g0;
                ffd ffdVar2 = this.a0;
                kfdVar.r();
                kfdVar.p = ffdVar2;
                if (ffdVar2 != null) {
                    z = true;
                }
                kfdVar.r = z;
                return;
            }
            hx9 hx9Var = wedVar.y;
            wedVar.y = this;
            if (hx9Var != null && hx9Var != this && hx9Var.h0 && hx9Var.g0 != null) {
                hx9Var.t0();
                kfd kfdVar2 = hx9Var.g0;
                ffd ffdVar3 = hx9Var.a0;
                kfdVar2.r();
                kfdVar2.p = ffdVar3;
                if (ffdVar3 != null) {
                    z = true;
                }
                kfdVar2.r = z;
                View view = hx9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        kfd kfdVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            wed wedVar = (wed) zed.a.get(this.Z.url);
            if (wedVar != null) {
                ArrayList arrayList = wedVar.x;
                arrayList.remove(this);
                if (wedVar.y == this) {
                    hx9 p = zed.p(arrayList);
                    wedVar.y = p;
                    if (p != null && !p.h0 && p.Y != null && (kfdVar = p.g0) != null && p.a0 != null) {
                        kfdVar.r();
                        p.s0();
                        p.Y.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        wed wedVar;
        if (this.g0 != null && this.h0) {
            String str = this.Z.url;
            if (zed.m(str)) {
                wedVar = (wed) zed.a.get(str);
            } else {
                wedVar = null;
            }
            if (wedVar == null || !wedVar.k) {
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
        yd2 yd2Var = this.a.E;
        if (yd2Var != null && yd2Var.kb != null) {
            try {
                yd2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            yd2Var.kb.z(yd2Var, yd2Var.h1, yd2Var.i1);
        }
    }

    @Override
    public final void i() {
        pfd d;
        wfd wfdVar;
        ffd ffdVar = this.a0;
        if (ffdVar == null) {
            d = null;
        } else {
            d = ffdVar.d();
        }
        if (d == null) {
            wfdVar = null;
        } else {
            wfdVar = d.g;
        }
        if (wfdVar != this.o0) {
            this.o0 = wfdVar;
            if (wfdVar == null) {
                this.p0 = null;
            } else {
                ArrayList arrayList = wfdVar.a;
                this.p0 = new azb[arrayList.size()];
                int i = 0;
                while (true) {
                    azb[] azbVarArr = this.p0;
                    if (i >= azbVarArr.length) {
                        break;
                    }
                    azbVarArr[i] = new tp9(this, (ufd) arrayList.get(i));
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
        gx9 gx9Var = this.k0;
        bm.r(gx9Var);
        if (!this.j0) {
            if (!this.a0.e()) {
                bm.h3(gx9Var, 1500L);
                return;
            }
            this.j0 = true;
            this.i0 = SystemClock.uptimeMillis();
            if (l0() != this.l0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.i0 < 1500) {
            bm.h3(gx9Var, 200L);
        } else if (l0() != this.l0) {
            r0("on screen", true);
        }
    }

    public final boolean j0() {
        wed wedVar;
        boolean z;
        String str = this.Z.url;
        ffd ffdVar = this.a0;
        ConcurrentHashMap concurrentHashMap = zed.a;
        if (ffdVar != null && ffdVar.h > 0) {
            return ffdVar.k;
        }
        xed xedVar = null;
        if (zed.m(str)) {
            wedVar = (wed) zed.a.get(str);
        } else {
            wedVar = null;
        }
        if (wedVar != null) {
            xedVar = (xed) zed.b.get(wedVar.a());
        }
        if (xedVar != null) {
            synchronized (xedVar) {
                if (!xedVar.a.isEmpty() && ((int[]) xedVar.a.get(0)).length > 2) {
                    if (((int[]) xedVar.a.get(0))[2] != 0) {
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
        return zed.c(this.Z.url, this.a0, v0());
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
        if (!l21.a) {
            return;
        }
        long j2 = -1;
        if (this.h0) {
            j = SystemClock.uptimeMillis() - this.i0;
        } else {
            j = -1;
        }
        kfd kfdVar = this.g0;
        if (kfdVar != null && kfdVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - kfdVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.Z.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / bm.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.l0 / bm.p));
        sb.append(" (");
        sb.append(this.n0);
        sb.append("), width ");
        sb.append(Math.round(v0() / bm.p));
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
            str5 = vu8.n(j, ", running ", " ms");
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
            str9 = vu8.n(j2, ", touched ", " ms ago");
        }
        nu9.s(str9, sb);
    }

    public final void q0(String str) {
        if (this.Y != null) {
            ffd ffdVar = this.a0;
            if ((ffdVar == null || ffdVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = zed.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        aw9 aw9Var = this.a;
        aw9Var.P();
        fc7 fc7Var = aw9Var.b;
        if (fc7Var != null) {
            fc7Var.M1 = true;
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
        this.n0 = zed.j(this.Z.url, this.a0, v0());
        aw9 aw9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            aw9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        fc7 fc7Var = aw9Var.b;
        if (fc7Var != null) {
            fc7Var.M1 = true;
        }
        yd2 yd2Var = aw9Var.E;
        rd2 rd2Var = aw9Var.F;
        View view = this.Y;
        if (view != null && yd2Var != null && rd2Var != null) {
            if (z2 && !j0() && (yd2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) yd2Var.getParent();
                if (yd2Var.getBottom() > view2.getPaddingTop() && yd2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                rd2Var.B1(yd2Var, z3, z3);
            } else {
                rd2Var.t2(yd2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        k0c k0cVar;
        fc7 fc7Var;
        boolean z = true;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        aw9 aw9Var = this.a;
        yd2 yd2Var = aw9Var.E;
        if (yd2Var != null) {
            k0cVar = yd2Var.getResourcesProvider();
        } else {
            k0cVar = null;
        }
        this.c0 = rfd.e(k0cVar, aw9Var.D());
        this.a0.k(rfd.a(k0cVar, aw9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        wed wedVar = (wed) zed.a.get(this.Z.url);
        if (wedVar != null) {
            wedVar.w = this;
        }
        zed.u(this.a0);
        if (!this.q0 || (fc7Var = aw9Var.b) == null || !fc7Var.M1) {
            z = false;
        }
        this.q0 = false;
        if (!z && l0() == this.l0) {
            return;
        }
        bm.g3(new n68((byte) 7, this, z));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.Y;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            ui0.l(view, str);
        }
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            bm.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            ffd ffdVar = this.a0;
            if (ffdVar != null) {
                zed.r(ffdVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

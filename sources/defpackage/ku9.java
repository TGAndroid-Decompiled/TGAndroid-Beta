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
public final class ku9 extends bs9 implements pyf {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public lyf d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public qyf j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final vm9 n0;
    public int o0;
    public int p0;
    public String q0;
    public bzf r0;
    public mhe[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    public ku9(defpackage.ft9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku9.<init>(ft9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = fna.U0;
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
        if (fna.U0 < 10) {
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
    public final mhe[] M() {
        return this.s0;
    }

    @Override
    public final boolean Q() {
        qyf qyfVar = this.j0;
        if (qyfVar != null && this.k0 && qyfVar.w && (qyfVar.L & 3) != 2) {
            if (qyfVar.z || qyfVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        lyf lyfVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (lyfVar == null) {
            lyfVar = fyf.h(pageblockembed.url);
            this.d0 = lyfVar;
        }
        if (lyfVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new qyf(this, nm.p);
        }
        cyf cyfVar = (cyf) fyf.a.get(pageblockembed.url);
        if (cyfVar != null) {
            ArrayList arrayList = cyfVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (fyf.p(arrayList) != this) {
                qyf qyfVar = this.j0;
                lyf lyfVar2 = this.d0;
                qyfVar.r();
                qyfVar.p = lyfVar2;
                if (lyfVar2 != null) {
                    z = true;
                }
                qyfVar.r = z;
                return;
            }
            ku9 ku9Var = cyfVar.y;
            cyfVar.y = this;
            if (ku9Var != null && ku9Var != this && ku9Var.k0 && ku9Var.j0 != null) {
                ku9Var.t0();
                qyf qyfVar2 = ku9Var.j0;
                lyf lyfVar3 = ku9Var.d0;
                qyfVar2.r();
                qyfVar2.p = lyfVar3;
                if (lyfVar3 != null) {
                    z = true;
                }
                qyfVar2.r = z;
                View view = ku9Var.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        qyf qyfVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            cyf cyfVar = (cyf) fyf.a.get(this.c0.url);
            if (cyfVar != null) {
                ArrayList arrayList = cyfVar.x;
                arrayList.remove(this);
                if (cyfVar.y == this) {
                    ku9 p = fyf.p(arrayList);
                    cyfVar.y = p;
                    if (p != null && !p.k0 && p.b0 != null && (qyfVar = p.j0) != null && p.d0 != null) {
                        qyfVar.r();
                        p.s0();
                        p.b0.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        cyf cyfVar;
        if (this.j0 != null && this.k0) {
            String str = this.c0.url;
            if (fyf.m(str)) {
                cyfVar = (cyf) fyf.a.get(str);
            } else {
                cyfVar = null;
            }
            if (cyfVar == null || !cyfVar.k) {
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
        od2 od2Var = this.a.E;
        if (od2Var != null && od2Var.rb != null) {
            try {
                od2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            od2Var.rb.z(od2Var, od2Var.k1, od2Var.l1);
        }
    }

    @Override
    public final void d() {
        uyf d;
        bzf bzfVar;
        lyf lyfVar = this.d0;
        if (lyfVar == null) {
            d = null;
        } else {
            d = lyfVar.d();
        }
        if (d == null) {
            bzfVar = null;
        } else {
            bzfVar = d.g;
        }
        if (bzfVar != this.r0) {
            this.r0 = bzfVar;
            if (bzfVar == null) {
                this.s0 = null;
            } else {
                ArrayList arrayList = bzfVar.a;
                this.s0 = new mhe[arrayList.size()];
                int i = 0;
                while (true) {
                    mhe[] mheVarArr = this.s0;
                    if (i >= mheVarArr.length) {
                        break;
                    }
                    mheVarArr[i] = new bn9(this, (zyf) arrayList.get(i));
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
        vm9 vm9Var = this.n0;
        nm.r(vm9Var);
        if (!this.m0) {
            if (!this.d0.e()) {
                nm.i3(vm9Var, 1500L);
                return;
            }
            this.m0 = true;
            this.l0 = SystemClock.uptimeMillis();
            if (l0() != this.o0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.l0 < 1500) {
            nm.i3(vm9Var, 200L);
        } else if (l0() != this.o0) {
            r0("on screen", true);
        }
    }

    public final boolean j0() {
        cyf cyfVar;
        boolean z;
        String str = this.c0.url;
        lyf lyfVar = this.d0;
        ConcurrentHashMap concurrentHashMap = fyf.a;
        if (lyfVar != null && lyfVar.h > 0) {
            return lyfVar.k;
        }
        dyf dyfVar = null;
        if (fyf.m(str)) {
            cyfVar = (cyf) fyf.a.get(str);
        } else {
            cyfVar = null;
        }
        if (cyfVar != null) {
            dyfVar = (dyf) fyf.b.get(cyfVar.a());
        }
        if (dyfVar != null) {
            synchronized (dyfVar) {
                if (!dyfVar.a.isEmpty() && ((int[]) dyfVar.a.get(0)).length > 2) {
                    if (((int[]) dyfVar.a.get(0))[2] != 0) {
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
        return fyf.c(this.c0.url, this.d0, v0());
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
        if (!y21.a) {
            return;
        }
        long j2 = -1;
        if (this.k0) {
            j = SystemClock.uptimeMillis() - this.l0;
        } else {
            j = -1;
        }
        qyf qyfVar = this.j0;
        if (qyfVar != null && qyfVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - qyfVar.s;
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
            str5 = vs8.n(j, ", running ", " ms");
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
            str9 = vs8.n(j2, ", touched ", " ms ago");
        }
        g59.r(str9, sb);
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            lyf lyfVar = this.d0;
            if ((lyfVar == null || lyfVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = fyf.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        ft9 ft9Var = this.a;
        ft9Var.P();
        xa7 xa7Var = ft9Var.b;
        if (xa7Var != null) {
            xa7Var.M1 = true;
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
        this.q0 = fyf.j(this.c0.url, this.d0, v0());
        ft9 ft9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            ft9Var.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        xa7 xa7Var = ft9Var.b;
        if (xa7Var != null) {
            xa7Var.M1 = true;
        }
        od2 od2Var = ft9Var.E;
        hd2 hd2Var = ft9Var.F;
        View view = this.b0;
        if (view != null && od2Var != null && hd2Var != null) {
            if (z2 && !j0() && (od2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) od2Var.getParent();
                if (od2Var.getBottom() > view2.getPaddingTop() && od2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                hd2Var.y1(od2Var, z3, z3);
            } else {
                hd2Var.f2(od2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        wie wieVar;
        xa7 xa7Var;
        boolean z = true;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        ft9 ft9Var = this.a;
        od2 od2Var = ft9Var.E;
        if (od2Var != null) {
            wieVar = od2Var.getResourcesProvider();
        } else {
            wieVar = null;
        }
        this.f0 = wyf.e(wieVar, ft9Var.D());
        this.d0.k(wyf.a(wieVar, ft9Var.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        cyf cyfVar = (cyf) fyf.a.get(this.c0.url);
        if (cyfVar != null) {
            cyfVar.w = this;
        }
        fyf.u(this.d0);
        if (!this.t0 || (xa7Var = ft9Var.b) == null || !xa7Var.M1) {
            z = false;
        }
        this.t0 = false;
        if (!z && l0() == this.o0) {
            return;
        }
        nm.h3(new dc8(this, z, (byte) 6));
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
            lyf lyfVar = this.d0;
            if (lyfVar != null) {
                fyf.r(lyfVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

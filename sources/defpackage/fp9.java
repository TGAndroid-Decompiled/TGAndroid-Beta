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
public final class fp9 extends vm9 implements c4d {
    public static final AtomicInteger t0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed X;
    public y3d Y;
    public final boolean Z;
    public int a0;
    private final Path b0;
    public final float[] c0;
    public final int d0;
    public d4d e0;
    public boolean f0;
    public long g0;
    public boolean h0;
    public final j89 i0;
    public int j0;
    public int k0;
    public String l0;
    public p4d m0;
    public mpb[] n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public boolean r0;
    public float s0;

    public fp9(defpackage.zn9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp9.<init>(zn9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int i0() {
        int i;
        int i2 = rha.U0;
        if (i2 >= 15) {
            i = hm.L(2.0f);
        } else if (i2 >= 11) {
            i = hm.L(1.0f);
        } else {
            i = 0;
        }
        return (hm.L(9.0f) + i) - hm.L(2.0f);
    }

    public static float k0(int i) {
        return (float) Math.ceil((i / hm.p) - 0.01f);
    }

    public static int s0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int L = hm.L(6.0f) + i;
        if (rha.U0 < 10) {
            f = 4.0f;
        }
        int L2 = L + (hm.L(f) << 1);
        if (z) {
            i2 = hm.L(20.0f);
        } else {
            i2 = 0;
        }
        return hm.L(4.0f) + L2 + i2;
    }

    @Override
    public final int H() {
        Rect rect = this.b;
        return rect.top + this.j0 + rect.bottom;
    }

    @Override
    public final mpb[] K() {
        return this.n0;
    }

    @Override
    public final boolean P() {
        d4d d4dVar = this.e0;
        if (d4dVar != null && this.f0 && d4dVar.w && (d4dVar.L & 3) != 2) {
            if (d4dVar.z || d4dVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void S() {
        y3d y3dVar = this.Y;
        TL_iv.pageBlockEmbed pageblockembed = this.X;
        if (y3dVar == null) {
            y3dVar = r3d.h(pageblockembed.url);
            this.Y = y3dVar;
        }
        if (y3dVar == null) {
            return;
        }
        if (this.e0 == null) {
            this.e0 = new d4d(this, hm.p);
        }
        o3d o3dVar = (o3d) r3d.a.get(pageblockembed.url);
        if (o3dVar != null) {
            ArrayList arrayList = o3dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (r3d.p(arrayList) != this) {
                d4d d4dVar = this.e0;
                y3d y3dVar2 = this.Y;
                d4dVar.r();
                d4dVar.p = y3dVar2;
                if (y3dVar2 != null) {
                    z = true;
                }
                d4dVar.r = z;
                return;
            }
            fp9 fp9Var = o3dVar.y;
            o3dVar.y = this;
            if (fp9Var != null && fp9Var != this && fp9Var.f0 && fp9Var.e0 != null) {
                fp9Var.r0();
                d4d d4dVar2 = fp9Var.e0;
                y3d y3dVar3 = fp9Var.Y;
                d4dVar2.r();
                d4dVar2.p = y3dVar3;
                if (y3dVar3 != null) {
                    z = true;
                }
                d4dVar2.r = z;
                View view = fp9Var.W;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        q0();
    }

    @Override
    public final void U() {
        d4d d4dVar;
        if (this.e0 != null) {
            r0();
            this.e0.r();
            o3d o3dVar = (o3d) r3d.a.get(this.X.url);
            if (o3dVar != null) {
                ArrayList arrayList = o3dVar.x;
                arrayList.remove(this);
                if (o3dVar.y == this) {
                    fp9 p = r3d.p(arrayList);
                    o3dVar.y = p;
                    if (p != null && !p.f0 && p.W != null && (d4dVar = p.e0) != null && p.Y != null) {
                        d4dVar.r();
                        p.q0();
                        p.W.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void V(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp9.V(android.graphics.Canvas):void");
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        o3d o3dVar;
        if (this.e0 != null && this.f0) {
            String str = this.X.url;
            if (r3d.m(str)) {
                o3dVar = (o3d) r3d.a.get(str);
            } else {
                o3dVar = null;
            }
            if (o3dVar == null || !o3dVar.k) {
                motionEvent.offsetLocation(this.k0, 0.0f);
                try {
                    return this.e0.n(motionEvent);
                } finally {
                    motionEvent.offsetLocation(-this.k0, 0.0f);
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d() {
        bd2 bd2Var = this.a.E;
        if (bd2Var != null && bd2Var.fb != null) {
            try {
                bd2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            bd2Var.fb.u(bd2Var, bd2Var.h1, bd2Var.i1);
        }
    }

    @Override
    public final void f() {
        i4d d;
        p4d p4dVar;
        y3d y3dVar = this.Y;
        if (y3dVar == null) {
            d = null;
        } else {
            d = y3dVar.d();
        }
        if (d == null) {
            p4dVar = null;
        } else {
            p4dVar = d.g;
        }
        if (p4dVar != this.m0) {
            this.m0 = p4dVar;
            if (p4dVar == null) {
                this.n0 = null;
            } else {
                ArrayList arrayList = p4dVar.a;
                this.n0 = new mpb[arrayList.size()];
                int i = 0;
                while (true) {
                    mpb[] mpbVarArr = this.n0;
                    if (i >= mpbVarArr.length) {
                        break;
                    }
                    mpbVarArr[i] = new sh9(this, (n4d) arrayList.get(i));
                    i++;
                }
            }
            this.a.P();
        }
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    public final boolean h0() {
        o3d o3dVar;
        boolean z;
        String str = this.X.url;
        y3d y3dVar = this.Y;
        ConcurrentHashMap concurrentHashMap = r3d.a;
        if (y3dVar != null && y3dVar.h > 0) {
            return y3dVar.k;
        }
        p3d p3dVar = null;
        if (r3d.m(str)) {
            o3dVar = (o3d) r3d.a.get(str);
        } else {
            o3dVar = null;
        }
        if (o3dVar != null) {
            p3dVar = (p3d) r3d.b.get(o3dVar.a());
        }
        if (p3dVar != null) {
            synchronized (p3dVar) {
                if (!p3dVar.a.isEmpty() && ((int[]) p3dVar.a.get(0)).length > 2) {
                    if (((int[]) p3dVar.a.get(0))[2] != 0) {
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
    public final void i() {
        j89 j89Var = this.i0;
        hm.r(j89Var);
        if (!this.h0) {
            if (!this.Y.e()) {
                hm.d3(j89Var, 1500L);
                return;
            }
            this.h0 = true;
            this.g0 = SystemClock.uptimeMillis();
            if (j0() != this.j0) {
                p0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.g0 < 1500) {
            hm.d3(j89Var, 200L);
        } else if (j0() != this.j0) {
            p0("on screen", true);
        }
    }

    public final int j0() {
        return r3d.c(this.X.url, this.Y, t0());
    }

    public final float l0() {
        return this.b.top + this.s0;
    }

    public final float m0() {
        return t0() + (this.b.left - this.k0);
    }

    public final void n0(int i, String str, String str2, boolean z) {
        long j;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (!f21.a) {
            return;
        }
        long j2 = -1;
        if (this.f0) {
            j = SystemClock.uptimeMillis() - this.g0;
        } else {
            j = -1;
        }
        d4d d4dVar = this.e0;
        if (d4dVar != null && d4dVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - d4dVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.X.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / hm.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.j0 / hm.p));
        sb.append(" (");
        sb.append(this.l0);
        sb.append("), width ");
        sb.append(Math.round(t0() / hm.p));
        String str9 = "";
        if (!z) {
            str3 = "";
        } else {
            str3 = ", animated";
        }
        sb.append(str3);
        if (this.W != null) {
            str4 = ", on screen";
        } else {
            str4 = ", off screen";
        }
        sb.append(str4);
        if (j >= 0) {
            str5 = um8.n(j, ", running ", " ms");
        } else {
            str5 = ", not running";
        }
        sb.append(str5);
        if (this.Y != null) {
            StringBuilder sb2 = new StringBuilder(", session ");
            sb2.append(this.Y.p);
            if (this.Y.f == null) {
                str7 = "";
            } else {
                str7 = " (snapshot)";
            }
            sb2.append(str7);
            z zVar = this.Y.e;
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
            str9 = um8.n(j2, ", touched ", " ms ago");
        }
        mk9.s(str9, sb);
    }

    public final void o0(String str) {
        if (this.W != null) {
            y3d y3dVar = this.Y;
            if ((y3dVar == null || y3dVar.h <= 0) && j0() != this.j0) {
                p0("on screen: ".concat(str), false);
                return;
            }
            return;
        }
        int j0 = j0();
        int i = this.j0;
        if (j0 == i) {
            return;
        }
        String str2 = this.l0;
        this.j0 = j0;
        this.l0 = r3d.j(this.X.url, this.Y, t0());
        n0(i, "away: ".concat(str), str2, false);
        zn9 zn9Var = this.a;
        zn9Var.P();
        s67 s67Var = zn9Var.b;
        if (s67Var != null) {
            s67Var.M1 = true;
        }
        this.o0 = true;
    }

    public final void p0(String str, boolean z) {
        boolean z2;
        int j0 = j0();
        int i = this.j0;
        boolean z3 = false;
        if (j0 != i) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str2 = this.l0;
        this.j0 = j0;
        this.l0 = r3d.j(this.X.url, this.Y, t0());
        zn9 zn9Var = this.a;
        if (z2) {
            n0(i, str, str2, z);
            zn9Var.P();
            if (z) {
                this.p0 = SystemClock.uptimeMillis();
                this.q0 = false;
            }
        }
        s67 s67Var = zn9Var.b;
        if (s67Var != null) {
            s67Var.M1 = true;
        }
        bd2 bd2Var = zn9Var.E;
        vc2 vc2Var = zn9Var.F;
        View view = this.W;
        if (view != null && bd2Var != null && vc2Var != null) {
            if (z2 && !h0() && (bd2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) bd2Var.getParent();
                if (bd2Var.getBottom() > view2.getPaddingTop() && bd2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                vc2Var.r1(bd2Var, z3, z3);
            } else {
                vc2Var.h2(bd2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void q0() {
        wqb wqbVar;
        s67 s67Var;
        boolean z = true;
        this.f0 = true;
        this.g0 = SystemClock.uptimeMillis();
        this.h0 = this.Y.e();
        this.Y.m(t0());
        zn9 zn9Var = this.a;
        bd2 bd2Var = zn9Var.E;
        if (bd2Var != null) {
            wqbVar = bd2Var.getResourcesProvider();
        } else {
            wqbVar = null;
        }
        this.a0 = k4d.e(wqbVar, zn9Var.D());
        this.Y.k(k4d.a(wqbVar, zn9Var.D()));
        this.e0.b(this.Y);
        this.e0.q(true);
        o3d o3dVar = (o3d) r3d.a.get(this.X.url);
        if (o3dVar != null) {
            o3dVar.w = this;
        }
        r3d.u(this.Y);
        if (!this.o0 || (s67Var = zn9Var.b) == null || !s67Var.M1) {
            z = false;
        }
        this.o0 = false;
        if (!z && j0() == this.j0) {
            return;
        }
        hm.c3(new z58((byte) 6, this, z));
    }

    public final void r0() {
        if (this.f0) {
            this.f0 = false;
            hm.r(this.i0);
            this.e0.q(false);
            this.e0.r();
            y3d y3dVar = this.Y;
            if (y3dVar != null) {
                r3d.r(y3dVar);
            }
        }
    }

    @Override
    public final void setCursor(String str) {
        View view = this.W;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            li0.k(view, str);
        }
    }

    public final int t0() {
        return this.c + (i0() << 1);
    }
}

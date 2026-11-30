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
public final class vo9 extends lm9 implements r3d {
    public static final AtomicInteger t0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed X;
    public n3d Y;
    public final boolean Z;
    public int a0;
    private final Path b0;
    public final float[] c0;
    public final int d0;
    public s3d e0;
    public boolean f0;
    public long g0;
    public boolean h0;
    public final d89 i0;
    public int j0;
    public int k0;
    public String l0;
    public e4d m0;
    public apb[] n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public boolean r0;
    public float s0;

    public vo9(defpackage.pn9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo9.<init>(pn9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int i0() {
        int i;
        int i2 = kha.U0;
        if (i2 >= 15) {
            i = gl.M(2.0f);
        } else if (i2 >= 11) {
            i = gl.M(1.0f);
        } else {
            i = 0;
        }
        return (gl.M(9.0f) + i) - gl.M(2.0f);
    }

    public static float k0(int i) {
        return (float) Math.ceil((i / gl.p) - 0.01f);
    }

    public static int s0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = gl.M(6.0f) + i;
        if (kha.U0 < 10) {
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
    public final int H() {
        Rect rect = this.b;
        return rect.top + this.j0 + rect.bottom;
    }

    @Override
    public final apb[] K() {
        return this.n0;
    }

    @Override
    public final boolean P() {
        s3d s3dVar = this.e0;
        if (s3dVar != null && this.f0 && s3dVar.w && (s3dVar.L & 3) != 2) {
            if (s3dVar.z || s3dVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void S() {
        n3d n3dVar = this.Y;
        TL_iv.pageBlockEmbed pageblockembed = this.X;
        if (n3dVar == null) {
            n3dVar = h3d.h(pageblockembed.url);
            this.Y = n3dVar;
        }
        if (n3dVar == null) {
            return;
        }
        if (this.e0 == null) {
            this.e0 = new s3d(this, gl.p);
        }
        e3d e3dVar = (e3d) h3d.a.get(pageblockembed.url);
        if (e3dVar != null) {
            ArrayList arrayList = e3dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (h3d.p(arrayList) != this) {
                s3d s3dVar = this.e0;
                n3d n3dVar2 = this.Y;
                s3dVar.r();
                s3dVar.p = n3dVar2;
                if (n3dVar2 != null) {
                    z = true;
                }
                s3dVar.r = z;
                return;
            }
            vo9 vo9Var = e3dVar.y;
            e3dVar.y = this;
            if (vo9Var != null && vo9Var != this && vo9Var.f0 && vo9Var.e0 != null) {
                vo9Var.r0();
                s3d s3dVar2 = vo9Var.e0;
                n3d n3dVar3 = vo9Var.Y;
                s3dVar2.r();
                s3dVar2.p = n3dVar3;
                if (n3dVar3 != null) {
                    z = true;
                }
                s3dVar2.r = z;
                View view = vo9Var.W;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        q0();
    }

    @Override
    public final void U() {
        s3d s3dVar;
        if (this.e0 != null) {
            r0();
            this.e0.r();
            e3d e3dVar = (e3d) h3d.a.get(this.X.url);
            if (e3dVar != null) {
                ArrayList arrayList = e3dVar.x;
                arrayList.remove(this);
                if (e3dVar.y == this) {
                    vo9 p = h3d.p(arrayList);
                    e3dVar.y = p;
                    if (p != null && !p.f0 && p.W != null && (s3dVar = p.e0) != null && p.Y != null) {
                        s3dVar.r();
                        p.q0();
                        p.W.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void V(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo9.V(android.graphics.Canvas):void");
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        e3d e3dVar;
        if (this.e0 != null && this.f0) {
            String str = this.X.url;
            if (h3d.m(str)) {
                e3dVar = (e3d) h3d.a.get(str);
            } else {
                e3dVar = null;
            }
            if (e3dVar == null || !e3dVar.k) {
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
        ec2 ec2Var = this.a.E;
        if (ec2Var != null && ec2Var.fb != null) {
            try {
                ec2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            ec2Var.fb.v(ec2Var, ec2Var.h1, ec2Var.i1);
        }
    }

    @Override
    public final void f() {
        x3d d;
        e4d e4dVar;
        n3d n3dVar = this.Y;
        if (n3dVar == null) {
            d = null;
        } else {
            d = n3dVar.d();
        }
        if (d == null) {
            e4dVar = null;
        } else {
            e4dVar = d.g;
        }
        if (e4dVar != this.m0) {
            this.m0 = e4dVar;
            if (e4dVar == null) {
                this.n0 = null;
            } else {
                ArrayList arrayList = e4dVar.a;
                this.n0 = new apb[arrayList.size()];
                int i = 0;
                while (true) {
                    apb[] apbVarArr = this.n0;
                    if (i >= apbVarArr.length) {
                        break;
                    }
                    apbVarArr[i] = new kh9(this, (c4d) arrayList.get(i));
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

    @Override
    public final void h() {
        d89 d89Var = this.i0;
        gl.r(d89Var);
        if (!this.h0) {
            if (!this.Y.e()) {
                gl.e3(d89Var, 1500L);
                return;
            }
            this.h0 = true;
            this.g0 = SystemClock.uptimeMillis();
            if (j0() != this.j0) {
                p0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.g0 < 1500) {
            gl.e3(d89Var, 200L);
        } else if (j0() != this.j0) {
            p0("on screen", true);
        }
    }

    public final boolean h0() {
        e3d e3dVar;
        boolean z;
        String str = this.X.url;
        n3d n3dVar = this.Y;
        ConcurrentHashMap concurrentHashMap = h3d.a;
        if (n3dVar != null && n3dVar.h > 0) {
            return n3dVar.k;
        }
        f3d f3dVar = null;
        if (h3d.m(str)) {
            e3dVar = (e3d) h3d.a.get(str);
        } else {
            e3dVar = null;
        }
        if (e3dVar != null) {
            f3dVar = (f3d) h3d.b.get(e3dVar.a());
        }
        if (f3dVar != null) {
            synchronized (f3dVar) {
                if (!f3dVar.a.isEmpty() && ((int[]) f3dVar.a.get(0)).length > 2) {
                    if (((int[]) f3dVar.a.get(0))[2] != 0) {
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

    public final int j0() {
        return h3d.c(this.X.url, this.Y, t0());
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
        if (!g11.a) {
            return;
        }
        long j2 = -1;
        if (this.f0) {
            j = SystemClock.uptimeMillis() - this.g0;
        } else {
            j = -1;
        }
        s3d s3dVar = this.e0;
        if (s3dVar != null && s3dVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - s3dVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.X.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / gl.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.j0 / gl.p));
        sb.append(" (");
        sb.append(this.l0);
        sb.append("), width ");
        sb.append(Math.round(t0() / gl.p));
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
            str5 = km8.n(j, ", running ", " ms");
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
            str9 = km8.n(j2, ", touched ", " ms ago");
        }
        ck9.s(str9, sb);
    }

    public final void o0(String str) {
        if (this.W != null) {
            n3d n3dVar = this.Y;
            if ((n3dVar == null || n3dVar.h <= 0) && j0() != this.j0) {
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
        this.l0 = h3d.j(this.X.url, this.Y, t0());
        n0(i, "away: ".concat(str), str2, false);
        pn9 pn9Var = this.a;
        pn9Var.P();
        y57 y57Var = pn9Var.b;
        if (y57Var != null) {
            y57Var.M1 = true;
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
        this.l0 = h3d.j(this.X.url, this.Y, t0());
        pn9 pn9Var = this.a;
        if (z2) {
            n0(i, str, str2, z);
            pn9Var.P();
            if (z) {
                this.p0 = SystemClock.uptimeMillis();
                this.q0 = false;
            }
        }
        y57 y57Var = pn9Var.b;
        if (y57Var != null) {
            y57Var.M1 = true;
        }
        ec2 ec2Var = pn9Var.E;
        yb2 yb2Var = pn9Var.F;
        View view = this.W;
        if (view != null && ec2Var != null && yb2Var != null) {
            if (z2 && !h0() && (ec2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) ec2Var.getParent();
                if (ec2Var.getBottom() > view2.getPaddingTop() && ec2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                yb2Var.r1(ec2Var, z3, z3);
            } else {
                yb2Var.h2(ec2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void q0() {
        kqb kqbVar;
        y57 y57Var;
        boolean z = true;
        this.f0 = true;
        this.g0 = SystemClock.uptimeMillis();
        this.h0 = this.Y.e();
        this.Y.m(t0());
        pn9 pn9Var = this.a;
        ec2 ec2Var = pn9Var.E;
        if (ec2Var != null) {
            kqbVar = ec2Var.getResourcesProvider();
        } else {
            kqbVar = null;
        }
        this.a0 = z3d.e(kqbVar, pn9Var.D());
        this.Y.k(z3d.a(kqbVar, pn9Var.D()));
        this.e0.b(this.Y);
        this.e0.q(true);
        e3d e3dVar = (e3d) h3d.a.get(this.X.url);
        if (e3dVar != null) {
            e3dVar.w = this;
        }
        h3d.u(this.Y);
        if (!this.o0 || (y57Var = pn9Var.b) == null || !y57Var.M1) {
            z = false;
        }
        this.o0 = false;
        if (!z && j0() == this.j0) {
            return;
        }
        gl.d3(new q58((byte) 6, this, z));
    }

    public final void r0() {
        if (this.f0) {
            this.f0 = false;
            gl.r(this.i0);
            this.e0.q(false);
            this.e0.r();
            n3d n3dVar = this.Y;
            if (n3dVar != null) {
                h3d.r(n3dVar);
            }
        }
    }

    @Override
    public final void setCursor(String str) {
        View view = this.W;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            lh0.k(view, str);
        }
    }

    public final int t0() {
        return this.c + (i0() << 1);
    }
}

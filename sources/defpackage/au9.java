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
public final class au9 extends qr9 implements u9d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public q9d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public v9d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final b59 k0;
    public int l0;
    public int m0;
    public String n0;
    public gad o0;
    public vub[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    public au9(defpackage.us9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au9.<init>(us9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = uma.T0;
        if (i2 >= 15) {
            i = am.M(2.0f);
        } else if (i2 >= 11) {
            i = am.M(1.0f);
        } else {
            i = 0;
        }
        return (am.M(9.0f) + i) - am.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / am.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        int i2;
        float f = 6.0f;
        int M = am.M(6.0f) + i;
        if (uma.T0 < 10) {
            f = 4.0f;
        }
        int M2 = M + (am.M(f) << 1);
        if (z) {
            i2 = am.M(20.0f);
        } else {
            i2 = 0;
        }
        return am.M(4.0f) + M2 + i2;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override
    public final vub[] M() {
        return this.p0;
    }

    @Override
    public final boolean R() {
        v9d v9dVar = this.g0;
        if (v9dVar != null && this.h0 && v9dVar.w && (v9dVar.L & 3) != 2) {
            if (v9dVar.z || v9dVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        q9d q9dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (q9dVar == null) {
            q9dVar = j9d.h(pageblockembed.url);
            this.a0 = q9dVar;
        }
        if (q9dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new v9d(this, am.p);
        }
        g9d g9dVar = (g9d) j9d.a.get(pageblockembed.url);
        if (g9dVar != null) {
            ArrayList arrayList = g9dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (j9d.p(arrayList) != this) {
                v9d v9dVar = this.g0;
                q9d q9dVar2 = this.a0;
                v9dVar.r();
                v9dVar.p = q9dVar2;
                if (q9dVar2 != null) {
                    z = true;
                }
                v9dVar.r = z;
                return;
            }
            au9 au9Var = g9dVar.y;
            g9dVar.y = this;
            if (au9Var != null && au9Var != this && au9Var.h0 && au9Var.g0 != null) {
                au9Var.t0();
                v9d v9dVar2 = au9Var.g0;
                q9d q9dVar3 = au9Var.a0;
                v9dVar2.r();
                v9dVar2.p = q9dVar3;
                if (q9dVar3 != null) {
                    z = true;
                }
                v9dVar2.r = z;
                View view = au9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        v9d v9dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            g9d g9dVar = (g9d) j9d.a.get(this.Z.url);
            if (g9dVar != null) {
                ArrayList arrayList = g9dVar.x;
                arrayList.remove(this);
                if (g9dVar.y == this) {
                    au9 p = j9d.p(arrayList);
                    g9dVar.y = p;
                    if (p != null && !p.h0 && p.Y != null && (v9dVar = p.g0) != null && p.a0 != null) {
                        v9dVar.r();
                        p.s0();
                        p.Y.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        g9d g9dVar;
        if (this.g0 != null && this.h0) {
            String str = this.Z.url;
            if (j9d.m(str)) {
                g9dVar = (g9d) j9d.a.get(str);
            } else {
                g9dVar = null;
            }
            if (g9dVar == null || !g9dVar.k) {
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
        td2 td2Var = this.a.E;
        if (td2Var != null && td2Var.hb != null) {
            try {
                td2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            td2Var.hb.u(td2Var, td2Var.g1, td2Var.h1);
        }
    }

    @Override
    public final void i() {
        z9d d;
        gad gadVar;
        q9d q9dVar = this.a0;
        if (q9dVar == null) {
            d = null;
        } else {
            d = q9dVar.d();
        }
        if (d == null) {
            gadVar = null;
        } else {
            gadVar = d.g;
        }
        if (gadVar != this.o0) {
            this.o0 = gadVar;
            if (gadVar == null) {
                this.p0 = null;
            } else {
                ArrayList arrayList = gadVar.a;
                this.p0 = new vub[arrayList.size()];
                int i = 0;
                while (true) {
                    vub[] vubVarArr = this.p0;
                    if (i >= vubVarArr.length) {
                        break;
                    }
                    vubVarArr[i] = new nm9(this, (ead) arrayList.get(i));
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
        b59 b59Var = this.k0;
        am.r(b59Var);
        if (!this.j0) {
            if (!this.a0.e()) {
                am.g3(b59Var, 1500L);
                return;
            }
            this.j0 = true;
            this.i0 = SystemClock.uptimeMillis();
            if (l0() != this.l0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.i0 < 1500) {
            am.g3(b59Var, 200L);
        } else if (l0() != this.l0) {
            r0("on screen", true);
        }
    }

    public final boolean j0() {
        g9d g9dVar;
        boolean z;
        String str = this.Z.url;
        q9d q9dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = j9d.a;
        if (q9dVar != null && q9dVar.h > 0) {
            return q9dVar.k;
        }
        h9d h9dVar = null;
        if (j9d.m(str)) {
            g9dVar = (g9d) j9d.a.get(str);
        } else {
            g9dVar = null;
        }
        if (g9dVar != null) {
            h9dVar = (h9d) j9d.b.get(g9dVar.a());
        }
        if (h9dVar != null) {
            synchronized (h9dVar) {
                if (!h9dVar.a.isEmpty() && ((int[]) h9dVar.a.get(0)).length > 2) {
                    if (((int[]) h9dVar.a.get(0))[2] != 0) {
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
        return j9d.c(this.Z.url, this.a0, v0());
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
        if (!o21.a) {
            return;
        }
        long j2 = -1;
        if (this.h0) {
            j = SystemClock.uptimeMillis() - this.i0;
        } else {
            j = -1;
        }
        v9d v9dVar = this.g0;
        if (v9dVar != null && v9dVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - v9dVar.s;
        }
        StringBuilder sb = new StringBuilder("widget height ");
        sb.append(this.Z.url.substring(10));
        sb.append(": ");
        sb.append(str);
        sb.append(", ");
        sb.append(Math.round(i / am.p));
        sb.append(" (");
        sb.append(str2);
        sb.append(") -> ");
        sb.append(Math.round(this.l0 / am.p));
        sb.append(" (");
        sb.append(this.n0);
        sb.append("), width ");
        sb.append(Math.round(v0() / am.p));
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
            str5 = zr8.n(j, ", running ", " ms");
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
            str9 = zr8.n(j2, ", touched ", " ms ago");
        }
        gp9.s(str9, sb);
    }

    public final void q0(String str) {
        if (this.Y != null) {
            q9d q9dVar = this.a0;
            if ((q9dVar == null || q9dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = j9d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        us9 us9Var = this.a;
        us9Var.P();
        ca7 ca7Var = us9Var.b;
        if (ca7Var != null) {
            ca7Var.M1 = true;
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
        this.n0 = j9d.j(this.Z.url, this.a0, v0());
        us9 us9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            us9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        ca7 ca7Var = us9Var.b;
        if (ca7Var != null) {
            ca7Var.M1 = true;
        }
        td2 td2Var = us9Var.E;
        nd2 nd2Var = us9Var.F;
        View view = this.Y;
        if (view != null && td2Var != null && nd2Var != null) {
            if (z2 && !j0() && (td2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) td2Var.getParent();
                if (td2Var.getBottom() > view2.getPaddingTop() && td2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                nd2Var.v1(td2Var, z3, z3);
            } else {
                nd2Var.h2(td2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        ewb ewbVar;
        ca7 ca7Var;
        boolean z = true;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        us9 us9Var = this.a;
        td2 td2Var = us9Var.E;
        if (td2Var != null) {
            ewbVar = td2Var.getResourcesProvider();
        } else {
            ewbVar = null;
        }
        this.c0 = bad.e(ewbVar, us9Var.D());
        this.a0.k(bad.a(ewbVar, us9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        g9d g9dVar = (g9d) j9d.a.get(this.Z.url);
        if (g9dVar != null) {
            g9dVar.w = this;
        }
        j9d.u(this.a0);
        if (!this.q0 || (ca7Var = us9Var.b) == null || !ca7Var.M1) {
            z = false;
        }
        this.q0 = false;
        if (!z && l0() == this.l0) {
            return;
        }
        am.f3(new cb8((byte) 6, this, z));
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
            am.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            q9d q9dVar = this.a0;
            if (q9dVar != null) {
                j9d.r(q9dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

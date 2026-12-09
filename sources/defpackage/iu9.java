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
public final class iu9 extends xr9 implements cad {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public y9d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public dad g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final o39 k0;
    public int l0;
    public int m0;
    public String n0;
    public oad o0;
    public zub[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    public iu9(defpackage.bt9 r4, android.graphics.Rect r5, int r6, org.telegram.tgnet.tl.TL_iv.pageBlockEmbed r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu9.<init>(bt9, android.graphics.Rect, int, org.telegram.tgnet.tl.TL_iv$pageBlockEmbed, boolean):void");
    }

    public static int k0() {
        int i;
        int i2 = bna.T0;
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
        if (bna.T0 < 10) {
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
    public final zub[] M() {
        return this.p0;
    }

    @Override
    public final boolean R() {
        dad dadVar = this.g0;
        if (dadVar != null && this.h0 && dadVar.w && (dadVar.L & 3) != 2) {
            if (dadVar.z || dadVar.o()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        y9d y9dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (y9dVar == null) {
            y9dVar = s9d.h(pageblockembed.url);
            this.a0 = y9dVar;
        }
        if (y9dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new dad(this, bm.p);
        }
        p9d p9dVar = (p9d) s9d.a.get(pageblockembed.url);
        if (p9dVar != null) {
            ArrayList arrayList = p9dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            boolean z = false;
            if (s9d.p(arrayList) != this) {
                dad dadVar = this.g0;
                y9d y9dVar2 = this.a0;
                dadVar.r();
                dadVar.p = y9dVar2;
                if (y9dVar2 != null) {
                    z = true;
                }
                dadVar.r = z;
                return;
            }
            iu9 iu9Var = p9dVar.y;
            p9dVar.y = this;
            if (iu9Var != null && iu9Var != this && iu9Var.h0 && iu9Var.g0 != null) {
                iu9Var.t0();
                dad dadVar2 = iu9Var.g0;
                y9d y9dVar3 = iu9Var.a0;
                dadVar2.r();
                dadVar2.p = y9dVar3;
                if (y9dVar3 != null) {
                    z = true;
                }
                dadVar2.r = z;
                View view = iu9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override
    public final void W() {
        dad dadVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            p9d p9dVar = (p9d) s9d.a.get(this.Z.url);
            if (p9dVar != null) {
                ArrayList arrayList = p9dVar.x;
                arrayList.remove(this);
                if (p9dVar.y == this) {
                    iu9 p = s9d.p(arrayList);
                    p9dVar.y = p;
                    if (p != null && !p.h0 && p.Y != null && (dadVar = p.g0) != null && p.a0 != null) {
                        dadVar.r();
                        p.s0();
                        p.Y.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void X(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        p9d p9dVar;
        if (this.g0 != null && this.h0) {
            String str = this.Z.url;
            if (s9d.m(str)) {
                p9dVar = (p9d) s9d.a.get(str);
            } else {
                p9dVar = null;
            }
            if (p9dVar == null || !p9dVar.k) {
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
        vd2 vd2Var = this.a.E;
        if (vd2Var != null && vd2Var.hb != null) {
            try {
                vd2Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            vd2Var.hb.u(vd2Var, vd2Var.g1, vd2Var.h1);
        }
    }

    @Override
    public final void i() {
        had d;
        oad oadVar;
        y9d y9dVar = this.a0;
        if (y9dVar == null) {
            d = null;
        } else {
            d = y9dVar.d();
        }
        if (d == null) {
            oadVar = null;
        } else {
            oadVar = d.g;
        }
        if (oadVar != this.o0) {
            this.o0 = oadVar;
            if (oadVar == null) {
                this.p0 = null;
            } else {
                ArrayList arrayList = oadVar.a;
                this.p0 = new zub[arrayList.size()];
                int i = 0;
                while (true) {
                    zub[] zubVarArr = this.p0;
                    if (i >= zubVarArr.length) {
                        break;
                    }
                    zubVarArr[i] = new wm9(this, (mad) arrayList.get(i));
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
        o39 o39Var = this.k0;
        bm.r(o39Var);
        if (!this.j0) {
            if (!this.a0.e()) {
                bm.g3(o39Var, 1500L);
                return;
            }
            this.j0 = true;
            this.i0 = SystemClock.uptimeMillis();
            if (l0() != this.l0) {
                r0("on screen, loaded", true);
            }
        } else if (SystemClock.uptimeMillis() - this.i0 < 1500) {
            bm.g3(o39Var, 200L);
        } else if (l0() != this.l0) {
            r0("on screen", true);
        }
    }

    public final boolean j0() {
        p9d p9dVar;
        boolean z;
        String str = this.Z.url;
        y9d y9dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = s9d.a;
        if (y9dVar != null && y9dVar.h > 0) {
            return y9dVar.k;
        }
        q9d q9dVar = null;
        if (s9d.m(str)) {
            p9dVar = (p9d) s9d.a.get(str);
        } else {
            p9dVar = null;
        }
        if (p9dVar != null) {
            q9dVar = (q9d) s9d.b.get(p9dVar.a());
        }
        if (q9dVar != null) {
            synchronized (q9dVar) {
                if (!q9dVar.a.isEmpty() && ((int[]) q9dVar.a.get(0)).length > 2) {
                    if (((int[]) q9dVar.a.get(0))[2] != 0) {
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
        return s9d.c(this.Z.url, this.a0, v0());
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
        dad dadVar = this.g0;
        if (dadVar != null && dadVar.s != 0) {
            j2 = SystemClock.uptimeMillis() - dadVar.s;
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
            str5 = js8.n(j, ", running ", " ms");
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
            str9 = js8.n(j2, ", touched ", " ms ago");
        }
        op9.s(str9, sb);
    }

    public final void q0(String str) {
        if (this.Y != null) {
            y9d y9dVar = this.a0;
            if ((y9dVar == null || y9dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = s9d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        bt9 bt9Var = this.a;
        bt9Var.P();
        pa7 pa7Var = bt9Var.b;
        if (pa7Var != null) {
            pa7Var.M1 = true;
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
        this.n0 = s9d.j(this.Z.url, this.a0, v0());
        bt9 bt9Var = this.a;
        if (z2) {
            p0(i, str, str2, z);
            bt9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        pa7 pa7Var = bt9Var.b;
        if (pa7Var != null) {
            pa7Var.M1 = true;
        }
        vd2 vd2Var = bt9Var.E;
        pd2 pd2Var = bt9Var.F;
        View view = this.Y;
        if (view != null && vd2Var != null && pd2Var != null) {
            if (z2 && !j0() && (vd2Var.getParent() instanceof RecyclerView)) {
                View view2 = (View) vd2Var.getParent();
                if (vd2Var.getBottom() > view2.getPaddingTop() && vd2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                    z3 = true;
                }
            }
            if (z) {
                pd2Var.u1(vd2Var, z3, z3);
            } else {
                pd2Var.i2(vd2Var, z3, z3);
            }
        } else if (view != null) {
            view.requestLayout();
        }
    }

    public final void s0() {
        iwb iwbVar;
        pa7 pa7Var;
        boolean z = true;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        bt9 bt9Var = this.a;
        vd2 vd2Var = bt9Var.E;
        if (vd2Var != null) {
            iwbVar = vd2Var.getResourcesProvider();
        } else {
            iwbVar = null;
        }
        this.c0 = jad.e(iwbVar, bt9Var.D());
        this.a0.k(jad.a(iwbVar, bt9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        p9d p9dVar = (p9d) s9d.a.get(this.Z.url);
        if (p9dVar != null) {
            p9dVar.w = this;
        }
        s9d.u(this.a0);
        if (!this.q0 || (pa7Var = bt9Var.b) == null || !pa7Var.M1) {
            z = false;
        }
        this.q0 = false;
        if (!z && l0() == this.l0) {
            return;
        }
        bm.f3(new lb8((byte) 6, this, z));
    }

    @Override
    public final void setCursor(String str) {
        View view = this.Y;
        if (view != null && Build.VERSION.SDK_INT >= 24) {
            ti0.l(view, str);
        }
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            bm.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            y9d y9dVar = this.a0;
            if (y9dVar != null) {
                s9d.r(y9dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}

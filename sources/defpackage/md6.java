package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoSink;
public final class md6 implements sj8 {
    public static md6 H;
    public vj8 a;
    public id6 b;
    public efb c;
    public ld6 d;
    public tj8 e;
    public od6 f;
    public jd6 h;
    public VideoSink n;
    public pv9 r;
    public boolean s;
    public final kd6 w = new kd6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(id6 id6Var) {
        vj8 vj8Var;
        md6 md6Var = H;
        if (id6Var != null && md6Var != null && md6Var.b == id6Var && (vj8Var = md6Var.a) != null && vj8Var.f() && md6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B(boolean z, float f, d3a d3aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        int i;
        id6 id6Var = this.b;
        if (id6Var != null) {
            i = id6Var.e;
        } else {
            i = zhf.w0;
        }
        return new jd6(launchActivity, i);
    }

    @Override
    public final void K(View view) {
        if (view == this.h) {
            ld6 ld6Var = this.d;
            if (ld6Var != null) {
                ld6Var.a = null;
            }
            this.h = null;
        }
        jd6 jd6Var = (jd6) view;
        due dueVar = jd6Var.c;
        if (dueVar != null) {
            dueVar.e();
        }
        jd6Var.y = false;
        jd6Var.f(false, false);
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final void N(View view) {
        jd6 jd6Var;
        id6 id6Var = this.b;
        if (id6Var != null && view == (jd6Var = this.h)) {
            if (id6Var instanceof ou9) {
                this.r = ((ou9) id6Var).X;
                this.s = true;
                jd6Var.a(id6Var);
            } else {
                iu9 iu9Var = (iu9) id6Var;
                this.n = iu9Var.e0;
                d().a = this.h.getSink();
                iu9Var.L(d());
            }
            this.b.F(1.0f);
            c(true);
        }
    }

    @Override
    public final View O() {
        return null;
    }

    @Override
    public final boolean P() {
        id6 id6Var;
        efb efbVar = this.c;
        if (efbVar != null && !efbVar.K0 && (id6Var = this.b) != null && efbVar.E0 == id6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void R(wj8 wj8Var) {
        id6 id6Var = this.b;
        if (id6Var == null) {
            return;
        }
        if (id6Var instanceof ou9) {
            ou9 ou9Var = (ou9) id6Var;
            this.r = ou9Var.X;
            this.s = true;
            od6 od6Var = new od6(wj8Var);
            this.f = od6Var;
            ou9Var.L(od6Var);
            return;
        }
        iu9 iu9Var = (iu9) id6Var;
        this.e = new tj8(wj8Var);
        d().a = this.e;
        this.n = iu9Var.e0;
        iu9Var.L(d());
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final int X() {
        due dueVar;
        int i;
        jd6 jd6Var;
        id6 id6Var = this.b;
        if (id6Var instanceof ou9) {
            int i2 = ((ou9) id6Var).Z;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        ld6 ld6Var = this.d;
        if (ld6Var != null && ld6Var.b > 0) {
            return this.d.b;
        }
        efb efbVar = this.c;
        if (efbVar != null && (jd6Var = efbVar.H0) != null) {
            dueVar = jd6Var.c;
        } else {
            dueVar = null;
        }
        if (dueVar != null && (i = dueVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean Z() {
        id6 id6Var = this.b;
        if (id6Var != null && !id6Var.w) {
            return true;
        }
        return false;
    }

    public final void b(id6 id6Var) {
        id6 id6Var2 = this.b;
        if (id6Var2 != id6Var) {
            if (id6Var2 instanceof ou9) {
                ((ou9) id6Var2).b0 = null;
            }
            this.b = id6Var;
            if (id6Var instanceof ou9) {
                ((ou9) id6Var).b0 = new kd6(this, (byte) 0);
            }
        }
    }

    public final void c(boolean z) {
        teb tebVar;
        int i;
        efb efbVar = this.c;
        if (efbVar != null && (tebVar = efbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            tebVar.setVisibility(i);
        }
    }

    @Override
    public final boolean c0() {
        return true;
    }

    public final ld6 d() {
        ld6 ld6Var = this.d;
        if (ld6Var == null) {
            ld6 ld6Var2 = new ld6(this);
            this.d = ld6Var2;
            return ld6Var2;
        }
        return ld6Var;
    }

    @Override
    public final nl8 d0() {
        return null;
    }

    @Override
    public final void e() {
        if (!this.y) {
            this.y = true;
            id6 id6Var = this.b;
            if (id6Var != null) {
                id6Var.F(0.0f);
            }
        }
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final void f0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        id6 id6Var = this.b;
        efb efbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        b(null);
        ld6 ld6Var = this.d;
        if (ld6Var != null) {
            ld6Var.a = null;
        }
        tj8 tj8Var = this.e;
        if (tj8Var != null) {
            tj8Var.a();
            this.e = null;
        }
        if (z && efbVar != null) {
            c(false);
            if ((id6Var instanceof iu9) && (videoSink = this.n) != null) {
                ((iu9) id6Var).L(videoSink);
            }
            if ((id6Var instanceof ou9) && this.s) {
                ((ou9) id6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            od6 od6Var = this.f;
            if (od6Var != null) {
                wj8 wj8Var = od6Var.a;
                SurfaceTexture surfaceTexture = wj8Var.a;
                wj8Var.a = null;
                this.f = null;
                od6Var.c(surfaceTexture);
            }
            this.c = null;
            efbVar.o(false);
            return;
        }
        this.c = null;
        if (id6Var != null && !id6Var.w && (efbVar == null || efbVar.E0 != id6Var)) {
            if (!id6Var.n && id6Var != id6.Q) {
                id6Var.h();
            } else {
                id6Var.d();
            }
        }
        od6 od6Var2 = this.f;
        if (od6Var2 != null) {
            wj8 wj8Var2 = od6Var2.a;
            SurfaceTexture surfaceTexture2 = wj8Var2.a;
            wj8Var2.a = null;
            this.f = null;
            od6Var2.c(surfaceTexture2);
        }
    }

    @Override
    public final boolean g() {
        return !this.y;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void i() {
        if (this.y) {
            this.y = false;
            id6 id6Var = this.b;
            if (id6Var != null) {
                id6Var.F(1.0f);
            }
        }
    }

    @Override
    public final void i0(View view) {
        this.h = (jd6) view;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void k0() {
        LaunchActivity launchActivity;
        id6 id6Var = this.b;
        if (id6Var != null) {
            int i = id6Var.e;
            if (!id6Var.w) {
                if (i != zhf.w0 && (launchActivity = LaunchActivity.N1) != null) {
                    launchActivity.P0(i);
                }
                e T = LaunchActivity.T();
                e0d t = gg7.w1(i).S1().t(id6Var.c, id6Var.b);
                if (t == null) {
                    t = id6Var.a;
                }
                if (T != null && t != null && T.getContext() != null) {
                    T.getOrCreateStoryViewer().E(i, T.getContext(), t, null);
                    return;
                }
                vj8 vj8Var = this.a;
                if (vj8Var != null) {
                    vj8Var.b();
                    return;
                }
                return;
            }
        }
        vj8 vj8Var2 = this.a;
        if (vj8Var2 != null) {
            vj8Var2.b();
        }
    }

    @Override
    public final void l(View view) {
        VideoSink videoSink;
        c(false);
        if (view == this.h) {
            ld6 ld6Var = this.d;
            if (ld6Var != null) {
                ld6Var.a = null;
            }
            id6 id6Var = this.b;
            if ((id6Var instanceof iu9) && (videoSink = this.n) != null) {
                ((iu9) id6Var).L(videoSink);
            }
            id6 id6Var2 = this.b;
            if ((id6Var2 instanceof ou9) && this.s) {
                ((ou9) id6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final int m() {
        return 0;
    }

    @Override
    public final int m0() {
        due dueVar;
        int i;
        jd6 jd6Var;
        id6 id6Var = this.b;
        if (id6Var instanceof ou9) {
            int i2 = ((ou9) id6Var).a0;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        ld6 ld6Var = this.d;
        if (ld6Var != null && ld6Var.c > 0) {
            return this.d.c;
        }
        efb efbVar = this.c;
        if (efbVar != null && (jd6Var = efbVar.H0) != null) {
            dueVar = jd6Var.c;
        } else {
            dueVar = null;
        }
        if (dueVar != null && (i = dueVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final ts9 p0() {
        return null;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            id6 id6Var = this.b;
            if ((id6Var instanceof ou9) && this.s) {
                ((ou9) id6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            od6 od6Var = this.f;
            this.f = null;
            if (od6Var != null) {
                od6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        tj8 tj8Var = this.e;
        this.e = null;
        ld6 ld6Var = this.d;
        if (ld6Var != null) {
            ld6Var.a = null;
        }
        id6 id6Var2 = this.b;
        if ((id6Var2 instanceof iu9) && (videoSink = this.n) != null) {
            ((iu9) id6Var2).L(videoSink);
        }
        this.n = null;
        if (tj8Var != null) {
            tj8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final float q0() {
        return 0.0f;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final boolean x() {
        return true;
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final void U() {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void f(long j) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override
    public final void t0(Canvas canvas, int i, int i2) {
    }
}

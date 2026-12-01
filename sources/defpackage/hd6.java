package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoSink;
public final class hd6 implements xi8 {
    public static hd6 E;
    public aj8 a;
    public dd6 b;
    public nhb c;
    public gd6 d;
    public yi8 e;
    public jd6 f;
    public ed6 h;
    public VideoSink n;
    public kw9 r;
    public boolean s;
    public final fd6 w = new fd6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(dd6 dd6Var) {
        aj8 aj8Var;
        hd6 hd6Var = E;
        if (dd6Var != null && hd6Var != null && hd6Var.b == dd6Var && (aj8Var = hd6Var.a) != null && aj8Var.f() && hd6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final boolean C(boolean z, float f, w3a w3aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        int i;
        dd6 dd6Var = this.b;
        if (dd6Var != null) {
            i = dd6Var.e;
        } else {
            i = bgc.t0;
        }
        return new ed6(launchActivity, i);
    }

    @Override
    public final void G(View view) {
        if (view == this.h) {
            gd6 gd6Var = this.d;
            if (gd6Var != null) {
                gd6Var.a = null;
            }
            this.h = null;
        }
        ed6 ed6Var = (ed6) view;
        esb esbVar = ed6Var.c;
        if (esbVar != null) {
            esbVar.e();
        }
        ed6Var.y = false;
        ed6Var.f(false, false);
    }

    @Override
    public final void K(View view) {
        ed6 ed6Var;
        dd6 dd6Var = this.b;
        if (dd6Var != null && view == (ed6Var = this.h)) {
            if (dd6Var instanceof dv9) {
                this.r = ((dv9) dd6Var).U;
                this.s = true;
                ed6Var.a(dd6Var);
            } else {
                wu9 wu9Var = (wu9) dd6Var;
                this.n = wu9Var.b0;
                f().a = this.h.getSink();
                wu9Var.L(f());
            }
            this.b.F(1.0f);
            e(true);
        }
    }

    @Override
    public final View L() {
        return null;
    }

    @Override
    public final boolean M() {
        dd6 dd6Var;
        nhb nhbVar = this.c;
        if (nhbVar != null && !nhbVar.H0 && (dd6Var = this.b) != null && nhbVar.B0 == dd6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void N(bj8 bj8Var) {
        dd6 dd6Var = this.b;
        if (dd6Var == null) {
            return;
        }
        if (dd6Var instanceof dv9) {
            dv9 dv9Var = (dv9) dd6Var;
            this.r = dv9Var.U;
            this.s = true;
            jd6 jd6Var = new jd6(bj8Var);
            this.f = jd6Var;
            dv9Var.L(jd6Var);
            return;
        }
        wu9 wu9Var = (wu9) dd6Var;
        this.e = new yi8(bj8Var);
        f().a = this.e;
        this.n = wu9Var.b0;
        wu9Var.L(f());
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final int R() {
        esb esbVar;
        int i;
        ed6 ed6Var;
        dd6 dd6Var = this.b;
        if (dd6Var instanceof dv9) {
            int i2 = ((dv9) dd6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        gd6 gd6Var = this.d;
        if (gd6Var != null && gd6Var.b > 0) {
            return this.d.b;
        }
        nhb nhbVar = this.c;
        if (nhbVar != null && (ed6Var = nhbVar.E0) != null) {
            esbVar = ed6Var.c;
        } else {
            esbVar = null;
        }
        if (esbVar != null && (i = esbVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean T() {
        dd6 dd6Var = this.b;
        if (dd6Var != null && !dd6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final rk8 Y() {
        return null;
    }

    @Override
    public final void b() {
        if (!this.y) {
            this.y = true;
            dd6 dd6Var = this.b;
            if (dd6Var != null) {
                dd6Var.F(0.0f);
            }
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    public final void c(dd6 dd6Var) {
        dd6 dd6Var2 = this.b;
        if (dd6Var2 != dd6Var) {
            if (dd6Var2 instanceof dv9) {
                ((dv9) dd6Var2).Y = null;
            }
            this.b = dd6Var;
            if (dd6Var instanceof dv9) {
                ((dv9) dd6Var).Y = new fd6(this, (byte) 0);
            }
        }
    }

    @Override
    public final void d0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        dd6 dd6Var = this.b;
        nhb nhbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        gd6 gd6Var = this.d;
        if (gd6Var != null) {
            gd6Var.a = null;
        }
        yi8 yi8Var = this.e;
        if (yi8Var != null) {
            yi8Var.a();
            this.e = null;
        }
        if (z && nhbVar != null) {
            e(false);
            if ((dd6Var instanceof wu9) && (videoSink = this.n) != null) {
                ((wu9) dd6Var).L(videoSink);
            }
            if ((dd6Var instanceof dv9) && this.s) {
                ((dv9) dd6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            jd6 jd6Var = this.f;
            if (jd6Var != null) {
                bj8 bj8Var = jd6Var.a;
                SurfaceTexture surfaceTexture = bj8Var.a;
                bj8Var.a = null;
                this.f = null;
                jd6Var.c(surfaceTexture);
            }
            this.c = null;
            nhbVar.o(false);
            return;
        }
        this.c = null;
        if (dd6Var != null && !dd6Var.w && (nhbVar == null || nhbVar.B0 != dd6Var)) {
            if (!dd6Var.n && dd6Var != dd6.N) {
                dd6Var.h();
            } else {
                dd6Var.d();
            }
        }
        jd6 jd6Var2 = this.f;
        if (jd6Var2 != null) {
            bj8 bj8Var2 = jd6Var2.a;
            SurfaceTexture surfaceTexture2 = bj8Var2.a;
            bj8Var2.a = null;
            this.f = null;
            jd6Var2.c(surfaceTexture2);
        }
    }

    public final void e(boolean z) {
        bhb bhbVar;
        int i;
        nhb nhbVar = this.c;
        if (nhbVar != null && (bhbVar = nhbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            bhbVar.setVisibility(i);
        }
    }

    public final gd6 f() {
        gd6 gd6Var = this.d;
        if (gd6Var == null) {
            gd6 gd6Var2 = new gd6(this);
            this.d = gd6Var2;
            return gd6Var2;
        }
        return gd6Var;
    }

    @Override
    public final boolean g() {
        return !this.y;
    }

    @Override
    public final void g0(View view) {
        this.h = (ed6) view;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void j() {
        if (this.y) {
            this.y = false;
            dd6 dd6Var = this.b;
            if (dd6Var != null) {
                dd6Var.F(1.0f);
            }
        }
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        VideoSink videoSink;
        e(false);
        if (view == this.h) {
            gd6 gd6Var = this.d;
            if (gd6Var != null) {
                gd6Var.a = null;
            }
            dd6 dd6Var = this.b;
            if ((dd6Var instanceof wu9) && (videoSink = this.n) != null) {
                ((wu9) dd6Var).L(videoSink);
            }
            dd6 dd6Var2 = this.b;
            if ((dd6Var2 instanceof dv9) && this.s) {
                ((dv9) dd6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void m0() {
        LaunchActivity launchActivity;
        dd6 dd6Var = this.b;
        if (dd6Var != null) {
            int i = dd6Var.e;
            if (!dd6Var.w) {
                if (i != bgc.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = fg7.s1(i).O1().t(dd6Var.c, dd6Var.b);
                if (t == null) {
                    t = dd6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                aj8 aj8Var = this.a;
                if (aj8Var != null) {
                    aj8Var.b();
                    return;
                }
                return;
            }
        }
        aj8 aj8Var2 = this.a;
        if (aj8Var2 != null) {
            aj8Var2.b();
        }
    }

    @Override
    public final int n0() {
        esb esbVar;
        int i;
        ed6 ed6Var;
        dd6 dd6Var = this.b;
        if (dd6Var instanceof dv9) {
            int i2 = ((dv9) dd6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        gd6 gd6Var = this.d;
        if (gd6Var != null && gd6Var.c > 0) {
            return this.d.c;
        }
        nhb nhbVar = this.c;
        if (nhbVar != null && (ed6Var = nhbVar.E0) != null) {
            esbVar = ed6Var.c;
        } else {
            esbVar = null;
        }
        if (esbVar != null && (i = esbVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final float o0() {
        return 0.0f;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            dd6 dd6Var = this.b;
            if ((dd6Var instanceof dv9) && this.s) {
                ((dv9) dd6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            jd6 jd6Var = this.f;
            this.f = null;
            if (jd6Var != null) {
                jd6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        yi8 yi8Var = this.e;
        this.e = null;
        gd6 gd6Var = this.d;
        if (gd6Var != null) {
            gd6Var.a = null;
        }
        dd6 dd6Var2 = this.b;
        if ((dd6Var2 instanceof wu9) && (videoSink = this.n) != null) {
            ((wu9) dd6Var2).L(videoSink);
        }
        this.n = null;
        if (yi8Var != null) {
            yi8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}

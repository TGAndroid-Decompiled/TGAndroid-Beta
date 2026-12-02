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
public final class be6 implements oj8 {
    public static be6 E;
    public sj8 a;
    public xd6 b;
    public hib c;
    public ae6 d;
    public pj8 e;
    public de6 f;
    public yd6 h;
    public VideoSink n;
    public ax9 r;
    public boolean s;
    public final zd6 w = new zd6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(xd6 xd6Var) {
        sj8 sj8Var;
        be6 be6Var = E;
        if (xd6Var != null && be6Var != null && be6Var.b == xd6Var && (sj8Var = be6Var.a) != null && sj8Var.f() && be6Var.a.c != 0) {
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
    public final boolean C(boolean z, float f, n4a n4aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View G(LaunchActivity launchActivity) {
        int i;
        xd6 xd6Var = this.b;
        if (xd6Var != null) {
            i = xd6Var.e;
        } else {
            i = ygc.t0;
        }
        return new yd6(launchActivity, i);
    }

    @Override
    public final void H(View view) {
        if (view == this.h) {
            ae6 ae6Var = this.d;
            if (ae6Var != null) {
                ae6Var.a = null;
            }
            this.h = null;
        }
        yd6 yd6Var = (yd6) view;
        zsb zsbVar = yd6Var.c;
        if (zsbVar != null) {
            zsbVar.e();
        }
        yd6Var.y = false;
        yd6Var.f(false, false);
    }

    @Override
    public final void L(View view) {
        yd6 yd6Var;
        xd6 xd6Var = this.b;
        if (xd6Var != null && view == (yd6Var = this.h)) {
            if (xd6Var instanceof uv9) {
                this.r = ((uv9) xd6Var).U;
                this.s = true;
                yd6Var.a(xd6Var);
            } else {
                nv9 nv9Var = (nv9) xd6Var;
                this.n = nv9Var.b0;
                f().a = this.h.getSink();
                nv9Var.L(f());
            }
            this.b.F(1.0f);
            e(true);
        }
    }

    @Override
    public final View M() {
        return null;
    }

    @Override
    public final boolean N() {
        xd6 xd6Var;
        hib hibVar = this.c;
        if (hibVar != null && !hibVar.H0 && (xd6Var = this.b) != null && hibVar.B0 == xd6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void O(tj8 tj8Var) {
        xd6 xd6Var = this.b;
        if (xd6Var == null) {
            return;
        }
        if (xd6Var instanceof uv9) {
            uv9 uv9Var = (uv9) xd6Var;
            this.r = uv9Var.U;
            this.s = true;
            de6 de6Var = new de6(tj8Var);
            this.f = de6Var;
            uv9Var.L(de6Var);
            return;
        }
        nv9 nv9Var = (nv9) xd6Var;
        this.e = new pj8(tj8Var);
        f().a = this.e;
        this.n = nv9Var.b0;
        nv9Var.L(f());
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final int S() {
        zsb zsbVar;
        int i;
        yd6 yd6Var;
        xd6 xd6Var = this.b;
        if (xd6Var instanceof uv9) {
            int i2 = ((uv9) xd6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        ae6 ae6Var = this.d;
        if (ae6Var != null && ae6Var.b > 0) {
            return this.d.b;
        }
        hib hibVar = this.c;
        if (hibVar != null && (yd6Var = hibVar.E0) != null) {
            zsbVar = yd6Var.c;
        } else {
            zsbVar = null;
        }
        if (zsbVar != null && (i = zsbVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean W() {
        xd6 xd6Var = this.b;
        if (xd6Var != null && !xd6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X() {
        return true;
    }

    @Override
    public final jl8 a0() {
        return null;
    }

    @Override
    public final void b() {
        if (!this.y) {
            this.y = true;
            xd6 xd6Var = this.b;
            if (xd6Var != null) {
                xd6Var.F(0.0f);
            }
        }
    }

    public final void c(xd6 xd6Var) {
        xd6 xd6Var2 = this.b;
        if (xd6Var2 != xd6Var) {
            if (xd6Var2 instanceof uv9) {
                ((uv9) xd6Var2).Y = null;
            }
            this.b = xd6Var;
            if (xd6Var instanceof uv9) {
                ((uv9) xd6Var).Y = new zd6(this, (byte) 0);
            }
        }
    }

    @Override
    public final boolean c0() {
        return false;
    }

    public final void e(boolean z) {
        vhb vhbVar;
        int i;
        hib hibVar = this.c;
        if (hibVar != null && (vhbVar = hibVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            vhbVar.setVisibility(i);
        }
    }

    @Override
    public final void e0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        xd6 xd6Var = this.b;
        hib hibVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        ae6 ae6Var = this.d;
        if (ae6Var != null) {
            ae6Var.a = null;
        }
        pj8 pj8Var = this.e;
        if (pj8Var != null) {
            pj8Var.a();
            this.e = null;
        }
        if (z && hibVar != null) {
            e(false);
            if ((xd6Var instanceof nv9) && (videoSink = this.n) != null) {
                ((nv9) xd6Var).L(videoSink);
            }
            if ((xd6Var instanceof uv9) && this.s) {
                ((uv9) xd6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            de6 de6Var = this.f;
            if (de6Var != null) {
                tj8 tj8Var = de6Var.a;
                SurfaceTexture surfaceTexture = tj8Var.a;
                tj8Var.a = null;
                this.f = null;
                de6Var.c(surfaceTexture);
            }
            this.c = null;
            hibVar.o(false);
            return;
        }
        this.c = null;
        if (xd6Var != null && !xd6Var.w && (hibVar == null || hibVar.B0 != xd6Var)) {
            if (!xd6Var.n && xd6Var != xd6.N) {
                xd6Var.h();
            } else {
                xd6Var.d();
            }
        }
        de6 de6Var2 = this.f;
        if (de6Var2 != null) {
            tj8 tj8Var2 = de6Var2.a;
            SurfaceTexture surfaceTexture2 = tj8Var2.a;
            tj8Var2.a = null;
            this.f = null;
            de6Var2.c(surfaceTexture2);
        }
    }

    public final ae6 f() {
        ae6 ae6Var = this.d;
        if (ae6Var == null) {
            ae6 ae6Var2 = new ae6(this);
            this.d = ae6Var2;
            return ae6Var2;
        }
        return ae6Var;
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
    public final void j() {
        if (this.y) {
            this.y = false;
            xd6 xd6Var = this.b;
            if (xd6Var != null) {
                xd6Var.F(1.0f);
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
            ae6 ae6Var = this.d;
            if (ae6Var != null) {
                ae6Var.a = null;
            }
            xd6 xd6Var = this.b;
            if ((xd6Var instanceof nv9) && (videoSink = this.n) != null) {
                ((nv9) xd6Var).L(videoSink);
            }
            xd6 xd6Var2 = this.b;
            if ((xd6Var2 instanceof uv9) && this.s) {
                ((uv9) xd6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void l0(View view) {
        this.h = (yd6) view;
    }

    @Override
    public final void n0() {
        LaunchActivity launchActivity;
        xd6 xd6Var = this.b;
        if (xd6Var != null) {
            int i = xd6Var.e;
            if (!xd6Var.w) {
                if (i != ygc.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = zg7.s1(i).O1().t(xd6Var.c, xd6Var.b);
                if (t == null) {
                    t = xd6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                sj8 sj8Var = this.a;
                if (sj8Var != null) {
                    sj8Var.b();
                    return;
                }
                return;
            }
        }
        sj8 sj8Var2 = this.a;
        if (sj8Var2 != null) {
            sj8Var2.b();
        }
    }

    @Override
    public final int o0() {
        zsb zsbVar;
        int i;
        yd6 yd6Var;
        xd6 xd6Var = this.b;
        if (xd6Var instanceof uv9) {
            int i2 = ((uv9) xd6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        ae6 ae6Var = this.d;
        if (ae6Var != null && ae6Var.c > 0) {
            return this.d.c;
        }
        hib hibVar = this.c;
        if (hibVar != null && (yd6Var = hibVar.E0) != null) {
            zsbVar = yd6Var.c;
        } else {
            zsbVar = null;
        }
        if (zsbVar != null && (i = zsbVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final float q0() {
        return 0.0f;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            xd6 xd6Var = this.b;
            if ((xd6Var instanceof uv9) && this.s) {
                ((uv9) xd6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            de6 de6Var = this.f;
            this.f = null;
            if (de6Var != null) {
                de6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        pj8 pj8Var = this.e;
        this.e = null;
        ae6 ae6Var = this.d;
        if (ae6Var != null) {
            ae6Var.a = null;
        }
        xd6 xd6Var2 = this.b;
        if ((xd6Var2 instanceof nv9) && (videoSink = this.n) != null) {
            ((nv9) xd6Var2).L(videoSink);
        }
        this.n = null;
        if (pj8Var != null) {
            pj8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void C0(int i) {
    }

    @Override
    public final void T(float f) {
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

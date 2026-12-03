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
public final class ce6 implements oj8 {
    public static ce6 E;
    public sj8 a;
    public yd6 b;
    public hib c;
    public be6 d;
    public pj8 e;
    public ee6 f;
    public zd6 h;
    public VideoSink n;
    public ax9 r;
    public boolean s;
    public final ae6 w = new ae6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(yd6 yd6Var) {
        sj8 sj8Var;
        ce6 ce6Var = E;
        if (yd6Var != null && ce6Var != null && ce6Var.b == yd6Var && (sj8Var = ce6Var.a) != null && sj8Var.f() && ce6Var.a.c != 0) {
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
        yd6 yd6Var = this.b;
        if (yd6Var != null) {
            i = yd6Var.e;
        } else {
            i = ygc.t0;
        }
        return new zd6(launchActivity, i);
    }

    @Override
    public final void H(View view) {
        if (view == this.h) {
            be6 be6Var = this.d;
            if (be6Var != null) {
                be6Var.a = null;
            }
            this.h = null;
        }
        zd6 zd6Var = (zd6) view;
        zsb zsbVar = zd6Var.c;
        if (zsbVar != null) {
            zsbVar.e();
        }
        zd6Var.y = false;
        zd6Var.f(false, false);
    }

    @Override
    public final void L(View view) {
        zd6 zd6Var;
        yd6 yd6Var = this.b;
        if (yd6Var != null && view == (zd6Var = this.h)) {
            if (yd6Var instanceof uv9) {
                this.r = ((uv9) yd6Var).U;
                this.s = true;
                zd6Var.a(yd6Var);
            } else {
                nv9 nv9Var = (nv9) yd6Var;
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
        yd6 yd6Var;
        hib hibVar = this.c;
        if (hibVar != null && !hibVar.H0 && (yd6Var = this.b) != null && hibVar.B0 == yd6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void O(tj8 tj8Var) {
        yd6 yd6Var = this.b;
        if (yd6Var == null) {
            return;
        }
        if (yd6Var instanceof uv9) {
            uv9 uv9Var = (uv9) yd6Var;
            this.r = uv9Var.U;
            this.s = true;
            ee6 ee6Var = new ee6(tj8Var);
            this.f = ee6Var;
            uv9Var.L(ee6Var);
            return;
        }
        nv9 nv9Var = (nv9) yd6Var;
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
        zd6 zd6Var;
        yd6 yd6Var = this.b;
        if (yd6Var instanceof uv9) {
            int i2 = ((uv9) yd6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        be6 be6Var = this.d;
        if (be6Var != null && be6Var.b > 0) {
            return this.d.b;
        }
        hib hibVar = this.c;
        if (hibVar != null && (zd6Var = hibVar.E0) != null) {
            zsbVar = zd6Var.c;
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
        yd6 yd6Var = this.b;
        if (yd6Var != null && !yd6Var.w) {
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
            yd6 yd6Var = this.b;
            if (yd6Var != null) {
                yd6Var.F(0.0f);
            }
        }
    }

    public final void c(yd6 yd6Var) {
        yd6 yd6Var2 = this.b;
        if (yd6Var2 != yd6Var) {
            if (yd6Var2 instanceof uv9) {
                ((uv9) yd6Var2).Y = null;
            }
            this.b = yd6Var;
            if (yd6Var instanceof uv9) {
                ((uv9) yd6Var).Y = new ae6(this, (byte) 0);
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
        yd6 yd6Var = this.b;
        hib hibVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        be6 be6Var = this.d;
        if (be6Var != null) {
            be6Var.a = null;
        }
        pj8 pj8Var = this.e;
        if (pj8Var != null) {
            pj8Var.a();
            this.e = null;
        }
        if (z && hibVar != null) {
            e(false);
            if ((yd6Var instanceof nv9) && (videoSink = this.n) != null) {
                ((nv9) yd6Var).L(videoSink);
            }
            if ((yd6Var instanceof uv9) && this.s) {
                ((uv9) yd6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            ee6 ee6Var = this.f;
            if (ee6Var != null) {
                tj8 tj8Var = ee6Var.a;
                SurfaceTexture surfaceTexture = tj8Var.a;
                tj8Var.a = null;
                this.f = null;
                ee6Var.c(surfaceTexture);
            }
            this.c = null;
            hibVar.o(false);
            return;
        }
        this.c = null;
        if (yd6Var != null && !yd6Var.w && (hibVar == null || hibVar.B0 != yd6Var)) {
            if (!yd6Var.n && yd6Var != yd6.N) {
                yd6Var.h();
            } else {
                yd6Var.d();
            }
        }
        ee6 ee6Var2 = this.f;
        if (ee6Var2 != null) {
            tj8 tj8Var2 = ee6Var2.a;
            SurfaceTexture surfaceTexture2 = tj8Var2.a;
            tj8Var2.a = null;
            this.f = null;
            ee6Var2.c(surfaceTexture2);
        }
    }

    public final be6 f() {
        be6 be6Var = this.d;
        if (be6Var == null) {
            be6 be6Var2 = new be6(this);
            this.d = be6Var2;
            return be6Var2;
        }
        return be6Var;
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
            yd6 yd6Var = this.b;
            if (yd6Var != null) {
                yd6Var.F(1.0f);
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
            be6 be6Var = this.d;
            if (be6Var != null) {
                be6Var.a = null;
            }
            yd6 yd6Var = this.b;
            if ((yd6Var instanceof nv9) && (videoSink = this.n) != null) {
                ((nv9) yd6Var).L(videoSink);
            }
            yd6 yd6Var2 = this.b;
            if ((yd6Var2 instanceof uv9) && this.s) {
                ((uv9) yd6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void l0(View view) {
        this.h = (zd6) view;
    }

    @Override
    public final void n0() {
        LaunchActivity launchActivity;
        yd6 yd6Var = this.b;
        if (yd6Var != null) {
            int i = yd6Var.e;
            if (!yd6Var.w) {
                if (i != ygc.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = ah7.s1(i).O1().t(yd6Var.c, yd6Var.b);
                if (t == null) {
                    t = yd6Var.a;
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
        zd6 zd6Var;
        yd6 yd6Var = this.b;
        if (yd6Var instanceof uv9) {
            int i2 = ((uv9) yd6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        be6 be6Var = this.d;
        if (be6Var != null && be6Var.c > 0) {
            return this.d.c;
        }
        hib hibVar = this.c;
        if (hibVar != null && (zd6Var = hibVar.E0) != null) {
            zsbVar = zd6Var.c;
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
            yd6 yd6Var = this.b;
            if ((yd6Var instanceof uv9) && this.s) {
                ((uv9) yd6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            ee6 ee6Var = this.f;
            this.f = null;
            if (ee6Var != null) {
                ee6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        pj8 pj8Var = this.e;
        this.e = null;
        be6 be6Var = this.d;
        if (be6Var != null) {
            be6Var.a = null;
        }
        yd6 yd6Var2 = this.b;
        if ((yd6Var2 instanceof nv9) && (videoSink = this.n) != null) {
            ((nv9) yd6Var2).L(videoSink);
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

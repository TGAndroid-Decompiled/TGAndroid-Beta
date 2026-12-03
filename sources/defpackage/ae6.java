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
public final class ae6 implements nj8 {
    public static ae6 E;
    public rj8 a;
    public wd6 b;
    public gib c;
    public zd6 d;
    public oj8 e;
    public ce6 f;
    public xd6 h;
    public VideoSink n;
    public zw9 r;
    public boolean s;
    public final yd6 w = new yd6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(wd6 wd6Var) {
        rj8 rj8Var;
        ae6 ae6Var = E;
        if (wd6Var != null && ae6Var != null && ae6Var.b == wd6Var && (rj8Var = ae6Var.a) != null && rj8Var.f() && ae6Var.a.c != 0) {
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
    public final boolean C(boolean z, float f, m4a m4aVar) {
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
        wd6 wd6Var = this.b;
        if (wd6Var != null) {
            i = wd6Var.e;
        } else {
            i = xgc.t0;
        }
        return new xd6(launchActivity, i);
    }

    @Override
    public final void H(View view) {
        if (view == this.h) {
            zd6 zd6Var = this.d;
            if (zd6Var != null) {
                zd6Var.a = null;
            }
            this.h = null;
        }
        xd6 xd6Var = (xd6) view;
        ysb ysbVar = xd6Var.c;
        if (ysbVar != null) {
            ysbVar.e();
        }
        xd6Var.y = false;
        xd6Var.f(false, false);
    }

    @Override
    public final void L(View view) {
        xd6 xd6Var;
        wd6 wd6Var = this.b;
        if (wd6Var != null && view == (xd6Var = this.h)) {
            if (wd6Var instanceof tv9) {
                this.r = ((tv9) wd6Var).U;
                this.s = true;
                xd6Var.a(wd6Var);
            } else {
                mv9 mv9Var = (mv9) wd6Var;
                this.n = mv9Var.b0;
                f().a = this.h.getSink();
                mv9Var.L(f());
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
        wd6 wd6Var;
        gib gibVar = this.c;
        if (gibVar != null && !gibVar.H0 && (wd6Var = this.b) != null && gibVar.B0 == wd6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void O(sj8 sj8Var) {
        wd6 wd6Var = this.b;
        if (wd6Var == null) {
            return;
        }
        if (wd6Var instanceof tv9) {
            tv9 tv9Var = (tv9) wd6Var;
            this.r = tv9Var.U;
            this.s = true;
            ce6 ce6Var = new ce6(sj8Var);
            this.f = ce6Var;
            tv9Var.L(ce6Var);
            return;
        }
        mv9 mv9Var = (mv9) wd6Var;
        this.e = new oj8(sj8Var);
        f().a = this.e;
        this.n = mv9Var.b0;
        mv9Var.L(f());
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final int S() {
        ysb ysbVar;
        int i;
        xd6 xd6Var;
        wd6 wd6Var = this.b;
        if (wd6Var instanceof tv9) {
            int i2 = ((tv9) wd6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        zd6 zd6Var = this.d;
        if (zd6Var != null && zd6Var.b > 0) {
            return this.d.b;
        }
        gib gibVar = this.c;
        if (gibVar != null && (xd6Var = gibVar.E0) != null) {
            ysbVar = xd6Var.c;
        } else {
            ysbVar = null;
        }
        if (ysbVar != null && (i = ysbVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean W() {
        wd6 wd6Var = this.b;
        if (wd6Var != null && !wd6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X() {
        return true;
    }

    @Override
    public final il8 a0() {
        return null;
    }

    @Override
    public final void b() {
        if (!this.y) {
            this.y = true;
            wd6 wd6Var = this.b;
            if (wd6Var != null) {
                wd6Var.F(0.0f);
            }
        }
    }

    public final void c(wd6 wd6Var) {
        wd6 wd6Var2 = this.b;
        if (wd6Var2 != wd6Var) {
            if (wd6Var2 instanceof tv9) {
                ((tv9) wd6Var2).Y = null;
            }
            this.b = wd6Var;
            if (wd6Var instanceof tv9) {
                ((tv9) wd6Var).Y = new yd6(this, (byte) 0);
            }
        }
    }

    @Override
    public final boolean c0() {
        return false;
    }

    public final void e(boolean z) {
        uhb uhbVar;
        int i;
        gib gibVar = this.c;
        if (gibVar != null && (uhbVar = gibVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            uhbVar.setVisibility(i);
        }
    }

    @Override
    public final void e0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        wd6 wd6Var = this.b;
        gib gibVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        zd6 zd6Var = this.d;
        if (zd6Var != null) {
            zd6Var.a = null;
        }
        oj8 oj8Var = this.e;
        if (oj8Var != null) {
            oj8Var.a();
            this.e = null;
        }
        if (z && gibVar != null) {
            e(false);
            if ((wd6Var instanceof mv9) && (videoSink = this.n) != null) {
                ((mv9) wd6Var).L(videoSink);
            }
            if ((wd6Var instanceof tv9) && this.s) {
                ((tv9) wd6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            ce6 ce6Var = this.f;
            if (ce6Var != null) {
                sj8 sj8Var = ce6Var.a;
                SurfaceTexture surfaceTexture = sj8Var.a;
                sj8Var.a = null;
                this.f = null;
                ce6Var.c(surfaceTexture);
            }
            this.c = null;
            gibVar.o(false);
            return;
        }
        this.c = null;
        if (wd6Var != null && !wd6Var.w && (gibVar == null || gibVar.B0 != wd6Var)) {
            if (!wd6Var.n && wd6Var != wd6.N) {
                wd6Var.h();
            } else {
                wd6Var.d();
            }
        }
        ce6 ce6Var2 = this.f;
        if (ce6Var2 != null) {
            sj8 sj8Var2 = ce6Var2.a;
            SurfaceTexture surfaceTexture2 = sj8Var2.a;
            sj8Var2.a = null;
            this.f = null;
            ce6Var2.c(surfaceTexture2);
        }
    }

    public final zd6 f() {
        zd6 zd6Var = this.d;
        if (zd6Var == null) {
            zd6 zd6Var2 = new zd6(this);
            this.d = zd6Var2;
            return zd6Var2;
        }
        return zd6Var;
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
            wd6 wd6Var = this.b;
            if (wd6Var != null) {
                wd6Var.F(1.0f);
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
            zd6 zd6Var = this.d;
            if (zd6Var != null) {
                zd6Var.a = null;
            }
            wd6 wd6Var = this.b;
            if ((wd6Var instanceof mv9) && (videoSink = this.n) != null) {
                ((mv9) wd6Var).L(videoSink);
            }
            wd6 wd6Var2 = this.b;
            if ((wd6Var2 instanceof tv9) && this.s) {
                ((tv9) wd6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void l0(View view) {
        this.h = (xd6) view;
    }

    @Override
    public final void n0() {
        LaunchActivity launchActivity;
        wd6 wd6Var = this.b;
        if (wd6Var != null) {
            int i = wd6Var.e;
            if (!wd6Var.w) {
                if (i != xgc.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = yg7.s1(i).O1().t(wd6Var.c, wd6Var.b);
                if (t == null) {
                    t = wd6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                rj8 rj8Var = this.a;
                if (rj8Var != null) {
                    rj8Var.b();
                    return;
                }
                return;
            }
        }
        rj8 rj8Var2 = this.a;
        if (rj8Var2 != null) {
            rj8Var2.b();
        }
    }

    @Override
    public final int o0() {
        ysb ysbVar;
        int i;
        xd6 xd6Var;
        wd6 wd6Var = this.b;
        if (wd6Var instanceof tv9) {
            int i2 = ((tv9) wd6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        zd6 zd6Var = this.d;
        if (zd6Var != null && zd6Var.c > 0) {
            return this.d.c;
        }
        gib gibVar = this.c;
        if (gibVar != null && (xd6Var = gibVar.E0) != null) {
            ysbVar = xd6Var.c;
        } else {
            ysbVar = null;
        }
        if (ysbVar != null && (i = ysbVar.f) > 0) {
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
            wd6 wd6Var = this.b;
            if ((wd6Var instanceof tv9) && this.s) {
                ((tv9) wd6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            ce6 ce6Var = this.f;
            this.f = null;
            if (ce6Var != null) {
                ce6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        oj8 oj8Var = this.e;
        this.e = null;
        zd6 zd6Var = this.d;
        if (zd6Var != null) {
            zd6Var.a = null;
        }
        wd6 wd6Var2 = this.b;
        if ((wd6Var2 instanceof mv9) && (videoSink = this.n) != null) {
            ((mv9) wd6Var2).L(videoSink);
        }
        this.n = null;
        if (oj8Var != null) {
            oj8Var.a();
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

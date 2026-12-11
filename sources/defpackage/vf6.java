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
public final class vf6 implements am8 {
    public static vf6 E;
    public dm8 a;
    public rf6 b;
    public ukb c;
    public uf6 d;
    public bm8 e;
    public xf6 f;
    public sf6 h;
    public VideoSink n;
    public fz9 r;
    public boolean s;
    public final tf6 w = new tf6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(rf6 rf6Var) {
        dm8 dm8Var;
        vf6 vf6Var = E;
        if (rf6Var != null && vf6Var != null && vf6Var.b == rf6Var && (dm8Var = vf6Var.a) != null && dm8Var.f() && vf6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean G() {
        return true;
    }

    @Override
    public final boolean H(boolean z, float f, t6a t6aVar) {
        return false;
    }

    @Override
    public final boolean H0() {
        return true;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final void L(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View M(LaunchActivity launchActivity) {
        int i;
        rf6 rf6Var = this.b;
        if (rf6Var != null) {
            i = rf6Var.e;
        } else {
            i = djc.t0;
        }
        return new sf6(launchActivity, i);
    }

    @Override
    public final void N(View view) {
        if (view == this.h) {
            uf6 uf6Var = this.d;
            if (uf6Var != null) {
                uf6Var.a = null;
            }
            this.h = null;
        }
        sf6 sf6Var = (sf6) view;
        lvb lvbVar = sf6Var.c;
        if (lvbVar != null) {
            lvbVar.e();
        }
        sf6Var.y = false;
        sf6Var.f(false, false);
    }

    @Override
    public final void Q(View view) {
        sf6 sf6Var;
        rf6 rf6Var = this.b;
        if (rf6Var != null && view == (sf6Var = this.h)) {
            if (rf6Var instanceof ay9) {
                this.r = ((ay9) rf6Var).U;
                this.s = true;
                sf6Var.a(rf6Var);
            } else {
                tx9 tx9Var = (tx9) rf6Var;
                this.n = tx9Var.b0;
                g().a = this.h.getSink();
                tx9Var.L(g());
            }
            this.b.F(1.0f);
            d(true);
        }
    }

    @Override
    public final View R() {
        return null;
    }

    @Override
    public final boolean S() {
        rf6 rf6Var;
        ukb ukbVar = this.c;
        if (ukbVar != null && !ukbVar.H0 && (rf6Var = this.b) != null && ukbVar.B0 == rf6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void T(em8 em8Var) {
        rf6 rf6Var = this.b;
        if (rf6Var == null) {
            return;
        }
        if (rf6Var instanceof ay9) {
            ay9 ay9Var = (ay9) rf6Var;
            this.r = ay9Var.U;
            this.s = true;
            xf6 xf6Var = new xf6(em8Var);
            this.f = xf6Var;
            ay9Var.L(xf6Var);
            return;
        }
        tx9 tx9Var = (tx9) rf6Var;
        this.e = new bm8(em8Var);
        g().a = this.e;
        this.n = tx9Var.b0;
        tx9Var.L(g());
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final int X() {
        lvb lvbVar;
        int i;
        sf6 sf6Var;
        rf6 rf6Var = this.b;
        if (rf6Var instanceof ay9) {
            int i2 = ((ay9) rf6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        uf6 uf6Var = this.d;
        if (uf6Var != null && uf6Var.b > 0) {
            return this.d.b;
        }
        ukb ukbVar = this.c;
        if (ukbVar != null && (sf6Var = ukbVar.E0) != null) {
            lvbVar = sf6Var.c;
        } else {
            lvbVar = null;
        }
        if (lvbVar != null && (i = lvbVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean a0() {
        rf6 rf6Var = this.b;
        if (rf6Var != null && !rf6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        if (!this.y) {
            this.y = true;
            rf6 rf6Var = this.b;
            if (rf6Var != null) {
                rf6Var.F(0.0f);
            }
        }
    }

    @Override
    public final boolean b0() {
        return true;
    }

    public final void c(rf6 rf6Var) {
        rf6 rf6Var2 = this.b;
        if (rf6Var2 != rf6Var) {
            if (rf6Var2 instanceof ay9) {
                ((ay9) rf6Var2).Y = null;
            }
            this.b = rf6Var;
            if (rf6Var instanceof ay9) {
                ((ay9) rf6Var).Y = new tf6(this, (byte) 0);
            }
        }
    }

    public final void d(boolean z) {
        ikb ikbVar;
        int i;
        ukb ukbVar = this.c;
        if (ukbVar != null && (ikbVar = ukbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            ikbVar.setVisibility(i);
        }
    }

    @Override
    public final un8 e0() {
        return null;
    }

    @Override
    public final boolean f() {
        return !this.y;
    }

    public final uf6 g() {
        uf6 uf6Var = this.d;
        if (uf6Var == null) {
            uf6 uf6Var2 = new uf6(this);
            this.d = uf6Var2;
            return uf6Var2;
        }
        return uf6Var;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void i() {
        if (this.y) {
            this.y = false;
            rf6 rf6Var = this.b;
            if (rf6Var != null) {
                rf6Var.F(1.0f);
            }
        }
    }

    @Override
    public final boolean j0() {
        return false;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        VideoSink videoSink;
        d(false);
        if (view == this.h) {
            uf6 uf6Var = this.d;
            if (uf6Var != null) {
                uf6Var.a = null;
            }
            rf6 rf6Var = this.b;
            if ((rf6Var instanceof tx9) && (videoSink = this.n) != null) {
                ((tx9) rf6Var).L(videoSink);
            }
            rf6 rf6Var2 = this.b;
            if ((rf6Var2 instanceof ay9) && this.s) {
                ((ay9) rf6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void l0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        rf6 rf6Var = this.b;
        ukb ukbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        uf6 uf6Var = this.d;
        if (uf6Var != null) {
            uf6Var.a = null;
        }
        bm8 bm8Var = this.e;
        if (bm8Var != null) {
            bm8Var.a();
            this.e = null;
        }
        if (z && ukbVar != null) {
            d(false);
            if ((rf6Var instanceof tx9) && (videoSink = this.n) != null) {
                ((tx9) rf6Var).L(videoSink);
            }
            if ((rf6Var instanceof ay9) && this.s) {
                ((ay9) rf6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            xf6 xf6Var = this.f;
            if (xf6Var != null) {
                em8 em8Var = xf6Var.a;
                SurfaceTexture surfaceTexture = em8Var.a;
                em8Var.a = null;
                this.f = null;
                xf6Var.c(surfaceTexture);
            }
            this.c = null;
            ukbVar.o(false);
            return;
        }
        this.c = null;
        if (rf6Var != null && !rf6Var.w && (ukbVar == null || ukbVar.B0 != rf6Var)) {
            if (!rf6Var.n && rf6Var != rf6.N) {
                rf6Var.h();
            } else {
                rf6Var.d();
            }
        }
        xf6 xf6Var2 = this.f;
        if (xf6Var2 != null) {
            em8 em8Var2 = xf6Var2.a;
            SurfaceTexture surfaceTexture2 = em8Var2.a;
            em8Var2.a = null;
            this.f = null;
            xf6Var2.c(surfaceTexture2);
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            rf6 rf6Var = this.b;
            if ((rf6Var instanceof ay9) && this.s) {
                ((ay9) rf6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            xf6 xf6Var = this.f;
            this.f = null;
            if (xf6Var != null) {
                xf6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        bm8 bm8Var = this.e;
        this.e = null;
        uf6 uf6Var = this.d;
        if (uf6Var != null) {
            uf6Var.a = null;
        }
        rf6 rf6Var2 = this.b;
        if ((rf6Var2 instanceof tx9) && (videoSink = this.n) != null) {
            ((tx9) rf6Var2).L(videoSink);
        }
        this.n = null;
        if (bm8Var != null) {
            bm8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final void s0(View view) {
        this.h = (sf6) view;
    }

    @Override
    public final void t0() {
        LaunchActivity launchActivity;
        rf6 rf6Var = this.b;
        if (rf6Var != null) {
            int i = rf6Var.e;
            if (!rf6Var.w) {
                if (i != djc.t0 && (launchActivity = LaunchActivity.I1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = li7.s1(i).O1().t(rf6Var.c, rf6Var.b);
                if (t == null) {
                    t = rf6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                dm8 dm8Var = this.a;
                if (dm8Var != null) {
                    dm8Var.b();
                    return;
                }
                return;
            }
        }
        dm8 dm8Var2 = this.a;
        if (dm8Var2 != null) {
            dm8Var2.b();
        }
    }

    @Override
    public final int v0() {
        lvb lvbVar;
        int i;
        sf6 sf6Var;
        rf6 rf6Var = this.b;
        if (rf6Var instanceof ay9) {
            int i2 = ((ay9) rf6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        uf6 uf6Var = this.d;
        if (uf6Var != null && uf6Var.c > 0) {
            return this.d.c;
        }
        ukb ukbVar = this.c;
        if (ukbVar != null && (sf6Var = ukbVar.E0) != null) {
            lvbVar = sf6Var.c;
        } else {
            lvbVar = null;
        }
        if (lvbVar != null && (i = lvbVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final float x0() {
        return 0.0f;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void W() {
    }

    @Override
    public final void L0(int i) {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void e(long j) {
    }

    @Override
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override
    public final void E0(Canvas canvas, int i, int i2) {
    }
}

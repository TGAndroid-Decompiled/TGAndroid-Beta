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
public final class am6 implements wt8 {
    public static am6 H;
    public zt8 a;
    public wl6 b;
    public kub c;
    public zl6 d;
    public xt8 e;
    public cm6 f;
    public xl6 h;
    public VideoSink n;
    public c8a r;
    public boolean s;
    public final yl6 w = new yl6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean b(wl6 wl6Var) {
        zt8 zt8Var;
        am6 am6Var = H;
        if (wl6Var != null && am6Var != null && am6Var.b == wl6Var && (zt8Var = am6Var.a) != null && zt8Var.f() && am6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View E(LaunchActivity launchActivity) {
        int i;
        wl6 wl6Var = this.b;
        if (wl6Var != null) {
            i = wl6Var.e;
        } else {
            i = ztc.w0;
        }
        return new xl6(launchActivity, i);
    }

    @Override
    public final void G(View view) {
        if (view == this.h) {
            zl6 zl6Var = this.d;
            if (zl6Var != null) {
                zl6Var.a = null;
            }
            this.h = null;
        }
        xl6 xl6Var = (xl6) view;
        l5c l5cVar = xl6Var.c;
        if (l5cVar != null) {
            l5cVar.e();
        }
        xl6Var.y = false;
        xl6Var.f(false, false);
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void J(View view) {
        xl6 xl6Var;
        wl6 wl6Var = this.b;
        if (wl6Var != null && view == (xl6Var = this.h)) {
            if (wl6Var instanceof x6a) {
                this.r = ((x6a) wl6Var).X;
                this.s = true;
                xl6Var.a(wl6Var);
            } else {
                q6a q6aVar = (q6a) wl6Var;
                this.n = q6aVar.e0;
                f().a = this.h.getSink();
                q6aVar.L(f());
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
        wl6 wl6Var;
        kub kubVar = this.c;
        if (kubVar != null && !kubVar.K0 && (wl6Var = this.b) != null && kubVar.E0 == wl6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void P(au8 au8Var) {
        wl6 wl6Var = this.b;
        if (wl6Var == null) {
            return;
        }
        if (wl6Var instanceof x6a) {
            x6a x6aVar = (x6a) wl6Var;
            this.r = x6aVar.X;
            this.s = true;
            cm6 cm6Var = new cm6(au8Var);
            this.f = cm6Var;
            x6aVar.L(cm6Var);
            return;
        }
        q6a q6aVar = (q6a) wl6Var;
        this.e = new xt8(au8Var);
        f().a = this.e;
        this.n = q6aVar.e0;
        q6aVar.L(f());
    }

    @Override
    public final int Q() {
        return 0;
    }

    @Override
    public final int V() {
        l5c l5cVar;
        int i;
        xl6 xl6Var;
        wl6 wl6Var = this.b;
        if (wl6Var instanceof x6a) {
            int i2 = ((x6a) wl6Var).Z;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        zl6 zl6Var = this.d;
        if (zl6Var != null && zl6Var.b > 0) {
            return this.d.b;
        }
        kub kubVar = this.c;
        if (kubVar != null && (xl6Var = kubVar.H0) != null) {
            l5cVar = xl6Var.c;
        } else {
            l5cVar = null;
        }
        if (l5cVar != null && (i = l5cVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean X() {
        wl6 wl6Var = this.b;
        if (wl6Var != null && !wl6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Y() {
        return true;
    }

    @Override
    public final rv8 Z() {
        return null;
    }

    @Override
    public final void a() {
        if (!this.y) {
            this.y = true;
            wl6 wl6Var = this.b;
            if (wl6Var != null) {
                wl6Var.F(0.0f);
            }
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    public final void d(wl6 wl6Var) {
        wl6 wl6Var2 = this.b;
        if (wl6Var2 != wl6Var) {
            if (wl6Var2 instanceof x6a) {
                ((x6a) wl6Var2).b0 = null;
            }
            this.b = wl6Var;
            if (wl6Var instanceof x6a) {
                ((x6a) wl6Var).b0 = new yl6(this, (byte) 0);
            }
        }
    }

    public final void e(boolean z) {
        ytb ytbVar;
        int i;
        kub kubVar = this.c;
        if (kubVar != null && (ytbVar = kubVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            ytbVar.setVisibility(i);
        }
    }

    @Override
    public final void e0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        wl6 wl6Var = this.b;
        kub kubVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        d(null);
        zl6 zl6Var = this.d;
        if (zl6Var != null) {
            zl6Var.a = null;
        }
        xt8 xt8Var = this.e;
        if (xt8Var != null) {
            xt8Var.a();
            this.e = null;
        }
        if (z && kubVar != null) {
            e(false);
            if ((wl6Var instanceof q6a) && (videoSink = this.n) != null) {
                ((q6a) wl6Var).L(videoSink);
            }
            if ((wl6Var instanceof x6a) && this.s) {
                ((x6a) wl6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            cm6 cm6Var = this.f;
            if (cm6Var != null) {
                au8 au8Var = cm6Var.a;
                SurfaceTexture surfaceTexture = au8Var.a;
                au8Var.a = null;
                this.f = null;
                cm6Var.c(surfaceTexture);
            }
            this.c = null;
            kubVar.o(false);
            return;
        }
        this.c = null;
        if (wl6Var != null && !wl6Var.w && (kubVar == null || kubVar.E0 != wl6Var)) {
            if (!wl6Var.n && wl6Var != wl6.Q) {
                wl6Var.h();
            } else {
                wl6Var.d();
            }
        }
        cm6 cm6Var2 = this.f;
        if (cm6Var2 != null) {
            au8 au8Var2 = cm6Var2.a;
            SurfaceTexture surfaceTexture2 = au8Var2.a;
            au8Var2.a = null;
            this.f = null;
            cm6Var2.c(surfaceTexture2);
        }
    }

    public final zl6 f() {
        zl6 zl6Var = this.d;
        if (zl6Var == null) {
            zl6 zl6Var2 = new zl6(this);
            this.d = zl6Var2;
            return zl6Var2;
        }
        return zl6Var;
    }

    @Override
    public final void f0(View view) {
        this.h = (xl6) view;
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
    public final void h0() {
        LaunchActivity launchActivity;
        wl6 wl6Var = this.b;
        if (wl6Var != null) {
            int i = wl6Var.e;
            if (!wl6Var.w) {
                if (i != ztc.w0 && (launchActivity = LaunchActivity.L1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = ep7.s1(i).O1().t(wl6Var.c, wl6Var.b);
                if (t == null) {
                    t = wl6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                zt8 zt8Var = this.a;
                if (zt8Var != null) {
                    zt8Var.b();
                    return;
                }
                return;
            }
        }
        zt8 zt8Var2 = this.a;
        if (zt8Var2 != null) {
            zt8Var2.b();
        }
    }

    @Override
    public final void i() {
        if (this.y) {
            this.y = false;
            wl6 wl6Var = this.b;
            if (wl6Var != null) {
                wl6Var.F(1.0f);
            }
        }
    }

    @Override
    public final int i0() {
        l5c l5cVar;
        int i;
        xl6 xl6Var;
        wl6 wl6Var = this.b;
        if (wl6Var instanceof x6a) {
            int i2 = ((x6a) wl6Var).a0;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        zl6 zl6Var = this.d;
        if (zl6Var != null && zl6Var.c > 0) {
            return this.d.c;
        }
        kub kubVar = this.c;
        if (kubVar != null && (xl6Var = kubVar.H0) != null) {
            l5cVar = xl6Var.c;
        } else {
            l5cVar = null;
        }
        if (l5cVar != null && (i = l5cVar.f) > 0) {
            return i;
        }
        return 16;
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
            zl6 zl6Var = this.d;
            if (zl6Var != null) {
                zl6Var.a = null;
            }
            wl6 wl6Var = this.b;
            if ((wl6Var instanceof q6a) && (videoSink = this.n) != null) {
                ((q6a) wl6Var).L(videoSink);
            }
            wl6 wl6Var2 = this.b;
            if ((wl6Var2 instanceof x6a) && this.s) {
                ((x6a) wl6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final a5a o0() {
        return null;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final float p0() {
        return 0.0f;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            wl6 wl6Var = this.b;
            if ((wl6Var instanceof x6a) && this.s) {
                ((x6a) wl6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            cm6 cm6Var = this.f;
            this.f = null;
            if (cm6Var != null) {
                cm6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        xt8 xt8Var = this.e;
        this.e = null;
        zl6 zl6Var = this.d;
        if (zl6Var != null) {
            zl6Var.a = null;
        }
        wl6 wl6Var2 = this.b;
        if ((wl6Var2 instanceof q6a) && (videoSink = this.n) != null) {
            ((q6a) wl6Var2).L(videoSink);
        }
        this.n = null;
        if (xt8Var != null) {
            xt8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean y(boolean z, float f, vfa vfaVar) {
        return false;
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void W(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void q0(int i, ArrayList arrayList) {
    }

    @Override
    public final void t0(Canvas canvas, int i, int i2) {
    }
}

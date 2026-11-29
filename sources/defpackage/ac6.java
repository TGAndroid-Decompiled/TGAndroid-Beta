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
public final class ac6 implements ug8 {
    public static ac6 E;
    public xg8 a;
    public wb6 b;
    public lfb c;
    public zb6 d;
    public vg8 e;
    public cc6 f;
    public xb6 h;
    public VideoSink n;
    public ju9 r;
    public boolean s;
    public final yb6 w = new yb6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(wb6 wb6Var) {
        xg8 xg8Var;
        ac6 ac6Var = E;
        if (wb6Var != null && ac6Var != null && ac6Var.b == wb6Var && (xg8Var = ac6Var.a) != null && xg8Var.f() && ac6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final boolean F(boolean z, float f, v1a v1aVar) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        int i;
        wb6 wb6Var = this.b;
        if (wb6Var != null) {
            i = wb6Var.e;
        } else {
            i = aec.t0;
        }
        return new xb6(launchActivity, i);
    }

    @Override
    public final void K(View view) {
        if (view == this.h) {
            zb6 zb6Var = this.d;
            if (zb6Var != null) {
                zb6Var.a = null;
            }
            this.h = null;
        }
        xb6 xb6Var = (xb6) view;
        cqb cqbVar = xb6Var.c;
        if (cqbVar != null) {
            cqbVar.e();
        }
        xb6Var.y = false;
        xb6Var.f(false, false);
    }

    @Override
    public final void M(View view) {
        xb6 xb6Var;
        wb6 wb6Var = this.b;
        if (wb6Var != null && view == (xb6Var = this.h)) {
            if (wb6Var instanceof ct9) {
                this.r = ((ct9) wb6Var).U;
                this.s = true;
                xb6Var.a(wb6Var);
            } else {
                vs9 vs9Var = (vs9) wb6Var;
                this.n = vs9Var.b0;
                e().a = this.h.getSink();
                vs9Var.L(e());
            }
            this.b.F(1.0f);
            d(true);
        }
    }

    @Override
    public final View O() {
        return null;
    }

    @Override
    public final boolean P() {
        wb6 wb6Var;
        lfb lfbVar = this.c;
        if (lfbVar != null && !lfbVar.H0 && (wb6Var = this.b) != null && lfbVar.B0 == wb6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void Q(yg8 yg8Var) {
        wb6 wb6Var = this.b;
        if (wb6Var == null) {
            return;
        }
        if (wb6Var instanceof ct9) {
            ct9 ct9Var = (ct9) wb6Var;
            this.r = ct9Var.U;
            this.s = true;
            cc6 cc6Var = new cc6(yg8Var);
            this.f = cc6Var;
            ct9Var.L(cc6Var);
            return;
        }
        vs9 vs9Var = (vs9) wb6Var;
        this.e = new vg8(yg8Var);
        e().a = this.e;
        this.n = vs9Var.b0;
        vs9Var.L(e());
    }

    @Override
    public final int R() {
        return 0;
    }

    @Override
    public final int T() {
        cqb cqbVar;
        int i;
        xb6 xb6Var;
        wb6 wb6Var = this.b;
        if (wb6Var instanceof ct9) {
            int i2 = ((ct9) wb6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        zb6 zb6Var = this.d;
        if (zb6Var != null && zb6Var.b > 0) {
            return this.d.b;
        }
        lfb lfbVar = this.c;
        if (lfbVar != null && (xb6Var = lfbVar.E0) != null) {
            cqbVar = xb6Var.c;
        } else {
            cqbVar = null;
        }
        if (cqbVar != null && (i = cqbVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean W() {
        wb6 wb6Var = this.b;
        if (wb6Var != null && !wb6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X() {
        return true;
    }

    @Override
    public final oi8 Z() {
        return null;
    }

    @Override
    public final void b() {
        if (!this.y) {
            this.y = true;
            wb6 wb6Var = this.b;
            if (wb6Var != null) {
                wb6Var.F(0.0f);
            }
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    public final void c(wb6 wb6Var) {
        wb6 wb6Var2 = this.b;
        if (wb6Var2 != wb6Var) {
            if (wb6Var2 instanceof ct9) {
                ((ct9) wb6Var2).Y = null;
            }
            this.b = wb6Var;
            if (wb6Var instanceof ct9) {
                ((ct9) wb6Var).Y = new yb6(this, (byte) 0);
            }
        }
    }

    public final void d(boolean z) {
        zeb zebVar;
        int i;
        lfb lfbVar = this.c;
        if (lfbVar != null && (zebVar = lfbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            zebVar.setVisibility(i);
        }
    }

    public final zb6 e() {
        zb6 zb6Var = this.d;
        if (zb6Var == null) {
            zb6 zb6Var2 = new zb6(this);
            this.d = zb6Var2;
            return zb6Var2;
        }
        return zb6Var;
    }

    @Override
    public final void e0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        wb6 wb6Var = this.b;
        lfb lfbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        zb6 zb6Var = this.d;
        if (zb6Var != null) {
            zb6Var.a = null;
        }
        vg8 vg8Var = this.e;
        if (vg8Var != null) {
            vg8Var.a();
            this.e = null;
        }
        if (z && lfbVar != null) {
            d(false);
            if ((wb6Var instanceof vs9) && (videoSink = this.n) != null) {
                ((vs9) wb6Var).L(videoSink);
            }
            if ((wb6Var instanceof ct9) && this.s) {
                ((ct9) wb6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            cc6 cc6Var = this.f;
            if (cc6Var != null) {
                yg8 yg8Var = cc6Var.a;
                SurfaceTexture surfaceTexture = yg8Var.a;
                yg8Var.a = null;
                this.f = null;
                cc6Var.c(surfaceTexture);
            }
            this.c = null;
            lfbVar.o(false);
            return;
        }
        this.c = null;
        if (wb6Var != null && !wb6Var.w && (lfbVar == null || lfbVar.B0 != wb6Var)) {
            if (!wb6Var.n && wb6Var != wb6.N) {
                wb6Var.h();
            } else {
                wb6Var.d();
            }
        }
        cc6 cc6Var2 = this.f;
        if (cc6Var2 != null) {
            yg8 yg8Var2 = cc6Var2.a;
            SurfaceTexture surfaceTexture2 = yg8Var2.a;
            yg8Var2.a = null;
            this.f = null;
            cc6Var2.c(surfaceTexture2);
        }
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final boolean i() {
        return !this.y;
    }

    @Override
    public final void j() {
        if (this.y) {
            this.y = false;
            wb6 wb6Var = this.b;
            if (wb6Var != null) {
                wb6Var.F(1.0f);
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
        d(false);
        if (view == this.h) {
            zb6 zb6Var = this.d;
            if (zb6Var != null) {
                zb6Var.a = null;
            }
            wb6 wb6Var = this.b;
            if ((wb6Var instanceof vs9) && (videoSink = this.n) != null) {
                ((vs9) wb6Var).L(videoSink);
            }
            wb6 wb6Var2 = this.b;
            if ((wb6Var2 instanceof ct9) && this.s) {
                ((ct9) wb6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void m0(View view) {
        this.h = (xb6) view;
    }

    @Override
    public final void n0() {
        LaunchActivity launchActivity;
        wb6 wb6Var = this.b;
        if (wb6Var != null) {
            int i = wb6Var.e;
            if (!wb6Var.w) {
                if (i != aec.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = ye7.t1(i).P1().t(wb6Var.c, wb6Var.b);
                if (t == null) {
                    t = wb6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                xg8 xg8Var = this.a;
                if (xg8Var != null) {
                    xg8Var.b();
                    return;
                }
                return;
            }
        }
        xg8 xg8Var2 = this.a;
        if (xg8Var2 != null) {
            xg8Var2.b();
        }
    }

    @Override
    public final int o0() {
        cqb cqbVar;
        int i;
        xb6 xb6Var;
        wb6 wb6Var = this.b;
        if (wb6Var instanceof ct9) {
            int i2 = ((ct9) wb6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        zb6 zb6Var = this.d;
        if (zb6Var != null && zb6Var.c > 0) {
            return this.d.c;
        }
        lfb lfbVar = this.c;
        if (lfbVar != null && (xb6Var = lfbVar.E0) != null) {
            cqbVar = xb6Var.c;
        } else {
            cqbVar = null;
        }
        if (cqbVar != null && (i = cqbVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final float p0() {
        return 0.0f;
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            wb6 wb6Var = this.b;
            if ((wb6Var instanceof ct9) && this.s) {
                ((ct9) wb6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            cc6 cc6Var = this.f;
            this.f = null;
            if (cc6Var != null) {
                cc6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        vg8 vg8Var = this.e;
        this.e = null;
        zb6 zb6Var = this.d;
        if (zb6Var != null) {
            zb6Var.a = null;
        }
        wb6 wb6Var2 = this.b;
        if ((wb6Var2 instanceof vs9) && (videoSink = this.n) != null) {
            ((vs9) wb6Var2).L(videoSink);
        }
        this.n = null;
        if (vg8Var != null) {
            vg8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void S() {
    }

    @Override
    public final void B0(int i) {
    }

    @Override
    public final void U(float f) {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}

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
public final class cn6 implements ev8 {
    public static cn6 H;
    public hv8 a;
    public ym6 b;
    public ewb c;
    public bn6 d;
    public fv8 e;
    public en6 f;
    public zm6 h;
    public VideoSink n;
    public k9a r;
    public boolean s;
    public final an6 w = new an6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(ym6 ym6Var) {
        hv8 hv8Var;
        cn6 cn6Var = H;
        if (ym6Var != null && cn6Var != null && cn6Var.b == ym6Var && (hv8Var = cn6Var.a) != null && hv8Var.f() && cn6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final boolean E0() {
        return true;
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        int i;
        ym6 ym6Var = this.b;
        if (ym6Var != null) {
            i = ym6Var.e;
        } else {
            i = mfe.w0;
        }
        return new zm6(launchActivity, i);
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final void G(View view) {
        if (view == this.h) {
            bn6 bn6Var = this.d;
            if (bn6Var != null) {
                bn6Var.a = null;
            }
            this.h = null;
        }
        zm6 zm6Var = (zm6) view;
        rqd rqdVar = zm6Var.c;
        if (rqdVar != null) {
            rqdVar.e();
        }
        zm6Var.y = false;
        zm6Var.f(false, false);
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void I(View view) {
        zm6 zm6Var;
        ym6 ym6Var = this.b;
        if (ym6Var != null && view == (zm6Var = this.h)) {
            if (ym6Var instanceof e8a) {
                this.r = ((e8a) ym6Var).X;
                this.s = true;
                zm6Var.a(ym6Var);
            } else {
                x7a x7aVar = (x7a) ym6Var;
                this.n = x7aVar.e0;
                f().a = this.h.getSink();
                x7aVar.L(f());
            }
            this.b.F(1.0f);
            e(true);
        }
    }

    @Override
    public final View J() {
        return null;
    }

    @Override
    public final boolean L() {
        ym6 ym6Var;
        ewb ewbVar = this.c;
        if (ewbVar != null && !ewbVar.K0 && (ym6Var = this.b) != null && ewbVar.E0 == ym6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void M(iv8 iv8Var) {
        ym6 ym6Var = this.b;
        if (ym6Var == null) {
            return;
        }
        if (ym6Var instanceof e8a) {
            e8a e8aVar = (e8a) ym6Var;
            this.r = e8aVar.X;
            this.s = true;
            en6 en6Var = new en6(iv8Var);
            this.f = en6Var;
            e8aVar.L(en6Var);
            return;
        }
        x7a x7aVar = (x7a) ym6Var;
        this.e = new fv8(iv8Var);
        f().a = this.e;
        this.n = x7aVar.e0;
        x7aVar.L(f());
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int R() {
        rqd rqdVar;
        int i;
        zm6 zm6Var;
        ym6 ym6Var = this.b;
        if (ym6Var instanceof e8a) {
            int i2 = ((e8a) ym6Var).Z;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        bn6 bn6Var = this.d;
        if (bn6Var != null && bn6Var.b > 0) {
            return this.d.b;
        }
        ewb ewbVar = this.c;
        if (ewbVar != null && (zm6Var = ewbVar.H0) != null) {
            rqdVar = zm6Var.c;
        } else {
            rqdVar = null;
        }
        if (rqdVar != null && (i = rqdVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean U() {
        ym6 ym6Var = this.b;
        if (ym6Var != null && !ym6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean V() {
        return true;
    }

    @Override
    public final zw8 X() {
        return null;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void b() {
        if (!this.y) {
            this.y = true;
            ym6 ym6Var = this.b;
            if (ym6Var != null) {
                ym6Var.F(0.0f);
            }
        }
    }

    public final void d(ym6 ym6Var) {
        ym6 ym6Var2 = this.b;
        if (ym6Var2 != ym6Var) {
            if (ym6Var2 instanceof e8a) {
                ((e8a) ym6Var2).b0 = null;
            }
            this.b = ym6Var;
            if (ym6Var instanceof e8a) {
                ((e8a) ym6Var).b0 = new an6(this, (byte) 0);
            }
        }
    }

    public final void e(boolean z) {
        svb svbVar;
        int i;
        ewb ewbVar = this.c;
        if (ewbVar != null && (svbVar = ewbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            svbVar.setVisibility(i);
        }
    }

    @Override
    public final void e0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        ym6 ym6Var = this.b;
        ewb ewbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        d(null);
        bn6 bn6Var = this.d;
        if (bn6Var != null) {
            bn6Var.a = null;
        }
        fv8 fv8Var = this.e;
        if (fv8Var != null) {
            fv8Var.a();
            this.e = null;
        }
        if (z && ewbVar != null) {
            e(false);
            if ((ym6Var instanceof x7a) && (videoSink = this.n) != null) {
                ((x7a) ym6Var).L(videoSink);
            }
            if ((ym6Var instanceof e8a) && this.s) {
                ((e8a) ym6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            en6 en6Var = this.f;
            if (en6Var != null) {
                iv8 iv8Var = en6Var.a;
                SurfaceTexture surfaceTexture = iv8Var.a;
                iv8Var.a = null;
                this.f = null;
                en6Var.c(surfaceTexture);
            }
            this.c = null;
            ewbVar.o(false);
            return;
        }
        this.c = null;
        if (ym6Var != null && !ym6Var.w && (ewbVar == null || ewbVar.E0 != ym6Var)) {
            if (!ym6Var.n && ym6Var != ym6.Q) {
                ym6Var.h();
            } else {
                ym6Var.d();
            }
        }
        en6 en6Var2 = this.f;
        if (en6Var2 != null) {
            iv8 iv8Var2 = en6Var2.a;
            SurfaceTexture surfaceTexture2 = iv8Var2.a;
            iv8Var2.a = null;
            this.f = null;
            en6Var2.c(surfaceTexture2);
        }
    }

    public final bn6 f() {
        bn6 bn6Var = this.d;
        if (bn6Var == null) {
            bn6 bn6Var2 = new bn6(this);
            this.d = bn6Var2;
            return bn6Var2;
        }
        return bn6Var;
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
            ym6 ym6Var = this.b;
            if (ym6Var != null) {
                ym6Var.F(1.0f);
            }
        }
    }

    @Override
    public final void i0(View view) {
        this.h = (zm6) view;
    }

    @Override
    public final long j() {
        return 0L;
    }

    @Override
    public final void m(View view) {
        VideoSink videoSink;
        e(false);
        if (view == this.h) {
            bn6 bn6Var = this.d;
            if (bn6Var != null) {
                bn6Var.a = null;
            }
            ym6 ym6Var = this.b;
            if ((ym6Var instanceof x7a) && (videoSink = this.n) != null) {
                ((x7a) ym6Var).L(videoSink);
            }
            ym6 ym6Var2 = this.b;
            if ((ym6Var2 instanceof e8a) && this.s) {
                ((e8a) ym6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void p0() {
        LaunchActivity launchActivity;
        ym6 ym6Var = this.b;
        if (ym6Var != null) {
            int i = ym6Var.e;
            if (!ym6Var.w) {
                if (i != mfe.w0 && (launchActivity = LaunchActivity.N1) != null) {
                    launchActivity.P0(i);
                }
                e T = LaunchActivity.T();
                TL_stories.StoryItem t = kq7.w1(i).S1().t(ym6Var.c, ym6Var.b);
                if (t == null) {
                    t = ym6Var.a;
                }
                if (T != null && t != null && T.getContext() != null) {
                    T.getOrCreateStoryViewer().E(i, T.getContext(), t, null);
                    return;
                }
                hv8 hv8Var = this.a;
                if (hv8Var != null) {
                    hv8Var.b();
                    return;
                }
                return;
            }
        }
        hv8 hv8Var2 = this.a;
        if (hv8Var2 != null) {
            hv8Var2.b();
        }
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            ym6 ym6Var = this.b;
            if ((ym6Var instanceof e8a) && this.s) {
                ((e8a) ym6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            en6 en6Var = this.f;
            this.f = null;
            if (en6Var != null) {
                en6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        fv8 fv8Var = this.e;
        this.e = null;
        bn6 bn6Var = this.d;
        if (bn6Var != null) {
            bn6Var.a = null;
        }
        ym6 ym6Var2 = this.b;
        if ((ym6Var2 instanceof x7a) && (videoSink = this.n) != null) {
            ((x7a) ym6Var2).L(videoSink);
        }
        this.n = null;
        if (fv8Var != null) {
            fv8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final int q0() {
        rqd rqdVar;
        int i;
        zm6 zm6Var;
        ym6 ym6Var = this.b;
        if (ym6Var instanceof e8a) {
            int i2 = ((e8a) ym6Var).a0;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        bn6 bn6Var = this.d;
        if (bn6Var != null && bn6Var.c > 0) {
            return this.d.c;
        }
        ewb ewbVar = this.c;
        if (ewbVar != null && (zm6Var = ewbVar.H0) != null) {
            rqdVar = zm6Var.c;
        } else {
            rqdVar = null;
        }
        if (rqdVar != null && (i = rqdVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final g6a s0() {
        return null;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final float t0() {
        return 0.0f;
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final boolean z(boolean z, float f, dha dhaVar) {
        return false;
    }

    @Override
    public final void P() {
    }

    @Override
    public final void H0(int i) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void w0(int i, ArrayList arrayList) {
    }

    @Override
    public final void x0(Canvas canvas, int i, int i2) {
    }
}

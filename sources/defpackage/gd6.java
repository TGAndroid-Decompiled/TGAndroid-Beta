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
public final class gd6 implements ui8 {
    public static gd6 E;
    public yi8 a;
    public cd6 b;
    public khb c;
    public fd6 d;
    public vi8 e;
    public id6 f;
    public dd6 h;
    public VideoSink n;
    public hw9 r;
    public boolean s;
    public final ed6 w = new ed6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(cd6 cd6Var) {
        yi8 yi8Var;
        gd6 gd6Var = E;
        if (cd6Var != null && gd6Var != null && gd6Var.b == cd6Var && (yi8Var = gd6Var.a) != null && yi8Var.f() && gd6Var.a.c != 0) {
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
    public final boolean C(boolean z, float f, t3a t3aVar) {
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
        cd6 cd6Var = this.b;
        if (cd6Var != null) {
            i = cd6Var.e;
        } else {
            i = yfc.t0;
        }
        return new dd6(launchActivity, i);
    }

    @Override
    public final void G(View view) {
        if (view == this.h) {
            fd6 fd6Var = this.d;
            if (fd6Var != null) {
                fd6Var.a = null;
            }
            this.h = null;
        }
        dd6 dd6Var = (dd6) view;
        bsb bsbVar = dd6Var.c;
        if (bsbVar != null) {
            bsbVar.e();
        }
        dd6Var.y = false;
        dd6Var.f(false, false);
    }

    @Override
    public final void K(View view) {
        dd6 dd6Var;
        cd6 cd6Var = this.b;
        if (cd6Var != null && view == (dd6Var = this.h)) {
            if (cd6Var instanceof av9) {
                this.r = ((av9) cd6Var).U;
                this.s = true;
                dd6Var.a(cd6Var);
            } else {
                tu9 tu9Var = (tu9) cd6Var;
                this.n = tu9Var.b0;
                f().a = this.h.getSink();
                tu9Var.L(f());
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
        cd6 cd6Var;
        khb khbVar = this.c;
        if (khbVar != null && !khbVar.H0 && (cd6Var = this.b) != null && khbVar.B0 == cd6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void N(zi8 zi8Var) {
        cd6 cd6Var = this.b;
        if (cd6Var == null) {
            return;
        }
        if (cd6Var instanceof av9) {
            av9 av9Var = (av9) cd6Var;
            this.r = av9Var.U;
            this.s = true;
            id6 id6Var = new id6(zi8Var);
            this.f = id6Var;
            av9Var.L(id6Var);
            return;
        }
        tu9 tu9Var = (tu9) cd6Var;
        this.e = new vi8(zi8Var);
        f().a = this.e;
        this.n = tu9Var.b0;
        tu9Var.L(f());
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final int R() {
        bsb bsbVar;
        int i;
        dd6 dd6Var;
        cd6 cd6Var = this.b;
        if (cd6Var instanceof av9) {
            int i2 = ((av9) cd6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        fd6 fd6Var = this.d;
        if (fd6Var != null && fd6Var.b > 0) {
            return this.d.b;
        }
        khb khbVar = this.c;
        if (khbVar != null && (dd6Var = khbVar.E0) != null) {
            bsbVar = dd6Var.c;
        } else {
            bsbVar = null;
        }
        if (bsbVar != null && (i = bsbVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean T() {
        cd6 cd6Var = this.b;
        if (cd6Var != null && !cd6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final pk8 Y() {
        return null;
    }

    @Override
    public final void b() {
        if (!this.y) {
            this.y = true;
            cd6 cd6Var = this.b;
            if (cd6Var != null) {
                cd6Var.F(0.0f);
            }
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    public final void c(cd6 cd6Var) {
        cd6 cd6Var2 = this.b;
        if (cd6Var2 != cd6Var) {
            if (cd6Var2 instanceof av9) {
                ((av9) cd6Var2).Y = null;
            }
            this.b = cd6Var;
            if (cd6Var instanceof av9) {
                ((av9) cd6Var).Y = new ed6(this, (byte) 0);
            }
        }
    }

    @Override
    public final void d0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        cd6 cd6Var = this.b;
        khb khbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        fd6 fd6Var = this.d;
        if (fd6Var != null) {
            fd6Var.a = null;
        }
        vi8 vi8Var = this.e;
        if (vi8Var != null) {
            vi8Var.a();
            this.e = null;
        }
        if (z && khbVar != null) {
            e(false);
            if ((cd6Var instanceof tu9) && (videoSink = this.n) != null) {
                ((tu9) cd6Var).L(videoSink);
            }
            if ((cd6Var instanceof av9) && this.s) {
                ((av9) cd6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            id6 id6Var = this.f;
            if (id6Var != null) {
                zi8 zi8Var = id6Var.a;
                SurfaceTexture surfaceTexture = zi8Var.a;
                zi8Var.a = null;
                this.f = null;
                id6Var.c(surfaceTexture);
            }
            this.c = null;
            khbVar.o(false);
            return;
        }
        this.c = null;
        if (cd6Var != null && !cd6Var.w && (khbVar == null || khbVar.B0 != cd6Var)) {
            if (!cd6Var.n && cd6Var != cd6.N) {
                cd6Var.h();
            } else {
                cd6Var.d();
            }
        }
        id6 id6Var2 = this.f;
        if (id6Var2 != null) {
            zi8 zi8Var2 = id6Var2.a;
            SurfaceTexture surfaceTexture2 = zi8Var2.a;
            zi8Var2.a = null;
            this.f = null;
            id6Var2.c(surfaceTexture2);
        }
    }

    public final void e(boolean z) {
        ygb ygbVar;
        int i;
        khb khbVar = this.c;
        if (khbVar != null && (ygbVar = khbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            ygbVar.setVisibility(i);
        }
    }

    public final fd6 f() {
        fd6 fd6Var = this.d;
        if (fd6Var == null) {
            fd6 fd6Var2 = new fd6(this);
            this.d = fd6Var2;
            return fd6Var2;
        }
        return fd6Var;
    }

    @Override
    public final boolean g() {
        return !this.y;
    }

    @Override
    public final void g0(View view) {
        this.h = (dd6) view;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void j() {
        if (this.y) {
            this.y = false;
            cd6 cd6Var = this.b;
            if (cd6Var != null) {
                cd6Var.F(1.0f);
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
            fd6 fd6Var = this.d;
            if (fd6Var != null) {
                fd6Var.a = null;
            }
            cd6 cd6Var = this.b;
            if ((cd6Var instanceof tu9) && (videoSink = this.n) != null) {
                ((tu9) cd6Var).L(videoSink);
            }
            cd6 cd6Var2 = this.b;
            if ((cd6Var2 instanceof av9) && this.s) {
                ((av9) cd6Var2).L(this.r);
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
        cd6 cd6Var = this.b;
        if (cd6Var != null) {
            int i = cd6Var.e;
            if (!cd6Var.w) {
                if (i != yfc.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = fg7.s1(i).O1().t(cd6Var.c, cd6Var.b);
                if (t == null) {
                    t = cd6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                yi8 yi8Var = this.a;
                if (yi8Var != null) {
                    yi8Var.b();
                    return;
                }
                return;
            }
        }
        yi8 yi8Var2 = this.a;
        if (yi8Var2 != null) {
            yi8Var2.b();
        }
    }

    @Override
    public final int n0() {
        bsb bsbVar;
        int i;
        dd6 dd6Var;
        cd6 cd6Var = this.b;
        if (cd6Var instanceof av9) {
            int i2 = ((av9) cd6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        fd6 fd6Var = this.d;
        if (fd6Var != null && fd6Var.c > 0) {
            return this.d.c;
        }
        khb khbVar = this.c;
        if (khbVar != null && (dd6Var = khbVar.E0) != null) {
            bsbVar = dd6Var.c;
        } else {
            bsbVar = null;
        }
        if (bsbVar != null && (i = bsbVar.f) > 0) {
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
            cd6 cd6Var = this.b;
            if ((cd6Var instanceof av9) && this.s) {
                ((av9) cd6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            id6 id6Var = this.f;
            this.f = null;
            if (id6Var != null) {
                id6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        vi8 vi8Var = this.e;
        this.e = null;
        fd6 fd6Var = this.d;
        if (fd6Var != null) {
            fd6Var.a = null;
        }
        cd6 cd6Var2 = this.b;
        if ((cd6Var2 instanceof tu9) && (videoSink = this.n) != null) {
            ((tu9) cd6Var2).L(videoSink);
        }
        this.n = null;
        if (vi8Var != null) {
            vi8Var.a();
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

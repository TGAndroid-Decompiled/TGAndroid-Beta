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
public final class tg6 implements dn8 {
    public static tg6 E;
    public gn8 a;
    public pg6 b;
    public nmb c;
    public sg6 d;
    public en8 e;
    public vg6 f;
    public qg6 h;
    public VideoSink n;
    public n0a r;
    public boolean s;
    public final rg6 w = new rg6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(pg6 pg6Var) {
        gn8 gn8Var;
        tg6 tg6Var = E;
        if (pg6Var != null && tg6Var != null && tg6Var.b == pg6Var && (gn8Var = tg6Var.a) != null && gn8Var.f() && tg6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void A0(View view) {
        qg6 qg6Var;
        pg6 pg6Var = this.b;
        if (pg6Var != null && view == (qg6Var = this.h)) {
            if (pg6Var instanceof iz9) {
                this.r = ((iz9) pg6Var).U;
                this.s = true;
                qg6Var.a(pg6Var);
            } else {
                bz9 bz9Var = (bz9) pg6Var;
                this.n = bz9Var.b0;
                d().a = this.h.getSink();
                bz9Var.L(d());
            }
            this.b.F(1.0f);
            c(true);
        }
    }

    @Override
    public final boolean C2() {
        return false;
    }

    @Override
    public final View E0() {
        return null;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean J0() {
        pg6 pg6Var;
        nmb nmbVar = this.c;
        if (nmbVar != null && !nmbVar.H0 && (pg6Var = this.b) != null && nmbVar.B0 == pg6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void K0(hn8 hn8Var) {
        pg6 pg6Var = this.b;
        if (pg6Var == null) {
            return;
        }
        if (pg6Var instanceof iz9) {
            iz9 iz9Var = (iz9) pg6Var;
            this.r = iz9Var.U;
            this.s = true;
            vg6 vg6Var = new vg6(hn8Var);
            this.f = vg6Var;
            iz9Var.L(vg6Var);
            return;
        }
        bz9 bz9Var = (bz9) pg6Var;
        this.e = new en8(hn8Var);
        d().a = this.e;
        this.n = bz9Var.b0;
        bz9Var.L(d());
    }

    @Override
    public final void K1(View view) {
        this.h = (qg6) view;
    }

    @Override
    public final int L0() {
        return 0;
    }

    @Override
    public final void O1() {
        LaunchActivity launchActivity;
        pg6 pg6Var = this.b;
        if (pg6Var != null) {
            int i = pg6Var.e;
            if (!pg6Var.w) {
                if (i != dlc.t0 && (launchActivity = LaunchActivity.I1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = lj7.s1(i).O1().t(pg6Var.c, pg6Var.b);
                if (t == null) {
                    t = pg6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                gn8 gn8Var = this.a;
                if (gn8Var != null) {
                    gn8Var.b();
                    return;
                }
                return;
            }
        }
        gn8 gn8Var2 = this.a;
        if (gn8Var2 != null) {
            gn8Var2.b();
        }
    }

    @Override
    public final int R1() {
        fxb fxbVar;
        int i;
        qg6 qg6Var;
        pg6 pg6Var = this.b;
        if (pg6Var instanceof iz9) {
            int i2 = ((iz9) pg6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        sg6 sg6Var = this.d;
        if (sg6Var != null && sg6Var.c > 0) {
            return this.d.c;
        }
        nmb nmbVar = this.c;
        if (nmbVar != null && (qg6Var = nmbVar.E0) != null) {
            fxbVar = qg6Var.c;
        } else {
            fxbVar = null;
        }
        if (fxbVar != null && (i = fxbVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final boolean S() {
        return true;
    }

    @Override
    public final boolean T(boolean z, float f, a8a a8aVar) {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int U0() {
        fxb fxbVar;
        int i;
        qg6 qg6Var;
        pg6 pg6Var = this.b;
        if (pg6Var instanceof iz9) {
            int i2 = ((iz9) pg6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        sg6 sg6Var = this.d;
        if (sg6Var != null && sg6Var.b > 0) {
            return this.d.b;
        }
        nmb nmbVar = this.c;
        if (nmbVar != null && (qg6Var = nmbVar.E0) != null) {
            fxbVar = qg6Var.c;
        } else {
            fxbVar = null;
        }
        if (fxbVar != null && (i = fxbVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final float Z1() {
        return 0.0f;
    }

    public final void b(pg6 pg6Var) {
        pg6 pg6Var2 = this.b;
        if (pg6Var2 != pg6Var) {
            if (pg6Var2 instanceof iz9) {
                ((iz9) pg6Var2).Y = null;
            }
            this.b = pg6Var;
            if (pg6Var instanceof iz9) {
                ((iz9) pg6Var).Y = new rg6(this, (byte) 0);
            }
        }
    }

    public final void c(boolean z) {
        bmb bmbVar;
        int i;
        nmb nmbVar = this.c;
        if (nmbVar != null && (bmbVar = nmbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            bmbVar.setVisibility(i);
        }
    }

    public final sg6 d() {
        sg6 sg6Var = this.d;
        if (sg6Var == null) {
            sg6 sg6Var2 = new sg6(this);
            this.d = sg6Var2;
            return sg6Var2;
        }
        return sg6Var;
    }

    @Override
    public final boolean d1() {
        pg6 pg6Var = this.b;
        if (pg6Var != null && !pg6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        if (!this.y) {
            this.y = true;
            pg6 pg6Var = this.b;
            if (pg6Var != null) {
                pg6Var.F(0.0f);
            }
        }
    }

    @Override
    public final boolean g1() {
        return true;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final boolean k() {
        return !this.y;
    }

    @Override
    public final void l() {
        if (this.y) {
            this.y = false;
            pg6 pg6Var = this.b;
            if (pg6Var != null) {
                pg6Var.F(1.0f);
            }
        }
    }

    @Override
    public final xo8 m1() {
        return null;
    }

    @Override
    public final long n() {
        return 0L;
    }

    @Override
    public final void o(View view) {
        VideoSink videoSink;
        c(false);
        if (view == this.h) {
            sg6 sg6Var = this.d;
            if (sg6Var != null) {
                sg6Var.a = null;
            }
            pg6 pg6Var = this.b;
            if ((pg6Var instanceof bz9) && (videoSink = this.n) != null) {
                ((bz9) pg6Var).L(videoSink);
            }
            pg6 pg6Var2 = this.b;
            if ((pg6Var2 instanceof iz9) && this.s) {
                ((iz9) pg6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View r0(LaunchActivity launchActivity) {
        int i;
        pg6 pg6Var = this.b;
        if (pg6Var != null) {
            i = pg6Var.e;
        } else {
            i = dlc.t0;
        }
        return new qg6(launchActivity, i);
    }

    @Override
    public final boolean r1() {
        return false;
    }

    @Override
    public final void s0(View view) {
        if (view == this.h) {
            sg6 sg6Var = this.d;
            if (sg6Var != null) {
                sg6Var.a = null;
            }
            this.h = null;
        }
        qg6 qg6Var = (qg6) view;
        fxb fxbVar = qg6Var.c;
        if (fxbVar != null) {
            fxbVar.e();
        }
        qg6Var.y = false;
        qg6Var.f(false, false);
    }

    @Override
    public final int v() {
        return 0;
    }

    @Override
    public final void v1() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        pg6 pg6Var = this.b;
        nmb nmbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        b(null);
        sg6 sg6Var = this.d;
        if (sg6Var != null) {
            sg6Var.a = null;
        }
        en8 en8Var = this.e;
        if (en8Var != null) {
            en8Var.a();
            this.e = null;
        }
        if (z && nmbVar != null) {
            c(false);
            if ((pg6Var instanceof bz9) && (videoSink = this.n) != null) {
                ((bz9) pg6Var).L(videoSink);
            }
            if ((pg6Var instanceof iz9) && this.s) {
                ((iz9) pg6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            vg6 vg6Var = this.f;
            if (vg6Var != null) {
                hn8 hn8Var = vg6Var.a;
                SurfaceTexture surfaceTexture = hn8Var.a;
                hn8Var.a = null;
                this.f = null;
                vg6Var.c(surfaceTexture);
            }
            this.c = null;
            nmbVar.o(false);
            return;
        }
        this.c = null;
        if (pg6Var != null && !pg6Var.w && (nmbVar == null || nmbVar.B0 != pg6Var)) {
            if (!pg6Var.n && pg6Var != pg6.N) {
                pg6Var.h();
            } else {
                pg6Var.d();
            }
        }
        vg6 vg6Var2 = this.f;
        if (vg6Var2 != null) {
            hn8 hn8Var2 = vg6Var2.a;
            SurfaceTexture surfaceTexture2 = hn8Var2.a;
            hn8Var2.a = null;
            this.f = null;
            vg6Var2.c(surfaceTexture2);
        }
    }

    @Override
    public final boolean v2() {
        return true;
    }

    @Override
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            pg6 pg6Var = this.b;
            if ((pg6Var instanceof iz9) && this.s) {
                ((iz9) pg6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            vg6 vg6Var = this.f;
            this.f = null;
            if (vg6Var != null) {
                vg6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        en8 en8Var = this.e;
        this.e = null;
        sg6 sg6Var = this.d;
        if (sg6Var != null) {
            sg6Var.a = null;
        }
        pg6 pg6Var2 = this.b;
        if ((pg6Var2 instanceof bz9) && (videoSink = this.n) != null) {
            ((bz9) pg6Var2).L(videoSink);
        }
        this.n = null;
        if (en8Var != null) {
            en8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final void P0() {
    }

    @Override
    public final void D2(int i) {
    }

    @Override
    public final void W0(float f) {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void m2(int i, ArrayList arrayList) {
    }

    @Override
    public final void p2(Canvas canvas, int i, int i2) {
    }
}

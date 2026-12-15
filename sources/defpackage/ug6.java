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
public final class ug6 implements en8 {
    public static ug6 E;
    public hn8 a;
    public qg6 b;
    public qmb c;
    public tg6 d;
    public fn8 e;
    public wg6 f;
    public rg6 h;
    public VideoSink n;
    public o0a r;
    public boolean s;
    public final sg6 w = new sg6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(qg6 qg6Var) {
        hn8 hn8Var;
        ug6 ug6Var = E;
        if (qg6Var != null && ug6Var != null && ug6Var.b == qg6Var && (hn8Var = ug6Var.a) != null && hn8Var.f() && ug6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void A0(View view) {
        rg6 rg6Var;
        qg6 qg6Var = this.b;
        if (qg6Var != null && view == (rg6Var = this.h)) {
            if (qg6Var instanceof jz9) {
                this.r = ((jz9) qg6Var).U;
                this.s = true;
                rg6Var.a(qg6Var);
            } else {
                cz9 cz9Var = (cz9) qg6Var;
                this.n = cz9Var.b0;
                d().a = this.h.getSink();
                cz9Var.L(d());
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
        qg6 qg6Var;
        qmb qmbVar = this.c;
        if (qmbVar != null && !qmbVar.H0 && (qg6Var = this.b) != null && qmbVar.B0 == qg6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void K0(in8 in8Var) {
        qg6 qg6Var = this.b;
        if (qg6Var == null) {
            return;
        }
        if (qg6Var instanceof jz9) {
            jz9 jz9Var = (jz9) qg6Var;
            this.r = jz9Var.U;
            this.s = true;
            wg6 wg6Var = new wg6(in8Var);
            this.f = wg6Var;
            jz9Var.L(wg6Var);
            return;
        }
        cz9 cz9Var = (cz9) qg6Var;
        this.e = new fn8(in8Var);
        d().a = this.e;
        this.n = cz9Var.b0;
        cz9Var.L(d());
    }

    @Override
    public final void K1(View view) {
        this.h = (rg6) view;
    }

    @Override
    public final int L0() {
        return 0;
    }

    @Override
    public final void O1() {
        LaunchActivity launchActivity;
        qg6 qg6Var = this.b;
        if (qg6Var != null) {
            int i = qg6Var.e;
            if (!qg6Var.w) {
                if (i != glc.t0 && (launchActivity = LaunchActivity.I1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = mj7.s1(i).O1().t(qg6Var.c, qg6Var.b);
                if (t == null) {
                    t = qg6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                hn8 hn8Var = this.a;
                if (hn8Var != null) {
                    hn8Var.b();
                    return;
                }
                return;
            }
        }
        hn8 hn8Var2 = this.a;
        if (hn8Var2 != null) {
            hn8Var2.b();
        }
    }

    @Override
    public final int R1() {
        hxb hxbVar;
        int i;
        rg6 rg6Var;
        qg6 qg6Var = this.b;
        if (qg6Var instanceof jz9) {
            int i2 = ((jz9) qg6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        tg6 tg6Var = this.d;
        if (tg6Var != null && tg6Var.c > 0) {
            return this.d.c;
        }
        qmb qmbVar = this.c;
        if (qmbVar != null && (rg6Var = qmbVar.E0) != null) {
            hxbVar = rg6Var.c;
        } else {
            hxbVar = null;
        }
        if (hxbVar != null && (i = hxbVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final boolean S() {
        return true;
    }

    @Override
    public final boolean T(boolean z, float f, b8a b8aVar) {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int U0() {
        hxb hxbVar;
        int i;
        rg6 rg6Var;
        qg6 qg6Var = this.b;
        if (qg6Var instanceof jz9) {
            int i2 = ((jz9) qg6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        tg6 tg6Var = this.d;
        if (tg6Var != null && tg6Var.b > 0) {
            return this.d.b;
        }
        qmb qmbVar = this.c;
        if (qmbVar != null && (rg6Var = qmbVar.E0) != null) {
            hxbVar = rg6Var.c;
        } else {
            hxbVar = null;
        }
        if (hxbVar != null && (i = hxbVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final float Z1() {
        return 0.0f;
    }

    public final void b(qg6 qg6Var) {
        qg6 qg6Var2 = this.b;
        if (qg6Var2 != qg6Var) {
            if (qg6Var2 instanceof jz9) {
                ((jz9) qg6Var2).Y = null;
            }
            this.b = qg6Var;
            if (qg6Var instanceof jz9) {
                ((jz9) qg6Var).Y = new sg6(this, (byte) 0);
            }
        }
    }

    public final void c(boolean z) {
        emb embVar;
        int i;
        qmb qmbVar = this.c;
        if (qmbVar != null && (embVar = qmbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            embVar.setVisibility(i);
        }
    }

    public final tg6 d() {
        tg6 tg6Var = this.d;
        if (tg6Var == null) {
            tg6 tg6Var2 = new tg6(this);
            this.d = tg6Var2;
            return tg6Var2;
        }
        return tg6Var;
    }

    @Override
    public final boolean d1() {
        qg6 qg6Var = this.b;
        if (qg6Var != null && !qg6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        if (!this.y) {
            this.y = true;
            qg6 qg6Var = this.b;
            if (qg6Var != null) {
                qg6Var.F(0.0f);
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
            qg6 qg6Var = this.b;
            if (qg6Var != null) {
                qg6Var.F(1.0f);
            }
        }
    }

    @Override
    public final yo8 m1() {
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
            tg6 tg6Var = this.d;
            if (tg6Var != null) {
                tg6Var.a = null;
            }
            qg6 qg6Var = this.b;
            if ((qg6Var instanceof cz9) && (videoSink = this.n) != null) {
                ((cz9) qg6Var).L(videoSink);
            }
            qg6 qg6Var2 = this.b;
            if ((qg6Var2 instanceof jz9) && this.s) {
                ((jz9) qg6Var2).L(this.r);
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
        qg6 qg6Var = this.b;
        if (qg6Var != null) {
            i = qg6Var.e;
        } else {
            i = glc.t0;
        }
        return new rg6(launchActivity, i);
    }

    @Override
    public final boolean r1() {
        return false;
    }

    @Override
    public final void s0(View view) {
        if (view == this.h) {
            tg6 tg6Var = this.d;
            if (tg6Var != null) {
                tg6Var.a = null;
            }
            this.h = null;
        }
        rg6 rg6Var = (rg6) view;
        hxb hxbVar = rg6Var.c;
        if (hxbVar != null) {
            hxbVar.e();
        }
        rg6Var.y = false;
        rg6Var.f(false, false);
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
        qg6 qg6Var = this.b;
        qmb qmbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        b(null);
        tg6 tg6Var = this.d;
        if (tg6Var != null) {
            tg6Var.a = null;
        }
        fn8 fn8Var = this.e;
        if (fn8Var != null) {
            fn8Var.a();
            this.e = null;
        }
        if (z && qmbVar != null) {
            c(false);
            if ((qg6Var instanceof cz9) && (videoSink = this.n) != null) {
                ((cz9) qg6Var).L(videoSink);
            }
            if ((qg6Var instanceof jz9) && this.s) {
                ((jz9) qg6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            wg6 wg6Var = this.f;
            if (wg6Var != null) {
                in8 in8Var = wg6Var.a;
                SurfaceTexture surfaceTexture = in8Var.a;
                in8Var.a = null;
                this.f = null;
                wg6Var.c(surfaceTexture);
            }
            this.c = null;
            qmbVar.o(false);
            return;
        }
        this.c = null;
        if (qg6Var != null && !qg6Var.w && (qmbVar == null || qmbVar.B0 != qg6Var)) {
            if (!qg6Var.n && qg6Var != qg6.N) {
                qg6Var.h();
            } else {
                qg6Var.d();
            }
        }
        wg6 wg6Var2 = this.f;
        if (wg6Var2 != null) {
            in8 in8Var2 = wg6Var2.a;
            SurfaceTexture surfaceTexture2 = in8Var2.a;
            in8Var2.a = null;
            this.f = null;
            wg6Var2.c(surfaceTexture2);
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
            qg6 qg6Var = this.b;
            if ((qg6Var instanceof jz9) && this.s) {
                ((jz9) qg6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            wg6 wg6Var = this.f;
            this.f = null;
            if (wg6Var != null) {
                wg6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        fn8 fn8Var = this.e;
        this.e = null;
        tg6 tg6Var = this.d;
        if (tg6Var != null) {
            tg6Var.a = null;
        }
        qg6 qg6Var2 = this.b;
        if ((qg6Var2 instanceof cz9) && (videoSink = this.n) != null) {
            ((cz9) qg6Var2).L(videoSink);
        }
        this.n = null;
        if (fn8Var != null) {
            fn8Var.a();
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

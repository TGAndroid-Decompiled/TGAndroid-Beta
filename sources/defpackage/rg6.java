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
public final class rg6 implements an8 {
    public static rg6 E;
    public dn8 a;
    public ng6 b;
    public gmb c;
    public qg6 d;
    public bn8 e;
    public tg6 f;
    public og6 h;
    public VideoSink n;
    public k0a r;
    public boolean s;
    public final pg6 w = new pg6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(ng6 ng6Var) {
        dn8 dn8Var;
        rg6 rg6Var = E;
        if (ng6Var != null && rg6Var != null && rg6Var.b == ng6Var && (dn8Var = rg6Var.a) != null && dn8Var.f() && rg6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void A0(View view) {
        og6 og6Var;
        ng6 ng6Var = this.b;
        if (ng6Var != null && view == (og6Var = this.h)) {
            if (ng6Var instanceof fz9) {
                this.r = ((fz9) ng6Var).U;
                this.s = true;
                og6Var.a(ng6Var);
            } else {
                yy9 yy9Var = (yy9) ng6Var;
                this.n = yy9Var.b0;
                d().a = this.h.getSink();
                yy9Var.L(d());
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
        ng6 ng6Var;
        gmb gmbVar = this.c;
        if (gmbVar != null && !gmbVar.H0 && (ng6Var = this.b) != null && gmbVar.B0 == ng6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void K0(en8 en8Var) {
        ng6 ng6Var = this.b;
        if (ng6Var == null) {
            return;
        }
        if (ng6Var instanceof fz9) {
            fz9 fz9Var = (fz9) ng6Var;
            this.r = fz9Var.U;
            this.s = true;
            tg6 tg6Var = new tg6(en8Var);
            this.f = tg6Var;
            fz9Var.L(tg6Var);
            return;
        }
        yy9 yy9Var = (yy9) ng6Var;
        this.e = new bn8(en8Var);
        d().a = this.e;
        this.n = yy9Var.b0;
        yy9Var.L(d());
    }

    @Override
    public final void K1(View view) {
        this.h = (og6) view;
    }

    @Override
    public final int L0() {
        return 0;
    }

    @Override
    public final void O1() {
        LaunchActivity launchActivity;
        ng6 ng6Var = this.b;
        if (ng6Var != null) {
            int i = ng6Var.e;
            if (!ng6Var.w) {
                if (i != wkc.t0 && (launchActivity = LaunchActivity.I1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = ij7.s1(i).O1().t(ng6Var.c, ng6Var.b);
                if (t == null) {
                    t = ng6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                dn8 dn8Var = this.a;
                if (dn8Var != null) {
                    dn8Var.b();
                    return;
                }
                return;
            }
        }
        dn8 dn8Var2 = this.a;
        if (dn8Var2 != null) {
            dn8Var2.b();
        }
    }

    @Override
    public final int R1() {
        ywb ywbVar;
        int i;
        og6 og6Var;
        ng6 ng6Var = this.b;
        if (ng6Var instanceof fz9) {
            int i2 = ((fz9) ng6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        qg6 qg6Var = this.d;
        if (qg6Var != null && qg6Var.c > 0) {
            return this.d.c;
        }
        gmb gmbVar = this.c;
        if (gmbVar != null && (og6Var = gmbVar.E0) != null) {
            ywbVar = og6Var.c;
        } else {
            ywbVar = null;
        }
        if (ywbVar != null && (i = ywbVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final boolean S() {
        return true;
    }

    @Override
    public final boolean T(boolean z, float f, x7a x7aVar) {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int U0() {
        ywb ywbVar;
        int i;
        og6 og6Var;
        ng6 ng6Var = this.b;
        if (ng6Var instanceof fz9) {
            int i2 = ((fz9) ng6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        qg6 qg6Var = this.d;
        if (qg6Var != null && qg6Var.b > 0) {
            return this.d.b;
        }
        gmb gmbVar = this.c;
        if (gmbVar != null && (og6Var = gmbVar.E0) != null) {
            ywbVar = og6Var.c;
        } else {
            ywbVar = null;
        }
        if (ywbVar != null && (i = ywbVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final float Z1() {
        return 0.0f;
    }

    public final void b(ng6 ng6Var) {
        ng6 ng6Var2 = this.b;
        if (ng6Var2 != ng6Var) {
            if (ng6Var2 instanceof fz9) {
                ((fz9) ng6Var2).Y = null;
            }
            this.b = ng6Var;
            if (ng6Var instanceof fz9) {
                ((fz9) ng6Var).Y = new pg6(this, (byte) 0);
            }
        }
    }

    public final void c(boolean z) {
        ulb ulbVar;
        int i;
        gmb gmbVar = this.c;
        if (gmbVar != null && (ulbVar = gmbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            ulbVar.setVisibility(i);
        }
    }

    public final qg6 d() {
        qg6 qg6Var = this.d;
        if (qg6Var == null) {
            qg6 qg6Var2 = new qg6(this);
            this.d = qg6Var2;
            return qg6Var2;
        }
        return qg6Var;
    }

    @Override
    public final boolean d1() {
        ng6 ng6Var = this.b;
        if (ng6Var != null && !ng6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        if (!this.y) {
            this.y = true;
            ng6 ng6Var = this.b;
            if (ng6Var != null) {
                ng6Var.F(0.0f);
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
            ng6 ng6Var = this.b;
            if (ng6Var != null) {
                ng6Var.F(1.0f);
            }
        }
    }

    @Override
    public final uo8 m1() {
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
            qg6 qg6Var = this.d;
            if (qg6Var != null) {
                qg6Var.a = null;
            }
            ng6 ng6Var = this.b;
            if ((ng6Var instanceof yy9) && (videoSink = this.n) != null) {
                ((yy9) ng6Var).L(videoSink);
            }
            ng6 ng6Var2 = this.b;
            if ((ng6Var2 instanceof fz9) && this.s) {
                ((fz9) ng6Var2).L(this.r);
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
        ng6 ng6Var = this.b;
        if (ng6Var != null) {
            i = ng6Var.e;
        } else {
            i = wkc.t0;
        }
        return new og6(launchActivity, i);
    }

    @Override
    public final boolean r1() {
        return false;
    }

    @Override
    public final void s0(View view) {
        if (view == this.h) {
            qg6 qg6Var = this.d;
            if (qg6Var != null) {
                qg6Var.a = null;
            }
            this.h = null;
        }
        og6 og6Var = (og6) view;
        ywb ywbVar = og6Var.c;
        if (ywbVar != null) {
            ywbVar.e();
        }
        og6Var.y = false;
        og6Var.f(false, false);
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
        ng6 ng6Var = this.b;
        gmb gmbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        b(null);
        qg6 qg6Var = this.d;
        if (qg6Var != null) {
            qg6Var.a = null;
        }
        bn8 bn8Var = this.e;
        if (bn8Var != null) {
            bn8Var.a();
            this.e = null;
        }
        if (z && gmbVar != null) {
            c(false);
            if ((ng6Var instanceof yy9) && (videoSink = this.n) != null) {
                ((yy9) ng6Var).L(videoSink);
            }
            if ((ng6Var instanceof fz9) && this.s) {
                ((fz9) ng6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            tg6 tg6Var = this.f;
            if (tg6Var != null) {
                en8 en8Var = tg6Var.a;
                SurfaceTexture surfaceTexture = en8Var.a;
                en8Var.a = null;
                this.f = null;
                tg6Var.c(surfaceTexture);
            }
            this.c = null;
            gmbVar.o(false);
            return;
        }
        this.c = null;
        if (ng6Var != null && !ng6Var.w && (gmbVar == null || gmbVar.B0 != ng6Var)) {
            if (!ng6Var.n && ng6Var != ng6.N) {
                ng6Var.h();
            } else {
                ng6Var.d();
            }
        }
        tg6 tg6Var2 = this.f;
        if (tg6Var2 != null) {
            en8 en8Var2 = tg6Var2.a;
            SurfaceTexture surfaceTexture2 = en8Var2.a;
            en8Var2.a = null;
            this.f = null;
            tg6Var2.c(surfaceTexture2);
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
            ng6 ng6Var = this.b;
            if ((ng6Var instanceof fz9) && this.s) {
                ((fz9) ng6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            tg6 tg6Var = this.f;
            this.f = null;
            if (tg6Var != null) {
                tg6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        bn8 bn8Var = this.e;
        this.e = null;
        qg6 qg6Var = this.d;
        if (qg6Var != null) {
            qg6Var.a = null;
        }
        ng6 ng6Var2 = this.b;
        if ((ng6Var2 instanceof yy9) && (videoSink = this.n) != null) {
            ((yy9) ng6Var2).L(videoSink);
        }
        this.n = null;
        if (bn8Var != null) {
            bn8Var.a();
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

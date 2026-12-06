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
public final class re6 implements dl8 {
    public static re6 E;
    public gl8 a;
    public ne6 b;
    public dkb c;
    public qe6 d;
    public el8 e;
    public te6 f;
    public oe6 h;
    public VideoSink n;
    public ty9 r;
    public boolean s;
    public final pe6 w = new pe6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(ne6 ne6Var) {
        gl8 gl8Var;
        re6 re6Var = E;
        if (ne6Var != null && re6Var != null && re6Var.b == ne6Var && (gl8Var = re6Var.a) != null && gl8Var.f() && re6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean H0() {
        return true;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final boolean J(boolean z, float f, f6a f6aVar) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View O(LaunchActivity launchActivity) {
        int i;
        ne6 ne6Var = this.b;
        if (ne6Var != null) {
            i = ne6Var.e;
        } else {
            i = uic.t0;
        }
        return new oe6(launchActivity, i);
    }

    @Override
    public final void P(View view) {
        if (view == this.h) {
            qe6 qe6Var = this.d;
            if (qe6Var != null) {
                qe6Var.a = null;
            }
            this.h = null;
        }
        oe6 oe6Var = (oe6) view;
        tub tubVar = oe6Var.c;
        if (tubVar != null) {
            tubVar.e();
        }
        oe6Var.y = false;
        oe6Var.f(false, false);
    }

    @Override
    public final void S(View view) {
        oe6 oe6Var;
        ne6 ne6Var = this.b;
        if (ne6Var != null && view == (oe6Var = this.h)) {
            if (ne6Var instanceof nx9) {
                this.r = ((nx9) ne6Var).U;
                this.s = true;
                oe6Var.a(ne6Var);
            } else {
                fx9 fx9Var = (fx9) ne6Var;
                this.n = fx9Var.b0;
                e().a = this.h.getSink();
                fx9Var.L(e());
            }
            this.b.F(1.0f);
            d(true);
        }
    }

    @Override
    public final View T() {
        return null;
    }

    @Override
    public final boolean U() {
        ne6 ne6Var;
        dkb dkbVar = this.c;
        if (dkbVar != null && !dkbVar.H0 && (ne6Var = this.b) != null && dkbVar.B0 == ne6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void V(hl8 hl8Var) {
        ne6 ne6Var = this.b;
        if (ne6Var == null) {
            return;
        }
        if (ne6Var instanceof nx9) {
            nx9 nx9Var = (nx9) ne6Var;
            this.r = nx9Var.U;
            this.s = true;
            te6 te6Var = new te6(hl8Var);
            this.f = te6Var;
            nx9Var.L(te6Var);
            return;
        }
        fx9 fx9Var = (fx9) ne6Var;
        this.e = new el8(hl8Var);
        e().a = this.e;
        this.n = fx9Var.b0;
        fx9Var.L(e());
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final int Z() {
        tub tubVar;
        int i;
        oe6 oe6Var;
        ne6 ne6Var = this.b;
        if (ne6Var instanceof nx9) {
            int i2 = ((nx9) ne6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        qe6 qe6Var = this.d;
        if (qe6Var != null && qe6Var.b > 0) {
            return this.d.b;
        }
        dkb dkbVar = this.c;
        if (dkbVar != null && (oe6Var = dkbVar.E0) != null) {
            tubVar = oe6Var.c;
        } else {
            tubVar = null;
        }
        if (tubVar != null && (i = tubVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final void b() {
        if (!this.y) {
            this.y = true;
            ne6 ne6Var = this.b;
            if (ne6Var != null) {
                ne6Var.F(0.0f);
            }
        }
    }

    public final void c(ne6 ne6Var) {
        ne6 ne6Var2 = this.b;
        if (ne6Var2 != ne6Var) {
            if (ne6Var2 instanceof nx9) {
                ((nx9) ne6Var2).Y = null;
            }
            this.b = ne6Var;
            if (ne6Var instanceof nx9) {
                ((nx9) ne6Var).Y = new pe6(this, (byte) 0);
            }
        }
    }

    public final void d(boolean z) {
        rjb rjbVar;
        int i;
        dkb dkbVar = this.c;
        if (dkbVar != null && (rjbVar = dkbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            rjbVar.setVisibility(i);
        }
    }

    @Override
    public final boolean d0() {
        ne6 ne6Var = this.b;
        if (ne6Var != null && !ne6Var.w) {
            return true;
        }
        return false;
    }

    public final qe6 e() {
        qe6 qe6Var = this.d;
        if (qe6Var == null) {
            qe6 qe6Var2 = new qe6(this);
            this.d = qe6Var2;
            return qe6Var2;
        }
        return qe6Var;
    }

    @Override
    public final boolean e0() {
        return true;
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
            ne6 ne6Var = this.b;
            if (ne6Var != null) {
                ne6Var.F(1.0f);
            }
        }
    }

    @Override
    public final xm8 i0() {
        return null;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final void l(View view) {
        VideoSink videoSink;
        d(false);
        if (view == this.h) {
            qe6 qe6Var = this.d;
            if (qe6Var != null) {
                qe6Var.a = null;
            }
            ne6 ne6Var = this.b;
            if ((ne6Var instanceof fx9) && (videoSink = this.n) != null) {
                ((fx9) ne6Var).L(videoSink);
            }
            ne6 ne6Var2 = this.b;
            if ((ne6Var2 instanceof nx9) && this.s) {
                ((nx9) ne6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void m0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        ne6 ne6Var = this.b;
        dkb dkbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        qe6 qe6Var = this.d;
        if (qe6Var != null) {
            qe6Var.a = null;
        }
        el8 el8Var = this.e;
        if (el8Var != null) {
            el8Var.a();
            this.e = null;
        }
        if (z && dkbVar != null) {
            d(false);
            if ((ne6Var instanceof fx9) && (videoSink = this.n) != null) {
                ((fx9) ne6Var).L(videoSink);
            }
            if ((ne6Var instanceof nx9) && this.s) {
                ((nx9) ne6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            te6 te6Var = this.f;
            if (te6Var != null) {
                hl8 hl8Var = te6Var.a;
                SurfaceTexture surfaceTexture = hl8Var.a;
                hl8Var.a = null;
                this.f = null;
                te6Var.c(surfaceTexture);
            }
            this.c = null;
            dkbVar.o(false);
            return;
        }
        this.c = null;
        if (ne6Var != null && !ne6Var.w && (dkbVar == null || dkbVar.B0 != ne6Var)) {
            if (!ne6Var.n && ne6Var != ne6.N) {
                ne6Var.h();
            } else {
                ne6Var.d();
            }
        }
        te6 te6Var2 = this.f;
        if (te6Var2 != null) {
            hl8 hl8Var2 = te6Var2.a;
            SurfaceTexture surfaceTexture2 = hl8Var2.a;
            hl8Var2.a = null;
            this.f = null;
            te6Var2.c(surfaceTexture2);
        }
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            ne6 ne6Var = this.b;
            if ((ne6Var instanceof nx9) && this.s) {
                ((nx9) ne6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            te6 te6Var = this.f;
            this.f = null;
            if (te6Var != null) {
                te6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        el8 el8Var = this.e;
        this.e = null;
        qe6 qe6Var = this.d;
        if (qe6Var != null) {
            qe6Var.a = null;
        }
        ne6 ne6Var2 = this.b;
        if ((ne6Var2 instanceof fx9) && (videoSink = this.n) != null) {
            ((fx9) ne6Var2).L(videoSink);
        }
        this.n = null;
        if (el8Var != null) {
            el8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final void t0(View view) {
        this.h = (oe6) view;
    }

    @Override
    public final void v0() {
        LaunchActivity launchActivity;
        ne6 ne6Var = this.b;
        if (ne6Var != null) {
            int i = ne6Var.e;
            if (!ne6Var.w) {
                if (i != uic.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = qh7.s1(i).O1().t(ne6Var.c, ne6Var.b);
                if (t == null) {
                    t = ne6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                gl8 gl8Var = this.a;
                if (gl8Var != null) {
                    gl8Var.b();
                    return;
                }
                return;
            }
        }
        gl8 gl8Var2 = this.a;
        if (gl8Var2 != null) {
            gl8Var2.b();
        }
    }

    @Override
    public final int x0() {
        tub tubVar;
        int i;
        oe6 oe6Var;
        ne6 ne6Var = this.b;
        if (ne6Var instanceof nx9) {
            int i2 = ((nx9) ne6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        qe6 qe6Var = this.d;
        if (qe6Var != null && qe6Var.c > 0) {
            return this.d.c;
        }
        dkb dkbVar = this.c;
        if (dkbVar != null && (oe6Var = dkbVar.E0) != null) {
            tubVar = oe6Var.c;
        } else {
            tubVar = null;
        }
        if (tubVar != null && (i = tubVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final float y0() {
        return 0.0f;
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void L0(int i) {
    }

    @Override
    public final void a0(float f) {
    }

    @Override
    public final void f(long j) {
    }

    @Override
    public final void A0(int i, ArrayList arrayList) {
    }

    @Override
    public final void E0(Canvas canvas, int i, int i2) {
    }
}

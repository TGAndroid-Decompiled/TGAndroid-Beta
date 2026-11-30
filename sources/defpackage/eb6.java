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
public final class eb6 implements lg8 {
    public static eb6 E;
    public og8 a;
    public ab6 b;
    public cfb c;
    public db6 d;
    public mg8 e;
    public hb6 f;
    public bb6 h;
    public VideoSink n;
    public zt9 r;
    public boolean s;
    public final cb6 w = new cb6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(ab6 ab6Var) {
        og8 og8Var;
        eb6 eb6Var = E;
        if (ab6Var != null && eb6Var != null && eb6Var.b == ab6Var && (og8Var = eb6Var.a) != null && og8Var.f() && eb6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean A0() {
        return true;
    }

    @Override
    public final boolean E() {
        return true;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final boolean G(boolean z, float f, n1a n1aVar) {
        return false;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void J(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View K(LaunchActivity launchActivity) {
        int i;
        ab6 ab6Var = this.b;
        if (ab6Var != null) {
            i = ab6Var.e;
        } else {
            i = pdc.t0;
        }
        return new bb6(launchActivity, i);
    }

    @Override
    public final void L(View view) {
        if (view == this.h) {
            db6 db6Var = this.d;
            if (db6Var != null) {
                db6Var.a = null;
            }
            this.h = null;
        }
        bb6 bb6Var = (bb6) view;
        rpb rpbVar = bb6Var.c;
        if (rpbVar != null) {
            rpbVar.e();
        }
        bb6Var.y = false;
        bb6Var.f(false, false);
    }

    @Override
    public final void N(View view) {
        bb6 bb6Var;
        ab6 ab6Var = this.b;
        if (ab6Var != null && view == (bb6Var = this.h)) {
            if (ab6Var instanceof us9) {
                this.r = ((us9) ab6Var).U;
                this.s = true;
                bb6Var.a(ab6Var);
            } else {
                ns9 ns9Var = (ns9) ab6Var;
                this.n = ns9Var.b0;
                e().a = this.h.getSink();
                ns9Var.L(e());
            }
            this.b.F(1.0f);
            d(true);
        }
    }

    @Override
    public final View P() {
        return null;
    }

    @Override
    public final boolean Q() {
        ab6 ab6Var;
        cfb cfbVar = this.c;
        if (cfbVar != null && !cfbVar.H0 && (ab6Var = this.b) != null && cfbVar.B0 == ab6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void R(pg8 pg8Var) {
        ab6 ab6Var = this.b;
        if (ab6Var == null) {
            return;
        }
        if (ab6Var instanceof us9) {
            us9 us9Var = (us9) ab6Var;
            this.r = us9Var.U;
            this.s = true;
            hb6 hb6Var = new hb6(pg8Var);
            this.f = hb6Var;
            us9Var.L(hb6Var);
            return;
        }
        ns9 ns9Var = (ns9) ab6Var;
        this.e = new mg8(pg8Var);
        e().a = this.e;
        this.n = ns9Var.b0;
        ns9Var.L(e());
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final int U() {
        rpb rpbVar;
        int i;
        bb6 bb6Var;
        ab6 ab6Var = this.b;
        if (ab6Var instanceof us9) {
            int i2 = ((us9) ab6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        db6 db6Var = this.d;
        if (db6Var != null && db6Var.b > 0) {
            return this.d.b;
        }
        cfb cfbVar = this.c;
        if (cfbVar != null && (bb6Var = cfbVar.E0) != null) {
            rpbVar = bb6Var.c;
        } else {
            rpbVar = null;
        }
        if (rpbVar != null && (i = rpbVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean X() {
        ab6 ab6Var = this.b;
        if (ab6Var != null && !ab6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Y() {
        return true;
    }

    @Override
    public final fi8 a0() {
        return null;
    }

    @Override
    public final void b() {
        if (!this.y) {
            this.y = true;
            ab6 ab6Var = this.b;
            if (ab6Var != null) {
                ab6Var.F(0.0f);
            }
        }
    }

    public final void c(ab6 ab6Var) {
        ab6 ab6Var2 = this.b;
        if (ab6Var2 != ab6Var) {
            if (ab6Var2 instanceof us9) {
                ((us9) ab6Var2).Y = null;
            }
            this.b = ab6Var;
            if (ab6Var instanceof us9) {
                ((us9) ab6Var).Y = new cb6(this, (byte) 0);
            }
        }
    }

    public final void d(boolean z) {
        qeb qebVar;
        int i;
        cfb cfbVar = this.c;
        if (cfbVar != null && (qebVar = cfbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            qebVar.setVisibility(i);
        }
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final db6 e() {
        db6 db6Var = this.d;
        if (db6Var == null) {
            db6 db6Var2 = new db6(this);
            this.d = db6Var2;
            return db6Var2;
        }
        return db6Var;
    }

    @Override
    public final void g0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        ab6 ab6Var = this.b;
        cfb cfbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        db6 db6Var = this.d;
        if (db6Var != null) {
            db6Var.a = null;
        }
        mg8 mg8Var = this.e;
        if (mg8Var != null) {
            mg8Var.a();
            this.e = null;
        }
        if (z && cfbVar != null) {
            d(false);
            if ((ab6Var instanceof ns9) && (videoSink = this.n) != null) {
                ((ns9) ab6Var).L(videoSink);
            }
            if ((ab6Var instanceof us9) && this.s) {
                ((us9) ab6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            hb6 hb6Var = this.f;
            if (hb6Var != null) {
                pg8 pg8Var = hb6Var.a;
                SurfaceTexture surfaceTexture = pg8Var.a;
                pg8Var.a = null;
                this.f = null;
                hb6Var.c(surfaceTexture);
            }
            this.c = null;
            cfbVar.o(false);
            return;
        }
        this.c = null;
        if (ab6Var != null && !ab6Var.w && (cfbVar == null || cfbVar.B0 != ab6Var)) {
            if (!ab6Var.n && ab6Var != ab6.N) {
                ab6Var.h();
            } else {
                ab6Var.d();
            }
        }
        hb6 hb6Var2 = this.f;
        if (hb6Var2 != null) {
            pg8 pg8Var2 = hb6Var2.a;
            SurfaceTexture surfaceTexture2 = pg8Var2.a;
            pg8Var2.a = null;
            this.f = null;
            hb6Var2.c(surfaceTexture2);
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
            ab6 ab6Var = this.b;
            if (ab6Var != null) {
                ab6Var.F(1.0f);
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
            db6 db6Var = this.d;
            if (db6Var != null) {
                db6Var.a = null;
            }
            ab6 ab6Var = this.b;
            if ((ab6Var instanceof ns9) && (videoSink = this.n) != null) {
                ((ns9) ab6Var).L(videoSink);
            }
            ab6 ab6Var2 = this.b;
            if ((ab6Var2 instanceof us9) && this.s) {
                ((us9) ab6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void o0(View view) {
        this.h = (bb6) view;
    }

    @Override
    public final void p0() {
        LaunchActivity launchActivity;
        ab6 ab6Var = this.b;
        if (ab6Var != null) {
            int i = ab6Var.e;
            if (!ab6Var.w) {
                if (i != pdc.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = ce7.s1(i).O1().t(ab6Var.c, ab6Var.b);
                if (t == null) {
                    t = ab6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                og8 og8Var = this.a;
                if (og8Var != null) {
                    og8Var.b();
                    return;
                }
                return;
            }
        }
        og8 og8Var2 = this.a;
        if (og8Var2 != null) {
            og8Var2.b();
        }
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final int q0() {
        rpb rpbVar;
        int i;
        bb6 bb6Var;
        ab6 ab6Var = this.b;
        if (ab6Var instanceof us9) {
            int i2 = ((us9) ab6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        db6 db6Var = this.d;
        if (db6Var != null && db6Var.c > 0) {
            return this.d.c;
        }
        cfb cfbVar = this.c;
        if (cfbVar != null && (bb6Var = cfbVar.E0) != null) {
            rpbVar = bb6Var.c;
        } else {
            rpbVar = null;
        }
        if (rpbVar != null && (i = rpbVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final float r0() {
        return 0.0f;
    }

    @Override
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            ab6 ab6Var = this.b;
            if ((ab6Var instanceof us9) && this.s) {
                ((us9) ab6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            hb6 hb6Var = this.f;
            this.f = null;
            if (hb6Var != null) {
                hb6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        mg8 mg8Var = this.e;
        this.e = null;
        db6 db6Var = this.d;
        if (db6Var != null) {
            db6Var.a = null;
        }
        ab6 ab6Var2 = this.b;
        if ((ab6Var2 instanceof ns9) && (videoSink = this.n) != null) {
            ((ns9) ab6Var2).L(videoSink);
        }
        this.n = null;
        if (mg8Var != null) {
            mg8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void G0(int i) {
    }

    @Override
    public final void V(float f) {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}

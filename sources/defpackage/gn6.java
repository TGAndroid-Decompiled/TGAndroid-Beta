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
public final class gn6 implements iu8 {
    public static gn6 H;
    public lu8 a;
    public cn6 b;
    public nvb c;
    public fn6 d;
    public ju8 e;
    public in6 f;
    public dn6 h;
    public VideoSink n;
    public r8a r;
    public boolean s;
    public final en6 w = new en6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean b(cn6 cn6Var) {
        lu8 lu8Var;
        gn6 gn6Var = H;
        if (cn6Var != null && gn6Var != null && gn6Var.b == cn6Var && (lu8Var = gn6Var.a) != null && lu8Var.f() && gn6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean D0() {
        return true;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final View H(LaunchActivity launchActivity) {
        int i;
        cn6 cn6Var = this.b;
        if (cn6Var != null) {
            i = cn6Var.e;
        } else {
            i = yuc.w0;
        }
        return new dn6(launchActivity, i);
    }

    @Override
    public final void I(View view) {
        if (view == this.h) {
            fn6 fn6Var = this.d;
            if (fn6Var != null) {
                fn6Var.a = null;
            }
            this.h = null;
        }
        dn6 dn6Var = (dn6) view;
        g6c g6cVar = dn6Var.c;
        if (g6cVar != null) {
            g6cVar.e();
        }
        dn6Var.y = false;
        dn6Var.f(false, false);
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final void O(View view) {
        dn6 dn6Var;
        cn6 cn6Var = this.b;
        if (cn6Var != null && view == (dn6Var = this.h)) {
            if (cn6Var instanceof l7a) {
                this.r = ((l7a) cn6Var).X;
                this.s = true;
                dn6Var.a(cn6Var);
            } else {
                e7a e7aVar = (e7a) cn6Var;
                this.n = e7aVar.e0;
                f().a = this.h.getSink();
                e7aVar.L(f());
            }
            this.b.F(1.0f);
            e(true);
        }
    }

    @Override
    public final View Q() {
        return null;
    }

    @Override
    public final boolean R() {
        cn6 cn6Var;
        nvb nvbVar = this.c;
        if (nvbVar != null && !nvbVar.K0 && (cn6Var = this.b) != null && nvbVar.E0 == cn6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void S(mu8 mu8Var) {
        cn6 cn6Var = this.b;
        if (cn6Var == null) {
            return;
        }
        if (cn6Var instanceof l7a) {
            l7a l7aVar = (l7a) cn6Var;
            this.r = l7aVar.X;
            this.s = true;
            in6 in6Var = new in6(mu8Var);
            this.f = in6Var;
            l7aVar.L(in6Var);
            return;
        }
        e7a e7aVar = (e7a) cn6Var;
        this.e = new ju8(mu8Var);
        f().a = this.e;
        this.n = e7aVar.e0;
        e7aVar.L(f());
    }

    @Override
    public final int T() {
        return 0;
    }

    @Override
    public final int Y() {
        g6c g6cVar;
        int i;
        dn6 dn6Var;
        cn6 cn6Var = this.b;
        if (cn6Var instanceof l7a) {
            int i2 = ((l7a) cn6Var).Z;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        fn6 fn6Var = this.d;
        if (fn6Var != null && fn6Var.b > 0) {
            return this.d.b;
        }
        nvb nvbVar = this.c;
        if (nvbVar != null && (dn6Var = nvbVar.H0) != null) {
            g6cVar = dn6Var.c;
        } else {
            g6cVar = null;
        }
        if (g6cVar != null && (i = g6cVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final void a() {
        if (!this.y) {
            this.y = true;
            cn6 cn6Var = this.b;
            if (cn6Var != null) {
                cn6Var.F(0.0f);
            }
        }
    }

    @Override
    public final boolean a0() {
        cn6 cn6Var = this.b;
        if (cn6Var != null && !cn6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final ew8 c0() {
        return null;
    }

    public final void d(cn6 cn6Var) {
        cn6 cn6Var2 = this.b;
        if (cn6Var2 != cn6Var) {
            if (cn6Var2 instanceof l7a) {
                ((l7a) cn6Var2).b0 = null;
            }
            this.b = cn6Var;
            if (cn6Var instanceof l7a) {
                ((l7a) cn6Var).b0 = new en6(this, (byte) 0);
            }
        }
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final void e(boolean z) {
        bvb bvbVar;
        int i;
        nvb nvbVar = this.c;
        if (nvbVar != null && (bvbVar = nvbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            bvbVar.setVisibility(i);
        }
    }

    public final fn6 f() {
        fn6 fn6Var = this.d;
        if (fn6Var == null) {
            fn6 fn6Var2 = new fn6(this);
            this.d = fn6Var2;
            return fn6Var2;
        }
        return fn6Var;
    }

    @Override
    public final boolean g() {
        return !this.y;
    }

    @Override
    public final void g0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        cn6 cn6Var = this.b;
        nvb nvbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        d(null);
        fn6 fn6Var = this.d;
        if (fn6Var != null) {
            fn6Var.a = null;
        }
        ju8 ju8Var = this.e;
        if (ju8Var != null) {
            ju8Var.a();
            this.e = null;
        }
        if (z && nvbVar != null) {
            e(false);
            if ((cn6Var instanceof e7a) && (videoSink = this.n) != null) {
                ((e7a) cn6Var).L(videoSink);
            }
            if ((cn6Var instanceof l7a) && this.s) {
                ((l7a) cn6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            in6 in6Var = this.f;
            if (in6Var != null) {
                mu8 mu8Var = in6Var.a;
                SurfaceTexture surfaceTexture = mu8Var.a;
                mu8Var.a = null;
                this.f = null;
                in6Var.c(surfaceTexture);
            }
            this.c = null;
            nvbVar.o(false);
            return;
        }
        this.c = null;
        if (cn6Var != null && !cn6Var.w && (nvbVar == null || nvbVar.E0 != cn6Var)) {
            if (!cn6Var.n && cn6Var != cn6.Q) {
                cn6Var.h();
            } else {
                cn6Var.d();
            }
        }
        in6 in6Var2 = this.f;
        if (in6Var2 != null) {
            mu8 mu8Var2 = in6Var2.a;
            SurfaceTexture surfaceTexture2 = mu8Var2.a;
            mu8Var2.a = null;
            this.f = null;
            in6Var2.c(surfaceTexture2);
        }
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void i() {
        if (this.y) {
            this.y = false;
            cn6 cn6Var = this.b;
            if (cn6Var != null) {
                cn6Var.F(1.0f);
            }
        }
    }

    @Override
    public final void j0(View view) {
        this.h = (dn6) view;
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
            fn6 fn6Var = this.d;
            if (fn6Var != null) {
                fn6Var.a = null;
            }
            cn6 cn6Var = this.b;
            if ((cn6Var instanceof e7a) && (videoSink = this.n) != null) {
                ((e7a) cn6Var).L(videoSink);
            }
            cn6 cn6Var2 = this.b;
            if ((cn6Var2 instanceof l7a) && this.s) {
                ((l7a) cn6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void n0() {
        LaunchActivity launchActivity;
        cn6 cn6Var = this.b;
        if (cn6Var != null) {
            int i = cn6Var.e;
            if (!cn6Var.w) {
                if (i != yuc.w0 && (launchActivity = LaunchActivity.N1) != null) {
                    launchActivity.P0(i);
                }
                e T = LaunchActivity.T();
                TL_stories.StoryItem t = cq7.w1(i).S1().t(cn6Var.c, cn6Var.b);
                if (t == null) {
                    t = cn6Var.a;
                }
                if (T != null && t != null && T.getContext() != null) {
                    T.getOrCreateStoryViewer().E(i, T.getContext(), t, null);
                    return;
                }
                lu8 lu8Var = this.a;
                if (lu8Var != null) {
                    lu8Var.b();
                    return;
                }
                return;
            }
        }
        lu8 lu8Var2 = this.a;
        if (lu8Var2 != null) {
            lu8Var2.b();
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final int q0() {
        g6c g6cVar;
        int i;
        dn6 dn6Var;
        cn6 cn6Var = this.b;
        if (cn6Var instanceof l7a) {
            int i2 = ((l7a) cn6Var).a0;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        fn6 fn6Var = this.d;
        if (fn6Var != null && fn6Var.c > 0) {
            return this.d.c;
        }
        nvb nvbVar = this.c;
        if (nvbVar != null && (dn6Var = nvbVar.H0) != null) {
            g6cVar = dn6Var.c;
        } else {
            g6cVar = null;
        }
        if (g6cVar != null && (i = g6cVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            cn6 cn6Var = this.b;
            if ((cn6Var instanceof l7a) && this.s) {
                ((l7a) cn6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            in6 in6Var = this.f;
            this.f = null;
            if (in6Var != null) {
                in6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        ju8 ju8Var = this.e;
        this.e = null;
        fn6 fn6Var = this.d;
        if (fn6Var != null) {
            fn6Var.a = null;
        }
        cn6 cn6Var2 = this.b;
        if ((cn6Var2 instanceof e7a) && (videoSink = this.n) != null) {
            ((e7a) cn6Var2).L(videoSink);
        }
        this.n = null;
        if (ju8Var != null) {
            ju8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final o5a s0() {
        return null;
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
    public final boolean z(boolean z, float f, lga lgaVar) {
        return false;
    }

    @Override
    public final void W() {
    }

    @Override
    public final void F0(int i) {
    }

    @Override
    public final void Z(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override
    public final void z0(Canvas canvas, int i, int i2) {
    }
}

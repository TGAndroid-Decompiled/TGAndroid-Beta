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
public final class jn6 implements iv8 {
    public static jn6 H;
    public lv8 a;
    public fn6 b;
    public lwb c;
    public in6 d;
    public jv8 e;
    public ln6 f;
    public gn6 h;
    public VideoSink n;
    public r9a r;
    public boolean s;
    public final hn6 w = new hn6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean b(fn6 fn6Var) {
        lv8 lv8Var;
        jn6 jn6Var = H;
        if (fn6Var != null && jn6Var != null && jn6Var.b == fn6Var && (lv8Var = jn6Var.a) != null && lv8Var.f() && jn6Var.a.c != 0) {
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
    public final boolean C0() {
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
        fn6 fn6Var = this.b;
        if (fn6Var != null) {
            i = fn6Var.e;
        } else {
            i = hwc.w0;
        }
        return new gn6(launchActivity, i);
    }

    @Override
    public final void I(View view) {
        if (view == this.h) {
            in6 in6Var = this.d;
            if (in6Var != null) {
                in6Var.a = null;
            }
            this.h = null;
        }
        gn6 gn6Var = (gn6) view;
        n7c n7cVar = gn6Var.c;
        if (n7cVar != null) {
            n7cVar.e();
        }
        gn6Var.y = false;
        gn6Var.f(false, false);
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final void O(View view) {
        gn6 gn6Var;
        fn6 fn6Var = this.b;
        if (fn6Var != null && view == (gn6Var = this.h)) {
            if (fn6Var instanceof l8a) {
                this.r = ((l8a) fn6Var).X;
                this.s = true;
                gn6Var.a(fn6Var);
            } else {
                e8a e8aVar = (e8a) fn6Var;
                this.n = e8aVar.e0;
                f().a = this.h.getSink();
                e8aVar.L(f());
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
        fn6 fn6Var;
        lwb lwbVar = this.c;
        if (lwbVar != null && !lwbVar.K0 && (fn6Var = this.b) != null && lwbVar.E0 == fn6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void S(mv8 mv8Var) {
        fn6 fn6Var = this.b;
        if (fn6Var == null) {
            return;
        }
        if (fn6Var instanceof l8a) {
            l8a l8aVar = (l8a) fn6Var;
            this.r = l8aVar.X;
            this.s = true;
            ln6 ln6Var = new ln6(mv8Var);
            this.f = ln6Var;
            l8aVar.L(ln6Var);
            return;
        }
        e8a e8aVar = (e8a) fn6Var;
        this.e = new jv8(mv8Var);
        f().a = this.e;
        this.n = e8aVar.e0;
        e8aVar.L(f());
    }

    @Override
    public final int T() {
        return 0;
    }

    @Override
    public final int Y() {
        n7c n7cVar;
        int i;
        gn6 gn6Var;
        fn6 fn6Var = this.b;
        if (fn6Var instanceof l8a) {
            int i2 = ((l8a) fn6Var).Z;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        in6 in6Var = this.d;
        if (in6Var != null && in6Var.b > 0) {
            return this.d.b;
        }
        lwb lwbVar = this.c;
        if (lwbVar != null && (gn6Var = lwbVar.H0) != null) {
            n7cVar = gn6Var.c;
        } else {
            n7cVar = null;
        }
        if (n7cVar != null && (i = n7cVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final void a() {
        if (!this.y) {
            this.y = true;
            fn6 fn6Var = this.b;
            if (fn6Var != null) {
                fn6Var.F(0.0f);
            }
        }
    }

    @Override
    public final boolean a0() {
        fn6 fn6Var = this.b;
        if (fn6Var != null && !fn6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final ex8 c0() {
        return null;
    }

    public final void d(fn6 fn6Var) {
        fn6 fn6Var2 = this.b;
        if (fn6Var2 != fn6Var) {
            if (fn6Var2 instanceof l8a) {
                ((l8a) fn6Var2).b0 = null;
            }
            this.b = fn6Var;
            if (fn6Var instanceof l8a) {
                ((l8a) fn6Var).b0 = new hn6(this, (byte) 0);
            }
        }
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final void e(boolean z) {
        zvb zvbVar;
        int i;
        lwb lwbVar = this.c;
        if (lwbVar != null && (zvbVar = lwbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            zvbVar.setVisibility(i);
        }
    }

    public final in6 f() {
        in6 in6Var = this.d;
        if (in6Var == null) {
            in6 in6Var2 = new in6(this);
            this.d = in6Var2;
            return in6Var2;
        }
        return in6Var;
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
        boolean z;
        VideoSink videoSink;
        this.y = false;
        fn6 fn6Var = this.b;
        lwb lwbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        d(null);
        in6 in6Var = this.d;
        if (in6Var != null) {
            in6Var.a = null;
        }
        jv8 jv8Var = this.e;
        if (jv8Var != null) {
            jv8Var.a();
            this.e = null;
        }
        if (z && lwbVar != null) {
            e(false);
            if ((fn6Var instanceof e8a) && (videoSink = this.n) != null) {
                ((e8a) fn6Var).L(videoSink);
            }
            if ((fn6Var instanceof l8a) && this.s) {
                ((l8a) fn6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            ln6 ln6Var = this.f;
            if (ln6Var != null) {
                mv8 mv8Var = ln6Var.a;
                SurfaceTexture surfaceTexture = mv8Var.a;
                mv8Var.a = null;
                this.f = null;
                ln6Var.c(surfaceTexture);
            }
            this.c = null;
            lwbVar.o(false);
            return;
        }
        this.c = null;
        if (fn6Var != null && !fn6Var.w && (lwbVar == null || lwbVar.E0 != fn6Var)) {
            if (!fn6Var.n && fn6Var != fn6.Q) {
                fn6Var.h();
            } else {
                fn6Var.d();
            }
        }
        ln6 ln6Var2 = this.f;
        if (ln6Var2 != null) {
            mv8 mv8Var2 = ln6Var2.a;
            SurfaceTexture surfaceTexture2 = mv8Var2.a;
            mv8Var2.a = null;
            this.f = null;
            ln6Var2.c(surfaceTexture2);
        }
    }

    @Override
    public final void i() {
        if (this.y) {
            this.y = false;
            fn6 fn6Var = this.b;
            if (fn6Var != null) {
                fn6Var.F(1.0f);
            }
        }
    }

    @Override
    public final void j0(View view) {
        this.h = (gn6) view;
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
            in6 in6Var = this.d;
            if (in6Var != null) {
                in6Var.a = null;
            }
            fn6 fn6Var = this.b;
            if ((fn6Var instanceof e8a) && (videoSink = this.n) != null) {
                ((e8a) fn6Var).L(videoSink);
            }
            fn6 fn6Var2 = this.b;
            if ((fn6Var2 instanceof l8a) && this.s) {
                ((l8a) fn6Var2).L(this.r);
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
        fn6 fn6Var = this.b;
        if (fn6Var != null) {
            int i = fn6Var.e;
            if (!fn6Var.w) {
                if (i != hwc.w0 && (launchActivity = LaunchActivity.O1) != null) {
                    launchActivity.P0(i);
                }
                e T = LaunchActivity.T();
                TL_stories.StoryItem t = pq7.v1(i).R1().t(fn6Var.c, fn6Var.b);
                if (t == null) {
                    t = fn6Var.a;
                }
                if (T != null && t != null && T.getContext() != null) {
                    T.getOrCreateStoryViewer().E(i, T.getContext(), t, null);
                    return;
                }
                lv8 lv8Var = this.a;
                if (lv8Var != null) {
                    lv8Var.b();
                    return;
                }
                return;
            }
        }
        lv8 lv8Var2 = this.a;
        if (lv8Var2 != null) {
            lv8Var2.b();
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final int p0() {
        n7c n7cVar;
        int i;
        gn6 gn6Var;
        fn6 fn6Var = this.b;
        if (fn6Var instanceof l8a) {
            int i2 = ((l8a) fn6Var).a0;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        in6 in6Var = this.d;
        if (in6Var != null && in6Var.c > 0) {
            return this.d.c;
        }
        lwb lwbVar = this.c;
        if (lwbVar != null && (gn6Var = lwbVar.H0) != null) {
            n7cVar = gn6Var.c;
        } else {
            n7cVar = null;
        }
        if (n7cVar != null && (i = n7cVar.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            fn6 fn6Var = this.b;
            if ((fn6Var instanceof l8a) && this.s) {
                ((l8a) fn6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            ln6 ln6Var = this.f;
            this.f = null;
            if (ln6Var != null) {
                ln6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        jv8 jv8Var = this.e;
        this.e = null;
        in6 in6Var = this.d;
        if (in6Var != null) {
            in6Var.a = null;
        }
        fn6 fn6Var2 = this.b;
        if ((fn6Var2 instanceof e8a) && (videoSink = this.n) != null) {
            ((e8a) fn6Var2).L(videoSink);
        }
        this.n = null;
        if (jv8Var != null) {
            jv8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final p6a s0() {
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
    public final boolean z(boolean z, float f, lha lhaVar) {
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

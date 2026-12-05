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
public final class me6 implements wk8 {
    public static me6 E;
    public zk8 a;
    public ie6 b;
    public ujb c;
    public le6 d;
    public xk8 e;
    public oe6 f;
    public je6 h;
    public VideoSink n;
    public iy9 r;
    public boolean s;
    public final ke6 w = new ke6(this, (byte) 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(ie6 ie6Var) {
        zk8 zk8Var;
        me6 me6Var = E;
        if (ie6Var != null && me6Var != null && me6Var.b == ie6Var && (zk8Var = me6Var.a) != null && zk8Var.f() && me6Var.a.c != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean A(boolean z, float f, v5a v5aVar) {
        return false;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        int i;
        ie6 ie6Var = this.b;
        if (ie6Var != null) {
            i = ie6Var.e;
        } else {
            i = nic.t0;
        }
        return new je6(launchActivity, i);
    }

    @Override
    public final void G(View view) {
        if (view == this.h) {
            le6 le6Var = this.d;
            if (le6Var != null) {
                le6Var.a = null;
            }
            this.h = null;
        }
        je6 je6Var = (je6) view;
        mub mubVar = je6Var.c;
        if (mubVar != null) {
            mubVar.e();
        }
        je6Var.y = false;
        je6Var.f(false, false);
    }

    @Override
    public final void J(View view) {
        je6 je6Var;
        ie6 ie6Var = this.b;
        if (ie6Var != null && view == (je6Var = this.h)) {
            if (ie6Var instanceof cx9) {
                this.r = ((cx9) ie6Var).U;
                this.s = true;
                je6Var.a(ie6Var);
            } else {
                uw9 uw9Var = (uw9) ie6Var;
                this.n = uw9Var.b0;
                f().a = this.h.getSink();
                uw9Var.L(f());
            }
            this.b.F(1.0f);
            e(true);
        }
    }

    @Override
    public final View K() {
        return null;
    }

    @Override
    public final boolean L() {
        ie6 ie6Var;
        ujb ujbVar = this.c;
        if (ujbVar != null && !ujbVar.H0 && (ie6Var = this.b) != null && ujbVar.B0 == ie6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final void M(al8 al8Var) {
        ie6 ie6Var = this.b;
        if (ie6Var == null) {
            return;
        }
        if (ie6Var instanceof cx9) {
            cx9 cx9Var = (cx9) ie6Var;
            this.r = cx9Var.U;
            this.s = true;
            oe6 oe6Var = new oe6(al8Var);
            this.f = oe6Var;
            cx9Var.L(oe6Var);
            return;
        }
        uw9 uw9Var = (uw9) ie6Var;
        this.e = new xk8(al8Var);
        f().a = this.e;
        this.n = uw9Var.b0;
        uw9Var.L(f());
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int Q() {
        mub mubVar;
        int i;
        je6 je6Var;
        ie6 ie6Var = this.b;
        if (ie6Var instanceof cx9) {
            int i2 = ((cx9) ie6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        le6 le6Var = this.d;
        if (le6Var != null && le6Var.b > 0) {
            return this.d.b;
        }
        ujb ujbVar = this.c;
        if (ujbVar != null && (je6Var = ujbVar.E0) != null) {
            mubVar = je6Var.c;
        } else {
            mubVar = null;
        }
        if (mubVar != null && (i = mubVar.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean T() {
        ie6 ie6Var = this.b;
        if (ie6Var != null && !ie6Var.w) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final qm8 Y() {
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
            ie6 ie6Var = this.b;
            if (ie6Var != null) {
                ie6Var.F(0.0f);
            }
        }
    }

    public final void c(ie6 ie6Var) {
        ie6 ie6Var2 = this.b;
        if (ie6Var2 != ie6Var) {
            if (ie6Var2 instanceof cx9) {
                ((cx9) ie6Var2).Y = null;
            }
            this.b = ie6Var;
            if (ie6Var instanceof cx9) {
                ((cx9) ie6Var).Y = new ke6(this, (byte) 0);
            }
        }
    }

    @Override
    public final void c0() {
        boolean z;
        VideoSink videoSink;
        this.y = false;
        ie6 ie6Var = this.b;
        ujb ujbVar = this.c;
        if (this.h == null && this.n == null && !this.s) {
            z = false;
        } else {
            z = true;
        }
        this.a = null;
        c(null);
        le6 le6Var = this.d;
        if (le6Var != null) {
            le6Var.a = null;
        }
        xk8 xk8Var = this.e;
        if (xk8Var != null) {
            xk8Var.a();
            this.e = null;
        }
        if (z && ujbVar != null) {
            e(false);
            if ((ie6Var instanceof uw9) && (videoSink = this.n) != null) {
                ((uw9) ie6Var).L(videoSink);
            }
            if ((ie6Var instanceof cx9) && this.s) {
                ((cx9) ie6Var).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            oe6 oe6Var = this.f;
            if (oe6Var != null) {
                al8 al8Var = oe6Var.a;
                SurfaceTexture surfaceTexture = al8Var.a;
                al8Var.a = null;
                this.f = null;
                oe6Var.c(surfaceTexture);
            }
            this.c = null;
            ujbVar.o(false);
            return;
        }
        this.c = null;
        if (ie6Var != null && !ie6Var.w && (ujbVar == null || ujbVar.B0 != ie6Var)) {
            if (!ie6Var.n && ie6Var != ie6.N) {
                ie6Var.h();
            } else {
                ie6Var.d();
            }
        }
        oe6 oe6Var2 = this.f;
        if (oe6Var2 != null) {
            al8 al8Var2 = oe6Var2.a;
            SurfaceTexture surfaceTexture2 = al8Var2.a;
            al8Var2.a = null;
            this.f = null;
            oe6Var2.c(surfaceTexture2);
        }
    }

    public final void e(boolean z) {
        ijb ijbVar;
        int i;
        ujb ujbVar = this.c;
        if (ujbVar != null && (ijbVar = ujbVar.s) != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            ijbVar.setVisibility(i);
        }
    }

    public final le6 f() {
        le6 le6Var = this.d;
        if (le6Var == null) {
            le6 le6Var2 = new le6(this);
            this.d = le6Var2;
            return le6Var2;
        }
        return le6Var;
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
    public final void j() {
        if (this.y) {
            this.y = false;
            ie6 ie6Var = this.b;
            if (ie6Var != null) {
                ie6Var.F(1.0f);
            }
        }
    }

    @Override
    public final void j0(View view) {
        this.h = (je6) view;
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
            le6 le6Var = this.d;
            if (le6Var != null) {
                le6Var.a = null;
            }
            ie6 ie6Var = this.b;
            if ((ie6Var instanceof uw9) && (videoSink = this.n) != null) {
                ((uw9) ie6Var).L(videoSink);
            }
            ie6 ie6Var2 = this.b;
            if ((ie6Var2 instanceof cx9) && this.s) {
                ((cx9) ie6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override
    public final void l0() {
        LaunchActivity launchActivity;
        ie6 ie6Var = this.b;
        if (ie6Var != null) {
            int i = ie6Var.e;
            if (!ie6Var.w) {
                if (i != nic.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = kh7.s1(i).O1().t(ie6Var.c, ie6Var.b);
                if (t == null) {
                    t = ie6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                zk8 zk8Var = this.a;
                if (zk8Var != null) {
                    zk8Var.b();
                    return;
                }
                return;
            }
        }
        zk8 zk8Var2 = this.a;
        if (zk8Var2 != null) {
            zk8Var2.b();
        }
    }

    @Override
    public final int n0() {
        mub mubVar;
        int i;
        je6 je6Var;
        ie6 ie6Var = this.b;
        if (ie6Var instanceof cx9) {
            int i2 = ((cx9) ie6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        le6 le6Var = this.d;
        if (le6Var != null && le6Var.c > 0) {
            return this.d.c;
        }
        ujb ujbVar = this.c;
        if (ujbVar != null && (je6Var = ujbVar.E0) != null) {
            mubVar = je6Var.c;
        } else {
            mubVar = null;
        }
        if (mubVar != null && (i = mubVar.f) > 0) {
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
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            ie6 ie6Var = this.b;
            if ((ie6Var instanceof cx9) && this.s) {
                ((cx9) ie6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            oe6 oe6Var = this.f;
            this.f = null;
            if (oe6Var != null) {
                oe6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        xk8 xk8Var = this.e;
        this.e = null;
        le6 le6Var = this.d;
        if (le6Var != null) {
            le6Var.a = null;
        }
        ie6 ie6Var2 = this.b;
        if ((ie6Var2 instanceof uw9) && (videoSink = this.n) != null) {
            ((uw9) ie6Var2).L(videoSink);
        }
        this.n = null;
        if (xk8Var != null) {
            xk8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void P() {
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void R(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void s0(int i, ArrayList arrayList) {
    }

    @Override
    public final void u0(Canvas canvas, int i, int i2) {
    }
}

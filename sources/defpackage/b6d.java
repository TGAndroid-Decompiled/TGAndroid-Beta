package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class b6d implements wt8 {
    public static b6d h;
    public zt8 a;
    public vb1 b;
    public long c;
    public boolean d;
    public final x1b e = new x1b(this, (byte) 15);
    public boolean f;

    public static void d() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (i5d.p1 == null && a6d.d() == null) {
            z = false;
        } else {
            z = true;
        }
        a6d a6dVar = null;
        if (sharedInstance != null && z) {
            b6d b6dVar = h;
            if (b6dVar == null) {
                b6dVar = new b6d();
                h = b6dVar;
            }
            zt8 zt8Var = b6dVar.a;
            if (zt8Var == null || !zt8Var.f()) {
                b6dVar.a = vg3.c().h(b6dVar);
            }
            zt8 zt8Var2 = b6dVar.a;
            if (zt8Var2.c == 2) {
                zt8Var2.e();
                return;
            }
            if (i5d.p1 == null) {
                a6dVar = a6d.d();
            }
            zt8 zt8Var3 = b6dVar.a;
            if (a6dVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (a6dVar == null || !a6dVar.e) {
                z2 = false;
            }
            byte b = zt8Var3.c;
            if (b != 3) {
                zt8Var3.g = r5;
                zt8Var3.h = z2;
                if (b == 2) {
                    zt8Var3.d = r5;
                } else {
                    zt8Var3.c = r5;
                }
                zt8Var3.b.d();
            }
            b6dVar.a.e();
            return;
        }
        b6d b6dVar2 = h;
        if (b6dVar2 != null) {
            h = null;
            zt8 zt8Var4 = b6dVar2.a;
            if (zt8Var4 != null) {
                b6dVar2.a = null;
                zt8Var4.h();
            }
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View E(LaunchActivity launchActivity) {
        return new vb1(launchActivity);
    }

    @Override
    public final void G(View view) {
        cm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        vb1 vb1Var = (vb1) view;
        vb1Var.f.b();
        vb1Var.a.d.e();
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void J(View view) {
        vb1 vb1Var;
        i5d i5dVar = i5d.p1;
        if (i5dVar != null && (vb1Var = this.b) == view && !this.f) {
            this.f = true;
            vb1Var.getClass();
            vb1Var.r = SystemClock.elapsedRealtime();
            vb1Var.b();
            i5dVar.n1 = this.b.a;
            i5dVar.o1 = true;
            i5dVar.y();
            try {
                ((WindowManager) i5dVar.b.getSystemService("window")).removeView(i5dVar.x0);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final View L() {
        return null;
    }

    @Override
    public final boolean M() {
        i5d i5dVar = i5d.p1;
        if (i5dVar != null && i5dVar.g0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int Q() {
        return 0;
    }

    @Override
    public final int V() {
        int i;
        if (!vb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        d7d b = b();
        if (b != null && (i = b.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean X() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final rv8 Z() {
        return null;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    public final d7d b() {
        e7d e7dVar;
        vb1 vb1Var = this.b;
        if (vb1Var != null) {
            d7d d7dVar = vb1Var.a.d;
            if (d7dVar.e > 0) {
                return d7dVar;
            }
        }
        i5d i5dVar = i5d.p1;
        if (i5dVar != null && (e7dVar = i5dVar.g0) != null) {
            return e7dVar.d;
        }
        a6d d = a6d.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override
    public final void e0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        i5d i5dVar = i5d.p1;
        if (i5dVar != null) {
            i5dVar.J0 = true;
            i5dVar.g0.d.e();
            i5dVar.h0.d.e();
            i5dVar.f0.e();
            i5dVar.b();
            i5dVar.x0.d();
            i5d.p1 = null;
            d();
        }
        a6d.b();
    }

    @Override
    public final void f0(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        pb1.a = z;
        vb1 vb1Var = (vb1) view;
        this.b = vb1Var;
        vb1Var.b();
        this.c = pb1.c();
        this.d = vb1.a(VoIPService.getSharedInstance());
        x1b x1bVar = this.e;
        cm.r(x1bVar);
        cm.g3(x1bVar, 500L);
        this.f = false;
        if (i5d.p1 == null && a6d.d() != null) {
            a6d d = a6d.d();
            e7d e7dVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, e7dVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final int i0() {
        int i;
        if (!vb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        d7d b = b();
        if (b != null && (i = b.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        pb1.a = false;
        cm.r(this.e);
        this.b = null;
        i5d i5dVar = i5d.p1;
        if (i5dVar != null) {
            try {
                if (i5dVar.x0.getParent() == null) {
                    b5d b5dVar = i5dVar.x0;
                    b5dVar.getClass();
                    ((WindowManager) i5dVar.b.getSystemService("window")).addView(b5dVar, o7d.a());
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            i5dVar.o1 = false;
            i5dVar.n1 = null;
            i5dVar.y();
            i5dVar.x0.invalidate();
        } else if (a6d.d() != null) {
            a6d d = a6d.d();
            i8c i8cVar = d.a;
            try {
                if (i8cVar.getParent() == null) {
                    d.c.addView(i8cVar, d.d);
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final a5a o0() {
        return null;
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final float p0() {
        return 0.0f;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void q0(int i, ArrayList arrayList) {
        pb1.a(i, arrayList, false);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean y(boolean z, float f, vfa vfaVar) {
        return false;
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final void z0(int i) {
        pb1.b(i, false);
        cm.g3(new f5b((byte) 14), 300L);
    }

    @Override
    public final void T() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void P(au8 au8Var) {
    }

    @Override
    public final void W(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void t0(Canvas canvas, int i, int i2) {
    }
}

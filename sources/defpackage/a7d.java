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
public final class a7d implements iu8 {
    public static a7d h;
    public lu8 a;
    public sc1 b;
    public long c;
    public boolean d;
    public final l2b e = new l2b(this, (byte) 16);
    public boolean f;

    public static void d() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (h6d.p1 == null && z6d.d() == null) {
            z = false;
        } else {
            z = true;
        }
        z6d z6dVar = null;
        if (sharedInstance != null && z) {
            a7d a7dVar = h;
            if (a7dVar == null) {
                a7dVar = new a7d();
                h = a7dVar;
            }
            lu8 lu8Var = a7dVar.a;
            if (lu8Var == null || !lu8Var.f()) {
                a7dVar.a = xh3.c().h(a7dVar);
            }
            lu8 lu8Var2 = a7dVar.a;
            if (lu8Var2.c == 2) {
                lu8Var2.e();
                return;
            }
            if (h6d.p1 == null) {
                z6dVar = z6d.d();
            }
            lu8 lu8Var3 = a7dVar.a;
            if (z6dVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (z6dVar == null || !z6dVar.e) {
                z2 = false;
            }
            byte b = lu8Var3.c;
            if (b != 3) {
                lu8Var3.g = r5;
                lu8Var3.h = z2;
                if (b == 2) {
                    lu8Var3.d = r5;
                } else {
                    lu8Var3.c = r5;
                }
                lu8Var3.b.d();
            }
            a7dVar.a.e();
            return;
        }
        a7d a7dVar2 = h;
        if (a7dVar2 != null) {
            h = null;
            lu8 lu8Var4 = a7dVar2.a;
            if (lu8Var4 != null) {
                a7dVar2.a = null;
                lu8Var4.h();
            }
        }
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
        return true;
    }

    @Override
    public final void F0(int i) {
        mc1.b(i, false);
        cn.h3(new ebb((byte) 13), 300L);
    }

    @Override
    public final View H(LaunchActivity launchActivity) {
        return new sc1(launchActivity);
    }

    @Override
    public final void I(View view) {
        cn.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        sc1 sc1Var = (sc1) view;
        sc1Var.f.b();
        sc1Var.a.d.e();
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final void O(View view) {
        sc1 sc1Var;
        h6d h6dVar = h6d.p1;
        if (h6dVar != null && (sc1Var = this.b) == view && !this.f) {
            this.f = true;
            sc1Var.getClass();
            sc1Var.r = SystemClock.elapsedRealtime();
            sc1Var.b();
            h6dVar.n1 = this.b.a;
            h6dVar.o1 = true;
            h6dVar.y();
            try {
                ((WindowManager) h6dVar.b.getSystemService("window")).removeView(h6dVar.x0);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final View Q() {
        return null;
    }

    @Override
    public final boolean R() {
        h6d h6dVar = h6d.p1;
        if (h6dVar != null && h6dVar.g0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int T() {
        return 0;
    }

    @Override
    public final int Y() {
        int i;
        if (!sc1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        d8d b = b();
        if (b != null && (i = b.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean a0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    public final d8d b() {
        f8d f8dVar;
        sc1 sc1Var = this.b;
        if (sc1Var != null) {
            d8d d8dVar = sc1Var.a.d;
            if (d8dVar.e > 0) {
                return d8dVar;
            }
        }
        h6d h6dVar = h6d.p1;
        if (h6dVar != null && (f8dVar = h6dVar.g0) != null) {
            return f8dVar.d;
        }
        z6d d = z6d.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final ew8 c0() {
        return null;
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void g0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        h6d h6dVar = h6d.p1;
        if (h6dVar != null) {
            h6dVar.J0 = true;
            h6dVar.g0.d.e();
            h6dVar.h0.d.e();
            h6dVar.f0.e();
            h6dVar.b();
            h6dVar.x0.d();
            h6d.p1 = null;
            d();
        }
        z6d.b();
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void j0(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        mc1.a = z;
        sc1 sc1Var = (sc1) view;
        this.b = sc1Var;
        sc1Var.b();
        this.c = mc1.c();
        this.d = sc1.a(VoIPService.getSharedInstance());
        l2b l2bVar = this.e;
        cn.r(l2bVar);
        cn.h3(l2bVar, 500L);
        this.f = false;
        if (h6d.p1 == null && z6d.d() != null) {
            z6d d = z6d.d();
            f8d f8dVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, f8dVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        mc1.a = false;
        cn.r(this.e);
        this.b = null;
        h6d h6dVar = h6d.p1;
        if (h6dVar != null) {
            try {
                if (h6dVar.x0.getParent() == null) {
                    a6d a6dVar = h6dVar.x0;
                    a6dVar.getClass();
                    ((WindowManager) h6dVar.b.getSystemService("window")).addView(a6dVar, o8d.a());
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            h6dVar.o1 = false;
            h6dVar.n1 = null;
            h6dVar.y();
            h6dVar.x0.invalidate();
        } else if (z6d.d() != null) {
            z6d d = z6d.d();
            b9c b9cVar = d.a;
            try {
                if (b9cVar.getParent() == null) {
                    d.c.addView(b9cVar, d.d);
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final int q0() {
        int i;
        if (!sc1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        d8d b = b();
        if (b != null && (i = b.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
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
    public final void u0(int i, ArrayList arrayList) {
        mc1.a(i, arrayList, false);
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
    public final void a() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void S(mu8 mu8Var) {
    }

    @Override
    public final void Z(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void z0(Canvas canvas, int i, int i2) {
    }
}

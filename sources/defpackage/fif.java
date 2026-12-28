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
public final class fif implements um8 {
    public static fif h;
    public xm8 a;
    public gb1 b;
    public long c;
    public boolean d;
    public final uaa e = new uaa(this, (byte) 20);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (lhf.p1 == null && eif.d() == null) {
            z = false;
        } else {
            z = true;
        }
        eif eifVar = null;
        if (sharedInstance != null && z) {
            fif fifVar = h;
            if (fifVar == null) {
                fifVar = new fif();
                h = fifVar;
            }
            xm8 xm8Var = fifVar.a;
            if (xm8Var == null || !xm8Var.f()) {
                fifVar.a = we3.b().h(fifVar);
            }
            xm8 xm8Var2 = fifVar.a;
            if (xm8Var2.c == 2) {
                xm8Var2.e();
                return;
            }
            if (lhf.p1 == null) {
                eifVar = eif.d();
            }
            xm8 xm8Var3 = fifVar.a;
            if (eifVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (eifVar == null || !eifVar.e) {
                z2 = false;
            }
            byte b = xm8Var3.c;
            if (b != 3) {
                xm8Var3.g = r5;
                xm8Var3.h = z2;
                if (b == 2) {
                    xm8Var3.d = r5;
                } else {
                    xm8Var3.c = r5;
                }
                xm8Var3.b.d();
            }
            fifVar.a.e();
            return;
        }
        fif fifVar2 = h;
        if (fifVar2 != null) {
            h = null;
            xm8 xm8Var4 = fifVar2.a;
            if (xm8Var4 != null) {
                fifVar2.a = null;
                xm8Var4.h();
            }
        }
    }

    @Override
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View C(LaunchActivity launchActivity) {
        return new gb1(launchActivity);
    }

    @Override
    public final void D(View view) {
        nm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        gb1 gb1Var = (gb1) view;
        gb1Var.f.b();
        gb1Var.a.d.e();
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void F(View view) {
        gb1 gb1Var;
        lhf lhfVar = lhf.p1;
        if (lhfVar != null && (gb1Var = this.b) == view && !this.f) {
            this.f = true;
            gb1Var.getClass();
            gb1Var.r = SystemClock.elapsedRealtime();
            gb1Var.b();
            lhfVar.n1 = this.b.a;
            lhfVar.o1 = true;
            lhfVar.y();
            try {
                ((WindowManager) lhfVar.b.getSystemService("window")).removeView(lhfVar.x0);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override
    public final View G() {
        return null;
    }

    @Override
    public final boolean H() {
        lhf lhfVar = lhf.p1;
        if (lhfVar != null && lhfVar.g0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int J() {
        return 0;
    }

    @Override
    public final int L() {
        int i;
        if (!gb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        die a = a();
        if (a != null && (i = a.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean P() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final po8 S() {
        return null;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void U() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        lhf lhfVar = lhf.p1;
        if (lhfVar != null) {
            lhfVar.J0 = true;
            lhfVar.g0.d.e();
            lhfVar.h0.d.e();
            lhfVar.f0.e();
            lhfVar.b();
            lhfVar.x0.d();
            lhf.p1 = null;
            c();
        }
        eif.b();
    }

    @Override
    public final void X(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        ttg.a = z;
        gb1 gb1Var = (gb1) view;
        this.b = gb1Var;
        gb1Var.b();
        this.c = ttg.c();
        this.d = gb1.a(VoIPService.getSharedInstance());
        uaa uaaVar = this.e;
        nm.r(uaaVar);
        nm.i3(uaaVar, 500L);
        this.f = false;
        if (lhf.p1 == null && eif.d() != null) {
            eif d = eif.d();
            jjf jjfVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, jjfVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override
    public final int Z() {
        int i;
        if (!gb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        die a = a();
        if (a != null && (i = a.f) > 0) {
            return i;
        }
        return 16;
    }

    public final die a() {
        jjf jjfVar;
        gb1 gb1Var = this.b;
        if (gb1Var != null) {
            ijf ijfVar = gb1Var.a.d;
            if (ijfVar.e > 0) {
                return ijfVar;
            }
        }
        lhf lhfVar = lhf.p1;
        if (lhfVar != null && (jjfVar = lhfVar.g0) != null) {
            return jjfVar.d;
        }
        eif d = eif.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override
    public final yw9 a0() {
        return null;
    }

    @Override
    public final float b0() {
        return 0.0f;
    }

    @Override
    public final void d0(int i, ArrayList arrayList) {
        ttg.a(i, arrayList, false);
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
    public final boolean i0() {
        return false;
    }

    @Override
    public final boolean j0() {
        return true;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final boolean k0() {
        return true;
    }

    @Override
    public final void l(View view) {
        ttg.a = false;
        nm.r(this.e);
        this.b = null;
        lhf lhfVar = lhf.p1;
        if (lhfVar != null) {
            try {
                if (lhfVar.x0.getParent() == null) {
                    ghf ghfVar = lhfVar.x0;
                    ghfVar.getClass();
                    ((WindowManager) lhfVar.b.getSystemService("window")).addView(ghfVar, sjf.a());
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            lhfVar.o1 = false;
            lhfVar.n1 = null;
            lhfVar.y();
            lhfVar.x0.invalidate();
        } else if (eif.d() != null) {
            eif d = eif.d();
            i8a i8aVar = d.a;
            try {
                if (i8aVar.getParent() == null) {
                    d.c.addView(i8aVar, d.d);
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final void l0(int i) {
        ttg.b(i, false);
        nm.i3(new u0b((byte) 12), 300L);
    }

    @Override
    public final int q() {
        return 10;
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
    public final boolean u() {
        return true;
    }

    @Override
    public final boolean x(boolean z, float f, j7a j7aVar) {
        return false;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void K() {
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void I(ym8 ym8Var) {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void h0(Canvas canvas, int i, int i2) {
    }
}

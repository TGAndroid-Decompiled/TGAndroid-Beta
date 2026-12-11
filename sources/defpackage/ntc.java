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
public final class ntc implements am8 {
    public static ntc h;
    public dm8 a;
    public bb1 b;
    public long c;
    public boolean d;
    public final osa e = new osa(this, (byte) 14);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (vsc.m1 == null && mtc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        mtc mtcVar = null;
        if (sharedInstance != null && z) {
            ntc ntcVar = h;
            if (ntcVar == null) {
                ntcVar = new ntc();
                h = ntcVar;
            }
            dm8 dm8Var = ntcVar.a;
            if (dm8Var == null || !dm8Var.f()) {
                ntcVar.a = ne3.b().h(ntcVar);
            }
            dm8 dm8Var2 = ntcVar.a;
            if (dm8Var2.c == 2) {
                dm8Var2.e();
                return;
            }
            if (vsc.m1 == null) {
                mtcVar = mtc.d();
            }
            dm8 dm8Var3 = ntcVar.a;
            if (mtcVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (mtcVar == null || !mtcVar.e) {
                z2 = false;
            }
            byte b = dm8Var3.c;
            if (b != 3) {
                dm8Var3.g = r5;
                dm8Var3.h = z2;
                if (b == 2) {
                    dm8Var3.d = r5;
                } else {
                    dm8Var3.c = r5;
                }
                dm8Var3.b.d();
            }
            ntcVar.a.e();
            return;
        }
        ntc ntcVar2 = h;
        if (ntcVar2 != null) {
            h = null;
            dm8 dm8Var4 = ntcVar2.a;
            if (dm8Var4 != null) {
                ntcVar2.a = null;
                dm8Var4.h();
            }
        }
    }

    @Override
    public final void B0(int i, ArrayList arrayList) {
        va1.a(i, arrayList, false);
    }

    @Override
    public final boolean G() {
        return true;
    }

    @Override
    public final boolean H(boolean z, float f, t6a t6aVar) {
        return false;
    }

    @Override
    public final boolean H0() {
        return true;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean K0() {
        return true;
    }

    @Override
    public final void L(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final void L0(int i) {
        va1.b(i, false);
        am.g3(new fta((byte) 15), 300L);
    }

    @Override
    public final View M(LaunchActivity launchActivity) {
        return new bb1(launchActivity);
    }

    @Override
    public final void N(View view) {
        am.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        bb1 bb1Var = (bb1) view;
        bb1Var.f.b();
        bb1Var.a.d.e();
    }

    @Override
    public final void Q(View view) {
        bb1 bb1Var;
        vsc vscVar = vsc.m1;
        if (vscVar != null && (bb1Var = this.b) == view && !this.f) {
            this.f = true;
            bb1Var.getClass();
            bb1Var.r = SystemClock.elapsedRealtime();
            bb1Var.b();
            vscVar.k1 = this.b.a;
            vscVar.l1 = true;
            vscVar.y();
            try {
                ((WindowManager) vscVar.b.getSystemService("window")).removeView(vscVar.u0);
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final View R() {
        return null;
    }

    @Override
    public final boolean S() {
        vsc vscVar = vsc.m1;
        if (vscVar != null && vscVar.d0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final int X() {
        int i;
        if (!bb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ouc a = a();
        if (a != null && (i = a.e) > 0) {
            return i;
        }
        return 9;
    }

    public final ouc a() {
        puc pucVar;
        bb1 bb1Var = this.b;
        if (bb1Var != null) {
            ouc oucVar = bb1Var.a.d;
            if (oucVar.e > 0) {
                return oucVar;
            }
        }
        vsc vscVar = vsc.m1;
        if (vscVar != null && (pucVar = vscVar.d0) != null) {
            return pucVar.d;
        }
        mtc d = mtc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override
    public final boolean a0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final un8 e0() {
        return null;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final boolean j0() {
        return false;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        va1.a = false;
        am.r(this.e);
        this.b = null;
        vsc vscVar = vsc.m1;
        if (vscVar != null) {
            try {
                if (vscVar.u0.getParent() == null) {
                    osc oscVar = vscVar.u0;
                    oscVar.getClass();
                    ((WindowManager) vscVar.b.getSystemService("window")).addView(oscVar, yuc.a());
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
            vscVar.l1 = false;
            vscVar.k1 = null;
            vscVar.y();
            vscVar.u0.invalidate();
        } else if (mtc.d() != null) {
            mtc d = mtc.d();
            y2b y2bVar = d.a;
            try {
                if (y2bVar.getParent() == null) {
                    d.c.addView(y2bVar, d.d);
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final void l0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        vsc vscVar = vsc.m1;
        if (vscVar != null) {
            vscVar.G0 = true;
            vscVar.d0.d.e();
            vscVar.e0.d.e();
            vscVar.c0.e();
            vscVar.b();
            vscVar.u0.d();
            vsc.m1 = null;
            c();
        }
        mtc.b();
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void s0(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        va1.a = z;
        bb1 bb1Var = (bb1) view;
        this.b = bb1Var;
        bb1Var.b();
        this.c = va1.c();
        this.d = bb1.a(VoIPService.getSharedInstance());
        osa osaVar = this.e;
        am.r(osaVar);
        am.g3(osaVar, 500L);
        this.f = false;
        if (vsc.m1 == null && mtc.d() != null) {
            mtc d = mtc.d();
            puc pucVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, pucVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final int v0() {
        int i;
        if (!bb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ouc a = a();
        if (a != null && (i = a.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final float x0() {
        return 0.0f;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void T(em8 em8Var) {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void e(long j) {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void E0(Canvas canvas, int i, int i2) {
    }
}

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
public final class ioc implements ug8 {
    public static ioc h;
    public xg8 a;
    public sa1 b;
    public long c;
    public boolean d;
    public final mpa e = new mpa(this, (byte) 14);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (pnc.m1 == null && hoc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        hoc hocVar = null;
        if (sharedInstance != null && z) {
            ioc iocVar = h;
            if (iocVar == null) {
                iocVar = new ioc();
                h = iocVar;
            }
            xg8 xg8Var = iocVar.a;
            if (xg8Var == null || !xg8Var.f()) {
                iocVar.a = nd3.b().k(iocVar);
            }
            xg8 xg8Var2 = iocVar.a;
            if (xg8Var2.c == 2) {
                xg8Var2.e();
                return;
            }
            if (pnc.m1 == null) {
                hocVar = hoc.d();
            }
            xg8 xg8Var3 = iocVar.a;
            if (hocVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (hocVar == null || !hocVar.e) {
                z2 = false;
            }
            byte b = xg8Var3.c;
            if (b != 3) {
                xg8Var3.g = r5;
                xg8Var3.h = z2;
                if (b == 2) {
                    xg8Var3.d = r5;
                } else {
                    xg8Var3.c = r5;
                }
                xg8Var3.b.d();
            }
            iocVar.a.e();
            return;
        }
        ioc iocVar2 = h;
        if (iocVar2 != null) {
            h = null;
            xg8 xg8Var4 = iocVar2.a;
            if (xg8Var4 != null) {
                iocVar2.a = null;
                xg8Var4.h();
            }
        }
    }

    @Override
    public final void B0(int i) {
        ma1.b(i, false);
        hm.d3(new jva((byte) 11), 300L);
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final boolean F(boolean z, float f, v1a v1aVar) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        return new sa1(launchActivity);
    }

    @Override
    public final void K(View view) {
        hm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        sa1 sa1Var = (sa1) view;
        sa1Var.f.b();
        sa1Var.a.d.e();
    }

    @Override
    public final void M(View view) {
        sa1 sa1Var;
        pnc pncVar = pnc.m1;
        if (pncVar != null && (sa1Var = this.b) == view && !this.f) {
            this.f = true;
            sa1Var.getClass();
            sa1Var.r = SystemClock.elapsedRealtime();
            sa1Var.b();
            pncVar.k1 = this.b.a;
            pncVar.l1 = true;
            pncVar.y();
            try {
                ((WindowManager) pncVar.b.getSystemService("window")).removeView(pncVar.u0);
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override
    public final View O() {
        return null;
    }

    @Override
    public final boolean P() {
        pnc pncVar = pnc.m1;
        if (pncVar != null && pncVar.d0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int R() {
        return 0;
    }

    @Override
    public final int T() {
        int i;
        if (!sa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jpc a = a();
        if (a != null && (i = a.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean W() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final oi8 Z() {
        return null;
    }

    public final jpc a() {
        kpc kpcVar;
        sa1 sa1Var = this.b;
        if (sa1Var != null) {
            jpc jpcVar = sa1Var.a.d;
            if (jpcVar.e > 0) {
                return jpcVar;
            }
        }
        pnc pncVar = pnc.m1;
        if (pncVar != null && (kpcVar = pncVar.d0) != null) {
            return kpcVar.d;
        }
        hoc d = hoc.d();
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
    public final void e0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        pnc pncVar = pnc.m1;
        if (pncVar != null) {
            pncVar.G0 = true;
            pncVar.d0.d.e();
            pncVar.e0.d.e();
            pncVar.c0.e();
            pncVar.b();
            pncVar.u0.d();
            pnc.m1 = null;
            c();
        }
        hoc.b();
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        ma1.a = false;
        hm.r(this.e);
        this.b = null;
        pnc pncVar = pnc.m1;
        if (pncVar != null) {
            try {
                if (pncVar.u0.getParent() == null) {
                    inc incVar = pncVar.u0;
                    incVar.getClass();
                    ((WindowManager) pncVar.b.getSystemService("window")).addView(incVar, tpc.a());
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
            pncVar.l1 = false;
            pncVar.k1 = null;
            pncVar.y();
            pncVar.u0.invalidate();
        } else if (hoc.d() != null) {
            hoc d = hoc.d();
            vsb vsbVar = d.a;
            try {
                if (vsbVar.getParent() == null) {
                    d.c.addView(vsbVar, d.d);
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final void m0(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        ma1.a = z;
        sa1 sa1Var = (sa1) view;
        this.b = sa1Var;
        sa1Var.b();
        this.c = ma1.c();
        this.d = sa1.a(VoIPService.getSharedInstance());
        mpa mpaVar = this.e;
        hm.r(mpaVar);
        hm.d3(mpaVar, 500L);
        this.f = false;
        if (pnc.m1 == null && hoc.d() != null) {
            hoc d = hoc.d();
            kpc kpcVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, kpcVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override
    public final int o0() {
        int i;
        if (!sa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jpc a = a();
        if (a != null && (i = a.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final float p0() {
        return 0.0f;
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
    public final void r0(int i, ArrayList arrayList) {
        ma1.a(i, arrayList, false);
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final boolean z0() {
        return true;
    }

    @Override
    public final void S() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void Q(yg8 yg8Var) {
    }

    @Override
    public final void U(float f) {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}

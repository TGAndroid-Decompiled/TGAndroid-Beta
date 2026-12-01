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
public final class hqc implements ui8 {
    public static hqc h;
    public yi8 a;
    public ea1 b;
    public long c;
    public boolean d;
    public final woa e = new woa(this, (byte) 16);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (ppc.m1 == null && gqc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        gqc gqcVar = null;
        if (sharedInstance != null && z) {
            hqc hqcVar = h;
            if (hqcVar == null) {
                hqcVar = new hqc();
                h = hqcVar;
            }
            yi8 yi8Var = hqcVar.a;
            if (yi8Var == null || !yi8Var.f()) {
                hqcVar.a = ld3.b().h(hqcVar);
            }
            yi8 yi8Var2 = hqcVar.a;
            if (yi8Var2.c == 2) {
                yi8Var2.e();
                return;
            }
            if (ppc.m1 == null) {
                gqcVar = gqc.d();
            }
            yi8 yi8Var3 = hqcVar.a;
            if (gqcVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (gqcVar == null || !gqcVar.e) {
                z2 = false;
            }
            byte b = yi8Var3.c;
            if (b != 3) {
                yi8Var3.g = r5;
                yi8Var3.h = z2;
                if (b == 2) {
                    yi8Var3.d = r5;
                } else {
                    yi8Var3.c = r5;
                }
                yi8Var3.b.d();
            }
            hqcVar.a.e();
            return;
        }
        hqc hqcVar2 = h;
        if (hqcVar2 != null) {
            h = null;
            yi8 yi8Var4 = hqcVar2.a;
            if (yi8Var4 != null) {
                hqcVar2.a = null;
                yi8Var4.h();
            }
        }
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final boolean B0() {
        return true;
    }

    @Override
    public final boolean C(boolean z, float f, t3a t3aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void D0(int i) {
        y91.b(i, false);
        gl.e3(new kxa((byte) 12), 300L);
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return new ea1(launchActivity);
    }

    @Override
    public final void G(View view) {
        gl.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        ea1 ea1Var = (ea1) view;
        ea1Var.f.b();
        ea1Var.a.d.e();
    }

    @Override
    public final void K(View view) {
        ea1 ea1Var;
        ppc ppcVar = ppc.m1;
        if (ppcVar != null && (ea1Var = this.b) == view && !this.f) {
            this.f = true;
            ea1Var.getClass();
            ea1Var.r = SystemClock.elapsedRealtime();
            ea1Var.b();
            ppcVar.k1 = this.b.a;
            ppcVar.l1 = true;
            ppcVar.y();
            try {
                ((WindowManager) ppcVar.b.getSystemService("window")).removeView(ppcVar.u0);
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override
    public final View L() {
        return null;
    }

    @Override
    public final boolean M() {
        ppc ppcVar = ppc.m1;
        if (ppcVar != null && ppcVar.d0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final int R() {
        int i;
        if (!ea1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jrc a = a();
        if (a != null && (i = a.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean T() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final pk8 Y() {
        return null;
    }

    public final jrc a() {
        krc krcVar;
        ea1 ea1Var = this.b;
        if (ea1Var != null) {
            jrc jrcVar = ea1Var.a.d;
            if (jrcVar.e > 0) {
                return jrcVar;
            }
        }
        ppc ppcVar = ppc.m1;
        if (ppcVar != null && (krcVar = ppcVar.d0) != null) {
            return krcVar.d;
        }
        gqc d = gqc.d();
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
    public final void d0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        ppc ppcVar = ppc.m1;
        if (ppcVar != null) {
            ppcVar.G0 = true;
            ppcVar.d0.d.e();
            ppcVar.e0.d.e();
            ppcVar.c0.e();
            ppcVar.b();
            ppcVar.u0.d();
            ppc.m1 = null;
            c();
        }
        gqc.b();
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void g0(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        y91.a = z;
        ea1 ea1Var = (ea1) view;
        this.b = ea1Var;
        ea1Var.b();
        this.c = y91.c();
        this.d = ea1.a(VoIPService.getSharedInstance());
        woa woaVar = this.e;
        gl.r(woaVar);
        gl.e3(woaVar, 500L);
        this.f = false;
        if (ppc.m1 == null && gqc.d() != null) {
            gqc d = gqc.d();
            krc krcVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, krcVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        y91.a = false;
        gl.r(this.e);
        this.b = null;
        ppc ppcVar = ppc.m1;
        if (ppcVar != null) {
            try {
                if (ppcVar.u0.getParent() == null) {
                    ipc ipcVar = ppcVar.u0;
                    ipcVar.getClass();
                    ((WindowManager) ppcVar.b.getSystemService("window")).addView(ipcVar, trc.a());
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
            ppcVar.l1 = false;
            ppcVar.k1 = null;
            ppcVar.y();
            ppcVar.u0.invalidate();
        } else if (gqc.d() != null) {
            gqc d = gqc.d();
            sub subVar = d.a;
            try {
                if (subVar.getParent() == null) {
                    d.c.addView(subVar, d.d);
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final int n0() {
        int i;
        if (!ea1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jrc a = a();
        if (a != null && (i = a.f) > 0) {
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
        return 10;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
        y91.a(i, arrayList, false);
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void N(zi8 zi8Var) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}

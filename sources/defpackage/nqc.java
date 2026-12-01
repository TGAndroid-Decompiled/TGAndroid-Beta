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
public final class nqc implements yi8 {
    public static nqc h;
    public cj8 a;
    public ea1 b;
    public long c;
    public boolean d;
    public final apa e = new apa(this, (byte) 16);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (vpc.m1 == null && mqc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        mqc mqcVar = null;
        if (sharedInstance != null && z) {
            nqc nqcVar = h;
            if (nqcVar == null) {
                nqcVar = new nqc();
                h = nqcVar;
            }
            cj8 cj8Var = nqcVar.a;
            if (cj8Var == null || !cj8Var.f()) {
                nqcVar.a = ld3.b().h(nqcVar);
            }
            cj8 cj8Var2 = nqcVar.a;
            if (cj8Var2.c == 2) {
                cj8Var2.e();
                return;
            }
            if (vpc.m1 == null) {
                mqcVar = mqc.d();
            }
            cj8 cj8Var3 = nqcVar.a;
            if (mqcVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (mqcVar == null || !mqcVar.e) {
                z2 = false;
            }
            byte b = cj8Var3.c;
            if (b != 3) {
                cj8Var3.g = r5;
                cj8Var3.h = z2;
                if (b == 2) {
                    cj8Var3.d = r5;
                } else {
                    cj8Var3.c = r5;
                }
                cj8Var3.b.d();
            }
            nqcVar.a.e();
            return;
        }
        nqc nqcVar2 = h;
        if (nqcVar2 != null) {
            h = null;
            cj8 cj8Var4 = nqcVar2.a;
            if (cj8Var4 != null) {
                nqcVar2.a = null;
                cj8Var4.h();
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
    public final boolean C(boolean z, float f, x3a x3aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void D0(int i) {
        y91.b(i, false);
        gl.e3(new oxa((byte) 12), 300L);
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
        vpc vpcVar = vpc.m1;
        if (vpcVar != null && (ea1Var = this.b) == view && !this.f) {
            this.f = true;
            ea1Var.getClass();
            ea1Var.r = SystemClock.elapsedRealtime();
            ea1Var.b();
            vpcVar.k1 = this.b.a;
            vpcVar.l1 = true;
            vpcVar.y();
            try {
                ((WindowManager) vpcVar.b.getSystemService("window")).removeView(vpcVar.u0);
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
        vpc vpcVar = vpc.m1;
        if (vpcVar != null && vpcVar.d0.isAttachedToWindow()) {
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
        orc a = a();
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
    public final tk8 Y() {
        return null;
    }

    public final orc a() {
        prc prcVar;
        ea1 ea1Var = this.b;
        if (ea1Var != null) {
            orc orcVar = ea1Var.a.d;
            if (orcVar.e > 0) {
                return orcVar;
            }
        }
        vpc vpcVar = vpc.m1;
        if (vpcVar != null && (prcVar = vpcVar.d0) != null) {
            return prcVar.d;
        }
        mqc d = mqc.d();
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
        vpc vpcVar = vpc.m1;
        if (vpcVar != null) {
            vpcVar.G0 = true;
            vpcVar.d0.d.e();
            vpcVar.e0.d.e();
            vpcVar.c0.e();
            vpcVar.b();
            vpcVar.u0.d();
            vpc.m1 = null;
            c();
        }
        mqc.b();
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
        apa apaVar = this.e;
        gl.r(apaVar);
        gl.e3(apaVar, 500L);
        this.f = false;
        if (vpc.m1 == null && mqc.d() != null) {
            mqc d = mqc.d();
            prc prcVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, prcVar.d);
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
        vpc vpcVar = vpc.m1;
        if (vpcVar != null) {
            try {
                if (vpcVar.u0.getParent() == null) {
                    opc opcVar = vpcVar.u0;
                    opcVar.getClass();
                    ((WindowManager) vpcVar.b.getSystemService("window")).addView(opcVar, yrc.a());
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
            vpcVar.l1 = false;
            vpcVar.k1 = null;
            vpcVar.y();
            vpcVar.u0.invalidate();
        } else if (mqc.d() != null) {
            mqc d = mqc.d();
            xub xubVar = d.a;
            try {
                if (xubVar.getParent() == null) {
                    d.c.addView(xubVar, d.d);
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
        orc a = a();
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
    public final void N(dj8 dj8Var) {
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

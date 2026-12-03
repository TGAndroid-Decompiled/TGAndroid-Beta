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
public final class hrc implements nj8 {
    public static hrc h;
    public rj8 a;
    public qa1 b;
    public long c;
    public boolean d;
    public final opa e = new opa(this, (byte) 16);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (pqc.m1 == null && grc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        grc grcVar = null;
        if (sharedInstance != null && z) {
            hrc hrcVar = h;
            if (hrcVar == null) {
                hrcVar = new hrc();
                h = hrcVar;
            }
            rj8 rj8Var = hrcVar.a;
            if (rj8Var == null || !rj8Var.f()) {
                hrcVar.a = ee3.b().h(hrcVar);
            }
            rj8 rj8Var2 = hrcVar.a;
            if (rj8Var2.c == 2) {
                rj8Var2.e();
                return;
            }
            if (pqc.m1 == null) {
                grcVar = grc.d();
            }
            rj8 rj8Var3 = hrcVar.a;
            if (grcVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (grcVar == null || !grcVar.e) {
                z2 = false;
            }
            byte b = rj8Var3.c;
            if (b != 3) {
                rj8Var3.g = r5;
                rj8Var3.h = z2;
                if (b == 2) {
                    rj8Var3.d = r5;
                } else {
                    rj8Var3.c = r5;
                }
                rj8Var3.b.d();
            }
            hrcVar.a.e();
            return;
        }
        hrc hrcVar2 = h;
        if (hrcVar2 != null) {
            h = null;
            rj8 rj8Var4 = hrcVar2.a;
            if (rj8Var4 != null) {
                hrcVar2.a = null;
                rj8Var4.h();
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
    public final boolean C(boolean z, float f, m4a m4aVar) {
        return false;
    }

    @Override
    public final void C0(int i) {
        ka1.b(i, false);
        ol.e3(new gya((byte) 12), 300L);
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View G(LaunchActivity launchActivity) {
        return new qa1(launchActivity);
    }

    @Override
    public final void H(View view) {
        ol.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        qa1 qa1Var = (qa1) view;
        qa1Var.f.b();
        qa1Var.a.d.e();
    }

    @Override
    public final void L(View view) {
        qa1 qa1Var;
        pqc pqcVar = pqc.m1;
        if (pqcVar != null && (qa1Var = this.b) == view && !this.f) {
            this.f = true;
            qa1Var.getClass();
            qa1Var.r = SystemClock.elapsedRealtime();
            qa1Var.b();
            pqcVar.k1 = this.b.a;
            pqcVar.l1 = true;
            pqcVar.y();
            try {
                ((WindowManager) pqcVar.b.getSystemService("window")).removeView(pqcVar.u0);
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override
    public final View M() {
        return null;
    }

    @Override
    public final boolean N() {
        pqc pqcVar = pqc.m1;
        if (pqcVar != null && pqcVar.d0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final int S() {
        int i;
        if (!qa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        isc a = a();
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

    public final isc a() {
        jsc jscVar;
        qa1 qa1Var = this.b;
        if (qa1Var != null) {
            isc iscVar = qa1Var.a.d;
            if (iscVar.e > 0) {
                return iscVar;
            }
        }
        pqc pqcVar = pqc.m1;
        if (pqcVar != null && (jscVar = pqcVar.d0) != null) {
            return jscVar.d;
        }
        grc d = grc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override
    public final il8 a0() {
        return null;
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final void e0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        pqc pqcVar = pqc.m1;
        if (pqcVar != null) {
            pqcVar.G0 = true;
            pqcVar.d0.d.e();
            pqcVar.e0.d.e();
            pqcVar.c0.e();
            pqcVar.b();
            pqcVar.u0.d();
            pqc.m1 = null;
            c();
        }
        grc.b();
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
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        ka1.a = false;
        ol.r(this.e);
        this.b = null;
        pqc pqcVar = pqc.m1;
        if (pqcVar != null) {
            try {
                if (pqcVar.u0.getParent() == null) {
                    iqc iqcVar = pqcVar.u0;
                    iqcVar.getClass();
                    ((WindowManager) pqcVar.b.getSystemService("window")).addView(iqcVar, ssc.a());
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
            pqcVar.l1 = false;
            pqcVar.k1 = null;
            pqcVar.y();
            pqcVar.u0.invalidate();
        } else if (grc.d() != null) {
            grc d = grc.d();
            pvb pvbVar = d.a;
            try {
                if (pvbVar.getParent() == null) {
                    d.c.addView(pvbVar, d.d);
                }
            } catch (Exception e2) {
                ue4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final void l0(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        ka1.a = z;
        qa1 qa1Var = (qa1) view;
        this.b = qa1Var;
        qa1Var.b();
        this.c = ka1.c();
        this.d = qa1.a(VoIPService.getSharedInstance());
        opa opaVar = this.e;
        ol.r(opaVar);
        ol.e3(opaVar, 500L);
        this.f = false;
        if (pqc.m1 == null && grc.d() != null) {
            grc d = grc.d();
            jsc jscVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, jscVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override
    public final int o0() {
        int i;
        if (!qa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        isc a = a();
        if (a != null && (i = a.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final float q0() {
        return 0.0f;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
        ka1.a(i, arrayList, false);
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final void O(sj8 sj8Var) {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T(float f) {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}

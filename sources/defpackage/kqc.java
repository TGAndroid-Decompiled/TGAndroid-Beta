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
public final class kqc implements xi8 {
    public static kqc h;
    public aj8 a;
    public ea1 b;
    public long c;
    public boolean d;
    public final zoa e = new zoa(this, (byte) 16);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (spc.m1 == null && jqc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        jqc jqcVar = null;
        if (sharedInstance != null && z) {
            kqc kqcVar = h;
            if (kqcVar == null) {
                kqcVar = new kqc();
                h = kqcVar;
            }
            aj8 aj8Var = kqcVar.a;
            if (aj8Var == null || !aj8Var.f()) {
                kqcVar.a = ld3.b().h(kqcVar);
            }
            aj8 aj8Var2 = kqcVar.a;
            if (aj8Var2.c == 2) {
                aj8Var2.e();
                return;
            }
            if (spc.m1 == null) {
                jqcVar = jqc.d();
            }
            aj8 aj8Var3 = kqcVar.a;
            if (jqcVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (jqcVar == null || !jqcVar.e) {
                z2 = false;
            }
            byte b = aj8Var3.c;
            if (b != 3) {
                aj8Var3.g = r5;
                aj8Var3.h = z2;
                if (b == 2) {
                    aj8Var3.d = r5;
                } else {
                    aj8Var3.c = r5;
                }
                aj8Var3.b.d();
            }
            kqcVar.a.e();
            return;
        }
        kqc kqcVar2 = h;
        if (kqcVar2 != null) {
            h = null;
            aj8 aj8Var4 = kqcVar2.a;
            if (aj8Var4 != null) {
                kqcVar2.a = null;
                aj8Var4.h();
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
    public final boolean C(boolean z, float f, w3a w3aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void D0(int i) {
        y91.b(i, false);
        gl.e3(new nxa((byte) 12), 300L);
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
        spc spcVar = spc.m1;
        if (spcVar != null && (ea1Var = this.b) == view && !this.f) {
            this.f = true;
            ea1Var.getClass();
            ea1Var.r = SystemClock.elapsedRealtime();
            ea1Var.b();
            spcVar.k1 = this.b.a;
            spcVar.l1 = true;
            spcVar.y();
            try {
                ((WindowManager) spcVar.b.getSystemService("window")).removeView(spcVar.u0);
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override
    public final View L() {
        return null;
    }

    @Override
    public final boolean M() {
        spc spcVar = spc.m1;
        if (spcVar != null && spcVar.d0.isAttachedToWindow()) {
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
        mrc a = a();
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
    public final rk8 Y() {
        return null;
    }

    public final mrc a() {
        nrc nrcVar;
        ea1 ea1Var = this.b;
        if (ea1Var != null) {
            mrc mrcVar = ea1Var.a.d;
            if (mrcVar.e > 0) {
                return mrcVar;
            }
        }
        spc spcVar = spc.m1;
        if (spcVar != null && (nrcVar = spcVar.d0) != null) {
            return nrcVar.d;
        }
        jqc d = jqc.d();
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
        spc spcVar = spc.m1;
        if (spcVar != null) {
            spcVar.G0 = true;
            spcVar.d0.d.e();
            spcVar.e0.d.e();
            spcVar.c0.e();
            spcVar.b();
            spcVar.u0.d();
            spc.m1 = null;
            c();
        }
        jqc.b();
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
        zoa zoaVar = this.e;
        gl.r(zoaVar);
        gl.e3(zoaVar, 500L);
        this.f = false;
        if (spc.m1 == null && jqc.d() != null) {
            jqc d = jqc.d();
            nrc nrcVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, nrcVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                ae4.g(e, true);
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
        spc spcVar = spc.m1;
        if (spcVar != null) {
            try {
                if (spcVar.u0.getParent() == null) {
                    lpc lpcVar = spcVar.u0;
                    lpcVar.getClass();
                    ((WindowManager) spcVar.b.getSystemService("window")).addView(lpcVar, wrc.a());
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
            spcVar.l1 = false;
            spcVar.k1 = null;
            spcVar.y();
            spcVar.u0.invalidate();
        } else if (jqc.d() != null) {
            jqc d = jqc.d();
            vub vubVar = d.a;
            try {
                if (vubVar.getParent() == null) {
                    d.c.addView(vubVar, d.d);
                }
            } catch (Exception e2) {
                ae4.g(e2, true);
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
        mrc a = a();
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
    public final void N(bj8 bj8Var) {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void S(float f) {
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
    public final void m0() {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}

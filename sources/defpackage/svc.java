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
public final class svc implements gn8 {
    public static svc h;
    public jn8 a;
    public eb1 b;
    public long c;
    public boolean d;
    public final dua e = new dua(this, (byte) 15);
    public boolean f;

    public static void b() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (avc.m1 == null && rvc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        rvc rvcVar = null;
        if (sharedInstance != null && z) {
            svc svcVar = h;
            if (svcVar == null) {
                svcVar = new svc();
                h = svcVar;
            }
            jn8 jn8Var = svcVar.a;
            if (jn8Var == null || !jn8Var.f()) {
                svcVar.a = bf3.c().k(svcVar);
            }
            jn8 jn8Var2 = svcVar.a;
            if (jn8Var2.c == 2) {
                jn8Var2.e();
                return;
            }
            if (avc.m1 == null) {
                rvcVar = rvc.d();
            }
            jn8 jn8Var3 = svcVar.a;
            if (rvcVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (rvcVar == null || !rvcVar.e) {
                z2 = false;
            }
            byte b = jn8Var3.c;
            if (b != 3) {
                jn8Var3.g = r5;
                jn8Var3.h = z2;
                if (b == 2) {
                    jn8Var3.d = r5;
                } else {
                    jn8Var3.c = r5;
                }
                jn8Var3.b.d();
            }
            svcVar.a.e();
            return;
        }
        svc svcVar2 = h;
        if (svcVar2 != null) {
            h = null;
            jn8 jn8Var4 = svcVar2.a;
            if (jn8Var4 != null) {
                svcVar2.a = null;
                jn8Var4.h();
            }
        }
    }

    @Override
    public final void A0(View view) {
        eb1 eb1Var;
        avc avcVar = avc.m1;
        if (avcVar != null && (eb1Var = this.b) == view && !this.f) {
            this.f = true;
            eb1Var.getClass();
            eb1Var.r = SystemClock.elapsedRealtime();
            eb1Var.b();
            avcVar.k1 = this.b.a;
            avcVar.l1 = true;
            avcVar.y();
            try {
                ((WindowManager) avcVar.b.getSystemService("window")).removeView(avcVar.u0);
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final boolean C2() {
        return true;
    }

    @Override
    public final void D2(int i) {
        ya1.b(i, false);
        bm.g3(new jxa((byte) 14), 300L);
    }

    @Override
    public final View E0() {
        return null;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean J0() {
        avc avcVar = avc.m1;
        if (avcVar != null && avcVar.d0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final void K1(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        ya1.a = z;
        eb1 eb1Var = (eb1) view;
        this.b = eb1Var;
        eb1Var.b();
        this.c = ya1.c();
        this.d = eb1.a(VoIPService.getSharedInstance());
        dua duaVar = this.e;
        bm.r(duaVar);
        bm.g3(duaVar, 500L);
        this.f = false;
        if (avc.m1 == null && rvc.d() != null) {
            rvc d = rvc.d();
            vwc vwcVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, vwcVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final int L0() {
        return 0;
    }

    @Override
    public final int R1() {
        int i;
        if (!eb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        uwc a = a();
        if (a != null && (i = a.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final boolean S() {
        return true;
    }

    @Override
    public final boolean T(boolean z, float f, d8a d8aVar) {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int U0() {
        int i;
        if (!eb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        uwc a = a();
        if (a != null && (i = a.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final float Z1() {
        return 0.0f;
    }

    public final uwc a() {
        vwc vwcVar;
        eb1 eb1Var = this.b;
        if (eb1Var != null) {
            uwc uwcVar = eb1Var.a.d;
            if (uwcVar.e > 0) {
                return uwcVar;
            }
        }
        avc avcVar = avc.m1;
        if (avcVar != null && (vwcVar = avcVar.d0) != null) {
            return vwcVar.d;
        }
        rvc d = rvc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override
    public final boolean d1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean g1() {
        return false;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final ap8 m1() {
        return null;
    }

    @Override
    public final void m2(int i, ArrayList arrayList) {
        ya1.a(i, arrayList, false);
    }

    @Override
    public final long n() {
        return 0L;
    }

    @Override
    public final void o(View view) {
        ya1.a = false;
        bm.r(this.e);
        this.b = null;
        avc avcVar = avc.m1;
        if (avcVar != null) {
            try {
                if (avcVar.u0.getParent() == null) {
                    tuc tucVar = avcVar.u0;
                    tucVar.getClass();
                    ((WindowManager) avcVar.b.getSystemService("window")).addView(tucVar, fxc.a());
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
            avcVar.l1 = false;
            avcVar.k1 = null;
            avcVar.y();
            avcVar.u0.invalidate();
        } else if (rvc.d() != null) {
            rvc d = rvc.d();
            q4b q4bVar = d.a;
            try {
                if (q4bVar.getParent() == null) {
                    d.c.addView(q4bVar, d.d);
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View r0(LaunchActivity launchActivity) {
        return new eb1(launchActivity);
    }

    @Override
    public final boolean r1() {
        return false;
    }

    @Override
    public final void s0(View view) {
        bm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        eb1 eb1Var = (eb1) view;
        eb1Var.f.b();
        eb1Var.a.d.e();
    }

    @Override
    public final int v() {
        return 10;
    }

    @Override
    public final void v1() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        avc avcVar = avc.m1;
        if (avcVar != null) {
            avcVar.G0 = true;
            avcVar.d0.d.e();
            avcVar.e0.d.e();
            avcVar.c0.e();
            avcVar.b();
            avcVar.u0.d();
            avc.m1 = null;
            b();
        }
        rvc.b();
    }

    @Override
    public final boolean v2() {
        return true;
    }

    @Override
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void K0(kn8 kn8Var) {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void P0() {
    }

    @Override
    public final void W0(float f) {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void p2(Canvas canvas, int i, int i2) {
    }
}

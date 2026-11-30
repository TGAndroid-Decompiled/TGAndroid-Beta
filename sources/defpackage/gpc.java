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
public final class gpc implements th8 {
    public static gpc h;
    public wh8 a;
    public s91 b;
    public long c;
    public boolean d;
    public final mqa e = new mqa(this, (byte) 14);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (noc.m1 == null && fpc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        fpc fpcVar = null;
        if (sharedInstance != null && z) {
            gpc gpcVar = h;
            if (gpcVar == null) {
                gpcVar = new gpc();
                h = gpcVar;
            }
            wh8 wh8Var = gpcVar.a;
            if (wh8Var == null || !wh8Var.f()) {
                gpcVar.a = rc3.b().k(gpcVar);
            }
            wh8 wh8Var2 = gpcVar.a;
            if (wh8Var2.c == 2) {
                wh8Var2.e();
                return;
            }
            if (noc.m1 == null) {
                fpcVar = fpc.d();
            }
            wh8 wh8Var3 = gpcVar.a;
            if (fpcVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (fpcVar == null || !fpcVar.e) {
                z2 = false;
            }
            byte b = wh8Var3.c;
            if (b != 3) {
                wh8Var3.g = r5;
                wh8Var3.h = z2;
                if (b == 2) {
                    wh8Var3.d = r5;
                } else {
                    wh8Var3.c = r5;
                }
                wh8Var3.b.d();
            }
            gpcVar.a.e();
            return;
        }
        gpc gpcVar2 = h;
        if (gpcVar2 != null) {
            h = null;
            wh8 wh8Var4 = gpcVar2.a;
            if (wh8Var4 != null) {
                gpcVar2.a = null;
                wh8Var4.h();
            }
        }
    }

    @Override
    public final void B0(int i) {
        m91.b(i, false);
        hl.e3(new jwa((byte) 12), 300L);
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final boolean F(boolean z, float f, u2a u2aVar) {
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
        return new s91(launchActivity);
    }

    @Override
    public final void K(View view) {
        hl.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        s91 s91Var = (s91) view;
        s91Var.f.b();
        s91Var.a.d.e();
    }

    @Override
    public final void M(View view) {
        s91 s91Var;
        noc nocVar = noc.m1;
        if (nocVar != null && (s91Var = this.b) == view && !this.f) {
            this.f = true;
            s91Var.getClass();
            s91Var.r = SystemClock.elapsedRealtime();
            s91Var.b();
            nocVar.k1 = this.b.a;
            nocVar.l1 = true;
            nocVar.y();
            try {
                ((WindowManager) nocVar.b.getSystemService("window")).removeView(nocVar.u0);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override
    public final View O() {
        return null;
    }

    @Override
    public final boolean P() {
        noc nocVar = noc.m1;
        if (nocVar != null && nocVar.d0.isAttachedToWindow()) {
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
        if (!s91.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jqc a = a();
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
    public final nj8 Z() {
        return null;
    }

    public final jqc a() {
        kqc kqcVar;
        s91 s91Var = this.b;
        if (s91Var != null) {
            jqc jqcVar = s91Var.a.d;
            if (jqcVar.e > 0) {
                return jqcVar;
            }
        }
        noc nocVar = noc.m1;
        if (nocVar != null && (kqcVar = nocVar.d0) != null) {
            return kqcVar.d;
        }
        fpc d = fpc.d();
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
        noc nocVar = noc.m1;
        if (nocVar != null) {
            nocVar.G0 = true;
            nocVar.d0.d.e();
            nocVar.e0.d.e();
            nocVar.c0.e();
            nocVar.b();
            nocVar.u0.d();
            noc.m1 = null;
            c();
        }
        fpc.b();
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
        m91.a = false;
        hl.r(this.e);
        this.b = null;
        noc nocVar = noc.m1;
        if (nocVar != null) {
            try {
                if (nocVar.u0.getParent() == null) {
                    goc gocVar = nocVar.u0;
                    gocVar.getClass();
                    ((WindowManager) nocVar.b.getSystemService("window")).addView(gocVar, tqc.a());
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
            nocVar.l1 = false;
            nocVar.k1 = null;
            nocVar.y();
            nocVar.u0.invalidate();
        } else if (fpc.d() != null) {
            fpc d = fpc.d();
            qtb qtbVar = d.a;
            try {
                if (qtbVar.getParent() == null) {
                    d.c.addView(qtbVar, d.d);
                }
            } catch (Exception e2) {
                ed4.g(e2, true);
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
        m91.a = z;
        s91 s91Var = (s91) view;
        this.b = s91Var;
        s91Var.b();
        this.c = m91.c();
        this.d = s91.a(VoIPService.getSharedInstance());
        mqa mqaVar = this.e;
        hl.r(mqaVar);
        hl.e3(mqaVar, 500L);
        this.f = false;
        if (noc.m1 == null && fpc.d() != null) {
            fpc d = fpc.d();
            kqc kqcVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, kqcVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override
    public final int o0() {
        int i;
        if (!s91.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jqc a = a();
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
        m91.a(i, arrayList, false);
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
    public final void Q(xh8 xh8Var) {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void U(float f) {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}

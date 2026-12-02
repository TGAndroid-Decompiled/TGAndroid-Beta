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
public final class irc implements oj8 {
    public static irc h;
    public sj8 a;
    public qa1 b;
    public long c;
    public boolean d;
    public final ppa e = new ppa(this, (byte) 16);
    public boolean f;

    public static void c() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (qqc.m1 == null && hrc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        hrc hrcVar = null;
        if (sharedInstance != null && z) {
            irc ircVar = h;
            if (ircVar == null) {
                ircVar = new irc();
                h = ircVar;
            }
            sj8 sj8Var = ircVar.a;
            if (sj8Var == null || !sj8Var.f()) {
                ircVar.a = ee3.b().h(ircVar);
            }
            sj8 sj8Var2 = ircVar.a;
            if (sj8Var2.c == 2) {
                sj8Var2.e();
                return;
            }
            if (qqc.m1 == null) {
                hrcVar = hrc.d();
            }
            sj8 sj8Var3 = ircVar.a;
            if (hrcVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (hrcVar == null || !hrcVar.e) {
                z2 = false;
            }
            byte b = sj8Var3.c;
            if (b != 3) {
                sj8Var3.g = r5;
                sj8Var3.h = z2;
                if (b == 2) {
                    sj8Var3.d = r5;
                } else {
                    sj8Var3.c = r5;
                }
                sj8Var3.b.d();
            }
            ircVar.a.e();
            return;
        }
        irc ircVar2 = h;
        if (ircVar2 != null) {
            h = null;
            sj8 sj8Var4 = ircVar2.a;
            if (sj8Var4 != null) {
                ircVar2.a = null;
                sj8Var4.h();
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
    public final boolean C(boolean z, float f, n4a n4aVar) {
        return false;
    }

    @Override
    public final void C0(int i) {
        ka1.b(i, false);
        ol.e3(new hya((byte) 12), 300L);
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
        qqc qqcVar = qqc.m1;
        if (qqcVar != null && (qa1Var = this.b) == view && !this.f) {
            this.f = true;
            qa1Var.getClass();
            qa1Var.r = SystemClock.elapsedRealtime();
            qa1Var.b();
            qqcVar.k1 = this.b.a;
            qqcVar.l1 = true;
            qqcVar.y();
            try {
                ((WindowManager) qqcVar.b.getSystemService("window")).removeView(qqcVar.u0);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final View M() {
        return null;
    }

    @Override
    public final boolean N() {
        qqc qqcVar = qqc.m1;
        if (qqcVar != null && qqcVar.d0.isAttachedToWindow()) {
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
        jsc a = a();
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

    public final jsc a() {
        ksc kscVar;
        qa1 qa1Var = this.b;
        if (qa1Var != null) {
            jsc jscVar = qa1Var.a.d;
            if (jscVar.e > 0) {
                return jscVar;
            }
        }
        qqc qqcVar = qqc.m1;
        if (qqcVar != null && (kscVar = qqcVar.d0) != null) {
            return kscVar.d;
        }
        hrc d = hrc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override
    public final jl8 a0() {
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
        qqc qqcVar = qqc.m1;
        if (qqcVar != null) {
            qqcVar.G0 = true;
            qqcVar.d0.d.e();
            qqcVar.e0.d.e();
            qqcVar.c0.e();
            qqcVar.b();
            qqcVar.u0.d();
            qqc.m1 = null;
            c();
        }
        hrc.b();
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
        qqc qqcVar = qqc.m1;
        if (qqcVar != null) {
            try {
                if (qqcVar.u0.getParent() == null) {
                    jqc jqcVar = qqcVar.u0;
                    jqcVar.getClass();
                    ((WindowManager) qqcVar.b.getSystemService("window")).addView(jqcVar, tsc.a());
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
            qqcVar.l1 = false;
            qqcVar.k1 = null;
            qqcVar.y();
            qqcVar.u0.invalidate();
        } else if (hrc.d() != null) {
            hrc d = hrc.d();
            qvb qvbVar = d.a;
            try {
                if (qvbVar.getParent() == null) {
                    d.c.addView(qvbVar, d.d);
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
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
        ppa ppaVar = this.e;
        ol.r(ppaVar);
        ol.e3(ppaVar, 500L);
        this.f = false;
        if (qqc.m1 == null && hrc.d() != null) {
            hrc d = hrc.d();
            ksc kscVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, kscVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final int o0() {
        int i;
        if (!qa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jsc a = a();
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
    public final void O(tj8 tj8Var) {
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

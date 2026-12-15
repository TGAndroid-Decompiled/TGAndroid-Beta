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
public final class gvc implements an8 {
    public static gvc h;
    public dn8 a;
    public eb1 b;
    public long c;
    public boolean d;
    public final xta e = new xta(this, (byte) 14);
    public boolean f;

    public static void b() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (ouc.m1 == null && fvc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        fvc fvcVar = null;
        if (sharedInstance != null && z) {
            gvc gvcVar = h;
            if (gvcVar == null) {
                gvcVar = new gvc();
                h = gvcVar;
            }
            dn8 dn8Var = gvcVar.a;
            if (dn8Var == null || !dn8Var.f()) {
                gvcVar.a = bf3.c().k(gvcVar);
            }
            dn8 dn8Var2 = gvcVar.a;
            if (dn8Var2.c == 2) {
                dn8Var2.e();
                return;
            }
            if (ouc.m1 == null) {
                fvcVar = fvc.d();
            }
            dn8 dn8Var3 = gvcVar.a;
            if (fvcVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (fvcVar == null || !fvcVar.e) {
                z2 = false;
            }
            byte b = dn8Var3.c;
            if (b != 3) {
                dn8Var3.g = r5;
                dn8Var3.h = z2;
                if (b == 2) {
                    dn8Var3.d = r5;
                } else {
                    dn8Var3.c = r5;
                }
                dn8Var3.b.d();
            }
            gvcVar.a.e();
            return;
        }
        gvc gvcVar2 = h;
        if (gvcVar2 != null) {
            h = null;
            dn8 dn8Var4 = gvcVar2.a;
            if (dn8Var4 != null) {
                gvcVar2.a = null;
                dn8Var4.h();
            }
        }
    }

    @Override
    public final void A0(View view) {
        eb1 eb1Var;
        ouc oucVar = ouc.m1;
        if (oucVar != null && (eb1Var = this.b) == view && !this.f) {
            this.f = true;
            eb1Var.getClass();
            eb1Var.r = SystemClock.elapsedRealtime();
            eb1Var.b();
            oucVar.k1 = this.b.a;
            oucVar.l1 = true;
            oucVar.y();
            try {
                ((WindowManager) oucVar.b.getSystemService("window")).removeView(oucVar.u0);
            } catch (Exception e) {
                zf4.g(e, true);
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
        bm.g3(new dxa((byte) 14), 300L);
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
        ouc oucVar = ouc.m1;
        if (oucVar != null && oucVar.d0.isAttachedToWindow()) {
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
        xta xtaVar = this.e;
        bm.r(xtaVar);
        bm.g3(xtaVar, 500L);
        this.f = false;
        if (ouc.m1 == null && fvc.d() != null) {
            fvc d = fvc.d();
            iwc iwcVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, iwcVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                zf4.g(e, true);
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
        hwc a = a();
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
    public final boolean T(boolean z, float f, x7a x7aVar) {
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
        hwc a = a();
        if (a != null && (i = a.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final float Z1() {
        return 0.0f;
    }

    public final hwc a() {
        iwc iwcVar;
        eb1 eb1Var = this.b;
        if (eb1Var != null) {
            hwc hwcVar = eb1Var.a.d;
            if (hwcVar.e > 0) {
                return hwcVar;
            }
        }
        ouc oucVar = ouc.m1;
        if (oucVar != null && (iwcVar = oucVar.d0) != null) {
            return iwcVar.d;
        }
        fvc d = fvc.d();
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
    public final uo8 m1() {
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
        ouc oucVar = ouc.m1;
        if (oucVar != null) {
            try {
                if (oucVar.u0.getParent() == null) {
                    huc hucVar = oucVar.u0;
                    hucVar.getClass();
                    ((WindowManager) oucVar.b.getSystemService("window")).addView(hucVar, swc.a());
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            oucVar.l1 = false;
            oucVar.k1 = null;
            oucVar.y();
            oucVar.u0.invalidate();
        } else if (fvc.d() != null) {
            fvc d = fvc.d();
            k4b k4bVar = d.a;
            try {
                if (k4bVar.getParent() == null) {
                    d.c.addView(k4bVar, d.d);
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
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
        ouc oucVar = ouc.m1;
        if (oucVar != null) {
            oucVar.G0 = true;
            oucVar.d0.d.e();
            oucVar.e0.d.e();
            oucVar.c0.e();
            oucVar.b();
            oucVar.u0.d();
            ouc.m1 = null;
            b();
        }
        fvc.b();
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
    public final void K0(en8 en8Var) {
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

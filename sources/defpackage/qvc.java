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
public final class qvc implements en8 {
    public static qvc h;
    public hn8 a;
    public eb1 b;
    public long c;
    public boolean d;
    public final bua e = new bua(this, (byte) 15);
    public boolean f;

    public static void b() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (yuc.m1 == null && pvc.d() == null) {
            z = false;
        } else {
            z = true;
        }
        pvc pvcVar = null;
        if (sharedInstance != null && z) {
            qvc qvcVar = h;
            if (qvcVar == null) {
                qvcVar = new qvc();
                h = qvcVar;
            }
            hn8 hn8Var = qvcVar.a;
            if (hn8Var == null || !hn8Var.f()) {
                qvcVar.a = bf3.c().k(qvcVar);
            }
            hn8 hn8Var2 = qvcVar.a;
            if (hn8Var2.c == 2) {
                hn8Var2.e();
                return;
            }
            if (yuc.m1 == null) {
                pvcVar = pvc.d();
            }
            hn8 hn8Var3 = qvcVar.a;
            if (pvcVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (pvcVar == null || !pvcVar.e) {
                z2 = false;
            }
            byte b = hn8Var3.c;
            if (b != 3) {
                hn8Var3.g = r5;
                hn8Var3.h = z2;
                if (b == 2) {
                    hn8Var3.d = r5;
                } else {
                    hn8Var3.c = r5;
                }
                hn8Var3.b.d();
            }
            qvcVar.a.e();
            return;
        }
        qvc qvcVar2 = h;
        if (qvcVar2 != null) {
            h = null;
            hn8 hn8Var4 = qvcVar2.a;
            if (hn8Var4 != null) {
                qvcVar2.a = null;
                hn8Var4.h();
            }
        }
    }

    @Override
    public final void A0(View view) {
        eb1 eb1Var;
        yuc yucVar = yuc.m1;
        if (yucVar != null && (eb1Var = this.b) == view && !this.f) {
            this.f = true;
            eb1Var.getClass();
            eb1Var.r = SystemClock.elapsedRealtime();
            eb1Var.b();
            yucVar.k1 = this.b.a;
            yucVar.l1 = true;
            yucVar.y();
            try {
                ((WindowManager) yucVar.b.getSystemService("window")).removeView(yucVar.u0);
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
        bm.g3(new hxa((byte) 14), 300L);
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
        yuc yucVar = yuc.m1;
        if (yucVar != null && yucVar.d0.isAttachedToWindow()) {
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
        bua buaVar = this.e;
        bm.r(buaVar);
        bm.g3(buaVar, 500L);
        this.f = false;
        if (yuc.m1 == null && pvc.d() != null) {
            pvc d = pvc.d();
            twc twcVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, twcVar.d);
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
        swc a = a();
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
    public final boolean T(boolean z, float f, b8a b8aVar) {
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
        swc a = a();
        if (a != null && (i = a.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final float Z1() {
        return 0.0f;
    }

    public final swc a() {
        twc twcVar;
        eb1 eb1Var = this.b;
        if (eb1Var != null) {
            swc swcVar = eb1Var.a.d;
            if (swcVar.e > 0) {
                return swcVar;
            }
        }
        yuc yucVar = yuc.m1;
        if (yucVar != null && (twcVar = yucVar.d0) != null) {
            return twcVar.d;
        }
        pvc d = pvc.d();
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
    public final yo8 m1() {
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
        yuc yucVar = yuc.m1;
        if (yucVar != null) {
            try {
                if (yucVar.u0.getParent() == null) {
                    ruc rucVar = yucVar.u0;
                    rucVar.getClass();
                    ((WindowManager) yucVar.b.getSystemService("window")).addView(rucVar, dxc.a());
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
            yucVar.l1 = false;
            yucVar.k1 = null;
            yucVar.y();
            yucVar.u0.invalidate();
        } else if (pvc.d() != null) {
            pvc d = pvc.d();
            o4b o4bVar = d.a;
            try {
                if (o4bVar.getParent() == null) {
                    d.c.addView(o4bVar, d.d);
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
        yuc yucVar = yuc.m1;
        if (yucVar != null) {
            yucVar.G0 = true;
            yucVar.d0.d.e();
            yucVar.e0.d.e();
            yucVar.c0.e();
            yucVar.b();
            yucVar.u0.d();
            yuc.m1 = null;
            b();
        }
        pvc.b();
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
    public final void K0(in8 in8Var) {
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

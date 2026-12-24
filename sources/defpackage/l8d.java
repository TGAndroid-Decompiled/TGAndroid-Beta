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
public final class l8d implements iv8 {
    public static l8d h;
    public lv8 a;
    public uc1 b;
    public long c;
    public boolean d;
    public final l3b e = new l3b(this, (byte) 16);
    public boolean f;

    public static void d() {
        boolean z;
        ?? r5;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z2 = true;
        if (r7d.p1 == null && k8d.d() == null) {
            z = false;
        } else {
            z = true;
        }
        k8d k8dVar = null;
        if (sharedInstance != null && z) {
            l8d l8dVar = h;
            if (l8dVar == null) {
                l8dVar = new l8d();
                h = l8dVar;
            }
            lv8 lv8Var = l8dVar.a;
            if (lv8Var == null || !lv8Var.f()) {
                l8dVar.a = zh3.c().h(l8dVar);
            }
            lv8 lv8Var2 = l8dVar.a;
            if (lv8Var2.c == 2) {
                lv8Var2.e();
                return;
            }
            if (r7d.p1 == null) {
                k8dVar = k8d.d();
            }
            lv8 lv8Var3 = l8dVar.a;
            if (k8dVar != null) {
                r5 = 1;
            } else {
                r5 = 0;
            }
            if (k8dVar == null || !k8dVar.e) {
                z2 = false;
            }
            byte b = lv8Var3.c;
            if (b != 3) {
                lv8Var3.g = r5;
                lv8Var3.h = z2;
                if (b == 2) {
                    lv8Var3.d = r5;
                } else {
                    lv8Var3.c = r5;
                }
                lv8Var3.b.d();
            }
            l8dVar.a.e();
            return;
        }
        l8d l8dVar2 = h;
        if (l8dVar2 != null) {
            h = null;
            lv8 lv8Var4 = l8dVar2.a;
            if (lv8Var4 != null) {
                l8dVar2.a = null;
                lv8Var4.h();
            }
        }
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean C0() {
        return true;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final boolean E0() {
        return true;
    }

    @Override
    public final void F0(int i) {
        oc1.b(i, false);
        cn.h3(new ccb((byte) 13), 300L);
    }

    @Override
    public final View H(LaunchActivity launchActivity) {
        return new uc1(launchActivity);
    }

    @Override
    public final void I(View view) {
        cn.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        uc1 uc1Var = (uc1) view;
        uc1Var.f.b();
        uc1Var.a.d.e();
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final void O(View view) {
        uc1 uc1Var;
        r7d r7dVar = r7d.p1;
        if (r7dVar != null && (uc1Var = this.b) == view && !this.f) {
            this.f = true;
            uc1Var.getClass();
            uc1Var.r = SystemClock.elapsedRealtime();
            uc1Var.b();
            r7dVar.n1 = this.b.a;
            r7dVar.o1 = true;
            r7dVar.y();
            try {
                ((WindowManager) r7dVar.b.getSystemService("window")).removeView(r7dVar.x0);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final View Q() {
        return null;
    }

    @Override
    public final boolean R() {
        r7d r7dVar = r7d.p1;
        if (r7dVar != null && r7dVar.g0.isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    @Override
    public final int T() {
        return 0;
    }

    @Override
    public final int Y() {
        int i;
        if (!uc1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        p9d b = b();
        if (b != null && (i = b.e) > 0) {
            return i;
        }
        return 9;
    }

    @Override
    public final boolean a0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 11 && sharedInstance.getCallState() != 10) {
            return true;
        }
        return false;
    }

    public final p9d b() {
        r9d r9dVar;
        uc1 uc1Var = this.b;
        if (uc1Var != null) {
            p9d p9dVar = uc1Var.a.d;
            if (p9dVar.e > 0) {
                return p9dVar;
            }
        }
        r7d r7dVar = r7d.p1;
        if (r7dVar != null && (r9dVar = r7dVar.g0) != null) {
            return r9dVar.d;
        }
        k8d d = k8d.d();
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
    public final ex8 c0() {
        return null;
    }

    @Override
    public final boolean d0() {
        return false;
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
    public final void h0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        r7d r7dVar = r7d.p1;
        if (r7dVar != null) {
            r7dVar.J0 = true;
            r7dVar.g0.d.e();
            r7dVar.h0.d.e();
            r7dVar.f0.e();
            r7dVar.b();
            r7dVar.x0.d();
            r7d.p1 = null;
            d();
        }
        k8d.b();
    }

    @Override
    public final void j0(View view) {
        boolean z;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        } else {
            z = false;
        }
        oc1.a = z;
        uc1 uc1Var = (uc1) view;
        this.b = uc1Var;
        uc1Var.b();
        this.c = oc1.c();
        this.d = uc1.a(VoIPService.getSharedInstance());
        l3b l3bVar = this.e;
        cn.r(l3bVar);
        cn.h3(l3bVar, 500L);
        this.f = false;
        if (r7d.p1 == null && k8d.d() != null) {
            k8d d = k8d.d();
            r9d r9dVar = this.b.a;
            d.getClass();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setSinks(d.r.d, r9dVar.d);
            }
            try {
                d.c.removeView(d.a);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        oc1.a = false;
        cn.r(this.e);
        this.b = null;
        r7d r7dVar = r7d.p1;
        if (r7dVar != null) {
            try {
                if (r7dVar.x0.getParent() == null) {
                    k7d k7dVar = r7dVar.x0;
                    k7dVar.getClass();
                    ((WindowManager) r7dVar.b.getSystemService("window")).addView(k7dVar, aad.a());
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            r7dVar.o1 = false;
            r7dVar.n1 = null;
            r7dVar.y();
            r7dVar.x0.invalidate();
        } else if (k8d.d() != null) {
            k8d d = k8d.d();
            kac kacVar = d.a;
            try {
                if (kacVar.getParent() == null) {
                    d.c.addView(kacVar, d.d);
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final int p0() {
        int i;
        if (!uc1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        p9d b = b();
        if (b != null && (i = b.f) > 0) {
            return i;
        }
        return 16;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final p6a s0() {
        return null;
    }

    @Override
    public final float t0() {
        return 0.0f;
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
        oc1.a(i, arrayList, false);
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final boolean z(boolean z, float f, lha lhaVar) {
        return false;
    }

    @Override
    public final void W() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void S(mv8 mv8Var) {
    }

    @Override
    public final void Z(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void z0(Canvas canvas, int i, int i2) {
    }
}

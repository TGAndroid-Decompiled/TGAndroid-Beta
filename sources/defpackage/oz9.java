package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;
public final class oz9 implements um8, uv7 {
    public static oz9 w;
    public xm8 a;
    public d1c c;
    public boolean d;
    public vm8 e;
    public nz9 f;
    public mz9 h;
    public final int r;
    public long s;
    public final lz9 b = new lz9(this);
    public final bv6 n = new bv6(this, (byte) 27);

    public oz9(int i) {
        this.r = i;
        yv7.f(i).a(this, yv7.x2);
        yv7.f(i).a(this, yv7.C2);
    }

    public static ne2 c() {
        ne2 ne2Var;
        a1c a1cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            ne2Var = sharedInstance.groupCall;
        } else {
            ne2Var = null;
        }
        if (sharedInstance == null || ne2Var == null || (a1cVar = ne2Var.b) == null || !a1cVar.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return ne2Var;
    }

    public static boolean e() {
        xm8 xm8Var;
        oz9 oz9Var = w;
        if (oz9Var != null && (xm8Var = oz9Var.a) != null && xm8Var.g()) {
            return true;
        }
        return false;
    }

    public static void f(Activity activity) {
        ym8 i;
        int i2;
        if (c() != null) {
            oz9 oz9Var = w;
            if (oz9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = b6f.w0;
                }
                oz9 oz9Var2 = new oz9(i2);
                w = oz9Var2;
                oz9Var = oz9Var2;
            }
            xm8 xm8Var = oz9Var.a;
            if (xm8Var == null || !xm8Var.f()) {
                oz9Var.a = we3.b().h(oz9Var);
            }
            xm8 xm8Var2 = oz9Var.a;
            if (xm8Var2.c != 0 || (i = xm8Var2.i(activity, null, true)) == null) {
                return;
            }
            vm8 vm8Var = new vm8(i);
            oz9Var.e = vm8Var;
            oz9Var.b.a = vm8Var;
            oz9Var.a();
            oz9Var.s = SystemClock.elapsedRealtime();
            bv6 bv6Var = oz9Var.n;
            nm.r(bv6Var);
            nm.i3(bv6Var, 700L);
            mg5 mg5Var = mg5.r5;
            if (mg5Var != null) {
                mg5Var.dismiss();
            }
            kz9 kz9Var = kz9.T0;
            if (kz9Var != null) {
                kz9Var.dismiss();
            }
            nm.h3(new yt6((byte) 20));
        }
    }

    public static void j(boolean z) {
        int i;
        mg5 mg5Var = mg5.r5;
        int i2 = 0;
        if (mg5Var != null && mg5Var.getWindow() != null) {
            View decorView = mg5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        kz9 kz9Var = kz9.T0;
        if (kz9Var != null && kz9Var.getWindow() != null) {
            View decorView2 = kz9Var.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void m() {
        int i;
        ne2 c = c();
        oz9 oz9Var = w;
        if (c == null) {
            if (oz9Var != null) {
                w = null;
                int i2 = oz9Var.r;
                yv7.f(i2).n(oz9Var, yv7.x2);
                yv7.f(i2).n(oz9Var, yv7.C2);
                xm8 xm8Var = oz9Var.a;
                if (xm8Var != null) {
                    oz9Var.a = null;
                    xm8Var.h();
                }
                oz9Var.h();
                return;
            }
            return;
        }
        if (oz9Var == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = b6f.w0;
            }
            oz9Var = new oz9(i);
            w = oz9Var;
        }
        xm8 xm8Var2 = oz9Var.a;
        if (xm8Var2 == null || !xm8Var2.f()) {
            oz9Var.a = we3.b().h(oz9Var);
        }
        w.a();
        w.a.e();
    }

    @Override
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View C(LaunchActivity launchActivity) {
        return new nz9(this, launchActivity);
    }

    @Override
    public final void D(View view) {
        if (view == this.f) {
            j(false);
        }
        nz9 nz9Var = this.f;
        if (view == nz9Var) {
            nz9Var.b = false;
            nm.r(nz9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        nz9 nz9Var2 = (nz9) view;
        nz9Var2.b = false;
        nm.r(nz9Var2.e);
        nz9Var2.a.d.e();
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void F(View view) {
        j(true);
    }

    @Override
    public final View G() {
        return null;
    }

    @Override
    public final boolean H() {
        if (kz9.T0 != null && mg5.s5) {
            return true;
        }
        return false;
    }

    @Override
    public final void I(ym8 ym8Var) {
        vm8 vm8Var = new vm8(ym8Var);
        this.e = vm8Var;
        this.b.a = vm8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        bv6 bv6Var = this.n;
        nm.r(bv6Var);
        nm.i3(bv6Var, 700L);
    }

    @Override
    public final int J() {
        return 0;
    }

    @Override
    public final int L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz9.L():int");
    }

    @Override
    public final boolean P() {
        if (c() != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final po8 S() {
        return null;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void U() {
        this.a = null;
        if (this.f != null) {
            j(false);
        }
        h();
        nm.h3(new yt6((byte) 20));
        nm.h3(new yt6((byte) 19));
    }

    @Override
    public final void X(View view) {
        nz9 nz9Var = (nz9) view;
        this.f = nz9Var;
        if (!nz9Var.b) {
            nz9Var.b = true;
            nm.i3(nz9Var.e, 500L);
        }
        nz9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override
    public final void Y() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (sharedInstance != null && launchActivity != null && c() != null) {
            if (mg5.r5 == null && kz9.T0 == null) {
                mg5.O0(launchActivity, j5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                vm8 vm8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new jl9(this, vm8Var, (byte) 5));
                nm.h3(new yt6((byte) 20));
                return;
            }
            return;
        }
        xm8 xm8Var = this.a;
        if (xm8Var != null) {
            xm8Var.b();
        }
    }

    @Override
    public final int Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz9.Z():int");
    }

    public final void a() {
        boolean z;
        d1c d1cVar;
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ne2 c = c();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && c != null && !c.f.isEmpty()) {
            oe2 oe2Var = (oe2) c.f.get(0);
            d1cVar = oe2Var.a;
            z2 = oe2Var.b;
        } else {
            d1cVar = null;
        }
        d1c d1cVar2 = this.c;
        if (d1cVar != d1cVar2 || z2 != this.d) {
            if (d1cVar2 != null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null) {
                    sharedInstance2.removeExtraRemoteSink(this.c, this.d, this.b);
                }
                this.c = null;
            }
            if (d1cVar != null && sharedInstance != null && sharedInstance.addExtraRemoteSink(d1cVar, z2, this.b)) {
                this.c = d1cVar;
                this.d = z2;
                StringBuilder sb = new StringBuilder("bound ");
                if (z2) {
                    str = d1cVar.presentationEndpoint;
                } else {
                    str = d1cVar.videoEndpoint;
                }
                sb.append(str);
                String sb2 = sb.toString();
                if (y21.a) {
                    tg4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final yw9 a0() {
        return null;
    }

    @Override
    public final float b0() {
        return 0.0f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.x2 || i == yv7.C2) {
            a();
            nz9 nz9Var = this.f;
            if (nz9Var != null) {
                nz9Var.a();
            }
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        nm.r(this.n);
        mz9 mz9Var = this.h;
        if (mz9Var != null) {
            mz9Var.a.J();
            VideoFrame videoFrame = mz9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                mz9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        vm8 vm8Var = this.e;
        if (vm8Var != null) {
            vm8Var.a();
            this.e = null;
        }
        if (this.c != null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.removeExtraRemoteSink(this.c, this.d, this.b);
            }
            this.c = null;
        }
    }

    @Override
    public final boolean i0() {
        return false;
    }

    @Override
    public final boolean j0() {
        return true;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final void l(View view) {
        j(false);
        nz9 nz9Var = this.f;
        if (view == nz9Var) {
            nz9Var.b = false;
            nm.r(nz9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override
    public final int q() {
        return 10;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        vm8 vm8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (vm8Var != null) {
            vm8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final boolean x(boolean z, float f, j7a j7aVar) {
        return false;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void K() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void l0(int i) {
    }

    @Override
    public final void d0(int i, ArrayList arrayList) {
    }

    @Override
    public final void h0(Canvas canvas, int i, int i2) {
    }
}

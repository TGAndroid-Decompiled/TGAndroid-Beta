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
public final class h1a implements mo8, ax7 {
    public static h1a w;
    public po8 a;
    public u3c c;
    public boolean d;
    public no8 e;
    public g1a f;
    public f1a h;
    public final int r;
    public long s;
    public final e1a b = new e1a(this);
    public final hw6 n = new hw6(this, (byte) 27);

    public h1a(int i) {
        this.r = i;
        ex7.f(i).a(this, ex7.x2);
        ex7.f(i).a(this, ex7.C2);
    }

    public static oe2 c() {
        oe2 oe2Var;
        r3c r3cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            oe2Var = sharedInstance.groupCall;
        } else {
            oe2Var = null;
        }
        if (sharedInstance == null || oe2Var == null || (r3cVar = oe2Var.b) == null || !r3cVar.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return oe2Var;
    }

    public static boolean e() {
        po8 po8Var;
        h1a h1aVar = w;
        if (h1aVar != null && (po8Var = h1aVar.a) != null && po8Var.g()) {
            return true;
        }
        return false;
    }

    public static void f(Activity activity) {
        qo8 i;
        int i2;
        if (c() != null) {
            h1a h1aVar = w;
            if (h1aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = t9f.w0;
                }
                h1a h1aVar2 = new h1a(i2);
                w = h1aVar2;
                h1aVar = h1aVar2;
            }
            po8 po8Var = h1aVar.a;
            if (po8Var == null || !po8Var.f()) {
                h1aVar.a = xe3.b().h(h1aVar);
            }
            po8 po8Var2 = h1aVar.a;
            if (po8Var2.c != 0 || (i = po8Var2.i(activity, null, true)) == null) {
                return;
            }
            no8 no8Var = new no8(i);
            h1aVar.e = no8Var;
            h1aVar.b.a = no8Var;
            h1aVar.a();
            h1aVar.s = SystemClock.elapsedRealtime();
            hw6 hw6Var = h1aVar.n;
            nm.r(hw6Var);
            nm.i3(hw6Var, 700L);
            og5 og5Var = og5.r5;
            if (og5Var != null) {
                og5Var.dismiss();
            }
            d1a d1aVar = d1a.T0;
            if (d1aVar != null) {
                d1aVar.dismiss();
            }
            nm.h3(new ln6((byte) 24));
        }
    }

    public static void j(boolean z) {
        int i;
        og5 og5Var = og5.r5;
        int i2 = 0;
        if (og5Var != null && og5Var.getWindow() != null) {
            View decorView = og5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        d1a d1aVar = d1a.T0;
        if (d1aVar != null && d1aVar.getWindow() != null) {
            View decorView2 = d1aVar.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void m() {
        int i;
        oe2 c = c();
        h1a h1aVar = w;
        if (c == null) {
            if (h1aVar != null) {
                w = null;
                int i2 = h1aVar.r;
                ex7.f(i2).n(h1aVar, ex7.x2);
                ex7.f(i2).n(h1aVar, ex7.C2);
                po8 po8Var = h1aVar.a;
                if (po8Var != null) {
                    h1aVar.a = null;
                    po8Var.h();
                }
                h1aVar.h();
                return;
            }
            return;
        }
        if (h1aVar == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = t9f.w0;
            }
            h1aVar = new h1a(i);
            w = h1aVar;
        }
        po8 po8Var2 = h1aVar.a;
        if (po8Var2 == null || !po8Var2.f()) {
            h1aVar.a = xe3.b().h(h1aVar);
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
        return new g1a(this, launchActivity);
    }

    @Override
    public final void D(View view) {
        if (view == this.f) {
            j(false);
        }
        g1a g1aVar = this.f;
        if (view == g1aVar) {
            g1aVar.b = false;
            nm.r(g1aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        g1a g1aVar2 = (g1a) view;
        g1aVar2.b = false;
        nm.r(g1aVar2.e);
        g1aVar2.a.d.e();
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
        if (d1a.T0 != null && og5.s5) {
            return true;
        }
        return false;
    }

    @Override
    public final void I(qo8 qo8Var) {
        no8 no8Var = new no8(qo8Var);
        this.e = no8Var;
        this.b.a = no8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        hw6 hw6Var = this.n;
        nm.r(hw6Var);
        nm.i3(hw6Var, 700L);
    }

    @Override
    public final int J() {
        return 0;
    }

    @Override
    public final int L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1a.L():int");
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
    public final hq8 S() {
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
        nm.h3(new ln6((byte) 24));
        nm.h3(new ln6((byte) 23));
    }

    @Override
    public final void X(View view) {
        g1a g1aVar = (g1a) view;
        this.f = g1aVar;
        if (!g1aVar.b) {
            g1aVar.b = true;
            nm.i3(g1aVar.e, 500L);
        }
        g1aVar.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override
    public final void Y() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (sharedInstance != null && launchActivity != null && c() != null) {
            if (og5.r5 == null && d1a.T0 == null) {
                og5.O0(launchActivity, j5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                no8 no8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new yn9(this, no8Var, (byte) 4));
                nm.h3(new ln6((byte) 24));
                return;
            }
            return;
        }
        po8 po8Var = this.a;
        if (po8Var != null) {
            po8Var.b();
        }
    }

    public final void a() {
        boolean z;
        u3c u3cVar;
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        oe2 c = c();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && c != null && !c.f.isEmpty()) {
            pe2 pe2Var = (pe2) c.f.get(0);
            u3cVar = pe2Var.a;
            z2 = pe2Var.b;
        } else {
            u3cVar = null;
        }
        u3c u3cVar2 = this.c;
        if (u3cVar != u3cVar2 || z2 != this.d) {
            if (u3cVar2 != null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null) {
                    sharedInstance2.removeExtraRemoteSink(this.c, this.d, this.b);
                }
                this.c = null;
            }
            if (u3cVar != null && sharedInstance != null && sharedInstance.addExtraRemoteSink(u3cVar, z2, this.b)) {
                this.c = u3cVar;
                this.d = z2;
                StringBuilder sb = new StringBuilder("bound ");
                if (z2) {
                    str = u3cVar.presentationEndpoint;
                } else {
                    str = u3cVar.videoEndpoint;
                }
                sb.append(str);
                String sb2 = sb.toString();
                if (z21.a) {
                    ug4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final int a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1a.a0():int");
    }

    @Override
    public final sy9 b0() {
        return null;
    }

    @Override
    public final float d0() {
        return 0.0f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.x2 || i == ex7.C2) {
            a();
            g1a g1aVar = this.f;
            if (g1aVar != null) {
                g1aVar.a();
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
        f1a f1aVar = this.h;
        if (f1aVar != null) {
            f1aVar.a.J();
            VideoFrame videoFrame = f1aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                f1aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        no8 no8Var = this.e;
        if (no8Var != null) {
            no8Var.a();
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
    public final boolean j0() {
        return false;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final boolean k0() {
        return true;
    }

    @Override
    public final void l(View view) {
        j(false);
        g1a g1aVar = this.f;
        if (view == g1aVar) {
            g1aVar.b = false;
            nm.r(g1aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override
    public final boolean l0() {
        return false;
    }

    @Override
    public final int q() {
        return 10;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        no8 no8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (no8Var != null) {
            no8Var.a();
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
    public final boolean x(boolean z, float f, e9a e9aVar) {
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
    public final void m0(int i) {
    }

    @Override
    public final void g0(int i, ArrayList arrayList) {
    }

    @Override
    public final void i0(Canvas canvas, int i, int i2) {
    }
}

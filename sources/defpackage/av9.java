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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;
public final class av9 implements th8, hq7 {
    public static av9 w;
    public wh8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public uh8 e;
    public zu9 f;
    public yu9 h;
    public final int r;
    public long s;
    public final xu9 b = new xu9(this);
    public final wk7 n = new wk7(this, (byte) 22);

    public av9(int i) {
        this.r = i;
        lq7.f(i).a(this, lq7.v2);
        lq7.f(i).a(this, lq7.A2);
    }

    public static ed2 c() {
        ed2 ed2Var;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            ed2Var = sharedInstance.groupCall;
        } else {
            ed2Var = null;
        }
        if (sharedInstance == null || ed2Var == null || (groupCall = ed2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return ed2Var;
    }

    public static boolean d() {
        wh8 wh8Var;
        av9 av9Var = w;
        if (av9Var != null && (wh8Var = av9Var.a) != null && wh8Var.g()) {
            return true;
        }
        return false;
    }

    public static void e(Activity activity) {
        xh8 i;
        int i2;
        if (c() != null) {
            av9 av9Var = w;
            if (av9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = wec.t0;
                }
                av9 av9Var2 = new av9(i2);
                w = av9Var2;
                av9Var = av9Var2;
            }
            wh8 wh8Var = av9Var.a;
            if (wh8Var == null || !wh8Var.f()) {
                av9Var.a = rc3.b().k(av9Var);
            }
            wh8 wh8Var2 = av9Var.a;
            if (wh8Var2.c != 0 || (i = wh8Var2.i(activity, null, true)) == null) {
                return;
            }
            uh8 uh8Var = new uh8(i);
            av9Var.e = uh8Var;
            av9Var.b.a = uh8Var;
            av9Var.a();
            av9Var.s = SystemClock.elapsedRealtime();
            wk7 wk7Var = av9Var.n;
            hl.r(wk7Var);
            hl.e3(wk7Var, 700L);
            lb5 lb5Var = lb5.s5;
            if (lb5Var != null) {
                lb5Var.dismiss();
            }
            vu9 vu9Var = vu9.Q0;
            if (vu9Var != null) {
                vu9Var.dismiss();
            }
            hl.d3(new zi6((byte) 22));
        }
    }

    public static void h(boolean z) {
        int i;
        lb5 lb5Var = lb5.s5;
        int i2 = 0;
        if (lb5Var != null && lb5Var.getWindow() != null) {
            View decorView = lb5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        vu9 vu9Var = vu9.Q0;
        if (vu9Var != null && vu9Var.getWindow() != null) {
            View decorView2 = vu9Var.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void m() {
        int i;
        ed2 c = c();
        av9 av9Var = w;
        if (c == null) {
            if (av9Var != null) {
                w = null;
                int i2 = av9Var.r;
                lq7.f(i2).n(av9Var, lq7.v2);
                lq7.f(i2).n(av9Var, lq7.A2);
                wh8 wh8Var = av9Var.a;
                if (wh8Var != null) {
                    av9Var.a = null;
                    wh8Var.h();
                }
                av9Var.f();
                return;
            }
            return;
        }
        if (av9Var == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = wec.t0;
            }
            av9Var = new av9(i);
            w = av9Var;
        }
        wh8 wh8Var2 = av9Var.a;
        if (wh8Var2 == null || !wh8Var2.f()) {
            av9Var.a = rc3.b().k(av9Var);
        }
        w.a();
        w.a.e();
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
        return new zu9(this, launchActivity);
    }

    @Override
    public final void K(View view) {
        if (view == this.f) {
            h(false);
        }
        zu9 zu9Var = this.f;
        if (view == zu9Var) {
            zu9Var.b = false;
            hl.r(zu9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        zu9 zu9Var2 = (zu9) view;
        zu9Var2.b = false;
        hl.r(zu9Var2.e);
        zu9Var2.a.d.e();
    }

    @Override
    public final void M(View view) {
        h(true);
    }

    @Override
    public final View O() {
        return null;
    }

    @Override
    public final boolean P() {
        if (vu9.Q0 != null && lb5.t5) {
            return true;
        }
        return false;
    }

    @Override
    public final void Q(xh8 xh8Var) {
        uh8 uh8Var = new uh8(xh8Var);
        this.e = uh8Var;
        this.b.a = uh8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        wk7 wk7Var = this.n;
        hl.r(wk7Var);
        hl.e3(wk7Var, 700L);
    }

    @Override
    public final int R() {
        return 0;
    }

    @Override
    public final int T() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av9.T():int");
    }

    @Override
    public final boolean W() {
        if (c() != null) {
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

    public final void a() {
        boolean z;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ed2 c = c();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && c != null && !c.f.isEmpty()) {
            fd2 fd2Var = (fd2) c.f.get(0);
            groupCallParticipant = fd2Var.a;
            z2 = fd2Var.b;
        } else {
            groupCallParticipant = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = this.c;
        if (groupCallParticipant != groupCallParticipant2 || z2 != this.d) {
            if (groupCallParticipant2 != null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null) {
                    sharedInstance2.removeExtraRemoteSink(this.c, this.d, this.b);
                }
                this.c = null;
            }
            if (groupCallParticipant != null && sharedInstance != null && sharedInstance.addExtraRemoteSink(groupCallParticipant, z2, this.b)) {
                this.c = groupCallParticipant;
                this.d = z2;
                StringBuilder sb = new StringBuilder("bound ");
                if (z2) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                sb.append(str);
                String sb2 = sb.toString();
                if (g11.a) {
                    ed4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.v2 || i == lq7.A2) {
            a();
            zu9 zu9Var = this.f;
            if (zu9Var != null) {
                zu9Var.a();
            }
        }
    }

    @Override
    public final void e0() {
        this.a = null;
        if (this.f != null) {
            h(false);
        }
        f();
        hl.d3(new zi6((byte) 22));
        hl.d3(new zi6((byte) 21));
    }

    public final void f() {
        hl.r(this.n);
        yu9 yu9Var = this.h;
        if (yu9Var != null) {
            yu9Var.a.K();
            VideoFrame videoFrame = yu9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                yu9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        uh8 uh8Var = this.e;
        if (uh8Var != null) {
            uh8Var.a();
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
        h(false);
        zu9 zu9Var = this.f;
        if (view == zu9Var) {
            zu9Var.b = false;
            hl.r(zu9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override
    public final void m0(View view) {
        zu9 zu9Var = (zu9) view;
        this.f = zu9Var;
        if (!zu9Var.b) {
            zu9Var.b = true;
            hl.e3(zu9Var.e, 500L);
        }
        zu9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override
    public final void n0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance != null && launchActivity != null && c() != null) {
            if (lb5.s5 == null && vu9.Q0 == null) {
                lb5.T0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                uh8 uh8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new wu9(this, uh8Var, (byte) 0));
                hl.d3(new zi6((byte) 22));
                return;
            }
            return;
        }
        wh8 wh8Var = this.a;
        if (wh8Var != null) {
            wh8Var.b();
        }
    }

    @Override
    public final int o0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av9.o0():int");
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
        uh8 uh8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (uh8Var != null) {
            uh8Var.a();
        }
        surfaceTexture.release();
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
        return false;
    }

    @Override
    public final void B0(int i) {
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
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}

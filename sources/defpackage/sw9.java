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
public final class sw9 implements nj8, zr7 {
    public static sw9 w;
    public rj8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public oj8 e;
    public rw9 f;
    public qw9 h;
    public final int r;
    public long s;
    public final pw9 b = new pw9(this);
    public final y87 n = new y87(this, (byte) 24);

    public sw9(int i) {
        this.r = i;
        ds7.f(i).a(this, ds7.v2);
        ds7.f(i).a(this, ds7.A2);
    }

    public static le2 c() {
        le2 le2Var;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            le2Var = sharedInstance.groupCall;
        } else {
            le2Var = null;
        }
        if (sharedInstance == null || le2Var == null || (groupCall = le2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return le2Var;
    }

    public static boolean e() {
        rj8 rj8Var;
        sw9 sw9Var = w;
        if (sw9Var != null && (rj8Var = sw9Var.a) != null && rj8Var.g()) {
            return true;
        }
        return false;
    }

    public static void f(Activity activity) {
        sj8 i;
        int i2;
        if (c() != null) {
            sw9 sw9Var = w;
            if (sw9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = xgc.t0;
                }
                sw9 sw9Var2 = new sw9(i2);
                w = sw9Var2;
                sw9Var = sw9Var2;
            }
            rj8 rj8Var = sw9Var.a;
            if (rj8Var == null || !rj8Var.f()) {
                sw9Var.a = ee3.b().h(sw9Var);
            }
            rj8 rj8Var2 = sw9Var.a;
            if (rj8Var2.c != 0 || (i = rj8Var2.i(activity, null, true)) == null) {
                return;
            }
            oj8 oj8Var = new oj8(i);
            sw9Var.e = oj8Var;
            sw9Var.b.a = oj8Var;
            sw9Var.a();
            sw9Var.s = SystemClock.elapsedRealtime();
            y87 y87Var = sw9Var.n;
            ol.r(y87Var);
            ol.e3(y87Var, 700L);
            dd5 dd5Var = dd5.o5;
            if (dd5Var != null) {
                dd5Var.dismiss();
            }
            nw9 nw9Var = nw9.Q0;
            if (nw9Var != null) {
                nw9Var.dismiss();
            }
            ol.d3(new qk6((byte) 22));
        }
    }

    public static void i(boolean z) {
        int i;
        dd5 dd5Var = dd5.o5;
        int i2 = 0;
        if (dd5Var != null && dd5Var.getWindow() != null) {
            View decorView = dd5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        nw9 nw9Var = nw9.Q0;
        if (nw9Var != null && nw9Var.getWindow() != null) {
            View decorView2 = nw9Var.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void m() {
        int i;
        le2 c = c();
        sw9 sw9Var = w;
        if (c == null) {
            if (sw9Var != null) {
                w = null;
                int i2 = sw9Var.r;
                ds7.f(i2).n(sw9Var, ds7.v2);
                ds7.f(i2).n(sw9Var, ds7.A2);
                rj8 rj8Var = sw9Var.a;
                if (rj8Var != null) {
                    sw9Var.a = null;
                    rj8Var.h();
                }
                sw9Var.h();
                return;
            }
            return;
        }
        if (sw9Var == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = xgc.t0;
            }
            sw9Var = new sw9(i);
            w = sw9Var;
        }
        rj8 rj8Var2 = sw9Var.a;
        if (rj8Var2 == null || !rj8Var2.f()) {
            sw9Var.a = ee3.b().h(sw9Var);
        }
        w.a();
        w.a.e();
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final boolean C(boolean z, float f, m4a m4aVar) {
        return false;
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
        return new rw9(this, launchActivity);
    }

    @Override
    public final void H(View view) {
        if (view == this.f) {
            i(false);
        }
        rw9 rw9Var = this.f;
        if (view == rw9Var) {
            rw9Var.b = false;
            ol.r(rw9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        rw9 rw9Var2 = (rw9) view;
        rw9Var2.b = false;
        ol.r(rw9Var2.e);
        rw9Var2.a.d.e();
    }

    @Override
    public final void L(View view) {
        i(true);
    }

    @Override
    public final View M() {
        return null;
    }

    @Override
    public final boolean N() {
        if (nw9.Q0 != null && dd5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final void O(sj8 sj8Var) {
        oj8 oj8Var = new oj8(sj8Var);
        this.e = oj8Var;
        this.b.a = oj8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        y87 y87Var = this.n;
        ol.r(y87Var);
        ol.e3(y87Var, 700L);
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final int S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw9.S():int");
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

    public final void a() {
        boolean z;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        le2 c = c();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && c != null && !c.f.isEmpty()) {
            me2 me2Var = (me2) c.f.get(0);
            groupCallParticipant = me2Var.a;
            z2 = me2Var.b;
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
                if (d21.a) {
                    ue4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final il8 a0() {
        return null;
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.v2 || i == ds7.A2) {
            a();
            rw9 rw9Var = this.f;
            if (rw9Var != null) {
                rw9Var.a();
            }
        }
    }

    @Override
    public final void e0() {
        this.a = null;
        if (this.f != null) {
            i(false);
        }
        h();
        ol.d3(new qk6((byte) 22));
        ol.d3(new qk6((byte) 21));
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
        ol.r(this.n);
        qw9 qw9Var = this.h;
        if (qw9Var != null) {
            qw9Var.a.K();
            VideoFrame videoFrame = qw9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                qw9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        oj8 oj8Var = this.e;
        if (oj8Var != null) {
            oj8Var.a();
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
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        i(false);
        rw9 rw9Var = this.f;
        if (view == rw9Var) {
            rw9Var.b = false;
            ol.r(rw9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override
    public final void l0(View view) {
        rw9 rw9Var = (rw9) view;
        this.f = rw9Var;
        if (!rw9Var.b) {
            rw9Var.b = true;
            ol.e3(rw9Var.e, 500L);
        }
        rw9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override
    public final void n0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance != null && launchActivity != null && c() != null) {
            if (dd5.o5 == null && nw9.Q0 == null) {
                dd5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                oj8 oj8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new ow9(this, oj8Var, (byte) 0));
                ol.d3(new qk6((byte) 22));
                return;
            }
            return;
        }
        rj8 rj8Var = this.a;
        if (rj8Var != null) {
            rj8Var.b();
        }
    }

    @Override
    public final int o0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw9.o0():int");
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
        oj8 oj8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (oj8Var != null) {
            oj8Var.a();
        }
        surfaceTexture.release();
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
    public final void C0(int i) {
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
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}

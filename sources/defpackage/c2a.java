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
public final class c2a implements wo8, tw7 {
    public static c2a w;
    public zo8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public xo8 e;
    public b2a f;
    public a2a h;
    public final int r;
    public long s;
    public final z1a b = new z1a(this);
    public final ke7 n = new ke7(this, (byte) 23);

    public c2a(int i) {
        this.r = i;
        xw7.f(i).a(this, xw7.x2);
        xw7.f(i).a(this, xw7.C2);
    }

    public static ze2 b() {
        ze2 ze2Var;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            ze2Var = sharedInstance.groupCall;
        } else {
            ze2Var = null;
        }
        if (sharedInstance == null || ze2Var == null || (groupCall = ze2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return ze2Var;
    }

    public static boolean e() {
        zo8 zo8Var;
        c2a c2aVar = w;
        if (c2aVar != null && (zo8Var = c2aVar.a) != null && zo8Var.g()) {
            return true;
        }
        return false;
    }

    public static void f(Activity activity) {
        ap8 i;
        int i2;
        if (b() != null) {
            c2a c2aVar = w;
            if (c2aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = znc.t0;
                }
                c2a c2aVar2 = new c2a(i2);
                w = c2aVar2;
                c2aVar = c2aVar2;
            }
            zo8 zo8Var = c2aVar.a;
            if (zo8Var == null || !zo8Var.f()) {
                c2aVar.a = xe3.c().k(c2aVar);
            }
            zo8 zo8Var2 = c2aVar.a;
            if (zo8Var2.c != 0 || (i = zo8Var2.i(activity, null, true)) == null) {
                return;
            }
            xo8 xo8Var = new xo8(i);
            c2aVar.e = xo8Var;
            c2aVar.b.a = xo8Var;
            c2aVar.a();
            c2aVar.s = SystemClock.elapsedRealtime();
            ke7 ke7Var = c2aVar.n;
            bm.r(ke7Var);
            bm.h3(ke7Var, 700L);
            jg5 jg5Var = jg5.o5;
            if (jg5Var != null) {
                jg5Var.dismiss();
            }
            y1a y1aVar = y1a.Q0;
            if (y1aVar != null) {
                y1aVar.dismiss();
            }
            bm.g3(new ft6((byte) 21));
        }
    }

    public static void h(boolean z) {
        int i;
        jg5 jg5Var = jg5.o5;
        int i2 = 0;
        if (jg5Var != null && jg5Var.getWindow() != null) {
            View decorView = jg5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        y1a y1aVar = y1a.Q0;
        if (y1aVar != null && y1aVar.getWindow() != null) {
            View decorView2 = y1aVar.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void m() {
        int i;
        ze2 b = b();
        c2a c2aVar = w;
        if (b == null) {
            if (c2aVar != null) {
                w = null;
                int i2 = c2aVar.r;
                xw7.f(i2).n(c2aVar, xw7.x2);
                xw7.f(i2).n(c2aVar, xw7.C2);
                zo8 zo8Var = c2aVar.a;
                if (zo8Var != null) {
                    c2aVar.a = null;
                    zo8Var.h();
                }
                c2aVar.g();
                return;
            }
            return;
        }
        if (c2aVar == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = znc.t0;
            }
            c2aVar = new c2a(i);
            w = c2aVar;
        }
        zo8 zo8Var2 = c2aVar.a;
        if (zo8Var2 == null || !zo8Var2.f()) {
            c2aVar.a = xe3.c().k(c2aVar);
        }
        w.a();
        w.a.e();
    }

    @Override
    public final boolean C() {
        return true;
    }

    @Override
    public final boolean E(boolean z, float f, y9a y9aVar) {
        return false;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        return new b2a(this, launchActivity);
    }

    @Override
    public final void L(View view) {
        if (view == this.f) {
            h(false);
        }
        b2a b2aVar = this.f;
        if (view == b2aVar) {
            b2aVar.b = false;
            bm.r(b2aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        b2a b2aVar2 = (b2a) view;
        b2aVar2.b = false;
        bm.r(b2aVar2.e);
        b2aVar2.a.d.e();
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
        if (y1a.Q0 != null && jg5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final void R(ap8 ap8Var) {
        xo8 xo8Var = new xo8(ap8Var);
        this.e = xo8Var;
        this.b.a = xo8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        ke7 ke7Var = this.n;
        bm.r(ke7Var);
        bm.h3(ke7Var, 700L);
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final int X() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c2a.X():int");
    }

    public final void a() {
        boolean z;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ze2 b = b();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && b != null && !b.f.isEmpty()) {
            af2 af2Var = (af2) b.f.get(0);
            groupCallParticipant = af2Var.a;
            z2 = af2Var.b;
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
                if (l21.a) {
                    zf4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final boolean a0() {
        if (b() != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final qq8 d0() {
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.x2 || i == xw7.C2) {
            a();
            b2a b2aVar = this.f;
            if (b2aVar != null) {
                b2aVar.a();
            }
        }
    }

    @Override
    public final boolean f0() {
        return false;
    }

    public final void g() {
        bm.r(this.n);
        a2a a2aVar = this.h;
        if (a2aVar != null) {
            a2aVar.a.J();
            VideoFrame videoFrame = a2aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                a2aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        xo8 xo8Var = this.e;
        if (xo8Var != null) {
            xo8Var.a();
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
    public final void g0() {
        this.a = null;
        if (this.f != null) {
            h(false);
        }
        g();
        bm.g3(new ft6((byte) 21));
        bm.g3(new ft6((byte) 20));
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h0(View view) {
        b2a b2aVar = (b2a) view;
        this.f = b2aVar;
        if (!b2aVar.b) {
            b2aVar.b = true;
            bm.h3(b2aVar.e, 500L);
        }
        b2aVar.a();
        this.b.b = this.f.a.d;
        a();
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
    public final void k0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (sharedInstance != null && launchActivity != null && b() != null) {
            if (jg5.o5 == null && y1a.Q0 == null) {
                jg5.O0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                xo8 xo8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new co9(this, xo8Var, (byte) 5));
                bm.g3(new ft6((byte) 21));
                return;
            }
            return;
        }
        zo8 zo8Var = this.a;
        if (zo8Var != null) {
            zo8Var.b();
        }
    }

    @Override
    public final void l(View view) {
        h(false);
        b2a b2aVar = this.f;
        if (view == b2aVar) {
            b2aVar.b = false;
            bm.r(b2aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override
    public final int n() {
        return 10;
    }

    @Override
    public final int n0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c2a.n0():int");
    }

    @Override
    public final float o0() {
        return 0.0f;
    }

    @Override
    public final void p(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        xo8 xo8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (xo8Var != null) {
            xo8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final void V() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void q0(int i, ArrayList arrayList) {
    }

    @Override
    public final void s0(Canvas canvas, int i, int i2) {
    }
}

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
public final class bu9 implements ug8, kp7 {
    public static bu9 w;
    public xg8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public vg8 e;
    public au9 f;
    public zt9 h;
    public final int r;
    public long s;
    public final yt9 b = new yt9(this);
    public final pk7 n = new pk7(this, (byte) 22);

    public bu9(int i) {
        this.r = i;
        op7.f(i).a(this, op7.v2);
        op7.f(i).a(this, op7.A2);
    }

    public static be2 c() {
        be2 be2Var;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            be2Var = sharedInstance.groupCall;
        } else {
            be2Var = null;
        }
        if (sharedInstance == null || be2Var == null || (groupCall = be2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return be2Var;
    }

    public static boolean d() {
        xg8 xg8Var;
        bu9 bu9Var = w;
        if (bu9Var != null && (xg8Var = bu9Var.a) != null && xg8Var.g()) {
            return true;
        }
        return false;
    }

    public static void e(Activity activity) {
        yg8 i;
        int i2;
        if (c() != null) {
            bu9 bu9Var = w;
            if (bu9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = aec.t0;
                }
                bu9 bu9Var2 = new bu9(i2);
                w = bu9Var2;
                bu9Var = bu9Var2;
            }
            xg8 xg8Var = bu9Var.a;
            if (xg8Var == null || !xg8Var.f()) {
                bu9Var.a = nd3.b().k(bu9Var);
            }
            xg8 xg8Var2 = bu9Var.a;
            if (xg8Var2.c != 0 || (i = xg8Var2.i(activity, null, true)) == null) {
                return;
            }
            vg8 vg8Var = new vg8(i);
            bu9Var.e = vg8Var;
            bu9Var.b.a = vg8Var;
            bu9Var.a();
            bu9Var.s = SystemClock.elapsedRealtime();
            pk7 pk7Var = bu9Var.n;
            hm.r(pk7Var);
            hm.d3(pk7Var, 700L);
            db5 db5Var = db5.s5;
            if (db5Var != null) {
                db5Var.dismiss();
            }
            wt9 wt9Var = wt9.Q0;
            if (wt9Var != null) {
                wt9Var.dismiss();
            }
            hm.c3(new qi6((byte) 22));
        }
    }

    public static void h(boolean z) {
        int i;
        db5 db5Var = db5.s5;
        int i2 = 0;
        if (db5Var != null && db5Var.getWindow() != null) {
            View decorView = db5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        wt9 wt9Var = wt9.Q0;
        if (wt9Var != null && wt9Var.getWindow() != null) {
            View decorView2 = wt9Var.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void m() {
        int i;
        be2 c = c();
        bu9 bu9Var = w;
        if (c == null) {
            if (bu9Var != null) {
                w = null;
                int i2 = bu9Var.r;
                op7.f(i2).n(bu9Var, op7.v2);
                op7.f(i2).n(bu9Var, op7.A2);
                xg8 xg8Var = bu9Var.a;
                if (xg8Var != null) {
                    bu9Var.a = null;
                    xg8Var.h();
                }
                bu9Var.f();
                return;
            }
            return;
        }
        if (bu9Var == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = aec.t0;
            }
            bu9Var = new bu9(i);
            w = bu9Var;
        }
        xg8 xg8Var2 = bu9Var.a;
        if (xg8Var2 == null || !xg8Var2.f()) {
            bu9Var.a = nd3.b().k(bu9Var);
        }
        w.a();
        w.a.e();
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final boolean F(boolean z, float f, v1a v1aVar) {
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
        return new au9(this, launchActivity);
    }

    @Override
    public final void K(View view) {
        if (view == this.f) {
            h(false);
        }
        au9 au9Var = this.f;
        if (view == au9Var) {
            au9Var.b = false;
            hm.r(au9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        au9 au9Var2 = (au9) view;
        au9Var2.b = false;
        hm.r(au9Var2.e);
        au9Var2.a.d.e();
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
        if (wt9.Q0 != null && db5.t5) {
            return true;
        }
        return false;
    }

    @Override
    public final void Q(yg8 yg8Var) {
        vg8 vg8Var = new vg8(yg8Var);
        this.e = vg8Var;
        this.b.a = vg8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        pk7 pk7Var = this.n;
        hm.r(pk7Var);
        hm.d3(pk7Var, 700L);
    }

    @Override
    public final int R() {
        return 0;
    }

    @Override
    public final int T() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bu9.T():int");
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
    public final oi8 Z() {
        return null;
    }

    public final void a() {
        boolean z;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        be2 c = c();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && c != null && !c.f.isEmpty()) {
            ce2 ce2Var = (ce2) c.f.get(0);
            groupCallParticipant = ce2Var.a;
            z2 = ce2Var.b;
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
                if (f21.a) {
                    fd4.b("rtmp pip: ".concat(sb2));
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
        if (i == op7.v2 || i == op7.A2) {
            a();
            au9 au9Var = this.f;
            if (au9Var != null) {
                au9Var.a();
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
        hm.c3(new qi6((byte) 22));
        hm.c3(new qi6((byte) 21));
    }

    public final void f() {
        hm.r(this.n);
        zt9 zt9Var = this.h;
        if (zt9Var != null) {
            zt9Var.a.K();
            VideoFrame videoFrame = zt9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                zt9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        vg8 vg8Var = this.e;
        if (vg8Var != null) {
            vg8Var.a();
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
        au9 au9Var = this.f;
        if (view == au9Var) {
            au9Var.b = false;
            hm.r(au9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override
    public final void m0(View view) {
        au9 au9Var = (au9) view;
        this.f = au9Var;
        if (!au9Var.b) {
            au9Var.b = true;
            hm.d3(au9Var.e, 500L);
        }
        au9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override
    public final void n0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance != null && launchActivity != null && c() != null) {
            if (db5.s5 == null && wt9.Q0 == null) {
                db5.T0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                vg8 vg8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new xt9(this, vg8Var, (byte) 0));
                hm.c3(new qi6((byte) 22));
                return;
            }
            return;
        }
        xg8 xg8Var = this.a;
        if (xg8Var != null) {
            xg8Var.b();
        }
    }

    @Override
    public final int o0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bu9.o0():int");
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
        vg8 vg8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (vg8Var != null) {
            vg8Var.a();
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
    public final void S() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void B0(int i) {
    }

    @Override
    public final void U(float f) {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}

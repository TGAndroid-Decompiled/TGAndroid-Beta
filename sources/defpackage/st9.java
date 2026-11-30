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
public final class st9 implements lg8, ap7 {
    public static st9 w;
    public og8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public mg8 e;
    public rt9 f;
    public qt9 h;
    public final int r;
    public long s;
    public final pt9 b = new pt9(this);
    public final uj7 n = new uj7(this, (byte) 22);

    public st9(int i) {
        this.r = i;
        ep7.f(i).a(this, ep7.w2);
        ep7.f(i).a(this, ep7.B2);
    }

    public static dd2 c() {
        dd2 dd2Var;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            dd2Var = sharedInstance.groupCall;
        } else {
            dd2Var = null;
        }
        if (sharedInstance == null || dd2Var == null || (groupCall = dd2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return dd2Var;
    }

    public static boolean d() {
        og8 og8Var;
        st9 st9Var = w;
        if (st9Var != null && (og8Var = st9Var.a) != null && og8Var.g()) {
            return true;
        }
        return false;
    }

    public static void e(Activity activity) {
        pg8 i;
        int i2;
        if (c() != null) {
            st9 st9Var = w;
            if (st9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = pdc.t0;
                }
                st9 st9Var2 = new st9(i2);
                w = st9Var2;
                st9Var = st9Var2;
            }
            og8 og8Var = st9Var.a;
            if (og8Var == null || !og8Var.f()) {
                st9Var.a = oc3.b().k(st9Var);
            }
            og8 og8Var2 = st9Var.a;
            if (og8Var2.c != 0 || (i = og8Var2.i(activity, null, true)) == null) {
                return;
            }
            mg8 mg8Var = new mg8(i);
            st9Var.e = mg8Var;
            st9Var.b.a = mg8Var;
            st9Var.a();
            st9Var.s = SystemClock.elapsedRealtime();
            uj7 uj7Var = st9Var.n;
            gl.r(uj7Var);
            gl.e3(uj7Var, 700L);
            ha5 ha5Var = ha5.s5;
            if (ha5Var != null) {
                ha5Var.dismiss();
            }
            ot9 ot9Var = ot9.Q0;
            if (ot9Var != null) {
                ot9Var.dismiss();
            }
            gl.d3(new uh6((byte) 22));
        }
    }

    public static void h(boolean z) {
        int i;
        ha5 ha5Var = ha5.s5;
        int i2 = 0;
        if (ha5Var != null && ha5Var.getWindow() != null) {
            View decorView = ha5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        ot9 ot9Var = ot9.Q0;
        if (ot9Var != null && ot9Var.getWindow() != null) {
            View decorView2 = ot9Var.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void m() {
        int i;
        dd2 c = c();
        st9 st9Var = w;
        if (c == null) {
            if (st9Var != null) {
                w = null;
                int i2 = st9Var.r;
                ep7.f(i2).n(st9Var, ep7.w2);
                ep7.f(i2).n(st9Var, ep7.B2);
                og8 og8Var = st9Var.a;
                if (og8Var != null) {
                    st9Var.a = null;
                    og8Var.h();
                }
                st9Var.f();
                return;
            }
            return;
        }
        if (st9Var == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = pdc.t0;
            }
            st9Var = new st9(i);
            w = st9Var;
        }
        og8 og8Var2 = st9Var.a;
        if (og8Var2 == null || !og8Var2.f()) {
            st9Var.a = oc3.b().k(st9Var);
        }
        w.a();
        w.a.e();
    }

    @Override
    public final boolean A0() {
        return true;
    }

    @Override
    public final boolean E() {
        return true;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final boolean G(boolean z, float f, n1a n1aVar) {
        return false;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void J(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View K(LaunchActivity launchActivity) {
        return new rt9(this, launchActivity);
    }

    @Override
    public final void L(View view) {
        if (view == this.f) {
            h(false);
        }
        rt9 rt9Var = this.f;
        if (view == rt9Var) {
            rt9Var.b = false;
            gl.r(rt9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        rt9 rt9Var2 = (rt9) view;
        rt9Var2.b = false;
        gl.r(rt9Var2.e);
        rt9Var2.a.d.e();
    }

    @Override
    public final void N(View view) {
        h(true);
    }

    @Override
    public final View P() {
        return null;
    }

    @Override
    public final boolean Q() {
        if (ot9.Q0 != null && ha5.t5) {
            return true;
        }
        return false;
    }

    @Override
    public final void R(pg8 pg8Var) {
        mg8 mg8Var = new mg8(pg8Var);
        this.e = mg8Var;
        this.b.a = mg8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        uj7 uj7Var = this.n;
        gl.r(uj7Var);
        gl.e3(uj7Var, 700L);
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final int U() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st9.U():int");
    }

    @Override
    public final boolean X() {
        if (c() != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    public final void a() {
        boolean z;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        dd2 c = c();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && c != null && !c.f.isEmpty()) {
            ed2 ed2Var = (ed2) c.f.get(0);
            groupCallParticipant = ed2Var.a;
            z2 = ed2Var.b;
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
                    yc4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final fi8 a0() {
        return null;
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.w2 || i == ep7.B2) {
            a();
            rt9 rt9Var = this.f;
            if (rt9Var != null) {
                rt9Var.a();
            }
        }
    }

    public final void f() {
        gl.r(this.n);
        qt9 qt9Var = this.h;
        if (qt9Var != null) {
            qt9Var.a.K();
            VideoFrame videoFrame = qt9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                qt9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        mg8 mg8Var = this.e;
        if (mg8Var != null) {
            mg8Var.a();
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
        f();
        gl.d3(new uh6((byte) 22));
        gl.d3(new uh6((byte) 21));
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
        rt9 rt9Var = this.f;
        if (view == rt9Var) {
            rt9Var.b = false;
            gl.r(rt9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override
    public final void o0(View view) {
        rt9 rt9Var = (rt9) view;
        this.f = rt9Var;
        if (!rt9Var.b) {
            rt9Var.b = true;
            gl.e3(rt9Var.e, 500L);
        }
        rt9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override
    public final void p0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance != null && launchActivity != null && c() != null) {
            if (ha5.s5 == null && ot9.Q0 == null) {
                ha5.T0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                mg8 mg8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new s45(this, mg8Var, (byte) 29));
                gl.d3(new uh6((byte) 22));
                return;
            }
            return;
        }
        og8 og8Var = this.a;
        if (og8Var != null) {
            og8Var.b();
        }
    }

    @Override
    public final int q() {
        return 10;
    }

    @Override
    public final int q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st9.q0():int");
    }

    @Override
    public final float r0() {
        return 0.0f;
    }

    @Override
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        mg8 mg8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (mg8Var != null) {
            mg8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void G0(int i) {
    }

    @Override
    public final void V(float f) {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}

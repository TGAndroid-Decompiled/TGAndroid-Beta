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
public final class v7a implements wt8, r18 {
    public static v7a w;
    public zt8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public xt8 e;
    public u7a f;
    public t7a h;
    public final int r;
    public long s;
    public final s7a b = new s7a(this);
    public final zi7 n = new zi7(this, (byte) 23);

    public v7a(int i) {
        this.r = i;
        v18.f(i).a(this, v18.x2);
        v18.f(i).a(this, v18.C2);
    }

    public static bg2 d() {
        bg2 bg2Var;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            bg2Var = sharedInstance.groupCall;
        } else {
            bg2Var = null;
        }
        if (sharedInstance == null || bg2Var == null || (groupCall = bg2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return bg2Var;
    }

    public static boolean e() {
        zt8 zt8Var;
        v7a v7aVar = w;
        if (v7aVar != null && (zt8Var = v7aVar.a) != null && zt8Var.g()) {
            return true;
        }
        return false;
    }

    public static void f(Activity activity) {
        au8 i;
        int i2;
        if (d() != null) {
            v7a v7aVar = w;
            if (v7aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = ztc.w0;
                }
                v7a v7aVar2 = new v7a(i2);
                w = v7aVar2;
                v7aVar = v7aVar2;
            }
            zt8 zt8Var = v7aVar.a;
            if (zt8Var == null || !zt8Var.f()) {
                v7aVar.a = vg3.c().h(v7aVar);
            }
            zt8 zt8Var2 = v7aVar.a;
            if (zt8Var2.c != 0 || (i = zt8Var2.i(activity, null, true)) == null) {
                return;
            }
            xt8 xt8Var = new xt8(i);
            v7aVar.e = xt8Var;
            v7aVar.b.a = xt8Var;
            v7aVar.b();
            v7aVar.s = SystemClock.elapsedRealtime();
            zi7 zi7Var = v7aVar.n;
            cm.r(zi7Var);
            cm.g3(zi7Var, 700L);
            rk5 rk5Var = rk5.r5;
            if (rk5Var != null) {
                rk5Var.dismiss();
            }
            r7a r7aVar = r7a.T0;
            if (r7aVar != null) {
                r7aVar.dismiss();
            }
            cm.f3(new us6((byte) 22));
        }
    }

    public static void j(boolean z) {
        int i;
        rk5 rk5Var = rk5.r5;
        int i2 = 0;
        if (rk5Var != null && rk5Var.getWindow() != null) {
            View decorView = rk5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        r7a r7aVar = r7a.T0;
        if (r7aVar != null && r7aVar.getWindow() != null) {
            View decorView2 = r7aVar.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void m() {
        int i;
        bg2 d = d();
        v7a v7aVar = w;
        if (d == null) {
            if (v7aVar != null) {
                w = null;
                int i2 = v7aVar.r;
                v18.f(i2).n(v7aVar, v18.x2);
                v18.f(i2).n(v7aVar, v18.C2);
                zt8 zt8Var = v7aVar.a;
                if (zt8Var != null) {
                    v7aVar.a = null;
                    zt8Var.h();
                }
                v7aVar.h();
                return;
            }
            return;
        }
        if (v7aVar == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = ztc.w0;
            }
            v7aVar = new v7a(i);
            w = v7aVar;
        }
        zt8 zt8Var2 = v7aVar.a;
        if (zt8Var2 == null || !zt8Var2.f()) {
            v7aVar.a = vg3.c().h(v7aVar);
        }
        w.b();
        w.a.e();
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View E(LaunchActivity launchActivity) {
        return new u7a(this, launchActivity);
    }

    @Override
    public final void G(View view) {
        if (view == this.f) {
            j(false);
        }
        u7a u7aVar = this.f;
        if (view == u7aVar) {
            u7aVar.b = false;
            cm.r(u7aVar.e);
            this.f = null;
            this.b.b = null;
            b();
        }
        u7a u7aVar2 = (u7a) view;
        u7aVar2.b = false;
        cm.r(u7aVar2.e);
        u7aVar2.a.d.e();
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void J(View view) {
        j(true);
    }

    @Override
    public final View L() {
        return null;
    }

    @Override
    public final boolean M() {
        if (r7a.T0 != null && rk5.s5) {
            return true;
        }
        return false;
    }

    @Override
    public final void P(au8 au8Var) {
        xt8 xt8Var = new xt8(au8Var);
        this.e = xt8Var;
        this.b.a = xt8Var;
        b();
        this.s = SystemClock.elapsedRealtime();
        zi7 zi7Var = this.n;
        cm.r(zi7Var);
        cm.g3(zi7Var, 700L);
    }

    @Override
    public final int Q() {
        return 0;
    }

    @Override
    public final int V() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v7a.V():int");
    }

    @Override
    public final boolean X() {
        if (d() != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final rv8 Z() {
        return null;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    public final void b() {
        boolean z;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        bg2 d = d();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && d != null && !d.f.isEmpty()) {
            cg2 cg2Var = (cg2) d.f.get(0);
            groupCallParticipant = cg2Var.a;
            z2 = cg2Var.b;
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
                if (g31.a) {
                    pj4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.x2 || i == v18.C2) {
            b();
            u7a u7aVar = this.f;
            if (u7aVar != null) {
                u7aVar.a();
            }
        }
    }

    @Override
    public final void e0() {
        this.a = null;
        if (this.f != null) {
            j(false);
        }
        h();
        cm.f3(new us6((byte) 22));
        cm.f3(new us6((byte) 21));
    }

    @Override
    public final void f0(View view) {
        u7a u7aVar = (u7a) view;
        this.f = u7aVar;
        if (!u7aVar.b) {
            u7aVar.b = true;
            cm.g3(u7aVar.e, 500L);
        }
        u7aVar.a();
        this.b.b = this.f.a.d;
        b();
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
        cm.r(this.n);
        t7a t7aVar = this.h;
        if (t7aVar != null) {
            t7aVar.a.J();
            VideoFrame videoFrame = t7aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                t7aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        xt8 xt8Var = this.e;
        if (xt8Var != null) {
            xt8Var.a();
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
    public final void h0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (sharedInstance != null && launchActivity != null && d() != null) {
            if (rk5.r5 == null && r7a.T0 == null) {
                rk5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                xt8 xt8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new tv9(this, xt8Var, (byte) 3));
                cm.f3(new us6((byte) 22));
                return;
            }
            return;
        }
        zt8 zt8Var = this.a;
        if (zt8Var != null) {
            zt8Var.b();
        }
    }

    @Override
    public final int i0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v7a.i0():int");
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        j(false);
        u7a u7aVar = this.f;
        if (view == u7aVar) {
            u7aVar.b = false;
            cm.r(u7aVar.e);
            this.f = null;
            this.b.b = null;
            b();
        }
    }

    @Override
    public final a5a o0() {
        return null;
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final float p0() {
        return 0.0f;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        xt8 xt8Var = this.e;
        this.e = null;
        this.b.a = null;
        b();
        if (xt8Var != null) {
            xt8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean y(boolean z, float f, vfa vfaVar) {
        return false;
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void W(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void q0(int i, ArrayList arrayList) {
    }

    @Override
    public final void t0(Canvas canvas, int i, int i2) {
    }
}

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
public final class h0a implements en8, ov7 {
    public static h0a w;
    public hn8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public fn8 e;
    public g0a f;
    public f0a h;
    public final int r;
    public long s;
    public final e0a b = new e0a(this);
    public final hd7 n = new hd7(this, (byte) 23);

    public h0a(int i) {
        this.r = i;
        sv7.f(i).a(this, sv7.x2);
        sv7.f(i).a(this, sv7.C2);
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

    public static boolean c() {
        hn8 hn8Var;
        h0a h0aVar = w;
        if (h0aVar != null && (hn8Var = h0aVar.a) != null && hn8Var.g()) {
            return true;
        }
        return false;
    }

    public static void d(Activity activity) {
        in8 i;
        int i2;
        if (b() != null) {
            h0a h0aVar = w;
            if (h0aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = glc.t0;
                }
                h0a h0aVar2 = new h0a(i2);
                w = h0aVar2;
                h0aVar = h0aVar2;
            }
            hn8 hn8Var = h0aVar.a;
            if (hn8Var == null || !hn8Var.f()) {
                h0aVar.a = bf3.c().k(h0aVar);
            }
            hn8 hn8Var2 = h0aVar.a;
            if (hn8Var2.c != 0 || (i = hn8Var2.i(activity, null, true)) == null) {
                return;
            }
            fn8 fn8Var = new fn8(i);
            h0aVar.e = fn8Var;
            h0aVar.b.a = fn8Var;
            h0aVar.a();
            h0aVar.s = SystemClock.elapsedRealtime();
            hd7 hd7Var = h0aVar.n;
            bm.r(hd7Var);
            bm.g3(hd7Var, 700L);
            vf5 vf5Var = vf5.o5;
            if (vf5Var != null) {
                vf5Var.dismiss();
            }
            d0a d0aVar = d0a.Q0;
            if (d0aVar != null) {
                d0aVar.dismiss();
            }
            bm.f3(new ln6((byte) 22));
        }
    }

    public static void h(boolean z) {
        int i;
        vf5 vf5Var = vf5.o5;
        int i2 = 0;
        if (vf5Var != null && vf5Var.getWindow() != null) {
            View decorView = vf5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        d0a d0aVar = d0a.Q0;
        if (d0aVar != null && d0aVar.getWindow() != null) {
            View decorView2 = d0aVar.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void i() {
        int i;
        ze2 b = b();
        h0a h0aVar = w;
        if (b == null) {
            if (h0aVar != null) {
                w = null;
                int i2 = h0aVar.r;
                sv7.f(i2).n(h0aVar, sv7.x2);
                sv7.f(i2).n(h0aVar, sv7.C2);
                hn8 hn8Var = h0aVar.a;
                if (hn8Var != null) {
                    h0aVar.a = null;
                    hn8Var.h();
                }
                h0aVar.e();
                return;
            }
            return;
        }
        if (h0aVar == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = glc.t0;
            }
            h0aVar = new h0a(i);
            w = h0aVar;
        }
        hn8 hn8Var2 = h0aVar.a;
        if (hn8Var2 == null || !hn8Var2.f()) {
            h0aVar.a = bf3.c().k(h0aVar);
        }
        w.a();
        w.a.e();
    }

    @Override
    public final void A0(View view) {
        h(true);
    }

    @Override
    public final boolean C2() {
        return false;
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
        if (d0a.Q0 != null && vf5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final void K0(in8 in8Var) {
        fn8 fn8Var = new fn8(in8Var);
        this.e = fn8Var;
        this.b.a = fn8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        hd7 hd7Var = this.n;
        bm.r(hd7Var);
        bm.g3(hd7Var, 700L);
    }

    @Override
    public final void K1(View view) {
        g0a g0aVar = (g0a) view;
        this.f = g0aVar;
        if (!g0aVar.b) {
            g0aVar.b = true;
            bm.g3(g0aVar.e, 500L);
        }
        g0aVar.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override
    public final int L0() {
        return 0;
    }

    @Override
    public final void O1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (sharedInstance != null && launchActivity != null && b() != null) {
            if (vf5.o5 == null && d0a.Q0 == null) {
                vf5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                fn8 fn8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new uo9(this, fn8Var, (byte) 3));
                bm.f3(new ln6((byte) 22));
                return;
            }
            return;
        }
        hn8 hn8Var = this.a;
        if (hn8Var != null) {
            hn8Var.b();
        }
    }

    @Override
    public final int R1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h0a.R1():int");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h0a.U0():int");
    }

    @Override
    public final float Z1() {
        return 0.0f;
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
                if (o21.a) {
                    cg4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final boolean d1() {
        if (b() != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.x2 || i == sv7.C2) {
            a();
            g0a g0aVar = this.f;
            if (g0aVar != null) {
                g0aVar.a();
            }
        }
    }

    public final void e() {
        bm.r(this.n);
        f0a f0aVar = this.h;
        if (f0aVar != null) {
            f0aVar.a.K();
            VideoFrame videoFrame = f0aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                f0aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        fn8 fn8Var = this.e;
        if (fn8Var != null) {
            fn8Var.a();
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
    public final long n() {
        return 0L;
    }

    @Override
    public final void o(View view) {
        h(false);
        g0a g0aVar = this.f;
        if (view == g0aVar) {
            g0aVar.b = false;
            bm.r(g0aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View r0(LaunchActivity launchActivity) {
        return new g0a(this, launchActivity);
    }

    @Override
    public final boolean r1() {
        return false;
    }

    @Override
    public final void s0(View view) {
        if (view == this.f) {
            h(false);
        }
        g0a g0aVar = this.f;
        if (view == g0aVar) {
            g0aVar.b = false;
            bm.r(g0aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        g0a g0aVar2 = (g0a) view;
        g0aVar2.b = false;
        bm.r(g0aVar2.e);
        g0aVar2.a.d.e();
    }

    @Override
    public final int v() {
        return 10;
    }

    @Override
    public final void v1() {
        this.a = null;
        if (this.f != null) {
            h(false);
        }
        e();
        bm.f3(new ln6((byte) 22));
        bm.f3(new ln6((byte) 21));
    }

    @Override
    public final boolean v2() {
        return true;
    }

    @Override
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        fn8 fn8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (fn8Var != null) {
            fn8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final void D2(int i) {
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
    public final void m2(int i, ArrayList arrayList) {
    }

    @Override
    public final void p2(Canvas canvas, int i, int i2) {
    }
}

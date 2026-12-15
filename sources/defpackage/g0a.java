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
public final class g0a implements dn8, nv7 {
    public static g0a w;
    public gn8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public en8 e;
    public f0a f;
    public e0a h;
    public final int r;
    public long s;
    public final d0a b = new d0a(this);
    public final gd7 n = new gd7(this, (byte) 23);

    public g0a(int i) {
        this.r = i;
        rv7.f(i).a(this, rv7.x2);
        rv7.f(i).a(this, rv7.C2);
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
        gn8 gn8Var;
        g0a g0aVar = w;
        if (g0aVar != null && (gn8Var = g0aVar.a) != null && gn8Var.g()) {
            return true;
        }
        return false;
    }

    public static void d(Activity activity) {
        hn8 i;
        int i2;
        if (b() != null) {
            g0a g0aVar = w;
            if (g0aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = dlc.t0;
                }
                g0a g0aVar2 = new g0a(i2);
                w = g0aVar2;
                g0aVar = g0aVar2;
            }
            gn8 gn8Var = g0aVar.a;
            if (gn8Var == null || !gn8Var.f()) {
                g0aVar.a = bf3.c().k(g0aVar);
            }
            gn8 gn8Var2 = g0aVar.a;
            if (gn8Var2.c != 0 || (i = gn8Var2.i(activity, null, true)) == null) {
                return;
            }
            en8 en8Var = new en8(i);
            g0aVar.e = en8Var;
            g0aVar.b.a = en8Var;
            g0aVar.a();
            g0aVar.s = SystemClock.elapsedRealtime();
            gd7 gd7Var = g0aVar.n;
            bm.r(gd7Var);
            bm.g3(gd7Var, 700L);
            uf5 uf5Var = uf5.o5;
            if (uf5Var != null) {
                uf5Var.dismiss();
            }
            c0a c0aVar = c0a.Q0;
            if (c0aVar != null) {
                c0aVar.dismiss();
            }
            bm.f3(new kn6((byte) 22));
        }
    }

    public static void h(boolean z) {
        int i;
        uf5 uf5Var = uf5.o5;
        int i2 = 0;
        if (uf5Var != null && uf5Var.getWindow() != null) {
            View decorView = uf5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        c0a c0aVar = c0a.Q0;
        if (c0aVar != null && c0aVar.getWindow() != null) {
            View decorView2 = c0aVar.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void i() {
        int i;
        ze2 b = b();
        g0a g0aVar = w;
        if (b == null) {
            if (g0aVar != null) {
                w = null;
                int i2 = g0aVar.r;
                rv7.f(i2).n(g0aVar, rv7.x2);
                rv7.f(i2).n(g0aVar, rv7.C2);
                gn8 gn8Var = g0aVar.a;
                if (gn8Var != null) {
                    g0aVar.a = null;
                    gn8Var.h();
                }
                g0aVar.e();
                return;
            }
            return;
        }
        if (g0aVar == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = dlc.t0;
            }
            g0aVar = new g0a(i);
            w = g0aVar;
        }
        gn8 gn8Var2 = g0aVar.a;
        if (gn8Var2 == null || !gn8Var2.f()) {
            g0aVar.a = bf3.c().k(g0aVar);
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
        if (c0a.Q0 != null && uf5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final void K0(hn8 hn8Var) {
        en8 en8Var = new en8(hn8Var);
        this.e = en8Var;
        this.b.a = en8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        gd7 gd7Var = this.n;
        bm.r(gd7Var);
        bm.g3(gd7Var, 700L);
    }

    @Override
    public final void K1(View view) {
        f0a f0aVar = (f0a) view;
        this.f = f0aVar;
        if (!f0aVar.b) {
            f0aVar.b = true;
            bm.g3(f0aVar.e, 500L);
        }
        f0aVar.a();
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
            if (uf5.o5 == null && c0a.Q0 == null) {
                uf5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                en8 en8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new to9(this, en8Var, (byte) 3));
                bm.f3(new kn6((byte) 22));
                return;
            }
            return;
        }
        gn8 gn8Var = this.a;
        if (gn8Var != null) {
            gn8Var.b();
        }
    }

    @Override
    public final int R1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g0a.R1():int");
    }

    @Override
    public final boolean S() {
        return true;
    }

    @Override
    public final boolean T(boolean z, float f, a8a a8aVar) {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int U0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g0a.U0():int");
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
                    bg4.b("rtmp pip: ".concat(sb2));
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
        if (i == rv7.x2 || i == rv7.C2) {
            a();
            f0a f0aVar = this.f;
            if (f0aVar != null) {
                f0aVar.a();
            }
        }
    }

    public final void e() {
        bm.r(this.n);
        e0a e0aVar = this.h;
        if (e0aVar != null) {
            e0aVar.a.K();
            VideoFrame videoFrame = e0aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                e0aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        en8 en8Var = this.e;
        if (en8Var != null) {
            en8Var.a();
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
    public final xo8 m1() {
        return null;
    }

    @Override
    public final long n() {
        return 0L;
    }

    @Override
    public final void o(View view) {
        h(false);
        f0a f0aVar = this.f;
        if (view == f0aVar) {
            f0aVar.b = false;
            bm.r(f0aVar.e);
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
        return new f0a(this, launchActivity);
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
        f0a f0aVar = this.f;
        if (view == f0aVar) {
            f0aVar.b = false;
            bm.r(f0aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        f0a f0aVar2 = (f0a) view;
        f0aVar2.b = false;
        bm.r(f0aVar2.e);
        f0aVar2.a.d.e();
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
        bm.f3(new kn6((byte) 22));
        bm.f3(new kn6((byte) 21));
    }

    @Override
    public final boolean v2() {
        return true;
    }

    @Override
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        en8 en8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (en8Var != null) {
            en8Var.a();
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

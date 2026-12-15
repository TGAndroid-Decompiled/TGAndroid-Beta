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
public final class j0a implements gn8, qv7 {
    public static j0a w;
    public jn8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public hn8 e;
    public i0a f;
    public h0a h;
    public final int r;
    public long s;
    public final g0a b = new g0a(this);
    public final jd7 n = new jd7(this, (byte) 23);

    public j0a(int i) {
        this.r = i;
        uv7.f(i).a(this, uv7.x2);
        uv7.f(i).a(this, uv7.C2);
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
        jn8 jn8Var;
        j0a j0aVar = w;
        if (j0aVar != null && (jn8Var = j0aVar.a) != null && jn8Var.g()) {
            return true;
        }
        return false;
    }

    public static void d(Activity activity) {
        kn8 i;
        int i2;
        if (b() != null) {
            j0a j0aVar = w;
            if (j0aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = ilc.t0;
                }
                j0a j0aVar2 = new j0a(i2);
                w = j0aVar2;
                j0aVar = j0aVar2;
            }
            jn8 jn8Var = j0aVar.a;
            if (jn8Var == null || !jn8Var.f()) {
                j0aVar.a = bf3.c().k(j0aVar);
            }
            jn8 jn8Var2 = j0aVar.a;
            if (jn8Var2.c != 0 || (i = jn8Var2.i(activity, null, true)) == null) {
                return;
            }
            hn8 hn8Var = new hn8(i);
            j0aVar.e = hn8Var;
            j0aVar.b.a = hn8Var;
            j0aVar.a();
            j0aVar.s = SystemClock.elapsedRealtime();
            jd7 jd7Var = j0aVar.n;
            bm.r(jd7Var);
            bm.g3(jd7Var, 700L);
            xf5 xf5Var = xf5.o5;
            if (xf5Var != null) {
                xf5Var.dismiss();
            }
            f0a f0aVar = f0a.Q0;
            if (f0aVar != null) {
                f0aVar.dismiss();
            }
            bm.f3(new nn6((byte) 22));
        }
    }

    public static void h(boolean z) {
        int i;
        xf5 xf5Var = xf5.o5;
        int i2 = 0;
        if (xf5Var != null && xf5Var.getWindow() != null) {
            View decorView = xf5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        f0a f0aVar = f0a.Q0;
        if (f0aVar != null && f0aVar.getWindow() != null) {
            View decorView2 = f0aVar.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void i() {
        int i;
        ze2 b = b();
        j0a j0aVar = w;
        if (b == null) {
            if (j0aVar != null) {
                w = null;
                int i2 = j0aVar.r;
                uv7.f(i2).n(j0aVar, uv7.x2);
                uv7.f(i2).n(j0aVar, uv7.C2);
                jn8 jn8Var = j0aVar.a;
                if (jn8Var != null) {
                    j0aVar.a = null;
                    jn8Var.h();
                }
                j0aVar.e();
                return;
            }
            return;
        }
        if (j0aVar == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = ilc.t0;
            }
            j0aVar = new j0a(i);
            w = j0aVar;
        }
        jn8 jn8Var2 = j0aVar.a;
        if (jn8Var2 == null || !jn8Var2.f()) {
            j0aVar.a = bf3.c().k(j0aVar);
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
        if (f0a.Q0 != null && xf5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final void K0(kn8 kn8Var) {
        hn8 hn8Var = new hn8(kn8Var);
        this.e = hn8Var;
        this.b.a = hn8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        jd7 jd7Var = this.n;
        bm.r(jd7Var);
        bm.g3(jd7Var, 700L);
    }

    @Override
    public final void K1(View view) {
        i0a i0aVar = (i0a) view;
        this.f = i0aVar;
        if (!i0aVar.b) {
            i0aVar.b = true;
            bm.g3(i0aVar.e, 500L);
        }
        i0aVar.a();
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
            if (xf5.o5 == null && f0a.Q0 == null) {
                xf5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                hn8 hn8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new wo9(this, hn8Var, (byte) 3));
                bm.f3(new nn6((byte) 22));
                return;
            }
            return;
        }
        jn8 jn8Var = this.a;
        if (jn8Var != null) {
            jn8Var.b();
        }
    }

    @Override
    public final int R1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0a.R1():int");
    }

    @Override
    public final boolean S() {
        return true;
    }

    @Override
    public final boolean T(boolean z, float f, d8a d8aVar) {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int U0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0a.U0():int");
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
        if (i == uv7.x2 || i == uv7.C2) {
            a();
            i0a i0aVar = this.f;
            if (i0aVar != null) {
                i0aVar.a();
            }
        }
    }

    public final void e() {
        bm.r(this.n);
        h0a h0aVar = this.h;
        if (h0aVar != null) {
            h0aVar.a.K();
            VideoFrame videoFrame = h0aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                h0aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        hn8 hn8Var = this.e;
        if (hn8Var != null) {
            hn8Var.a();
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
    public final ap8 m1() {
        return null;
    }

    @Override
    public final long n() {
        return 0L;
    }

    @Override
    public final void o(View view) {
        h(false);
        i0a i0aVar = this.f;
        if (view == i0aVar) {
            i0aVar.b = false;
            bm.r(i0aVar.e);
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
        return new i0a(this, launchActivity);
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
        i0a i0aVar = this.f;
        if (view == i0aVar) {
            i0aVar.b = false;
            bm.r(i0aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        i0a i0aVar2 = (i0a) view;
        i0aVar2.b = false;
        bm.r(i0aVar2.e);
        i0aVar2.a.d.e();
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
        bm.f3(new nn6((byte) 22));
        bm.f3(new nn6((byte) 21));
    }

    @Override
    public final boolean v2() {
        return true;
    }

    @Override
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        hn8 hn8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (hn8Var != null) {
            hn8Var.a();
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

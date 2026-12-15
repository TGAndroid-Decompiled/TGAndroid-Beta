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
public final class d0a implements an8, kv7 {
    public static d0a w;
    public dn8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public bn8 e;
    public c0a f;
    public b0a h;
    public final int r;
    public long s;
    public final a0a b = new a0a(this);
    public final dd7 n = new dd7(this, (byte) 23);

    public d0a(int i) {
        this.r = i;
        ov7.f(i).a(this, ov7.x2);
        ov7.f(i).a(this, ov7.C2);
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
        dn8 dn8Var;
        d0a d0aVar = w;
        if (d0aVar != null && (dn8Var = d0aVar.a) != null && dn8Var.g()) {
            return true;
        }
        return false;
    }

    public static void d(Activity activity) {
        en8 i;
        int i2;
        if (b() != null) {
            d0a d0aVar = w;
            if (d0aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = wkc.t0;
                }
                d0a d0aVar2 = new d0a(i2);
                w = d0aVar2;
                d0aVar = d0aVar2;
            }
            dn8 dn8Var = d0aVar.a;
            if (dn8Var == null || !dn8Var.f()) {
                d0aVar.a = bf3.c().k(d0aVar);
            }
            dn8 dn8Var2 = d0aVar.a;
            if (dn8Var2.c != 0 || (i = dn8Var2.i(activity, null, true)) == null) {
                return;
            }
            bn8 bn8Var = new bn8(i);
            d0aVar.e = bn8Var;
            d0aVar.b.a = bn8Var;
            d0aVar.a();
            d0aVar.s = SystemClock.elapsedRealtime();
            dd7 dd7Var = d0aVar.n;
            bm.r(dd7Var);
            bm.g3(dd7Var, 700L);
            sf5 sf5Var = sf5.o5;
            if (sf5Var != null) {
                sf5Var.dismiss();
            }
            zz9 zz9Var = zz9.Q0;
            if (zz9Var != null) {
                zz9Var.dismiss();
            }
            bm.f3(new in6((byte) 22));
        }
    }

    public static void h(boolean z) {
        int i;
        sf5 sf5Var = sf5.o5;
        int i2 = 0;
        if (sf5Var != null && sf5Var.getWindow() != null) {
            View decorView = sf5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        zz9 zz9Var = zz9.Q0;
        if (zz9Var != null && zz9Var.getWindow() != null) {
            View decorView2 = zz9Var.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void i() {
        int i;
        ze2 b = b();
        d0a d0aVar = w;
        if (b == null) {
            if (d0aVar != null) {
                w = null;
                int i2 = d0aVar.r;
                ov7.f(i2).n(d0aVar, ov7.x2);
                ov7.f(i2).n(d0aVar, ov7.C2);
                dn8 dn8Var = d0aVar.a;
                if (dn8Var != null) {
                    d0aVar.a = null;
                    dn8Var.h();
                }
                d0aVar.e();
                return;
            }
            return;
        }
        if (d0aVar == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = wkc.t0;
            }
            d0aVar = new d0a(i);
            w = d0aVar;
        }
        dn8 dn8Var2 = d0aVar.a;
        if (dn8Var2 == null || !dn8Var2.f()) {
            d0aVar.a = bf3.c().k(d0aVar);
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
        if (zz9.Q0 != null && sf5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final void K0(en8 en8Var) {
        bn8 bn8Var = new bn8(en8Var);
        this.e = bn8Var;
        this.b.a = bn8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        dd7 dd7Var = this.n;
        bm.r(dd7Var);
        bm.g3(dd7Var, 700L);
    }

    @Override
    public final void K1(View view) {
        c0a c0aVar = (c0a) view;
        this.f = c0aVar;
        if (!c0aVar.b) {
            c0aVar.b = true;
            bm.g3(c0aVar.e, 500L);
        }
        c0aVar.a();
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
            if (sf5.o5 == null && zz9.Q0 == null) {
                sf5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                bn8 bn8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new qo9(this, bn8Var, (byte) 3));
                bm.f3(new in6((byte) 22));
                return;
            }
            return;
        }
        dn8 dn8Var = this.a;
        if (dn8Var != null) {
            dn8Var.b();
        }
    }

    @Override
    public final int R1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d0a.R1():int");
    }

    @Override
    public final boolean S() {
        return true;
    }

    @Override
    public final boolean T(boolean z, float f, x7a x7aVar) {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int U0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d0a.U0():int");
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
                    zf4.b("rtmp pip: ".concat(sb2));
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
        if (i == ov7.x2 || i == ov7.C2) {
            a();
            c0a c0aVar = this.f;
            if (c0aVar != null) {
                c0aVar.a();
            }
        }
    }

    public final void e() {
        bm.r(this.n);
        b0a b0aVar = this.h;
        if (b0aVar != null) {
            b0aVar.a.K();
            VideoFrame videoFrame = b0aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                b0aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        bn8 bn8Var = this.e;
        if (bn8Var != null) {
            bn8Var.a();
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
    public final uo8 m1() {
        return null;
    }

    @Override
    public final long n() {
        return 0L;
    }

    @Override
    public final void o(View view) {
        h(false);
        c0a c0aVar = this.f;
        if (view == c0aVar) {
            c0aVar.b = false;
            bm.r(c0aVar.e);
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
        return new c0a(this, launchActivity);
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
        c0a c0aVar = this.f;
        if (view == c0aVar) {
            c0aVar.b = false;
            bm.r(c0aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        c0a c0aVar2 = (c0a) view;
        c0aVar2.b = false;
        bm.r(c0aVar2.e);
        c0aVar2.a.d.e();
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
        bm.f3(new in6((byte) 22));
        bm.f3(new in6((byte) 21));
    }

    @Override
    public final boolean v2() {
        return true;
    }

    @Override
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        bn8 bn8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (bn8Var != null) {
            bn8Var.a();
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

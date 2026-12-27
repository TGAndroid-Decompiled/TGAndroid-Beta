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
public final class c9a implements ev8, a38 {
    public static c9a w;
    public hv8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public fv8 e;
    public b9a f;
    public a9a h;
    public final int r;
    public long s;
    public final z8a b = new z8a(this);
    public final ak7 n = new ak7(this, (byte) 23);

    public c9a(int i) {
        this.r = i;
        e38.f(i).a(this, e38.x2);
        e38.f(i).a(this, e38.C2);
    }

    public static wg2 d() {
        wg2 wg2Var;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            wg2Var = sharedInstance.groupCall;
        } else {
            wg2Var = null;
        }
        if (sharedInstance == null || wg2Var == null || (groupCall = wg2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return wg2Var;
    }

    public static boolean e() {
        hv8 hv8Var;
        c9a c9aVar = w;
        if (c9aVar != null && (hv8Var = c9aVar.a) != null && hv8Var.g()) {
            return true;
        }
        return false;
    }

    public static void f(Activity activity) {
        iv8 i;
        int i2;
        if (d() != null) {
            c9a c9aVar = w;
            if (c9aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = mfe.w0;
                }
                c9a c9aVar2 = new c9a(i2);
                w = c9aVar2;
                c9aVar = c9aVar2;
            }
            hv8 hv8Var = c9aVar.a;
            if (hv8Var == null || !hv8Var.f()) {
                c9aVar.a = rh3.c().h(c9aVar);
            }
            hv8 hv8Var2 = c9aVar.a;
            if (hv8Var2.c != 0 || (i = hv8Var2.i(activity, null, true)) == null) {
                return;
            }
            fv8 fv8Var = new fv8(i);
            c9aVar.e = fv8Var;
            c9aVar.b.a = fv8Var;
            c9aVar.a();
            c9aVar.s = SystemClock.elapsedRealtime();
            ak7 ak7Var = c9aVar.n;
            an.r(ak7Var);
            an.i3(ak7Var, 700L);
            pl5 pl5Var = pl5.r5;
            if (pl5Var != null) {
                pl5Var.dismiss();
            }
            y8a y8aVar = y8a.T0;
            if (y8aVar != null) {
                y8aVar.dismiss();
            }
            an.h3(new w07((byte) 20));
        }
    }

    public static void k(boolean z) {
        int i;
        pl5 pl5Var = pl5.r5;
        int i2 = 0;
        if (pl5Var != null && pl5Var.getWindow() != null) {
            View decorView = pl5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        y8a y8aVar = y8a.T0;
        if (y8aVar != null && y8aVar.getWindow() != null) {
            View decorView2 = y8aVar.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void l() {
        int i;
        wg2 d = d();
        c9a c9aVar = w;
        if (d == null) {
            if (c9aVar != null) {
                w = null;
                int i2 = c9aVar.r;
                e38.f(i2).n(c9aVar, e38.x2);
                e38.f(i2).n(c9aVar, e38.C2);
                hv8 hv8Var = c9aVar.a;
                if (hv8Var != null) {
                    c9aVar.a = null;
                    hv8Var.h();
                }
                c9aVar.h();
                return;
            }
            return;
        }
        if (c9aVar == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = mfe.w0;
            }
            c9aVar = new c9a(i);
            w = c9aVar;
        }
        hv8 hv8Var2 = c9aVar.a;
        if (hv8Var2 == null || !hv8Var2.f()) {
            c9aVar.a = rh3.c().h(c9aVar);
        }
        w.a();
        w.a.e();
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final boolean E0() {
        return true;
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return new b9a(this, launchActivity);
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final void G(View view) {
        if (view == this.f) {
            k(false);
        }
        b9a b9aVar = this.f;
        if (view == b9aVar) {
            b9aVar.b = false;
            an.r(b9aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        b9a b9aVar2 = (b9a) view;
        b9aVar2.b = false;
        an.r(b9aVar2.e);
        b9aVar2.a.d.e();
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void I(View view) {
        k(true);
    }

    @Override
    public final View J() {
        return null;
    }

    @Override
    public final boolean L() {
        if (y8a.T0 != null && pl5.s5) {
            return true;
        }
        return false;
    }

    @Override
    public final void M(iv8 iv8Var) {
        fv8 fv8Var = new fv8(iv8Var);
        this.e = fv8Var;
        this.b.a = fv8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        ak7 ak7Var = this.n;
        an.r(ak7Var);
        an.i3(ak7Var, 700L);
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c9a.R():int");
    }

    @Override
    public final boolean U() {
        if (d() != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final zw8 X() {
        return null;
    }

    public final void a() {
        boolean z;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        wg2 d = d();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && d != null && !d.f.isEmpty()) {
            xg2 xg2Var = (xg2) d.f.get(0);
            groupCallParticipant = xg2Var.a;
            z2 = xg2Var.b;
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
                if (a41.a) {
                    mk4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.x2 || i == e38.C2) {
            a();
            b9a b9aVar = this.f;
            if (b9aVar != null) {
                b9aVar.a();
            }
        }
    }

    @Override
    public final void e0() {
        this.a = null;
        if (this.f != null) {
            k(false);
        }
        h();
        an.h3(new w07((byte) 20));
        an.h3(new w07((byte) 19));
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
        an.r(this.n);
        a9a a9aVar = this.h;
        if (a9aVar != null) {
            a9aVar.a.J();
            VideoFrame videoFrame = a9aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                a9aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        fv8 fv8Var = this.e;
        if (fv8Var != null) {
            fv8Var.a();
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
    public final void i0(View view) {
        b9a b9aVar = (b9a) view;
        this.f = b9aVar;
        if (!b9aVar.b) {
            b9aVar.b = true;
            an.i3(b9aVar.e, 500L);
        }
        b9aVar.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override
    public final long j() {
        return 0L;
    }

    @Override
    public final void m(View view) {
        k(false);
        b9a b9aVar = this.f;
        if (view == b9aVar) {
            b9aVar.b = false;
            an.r(b9aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final void p0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (sharedInstance != null && launchActivity != null && d() != null) {
            if (pl5.r5 == null && y8a.T0 == null) {
                pl5.O0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                fv8 fv8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new pu9(this, fv8Var, (byte) 5));
                an.h3(new w07((byte) 20));
                return;
            }
            return;
        }
        hv8 hv8Var = this.a;
        if (hv8Var != null) {
            hv8Var.b();
        }
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        fv8 fv8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (fv8Var != null) {
            fv8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final int q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c9a.q0():int");
    }

    @Override
    public final g6a s0() {
        return null;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final float t0() {
        return 0.0f;
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final boolean z(boolean z, float f, dha dhaVar) {
        return false;
    }

    @Override
    public final void P() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void H0(int i) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void w0(int i, ArrayList arrayList) {
    }

    @Override
    public final void x0(Canvas canvas, int i, int i2) {
    }
}

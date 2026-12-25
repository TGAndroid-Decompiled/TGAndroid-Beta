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
public final class j8a implements iu8, r28 {
    public static j8a w;
    public lu8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public ju8 e;
    public i8a f;
    public h8a h;
    public final int r;
    public long s;
    public final g8a b = new g8a(this);
    public final vj7 n = new vj7(this, (byte) 23);

    public j8a(int i) {
        this.r = i;
        v28.f(i).a(this, v28.x2);
        v28.f(i).a(this, v28.C2);
    }

    public static dh2 d() {
        dh2 dh2Var;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            dh2Var = sharedInstance.groupCall;
        } else {
            dh2Var = null;
        }
        if (sharedInstance == null || dh2Var == null || (groupCall = dh2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return dh2Var;
    }

    public static boolean e() {
        lu8 lu8Var;
        j8a j8aVar = w;
        if (j8aVar != null && (lu8Var = j8aVar.a) != null && lu8Var.g()) {
            return true;
        }
        return false;
    }

    public static void f(Activity activity) {
        mu8 i;
        int i2;
        if (d() != null) {
            j8a j8aVar = w;
            if (j8aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = yuc.w0;
                }
                j8a j8aVar2 = new j8a(i2);
                w = j8aVar2;
                j8aVar = j8aVar2;
            }
            lu8 lu8Var = j8aVar.a;
            if (lu8Var == null || !lu8Var.f()) {
                j8aVar.a = xh3.c().h(j8aVar);
            }
            lu8 lu8Var2 = j8aVar.a;
            if (lu8Var2.c != 0 || (i = lu8Var2.i(activity, null, true)) == null) {
                return;
            }
            ju8 ju8Var = new ju8(i);
            j8aVar.e = ju8Var;
            j8aVar.b.a = ju8Var;
            j8aVar.b();
            j8aVar.s = SystemClock.elapsedRealtime();
            vj7 vj7Var = j8aVar.n;
            cn.r(vj7Var);
            cn.h3(vj7Var, 700L);
            ul5 ul5Var = ul5.r5;
            if (ul5Var != null) {
                ul5Var.dismiss();
            }
            f8a f8aVar = f8a.T0;
            if (f8aVar != null) {
                f8aVar.dismiss();
            }
            cn.g3(new sy6((byte) 21));
        }
    }

    public static void j(boolean z) {
        int i;
        ul5 ul5Var = ul5.r5;
        int i2 = 0;
        if (ul5Var != null && ul5Var.getWindow() != null) {
            View decorView = ul5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        f8a f8aVar = f8a.T0;
        if (f8aVar != null && f8aVar.getWindow() != null) {
            View decorView2 = f8aVar.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void m() {
        int i;
        dh2 d = d();
        j8a j8aVar = w;
        if (d == null) {
            if (j8aVar != null) {
                w = null;
                int i2 = j8aVar.r;
                v28.f(i2).n(j8aVar, v28.x2);
                v28.f(i2).n(j8aVar, v28.C2);
                lu8 lu8Var = j8aVar.a;
                if (lu8Var != null) {
                    j8aVar.a = null;
                    lu8Var.h();
                }
                j8aVar.h();
                return;
            }
            return;
        }
        if (j8aVar == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = yuc.w0;
            }
            j8aVar = new j8a(i);
            w = j8aVar;
        }
        lu8 lu8Var2 = j8aVar.a;
        if (lu8Var2 == null || !lu8Var2.f()) {
            j8aVar.a = xh3.c().h(j8aVar);
        }
        w.b();
        w.a.e();
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean D0() {
        return true;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final View H(LaunchActivity launchActivity) {
        return new i8a(this, launchActivity);
    }

    @Override
    public final void I(View view) {
        if (view == this.f) {
            j(false);
        }
        i8a i8aVar = this.f;
        if (view == i8aVar) {
            i8aVar.b = false;
            cn.r(i8aVar.e);
            this.f = null;
            this.b.b = null;
            b();
        }
        i8a i8aVar2 = (i8a) view;
        i8aVar2.b = false;
        cn.r(i8aVar2.e);
        i8aVar2.a.d.e();
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final void O(View view) {
        j(true);
    }

    @Override
    public final View Q() {
        return null;
    }

    @Override
    public final boolean R() {
        if (f8a.T0 != null && ul5.s5) {
            return true;
        }
        return false;
    }

    @Override
    public final void S(mu8 mu8Var) {
        ju8 ju8Var = new ju8(mu8Var);
        this.e = ju8Var;
        this.b.a = ju8Var;
        b();
        this.s = SystemClock.elapsedRealtime();
        vj7 vj7Var = this.n;
        cn.r(vj7Var);
        cn.h3(vj7Var, 700L);
    }

    @Override
    public final int T() {
        return 0;
    }

    @Override
    public final int Y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8a.Y():int");
    }

    @Override
    public final boolean a0() {
        if (d() != null) {
            return true;
        }
        return false;
    }

    public final void b() {
        boolean z;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        dh2 d = d();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && d != null && !d.f.isEmpty()) {
            eh2 eh2Var = (eh2) d.f.get(0);
            groupCallParticipant = eh2Var.a;
            z2 = eh2Var.b;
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
                if (e41.a) {
                    rk4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final ew8 c0() {
        return null;
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.x2 || i == v28.C2) {
            b();
            i8a i8aVar = this.f;
            if (i8aVar != null) {
                i8aVar.a();
            }
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void g0() {
        this.a = null;
        if (this.f != null) {
            j(false);
        }
        h();
        cn.g3(new sy6((byte) 21));
        cn.g3(new sy6((byte) 20));
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        cn.r(this.n);
        h8a h8aVar = this.h;
        if (h8aVar != null) {
            h8aVar.a.J();
            VideoFrame videoFrame = h8aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                h8aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        ju8 ju8Var = this.e;
        if (ju8Var != null) {
            ju8Var.a();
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
    public final void j0(View view) {
        i8a i8aVar = (i8a) view;
        this.f = i8aVar;
        if (!i8aVar.b) {
            i8aVar.b = true;
            cn.h3(i8aVar.e, 500L);
        }
        i8aVar.a();
        this.b.b = this.f.a.d;
        b();
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        j(false);
        i8a i8aVar = this.f;
        if (view == i8aVar) {
            i8aVar.b = false;
            cn.r(i8aVar.e);
            this.f = null;
            this.b.b = null;
            b();
        }
    }

    @Override
    public final void n0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (sharedInstance != null && launchActivity != null && d() != null) {
            if (ul5.r5 == null && f8a.T0 == null) {
                ul5.O0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                ju8 ju8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new ut9(this, ju8Var, (byte) 5));
                cn.g3(new sy6((byte) 21));
                return;
            }
            return;
        }
        lu8 lu8Var = this.a;
        if (lu8Var != null) {
            lu8Var.b();
        }
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final int q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8a.q0():int");
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        ju8 ju8Var = this.e;
        this.e = null;
        this.b.a = null;
        b();
        if (ju8Var != null) {
            ju8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final o5a s0() {
        return null;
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
    public final boolean z(boolean z, float f, lga lgaVar) {
        return false;
    }

    @Override
    public final void W() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void F0(int i) {
    }

    @Override
    public final void Z(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override
    public final void z0(Canvas canvas, int i, int i2) {
    }
}

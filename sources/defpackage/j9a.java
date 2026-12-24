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
public final class j9a implements iv8, f38 {
    public static j9a w;
    public lv8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public jv8 e;
    public i9a f;
    public h9a h;
    public final int r;
    public long s;
    public final g9a b = new g9a(this);
    public final kk7 n = new kk7(this, (byte) 23);

    public j9a(int i) {
        this.r = i;
        j38.f(i).a(this, j38.x2);
        j38.f(i).a(this, j38.C2);
    }

    public static fh2 d() {
        fh2 fh2Var;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            fh2Var = sharedInstance.groupCall;
        } else {
            fh2Var = null;
        }
        if (sharedInstance == null || fh2Var == null || (groupCall = fh2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return fh2Var;
    }

    public static boolean e() {
        lv8 lv8Var;
        j9a j9aVar = w;
        if (j9aVar != null && (lv8Var = j9aVar.a) != null && lv8Var.g()) {
            return true;
        }
        return false;
    }

    public static void f(Activity activity) {
        mv8 i;
        int i2;
        if (d() != null) {
            j9a j9aVar = w;
            if (j9aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = hwc.w0;
                }
                j9a j9aVar2 = new j9a(i2);
                w = j9aVar2;
                j9aVar = j9aVar2;
            }
            lv8 lv8Var = j9aVar.a;
            if (lv8Var == null || !lv8Var.f()) {
                j9aVar.a = zh3.c().h(j9aVar);
            }
            lv8 lv8Var2 = j9aVar.a;
            if (lv8Var2.c != 0 || (i = lv8Var2.i(activity, null, true)) == null) {
                return;
            }
            jv8 jv8Var = new jv8(i);
            j9aVar.e = jv8Var;
            j9aVar.b.a = jv8Var;
            j9aVar.b();
            j9aVar.s = SystemClock.elapsedRealtime();
            kk7 kk7Var = j9aVar.n;
            cn.r(kk7Var);
            cn.h3(kk7Var, 700L);
            yl5 yl5Var = yl5.r5;
            if (yl5Var != null) {
                yl5Var.dismiss();
            }
            f9a f9aVar = f9a.T0;
            if (f9aVar != null) {
                f9aVar.dismiss();
            }
            cn.g3(new hz6((byte) 21));
        }
    }

    public static void j(boolean z) {
        int i;
        yl5 yl5Var = yl5.r5;
        int i2 = 0;
        if (yl5Var != null && yl5Var.getWindow() != null) {
            View decorView = yl5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        f9a f9aVar = f9a.T0;
        if (f9aVar != null && f9aVar.getWindow() != null) {
            View decorView2 = f9aVar.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void m() {
        int i;
        fh2 d = d();
        j9a j9aVar = w;
        if (d == null) {
            if (j9aVar != null) {
                w = null;
                int i2 = j9aVar.r;
                j38.f(i2).n(j9aVar, j38.x2);
                j38.f(i2).n(j9aVar, j38.C2);
                lv8 lv8Var = j9aVar.a;
                if (lv8Var != null) {
                    j9aVar.a = null;
                    lv8Var.h();
                }
                j9aVar.h();
                return;
            }
            return;
        }
        if (j9aVar == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = hwc.w0;
            }
            j9aVar = new j9a(i);
            w = j9aVar;
        }
        lv8 lv8Var2 = j9aVar.a;
        if (lv8Var2 == null || !lv8Var2.f()) {
            j9aVar.a = zh3.c().h(j9aVar);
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
    public final boolean C0() {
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
        return new i9a(this, launchActivity);
    }

    @Override
    public final void I(View view) {
        if (view == this.f) {
            j(false);
        }
        i9a i9aVar = this.f;
        if (view == i9aVar) {
            i9aVar.b = false;
            cn.r(i9aVar.e);
            this.f = null;
            this.b.b = null;
            b();
        }
        i9a i9aVar2 = (i9a) view;
        i9aVar2.b = false;
        cn.r(i9aVar2.e);
        i9aVar2.a.d.e();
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
        if (f9a.T0 != null && yl5.s5) {
            return true;
        }
        return false;
    }

    @Override
    public final void S(mv8 mv8Var) {
        jv8 jv8Var = new jv8(mv8Var);
        this.e = jv8Var;
        this.b.a = jv8Var;
        b();
        this.s = SystemClock.elapsedRealtime();
        kk7 kk7Var = this.n;
        cn.r(kk7Var);
        cn.h3(kk7Var, 700L);
    }

    @Override
    public final int T() {
        return 0;
    }

    @Override
    public final int Y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j9a.Y():int");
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
        fh2 d = d();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && d != null && !d.f.isEmpty()) {
            gh2 gh2Var = (gh2) d.f.get(0);
            groupCallParticipant = gh2Var.a;
            z2 = gh2Var.b;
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
                if (g41.a) {
                    tk4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final ex8 c0() {
        return null;
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.x2 || i == j38.C2) {
            b();
            i9a i9aVar = this.f;
            if (i9aVar != null) {
                i9aVar.a();
            }
        }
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
        cn.r(this.n);
        h9a h9aVar = this.h;
        if (h9aVar != null) {
            h9aVar.a.J();
            VideoFrame videoFrame = h9aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                h9aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        jv8 jv8Var = this.e;
        if (jv8Var != null) {
            jv8Var.a();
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
        this.a = null;
        if (this.f != null) {
            j(false);
        }
        h();
        cn.g3(new hz6((byte) 21));
        cn.g3(new hz6((byte) 20));
    }

    @Override
    public final void j0(View view) {
        i9a i9aVar = (i9a) view;
        this.f = i9aVar;
        if (!i9aVar.b) {
            i9aVar.b = true;
            cn.h3(i9aVar.e, 500L);
        }
        i9aVar.a();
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
        i9a i9aVar = this.f;
        if (view == i9aVar) {
            i9aVar.b = false;
            cn.r(i9aVar.e);
            this.f = null;
            this.b.b = null;
            b();
        }
    }

    @Override
    public final void n0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (sharedInstance != null && launchActivity != null && d() != null) {
            if (yl5.r5 == null && f9a.T0 == null) {
                yl5.O0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                jv8 jv8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new vh9(this, jv8Var, (byte) 6));
                cn.g3(new hz6((byte) 21));
                return;
            }
            return;
        }
        lv8 lv8Var = this.a;
        if (lv8Var != null) {
            lv8Var.b();
        }
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final int p0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j9a.p0():int");
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        jv8 jv8Var = this.e;
        this.e = null;
        this.b.a = null;
        b();
        if (jv8Var != null) {
            jv8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final p6a s0() {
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
    public final boolean z(boolean z, float f, lha lhaVar) {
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

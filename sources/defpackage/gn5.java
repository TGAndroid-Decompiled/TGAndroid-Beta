package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class gn5 implements ev8 {
    public static gn5 e;
    public hv8 a;
    public dn5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, wg2 wg2Var) {
        kj5 kj5Var;
        ArrayList arrayList = wg2Var.f;
        ArrayList arrayList2 = new ArrayList();
        pl5 pl5Var = pl5.r5;
        xg2 xg2Var = null;
        if (pl5Var != null && (kj5Var = pl5Var.S3) != null && kj5Var.b) {
            xg2Var = kj5Var.e;
        }
        if (xg2Var != null && d(wg2Var, xg2Var, j)) {
            arrayList2.add(xg2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            xg2 xg2Var2 = (xg2) arrayList.get(i);
            if (xg2Var2 != xg2Var && d(wg2Var, xg2Var2, j)) {
                arrayList2.add(xg2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean d(wg2 wg2Var, xg2 xg2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        if (xg2Var != wg2Var.z && (groupCallParticipant = xg2Var.a) != null && !groupCallParticipant.self) {
            long F1 = vh7.F1(groupCallParticipant.peer);
            if (F1 != j && wg2Var.d.f(F1) != null) {
                boolean z = xg2Var.b;
                TLRPC.GroupCallParticipant groupCallParticipant2 = xg2Var.a;
                if (z) {
                    tL_groupCallParticipantVideo = groupCallParticipant2.presentation;
                } else {
                    tL_groupCallParticipantVideo = groupCallParticipant2.video;
                }
                if (tL_groupCallParticipantVideo != null) {
                    if (z) {
                        str = groupCallParticipant2.presentationEndpoint;
                    } else {
                        str = groupCallParticipant2.videoEndpoint;
                    }
                    if (str != null) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void e() {
        hv8 hv8Var;
        ?? r4;
        gn5 gn5Var = e;
        if (gn5Var != null && (hv8Var = gn5Var.a) != null && hv8Var.f()) {
            wm5 wm5Var = wm5.i0;
            hv8 hv8Var2 = e.a;
            boolean z = false;
            if (wm5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (wm5Var != null && wm5Var.r) {
                z = true;
            }
            byte b = hv8Var2.c;
            if (b != 3) {
                hv8Var2.g = r4;
                hv8Var2.h = z;
                if (b == 2) {
                    hv8Var2.d = r4;
                } else {
                    hv8Var2.c = r4;
                }
                hv8Var2.b.d();
            }
        }
    }

    public static void f() {
        float f;
        String str;
        c9a.l();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        wg2 wg2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            gn5 gn5Var = e;
            gn5 gn5Var2 = gn5Var;
            if (gn5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                gn5Var2 = obj;
            }
            hv8 hv8Var = gn5Var2.a;
            if (hv8Var == null || !hv8Var.f()) {
                e.a = rh3.c().h(e);
                e();
            }
            gn5 gn5Var3 = e;
            if (gn5Var3.b == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    wg2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && wg2Var != null) {
                    ArrayList a = a(sharedInstance2.getSelfId(), wg2Var);
                    int max = Math.max(1, a.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < a.size(); i++) {
                        xg2 xg2Var = (xg2) a.get(i);
                        float f2 = xg2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = xg2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        TLRPC.GroupCallParticipant groupCallParticipant = xg2Var.a;
                        if (z) {
                            str = groupCallParticipant.presentationEndpoint;
                        } else {
                            str = groupCallParticipant.videoEndpoint;
                        }
                        sb.append(str);
                        sb.append(':');
                        sb.append(Math.round(fArr[i] * 100.0f));
                        sb.append(';');
                    }
                    String sb2 = sb.toString();
                    if (!sb2.equals(gn5Var3.d)) {
                        gn5Var3.d = sb2;
                        gn5Var3.c = w1h.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        gn5 gn5Var4 = e;
        if (gn5Var4 != null) {
            e = null;
            hv8 hv8Var2 = gn5Var4.a;
            if (hv8Var2 != null) {
                gn5Var4.a = null;
                hv8Var2.h();
            }
        }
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
        return new dn5(this, launchActivity);
    }

    @Override
    public final boolean F0() {
        return true;
    }

    @Override
    public final void G(View view) {
        ((dn5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void H0(int i) {
        ic1.b(i, true);
        an.i3(new xt3((byte) 14), 300L);
    }

    @Override
    public final View J() {
        return null;
    }

    @Override
    public final boolean L() {
        if (pl5.r5 != null && pl5.s5) {
            return true;
        }
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int R() {
        float f;
        dn5 dn5Var = this.b;
        if (dn5Var != null) {
            f = dn5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean U() {
        wg2 wg2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            wg2Var = sharedInstance2.groupCall;
        } else {
            wg2Var = null;
        }
        if (sharedInstance != null && wg2Var != null && !sharedInstance.isHangingUp() && !wg2Var.k()) {
            TLRPC.GroupCall groupCall = wg2Var.b;
            if (groupCall == null || !groupCall.rtmp_stream) {
                return true;
            }
            return false;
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

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final void e0() {
        this.a = null;
        pl5 pl5Var = pl5.r5;
        if (pl5Var != null && pl5Var.getWindow() != null) {
            pl5Var.getWindow().getDecorView().setVisibility(0);
        }
        an.h3(new xt3((byte) 14));
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void i0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ic1.a = z;
        this.b = (dn5) view;
        pl5 pl5Var = pl5.r5;
        if (pl5Var != null) {
            pl5Var.i1();
            if (pl5Var.getWindow() != null) {
                pl5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        dn5 dn5Var = this.b;
        if (!dn5Var.w) {
            dn5Var.w = true;
            dn5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            dn5Var.K = ic1.c();
            dn5Var.f.a();
            dn5Var.i(true);
            an.i3(dn5Var.M, 250L);
        }
        wm5.k(view.getContext());
    }

    @Override
    public final long j() {
        return 0L;
    }

    @Override
    public final void m(View view) {
        ic1.a = false;
        ((dn5) view).h();
        dn5 dn5Var = this.b;
        if (dn5Var == view) {
            this.c = dn5Var.n;
            this.b = null;
        }
        pl5 pl5Var = pl5.r5;
        if (pl5Var != null) {
            if (pl5Var.getWindow() != null) {
                pl5Var.getWindow().getDecorView().setVisibility(0);
            }
            pl5Var.j1();
        }
        wm5.k(view.getContext());
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final int q0() {
        return 1000;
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
    public final void w0(int i, ArrayList arrayList) {
        ic1.a(i, arrayList, true);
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
    public final void p0() {
    }

    @Override
    public final void I(View view) {
    }

    @Override
    public final void M(iv8 iv8Var) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void x0(Canvas canvas, int i, int i2) {
    }
}

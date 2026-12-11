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
public final class pg5 implements am8 {
    public static pg5 e;
    public dm8 a;
    public mg5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, te2 te2Var) {
        tc5 tc5Var;
        ArrayList arrayList = te2Var.f;
        ArrayList arrayList2 = new ArrayList();
        xe5 xe5Var = xe5.o5;
        ue2 ue2Var = null;
        if (xe5Var != null && (tc5Var = xe5Var.P3) != null && tc5Var.b) {
            ue2Var = tc5Var.e;
        }
        if (ue2Var != null && c(te2Var, ue2Var, j)) {
            arrayList2.add(ue2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ue2 ue2Var2 = (ue2) arrayList.get(i);
            if (ue2Var2 != ue2Var && c(te2Var, ue2Var2, j)) {
                arrayList2.add(ue2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(te2 te2Var, ue2 ue2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        if (ue2Var != te2Var.z && (groupCallParticipant = ue2Var.a) != null && !groupCallParticipant.self) {
            long C1 = ca7.C1(groupCallParticipant.peer);
            if (C1 != j && te2Var.d.f(C1) != null) {
                boolean z = ue2Var.b;
                TLRPC.GroupCallParticipant groupCallParticipant2 = ue2Var.a;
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

    public static void d() {
        dm8 dm8Var;
        ?? r4;
        pg5 pg5Var = e;
        if (pg5Var != null && (dm8Var = pg5Var.a) != null && dm8Var.f()) {
            fg5 fg5Var = fg5.f0;
            dm8 dm8Var2 = e.a;
            boolean z = false;
            if (fg5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (fg5Var != null && fg5Var.r) {
                z = true;
            }
            byte b = dm8Var2.c;
            if (b != 3) {
                dm8Var2.g = r4;
                dm8Var2.h = z;
                if (b == 2) {
                    dm8Var2.d = r4;
                } else {
                    dm8Var2.c = r4;
                }
                dm8Var2.b.d();
            }
        }
    }

    public static void g() {
        float f;
        String str;
        yy9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        te2 te2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            pg5 pg5Var = e;
            pg5 pg5Var2 = pg5Var;
            if (pg5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                pg5Var2 = obj;
            }
            dm8 dm8Var = pg5Var2.a;
            if (dm8Var == null || !dm8Var.f()) {
                e.a = ne3.b().h(e);
                d();
            }
            pg5 pg5Var3 = e;
            if (pg5Var3.b == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    te2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && te2Var != null) {
                    ArrayList a = a(sharedInstance2.getSelfId(), te2Var);
                    int max = Math.max(1, a.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < a.size(); i++) {
                        ue2 ue2Var = (ue2) a.get(i);
                        float f2 = ue2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = ue2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        TLRPC.GroupCallParticipant groupCallParticipant = ue2Var.a;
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
                    if (!sb2.equals(pg5Var3.d)) {
                        pg5Var3.d = sb2;
                        pg5Var3.c = e3f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        pg5 pg5Var4 = e;
        if (pg5Var4 != null) {
            e = null;
            dm8 dm8Var2 = pg5Var4.a;
            if (dm8Var2 != null) {
                pg5Var4.a = null;
                dm8Var2.h();
            }
        }
    }

    @Override
    public final void B0(int i, ArrayList arrayList) {
        va1.a(i, arrayList, true);
    }

    @Override
    public final boolean G() {
        return true;
    }

    @Override
    public final boolean H(boolean z, float f, t6a t6aVar) {
        return false;
    }

    @Override
    public final boolean H0() {
        return true;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean K0() {
        return true;
    }

    @Override
    public final void L(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final void L0(int i) {
        va1.b(i, true);
        am.g3(new po3((byte) 16), 300L);
    }

    @Override
    public final View M(LaunchActivity launchActivity) {
        return new mg5(this, launchActivity);
    }

    @Override
    public final void N(View view) {
        ((mg5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override
    public final View R() {
        return null;
    }

    @Override
    public final boolean S() {
        if (xe5.o5 != null && xe5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final int X() {
        float f;
        mg5 mg5Var = this.b;
        if (mg5Var != null) {
            f = mg5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean a0() {
        te2 te2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            te2Var = sharedInstance2.groupCall;
        } else {
            te2Var = null;
        }
        if (sharedInstance != null && te2Var != null && !sharedInstance.isHangingUp() && !te2Var.k()) {
            TLRPC.GroupCall groupCall = te2Var.b;
            if (groupCall == null || !groupCall.rtmp_stream) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final un8 e0() {
        return null;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final boolean j0() {
        return true;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        va1.a = false;
        ((mg5) view).h();
        mg5 mg5Var = this.b;
        if (mg5Var == view) {
            this.c = mg5Var.n;
            this.b = null;
        }
        xe5 xe5Var = xe5.o5;
        if (xe5Var != null) {
            if (xe5Var.getWindow() != null) {
                xe5Var.getWindow().getDecorView().setVisibility(0);
            }
            xe5Var.i1();
        }
        fg5.k(view.getContext());
    }

    @Override
    public final void l0() {
        this.a = null;
        xe5 xe5Var = xe5.o5;
        if (xe5Var != null && xe5Var.getWindow() != null) {
            xe5Var.getWindow().getDecorView().setVisibility(0);
        }
        am.f3(new po3((byte) 16));
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void s0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        va1.a = z;
        this.b = (mg5) view;
        xe5 xe5Var = xe5.o5;
        if (xe5Var != null) {
            xe5Var.h1();
            if (xe5Var.getWindow() != null) {
                xe5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        mg5 mg5Var = this.b;
        if (!mg5Var.w) {
            mg5Var.w = true;
            mg5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            mg5Var.H = va1.c();
            mg5Var.f.a();
            mg5Var.i(true);
            am.g3(mg5Var.J, 250L);
        }
        fg5.k(view.getContext());
    }

    @Override
    public final int v0() {
        return 1000;
    }

    @Override
    public final float x0() {
        return 0.0f;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void Q(View view) {
    }

    @Override
    public final void T(em8 em8Var) {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void e(long j) {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void E0(Canvas canvas, int i, int i2) {
    }
}

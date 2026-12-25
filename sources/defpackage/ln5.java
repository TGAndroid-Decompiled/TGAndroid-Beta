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
public final class ln5 implements iu8 {
    public static ln5 e;
    public lu8 a;
    public in5 b;
    public float c;
    public String d;

    public static ArrayList b(long j, dh2 dh2Var) {
        pj5 pj5Var;
        ArrayList arrayList = dh2Var.f;
        ArrayList arrayList2 = new ArrayList();
        ul5 ul5Var = ul5.r5;
        eh2 eh2Var = null;
        if (ul5Var != null && (pj5Var = ul5Var.S3) != null && pj5Var.b) {
            eh2Var = pj5Var.e;
        }
        if (eh2Var != null && d(dh2Var, eh2Var, j)) {
            arrayList2.add(eh2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            eh2 eh2Var2 = (eh2) arrayList.get(i);
            if (eh2Var2 != eh2Var && d(dh2Var, eh2Var2, j)) {
                arrayList2.add(eh2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean d(dh2 dh2Var, eh2 eh2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        if (eh2Var != dh2Var.z && (groupCallParticipant = eh2Var.a) != null && !groupCallParticipant.self) {
            long F1 = qh7.F1(groupCallParticipant.peer);
            if (F1 != j && dh2Var.d.f(F1) != null) {
                boolean z = eh2Var.b;
                TLRPC.GroupCallParticipant groupCallParticipant2 = eh2Var.a;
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
        lu8 lu8Var;
        ?? r4;
        ln5 ln5Var = e;
        if (ln5Var != null && (lu8Var = ln5Var.a) != null && lu8Var.f()) {
            bn5 bn5Var = bn5.i0;
            lu8 lu8Var2 = e.a;
            boolean z = false;
            if (bn5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (bn5Var != null && bn5Var.r) {
                z = true;
            }
            byte b = lu8Var2.c;
            if (b != 3) {
                lu8Var2.g = r4;
                lu8Var2.h = z;
                if (b == 2) {
                    lu8Var2.d = r4;
                } else {
                    lu8Var2.c = r4;
                }
                lu8Var2.b.d();
            }
        }
    }

    public static void f() {
        float f;
        String str;
        j8a.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        dh2 dh2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            ln5 ln5Var = e;
            ln5 ln5Var2 = ln5Var;
            if (ln5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                ln5Var2 = obj;
            }
            lu8 lu8Var = ln5Var2.a;
            if (lu8Var == null || !lu8Var.f()) {
                e.a = xh3.c().h(e);
                e();
            }
            ln5 ln5Var3 = e;
            if (ln5Var3.b == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    dh2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && dh2Var != null) {
                    ArrayList b = b(sharedInstance2.getSelfId(), dh2Var);
                    int max = Math.max(1, b.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < b.size(); i++) {
                        eh2 eh2Var = (eh2) b.get(i);
                        float f2 = eh2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = eh2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        TLRPC.GroupCallParticipant groupCallParticipant = eh2Var.a;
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
                    if (!sb2.equals(ln5Var3.d)) {
                        ln5Var3.d = sb2;
                        ln5Var3.c = hhf.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        ln5 ln5Var4 = e;
        if (ln5Var4 != null) {
            e = null;
            lu8 lu8Var2 = ln5Var4.a;
            if (lu8Var2 != null) {
                ln5Var4.a = null;
                lu8Var2.h();
            }
        }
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
        return true;
    }

    @Override
    public final void F0(int i) {
        mc1.b(i, true);
        cn.h3(new vs3((byte) 15), 300L);
    }

    @Override
    public final View H(LaunchActivity launchActivity) {
        return new in5(this, launchActivity);
    }

    @Override
    public final void I(View view) {
        ((in5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final View Q() {
        return null;
    }

    @Override
    public final boolean R() {
        if (ul5.r5 != null && ul5.s5) {
            return true;
        }
        return false;
    }

    @Override
    public final int T() {
        return 0;
    }

    @Override
    public final int Y() {
        float f;
        in5 in5Var = this.b;
        if (in5Var != null) {
            f = in5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean a0() {
        dh2 dh2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            dh2Var = sharedInstance2.groupCall;
        } else {
            dh2Var = null;
        }
        if (sharedInstance != null && dh2Var != null && !sharedInstance.isHangingUp() && !dh2Var.k()) {
            TLRPC.GroupCall groupCall = dh2Var.b;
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
    public final ew8 c0() {
        return null;
    }

    @Override
    public final boolean d0() {
        return true;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void g0() {
        this.a = null;
        ul5 ul5Var = ul5.r5;
        if (ul5Var != null && ul5Var.getWindow() != null) {
            ul5Var.getWindow().getDecorView().setVisibility(0);
        }
        cn.g3(new vs3((byte) 15));
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void j0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        mc1.a = z;
        this.b = (in5) view;
        ul5 ul5Var = ul5.r5;
        if (ul5Var != null) {
            ul5Var.i1();
            if (ul5Var.getWindow() != null) {
                ul5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        in5 in5Var = this.b;
        if (!in5Var.w) {
            in5Var.w = true;
            in5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            in5Var.K = mc1.c();
            in5Var.f.a();
            in5Var.i(true);
            cn.h3(in5Var.M, 250L);
        }
        bn5.k(view.getContext());
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        mc1.a = false;
        ((in5) view).h();
        in5 in5Var = this.b;
        if (in5Var == view) {
            this.c = in5Var.n;
            this.b = null;
        }
        ul5 ul5Var = ul5.r5;
        if (ul5Var != null) {
            if (ul5Var.getWindow() != null) {
                ul5Var.getWindow().getDecorView().setVisibility(0);
            }
            ul5Var.j1();
        }
        bn5.k(view.getContext());
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final int q0() {
        return 1000;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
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
    public final void u0(int i, ArrayList arrayList) {
        mc1.a(i, arrayList, true);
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
    public final void n0() {
    }

    @Override
    public final void O(View view) {
    }

    @Override
    public final void S(mu8 mu8Var) {
    }

    @Override
    public final void Z(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void z0(Canvas canvas, int i, int i2) {
    }
}

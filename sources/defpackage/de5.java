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
public final class de5 implements xi8 {
    public static de5 e;
    public aj8 a;
    public ae5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, yd2 yd2Var) {
        fa5 fa5Var;
        ArrayList arrayList = yd2Var.f;
        ArrayList arrayList2 = new ArrayList();
        jc5 jc5Var = jc5.o5;
        zd2 zd2Var = null;
        if (jc5Var != null && (fa5Var = jc5Var.P3) != null && fa5Var.b) {
            zd2Var = fa5Var.e;
        }
        if (zd2Var != null && c(yd2Var, zd2Var, j)) {
            arrayList2.add(zd2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            zd2 zd2Var2 = (zd2) arrayList.get(i);
            if (zd2Var2 != zd2Var && c(yd2Var, zd2Var2, j)) {
                arrayList2.add(zd2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(yd2 yd2Var, zd2 zd2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        if (zd2Var != yd2Var.z && (groupCallParticipant = zd2Var.a) != null && !groupCallParticipant.self) {
            long B1 = a87.B1(groupCallParticipant.peer);
            if (B1 != j && yd2Var.d.f(B1) != null) {
                boolean z = zd2Var.b;
                TLRPC.GroupCallParticipant groupCallParticipant2 = zd2Var.a;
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
        aj8 aj8Var;
        ?? r4;
        de5 de5Var = e;
        if (de5Var != null && (aj8Var = de5Var.a) != null && aj8Var.f()) {
            sd5 sd5Var = sd5.f0;
            aj8 aj8Var2 = e.a;
            boolean z = false;
            if (sd5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (sd5Var != null && sd5Var.r) {
                z = true;
            }
            byte b = aj8Var2.c;
            if (b != 3) {
                aj8Var2.g = r4;
                aj8Var2.h = z;
                if (b == 2) {
                    aj8Var2.d = r4;
                } else {
                    aj8Var2.c = r4;
                }
                aj8Var2.b.d();
            }
        }
    }

    public static void f() {
        float f;
        String str;
        cw9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        yd2 yd2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            de5 de5Var = e;
            de5 de5Var2 = de5Var;
            if (de5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                de5Var2 = obj;
            }
            aj8 aj8Var = de5Var2.a;
            if (aj8Var == null || !aj8Var.f()) {
                e.a = ld3.b().h(e);
                e();
            }
            de5 de5Var3 = e;
            if (de5Var3.b == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    yd2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && yd2Var != null) {
                    ArrayList a = a(sharedInstance2.getSelfId(), yd2Var);
                    int max = Math.max(1, a.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < a.size(); i++) {
                        zd2 zd2Var = (zd2) a.get(i);
                        float f2 = zd2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = zd2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        TLRPC.GroupCallParticipant groupCallParticipant = zd2Var.a;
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
                    if (!sb2.equals(de5Var3.d)) {
                        de5Var3.d = sb2;
                        de5Var3.c = zze.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        de5 de5Var4 = e;
        if (de5Var4 != null) {
            e = null;
            aj8 aj8Var2 = de5Var4.a;
            if (aj8Var2 != null) {
                de5Var4.a = null;
                aj8Var2.h();
            }
        }
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final boolean B0() {
        return true;
    }

    @Override
    public final boolean C(boolean z, float f, w3a w3aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void D0(int i) {
        y91.b(i, true);
        gl.e3(new pn3((byte) 16), 300L);
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return new ae5(this, launchActivity);
    }

    @Override
    public final void G(View view) {
        ((ae5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override
    public final View L() {
        return null;
    }

    @Override
    public final boolean M() {
        if (jc5.o5 != null && jc5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final int R() {
        float f;
        ae5 ae5Var = this.b;
        if (ae5Var != null) {
            f = ae5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean T() {
        yd2 yd2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            yd2Var = sharedInstance2.groupCall;
        } else {
            yd2Var = null;
        }
        if (sharedInstance != null && yd2Var != null && !sharedInstance.isHangingUp() && !yd2Var.k()) {
            TLRPC.GroupCall groupCall = yd2Var.b;
            if (groupCall == null || !groupCall.rtmp_stream) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final rk8 Y() {
        return null;
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final void d0() {
        this.a = null;
        jc5 jc5Var = jc5.o5;
        if (jc5Var != null && jc5Var.getWindow() != null) {
            jc5Var.getWindow().getDecorView().setVisibility(0);
        }
        gl.d3(new pn3((byte) 16));
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void g0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        y91.a = z;
        this.b = (ae5) view;
        jc5 jc5Var = jc5.o5;
        if (jc5Var != null) {
            jc5Var.h1();
            if (jc5Var.getWindow() != null) {
                jc5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        ae5 ae5Var = this.b;
        if (!ae5Var.w) {
            ae5Var.w = true;
            ae5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            ae5Var.H = y91.c();
            ae5Var.f.a();
            ae5Var.i(true);
            gl.e3(ae5Var.J, 250L);
        }
        sd5.k(view.getContext());
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        y91.a = false;
        ((ae5) view).h();
        ae5 ae5Var = this.b;
        if (ae5Var == view) {
            this.c = ae5Var.n;
            this.b = null;
        }
        jc5 jc5Var = jc5.o5;
        if (jc5Var != null) {
            if (jc5Var.getWindow() != null) {
                jc5Var.getWindow().getDecorView().setVisibility(0);
            }
            jc5Var.i1();
        }
        sd5.k(view.getContext());
    }

    @Override
    public final int n0() {
        return 1000;
    }

    @Override
    public final float o0() {
        return 0.0f;
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
        y91.a(i, arrayList, true);
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final void K(View view) {
    }

    @Override
    public final void N(bj8 bj8Var) {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}

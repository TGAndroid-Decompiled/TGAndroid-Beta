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
public final class ce5 implements yi8 {
    public static ce5 e;
    public cj8 a;
    public zd5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, yd2 yd2Var) {
        ea5 ea5Var;
        ArrayList arrayList = yd2Var.f;
        ArrayList arrayList2 = new ArrayList();
        jc5 jc5Var = jc5.o5;
        zd2 zd2Var = null;
        if (jc5Var != null && (ea5Var = jc5Var.P3) != null && ea5Var.b) {
            zd2Var = ea5Var.e;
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
            long B1 = z77.B1(groupCallParticipant.peer);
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
        cj8 cj8Var;
        ?? r4;
        ce5 ce5Var = e;
        if (ce5Var != null && (cj8Var = ce5Var.a) != null && cj8Var.f()) {
            rd5 rd5Var = rd5.f0;
            cj8 cj8Var2 = e.a;
            boolean z = false;
            if (rd5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (rd5Var != null && rd5Var.r) {
                z = true;
            }
            byte b = cj8Var2.c;
            if (b != 3) {
                cj8Var2.g = r4;
                cj8Var2.h = z;
                if (b == 2) {
                    cj8Var2.d = r4;
                } else {
                    cj8Var2.c = r4;
                }
                cj8Var2.b.d();
            }
        }
    }

    public static void f() {
        float f;
        String str;
        dw9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        yd2 yd2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            ce5 ce5Var = e;
            ce5 ce5Var2 = ce5Var;
            if (ce5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                ce5Var2 = obj;
            }
            cj8 cj8Var = ce5Var2.a;
            if (cj8Var == null || !cj8Var.f()) {
                e.a = ld3.b().h(e);
                e();
            }
            ce5 ce5Var3 = e;
            if (ce5Var3.b == null) {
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
                    if (!sb2.equals(ce5Var3.d)) {
                        ce5Var3.d = sb2;
                        ce5Var3.c = a0f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        ce5 ce5Var4 = e;
        if (ce5Var4 != null) {
            e = null;
            cj8 cj8Var2 = ce5Var4.a;
            if (cj8Var2 != null) {
                ce5Var4.a = null;
                cj8Var2.h();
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
    public final boolean C(boolean z, float f, x3a x3aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void D0(int i) {
        y91.b(i, true);
        gl.e3(new nn3((byte) 16), 300L);
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return new zd5(this, launchActivity);
    }

    @Override
    public final void G(View view) {
        ((zd5) view).h();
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
        zd5 zd5Var = this.b;
        if (zd5Var != null) {
            f = zd5Var.n;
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
    public final tk8 Y() {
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
        gl.d3(new nn3((byte) 16));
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
        this.b = (zd5) view;
        jc5 jc5Var = jc5.o5;
        if (jc5Var != null) {
            jc5Var.h1();
            if (jc5Var.getWindow() != null) {
                jc5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        zd5 zd5Var = this.b;
        if (!zd5Var.w) {
            zd5Var.w = true;
            zd5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            zd5Var.H = y91.c();
            zd5Var.f.a();
            zd5Var.i(true);
            gl.e3(zd5Var.J, 250L);
        }
        rd5.k(view.getContext());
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
        ((zd5) view).h();
        zd5 zd5Var = this.b;
        if (zd5Var == view) {
            this.c = zd5Var.n;
            this.b = null;
        }
        jc5 jc5Var = jc5.o5;
        if (jc5Var != null) {
            if (jc5Var.getWindow() != null) {
                jc5Var.getWindow().getDecorView().setVisibility(0);
            }
            jc5Var.i1();
        }
        rd5.k(view.getContext());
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
    public final void Q() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void K(View view) {
    }

    @Override
    public final void N(dj8 dj8Var) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}

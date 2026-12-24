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
public final class ai5 implements wo8 {
    public static ai5 e;
    public zo8 a;
    public xh5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, ze2 ze2Var) {
        de5 de5Var;
        ArrayList arrayList = ze2Var.f;
        ArrayList arrayList2 = new ArrayList();
        jg5 jg5Var = jg5.o5;
        af2 af2Var = null;
        if (jg5Var != null && (de5Var = jg5Var.P3) != null && de5Var.b) {
            af2Var = de5Var.e;
        }
        if (af2Var != null && b(ze2Var, af2Var, j)) {
            arrayList2.add(af2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            af2 af2Var2 = (af2) arrayList.get(i);
            if (af2Var2 != af2Var && b(ze2Var, af2Var2, j)) {
                arrayList2.add(af2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean b(ze2 ze2Var, af2 af2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        if (af2Var != ze2Var.z && (groupCallParticipant = af2Var.a) != null && !groupCallParticipant.self) {
            long F1 = fc7.F1(groupCallParticipant.peer);
            if (F1 != j && ze2Var.d.f(F1) != null) {
                boolean z = af2Var.b;
                TLRPC.GroupCallParticipant groupCallParticipant2 = af2Var.a;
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
        zo8 zo8Var;
        ?? r4;
        ai5 ai5Var = e;
        if (ai5Var != null && (zo8Var = ai5Var.a) != null && zo8Var.f()) {
            qh5 qh5Var = qh5.f0;
            zo8 zo8Var2 = e.a;
            boolean z = false;
            if (qh5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (qh5Var != null && qh5Var.r) {
                z = true;
            }
            byte b = zo8Var2.c;
            if (b != 3) {
                zo8Var2.g = r4;
                zo8Var2.h = z;
                if (b == 2) {
                    zo8Var2.d = r4;
                } else {
                    zo8Var2.c = r4;
                }
                zo8Var2.b.d();
            }
        }
    }

    public static void f() {
        float f;
        String str;
        c2a.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ze2 ze2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            ai5 ai5Var = e;
            ai5 ai5Var2 = ai5Var;
            if (ai5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                ai5Var2 = obj;
            }
            zo8 zo8Var = ai5Var2.a;
            if (zo8Var == null || !zo8Var.f()) {
                e.a = xe3.c().k(e);
                e();
            }
            ai5 ai5Var3 = e;
            if (ai5Var3.b == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    ze2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && ze2Var != null) {
                    ArrayList a = a(sharedInstance2.getSelfId(), ze2Var);
                    int max = Math.max(1, a.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < a.size(); i++) {
                        af2 af2Var = (af2) a.get(i);
                        float f2 = af2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = af2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        TLRPC.GroupCallParticipant groupCallParticipant = af2Var.a;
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
                    if (!sb2.equals(ai5Var3.d)) {
                        ai5Var3.d = sb2;
                        ai5Var3.c = t8f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        ai5 ai5Var4 = e;
        if (ai5Var4 != null) {
            e = null;
            zo8 zo8Var2 = ai5Var4.a;
            if (zo8Var2 != null) {
                ai5Var4.a = null;
                zo8Var2.h();
            }
        }
    }

    @Override
    public final boolean C() {
        return true;
    }

    @Override
    public final boolean E(boolean z, float f, y9a y9aVar) {
        return false;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        return new xh5(this, launchActivity);
    }

    @Override
    public final void L(View view) {
        ((xh5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override
    public final View O() {
        return null;
    }

    @Override
    public final boolean P() {
        if (jg5.o5 != null && jg5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final int X() {
        float f;
        xh5 xh5Var = this.b;
        if (xh5Var != null) {
            f = xh5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean a0() {
        ze2 ze2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            ze2Var = sharedInstance2.groupCall;
        } else {
            ze2Var = null;
        }
        if (sharedInstance != null && ze2Var != null && !sharedInstance.isHangingUp() && !ze2Var.k()) {
            TLRPC.GroupCall groupCall = ze2Var.b;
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
    public final qq8 d0() {
        return null;
    }

    @Override
    public final boolean f0() {
        return true;
    }

    @Override
    public final void g0() {
        this.a = null;
        jg5 jg5Var = jg5.o5;
        if (jg5Var != null && jg5Var.getWindow() != null) {
            jg5Var.getWindow().getDecorView().setVisibility(0);
        }
        bm.g3(new fp3((byte) 15));
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        va1.a = z;
        this.b = (xh5) view;
        jg5 jg5Var = jg5.o5;
        if (jg5Var != null) {
            jg5Var.i1();
            if (jg5Var.getWindow() != null) {
                jg5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        xh5 xh5Var = this.b;
        if (!xh5Var.w) {
            xh5Var.w = true;
            xh5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            xh5Var.H = va1.c();
            xh5Var.f.a();
            xh5Var.i(true);
            bm.h3(xh5Var.J, 250L);
        }
        qh5.k(view.getContext());
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        va1.a = false;
        ((xh5) view).h();
        xh5 xh5Var = this.b;
        if (xh5Var == view) {
            this.c = xh5Var.n;
            this.b = null;
        }
        jg5 jg5Var = jg5.o5;
        if (jg5Var != null) {
            if (jg5Var.getWindow() != null) {
                jg5Var.getWindow().getDecorView().setVisibility(0);
            }
            jg5Var.j1();
        }
        qh5.k(view.getContext());
    }

    @Override
    public final int n() {
        return 10;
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
    public final void p(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void q0(int i, ArrayList arrayList) {
        va1.a(i, arrayList, true);
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final void z0(int i) {
        va1.b(i, true);
        bm.h3(new fp3((byte) 15), 300L);
    }

    @Override
    public final void V() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void M(View view) {
    }

    @Override
    public final void R(ap8 ap8Var) {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void s0(Canvas canvas, int i, int i2) {
    }
}

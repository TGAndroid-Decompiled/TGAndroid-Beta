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
public final class ac5 implements lg8 {
    public static ac5 e;
    public og8 a;
    public xb5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, dd2 dd2Var) {
        d85 d85Var;
        ArrayList arrayList = dd2Var.f;
        ArrayList arrayList2 = new ArrayList();
        ha5 ha5Var = ha5.s5;
        ed2 ed2Var = null;
        if (ha5Var != null && (d85Var = ha5Var.T3) != null && d85Var.b) {
            ed2Var = d85Var.e;
        }
        if (ed2Var != null && c(dd2Var, ed2Var, j)) {
            arrayList2.add(ed2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ed2 ed2Var2 = (ed2) arrayList.get(i);
            if (ed2Var2 != ed2Var && c(dd2Var, ed2Var2, j)) {
                arrayList2.add(ed2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(dd2 dd2Var, ed2 ed2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        if (ed2Var != dd2Var.z && (groupCallParticipant = ed2Var.a) != null && !groupCallParticipant.self) {
            long B1 = y57.B1(groupCallParticipant.peer);
            if (B1 != j && dd2Var.d.f(B1) != null) {
                boolean z = ed2Var.b;
                TLRPC.GroupCallParticipant groupCallParticipant2 = ed2Var.a;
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
        og8 og8Var;
        ?? r4;
        ac5 ac5Var = e;
        if (ac5Var != null && (og8Var = ac5Var.a) != null && og8Var.f()) {
            pb5 pb5Var = pb5.f0;
            og8 og8Var2 = e.a;
            boolean z = false;
            if (pb5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (pb5Var != null && pb5Var.r) {
                z = true;
            }
            byte b = og8Var2.c;
            if (b != 3) {
                og8Var2.g = r4;
                og8Var2.h = z;
                if (b == 2) {
                    og8Var2.d = r4;
                } else {
                    og8Var2.c = r4;
                }
                og8Var2.b.d();
            }
        }
    }

    public static void e() {
        float f;
        String str;
        st9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        dd2 dd2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            ac5 ac5Var = e;
            ac5 ac5Var2 = ac5Var;
            if (ac5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                ac5Var2 = obj;
            }
            og8 og8Var = ac5Var2.a;
            if (og8Var == null || !og8Var.f()) {
                e.a = oc3.b().k(e);
                d();
            }
            ac5 ac5Var3 = e;
            if (ac5Var3.b == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    dd2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && dd2Var != null) {
                    ArrayList a = a(sharedInstance2.getSelfId(), dd2Var);
                    int max = Math.max(1, a.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < a.size(); i++) {
                        ed2 ed2Var = (ed2) a.get(i);
                        float f2 = ed2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = ed2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        TLRPC.GroupCallParticipant groupCallParticipant = ed2Var.a;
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
                    if (!sb2.equals(ac5Var3.d)) {
                        ac5Var3.d = sb2;
                        ac5Var3.c = uwe.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        ac5 ac5Var4 = e;
        if (ac5Var4 != null) {
            e = null;
            og8 og8Var2 = ac5Var4.a;
            if (og8Var2 != null) {
                ac5Var4.a = null;
                og8Var2.h();
            }
        }
    }

    @Override
    public final boolean A0() {
        return true;
    }

    @Override
    public final boolean E() {
        return true;
    }

    @Override
    public final boolean E0() {
        return true;
    }

    @Override
    public final boolean G(boolean z, float f, n1a n1aVar) {
        return false;
    }

    @Override
    public final void G0(int i) {
        m91.b(i, true);
        gl.e3(new tm3((byte) 16), 300L);
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void J(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View K(LaunchActivity launchActivity) {
        return new xb5(this, launchActivity);
    }

    @Override
    public final void L(View view) {
        ((xb5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override
    public final View P() {
        return null;
    }

    @Override
    public final boolean Q() {
        if (ha5.s5 != null && ha5.t5) {
            return true;
        }
        return false;
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final int U() {
        float f;
        xb5 xb5Var = this.b;
        if (xb5Var != null) {
            f = xb5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean X() {
        dd2 dd2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            dd2Var = sharedInstance2.groupCall;
        } else {
            dd2Var = null;
        }
        if (sharedInstance != null && dd2Var != null && !sharedInstance.isHangingUp() && !dd2Var.k()) {
            TLRPC.GroupCall groupCall = dd2Var.b;
            if (groupCall == null || !groupCall.rtmp_stream) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final fi8 a0() {
        return null;
    }

    @Override
    public final boolean d0() {
        return true;
    }

    @Override
    public final void g0() {
        this.a = null;
        ha5 ha5Var = ha5.s5;
        if (ha5Var != null && ha5Var.getWindow() != null) {
            ha5Var.getWindow().getDecorView().setVisibility(0);
        }
        gl.d3(new tm3((byte) 16));
    }

    @Override
    public final long getDuration() {
        return 0L;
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
        m91.a = false;
        ((xb5) view).h();
        xb5 xb5Var = this.b;
        if (xb5Var == view) {
            this.c = xb5Var.n;
            this.b = null;
        }
        ha5 ha5Var = ha5.s5;
        if (ha5Var != null) {
            if (ha5Var.getWindow() != null) {
                ha5Var.getWindow().getDecorView().setVisibility(0);
            }
            ha5Var.o1();
        }
        pb5.k(view.getContext());
    }

    @Override
    public final void o0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        m91.a = z;
        this.b = (xb5) view;
        ha5 ha5Var = ha5.s5;
        if (ha5Var != null) {
            ha5Var.n1();
            if (ha5Var.getWindow() != null) {
                ha5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        xb5 xb5Var = this.b;
        if (!xb5Var.w) {
            xb5Var.w = true;
            xb5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            xb5Var.H = m91.c();
            xb5Var.f.a();
            xb5Var.i(true);
            gl.e3(xb5Var.J, 250L);
        }
        pb5.k(view.getContext());
    }

    @Override
    public final int q() {
        return 10;
    }

    @Override
    public final int q0() {
        return 1000;
    }

    @Override
    public final float r0() {
        return 0.0f;
    }

    @Override
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
        m91.a(i, arrayList, true);
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void N(View view) {
    }

    @Override
    public final void R(pg8 pg8Var) {
    }

    @Override
    public final void V(float f) {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}

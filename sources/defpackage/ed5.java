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
public final class ed5 implements th8 {
    public static ed5 e;
    public wh8 a;
    public bd5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, ed2 ed2Var) {
        h95 h95Var;
        ArrayList arrayList = ed2Var.f;
        ArrayList arrayList2 = new ArrayList();
        lb5 lb5Var = lb5.s5;
        fd2 fd2Var = null;
        if (lb5Var != null && (h95Var = lb5Var.T3) != null && h95Var.b) {
            fd2Var = h95Var.e;
        }
        if (fd2Var != null && c(ed2Var, fd2Var, j)) {
            arrayList2.add(fd2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            fd2 fd2Var2 = (fd2) arrayList.get(i);
            if (fd2Var2 != fd2Var && c(ed2Var, fd2Var2, j)) {
                arrayList2.add(fd2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(ed2 ed2Var, fd2 fd2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        if (fd2Var != ed2Var.z && (groupCallParticipant = fd2Var.a) != null && !groupCallParticipant.self) {
            long B1 = a77.B1(groupCallParticipant.peer);
            if (B1 != j && ed2Var.d.f(B1) != null) {
                boolean z = fd2Var.b;
                TLRPC.GroupCallParticipant groupCallParticipant2 = fd2Var.a;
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
        wh8 wh8Var;
        ?? r4;
        ed5 ed5Var = e;
        if (ed5Var != null && (wh8Var = ed5Var.a) != null && wh8Var.f()) {
            tc5 tc5Var = tc5.f0;
            wh8 wh8Var2 = e.a;
            boolean z = false;
            if (tc5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (tc5Var != null && tc5Var.r) {
                z = true;
            }
            byte b = wh8Var2.c;
            if (b != 3) {
                wh8Var2.g = r4;
                wh8Var2.h = z;
                if (b == 2) {
                    wh8Var2.d = r4;
                } else {
                    wh8Var2.c = r4;
                }
                wh8Var2.b.d();
            }
        }
    }

    public static void e() {
        float f;
        String str;
        av9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ed2 ed2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            ed5 ed5Var = e;
            ed5 ed5Var2 = ed5Var;
            if (ed5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                ed5Var2 = obj;
            }
            wh8 wh8Var = ed5Var2.a;
            if (wh8Var == null || !wh8Var.f()) {
                e.a = rc3.b().k(e);
                d();
            }
            ed5 ed5Var3 = e;
            if (ed5Var3.b == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    ed2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && ed2Var != null) {
                    ArrayList a = a(sharedInstance2.getSelfId(), ed2Var);
                    int max = Math.max(1, a.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < a.size(); i++) {
                        fd2 fd2Var = (fd2) a.get(i);
                        float f2 = fd2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = fd2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        TLRPC.GroupCallParticipant groupCallParticipant = fd2Var.a;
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
                    if (!sb2.equals(ed5Var3.d)) {
                        ed5Var3.d = sb2;
                        ed5Var3.c = tye.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        ed5 ed5Var4 = e;
        if (ed5Var4 != null) {
            e = null;
            wh8 wh8Var2 = ed5Var4.a;
            if (wh8Var2 != null) {
                ed5Var4.a = null;
                wh8Var2.h();
            }
        }
    }

    @Override
    public final void B0(int i) {
        m91.b(i, true);
        hl.e3(new wm3((byte) 16), 300L);
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final boolean F(boolean z, float f, u2a u2aVar) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        return new bd5(this, launchActivity);
    }

    @Override
    public final void K(View view) {
        ((bd5) view).h();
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
        if (lb5.s5 != null && lb5.t5) {
            return true;
        }
        return false;
    }

    @Override
    public final int R() {
        return 0;
    }

    @Override
    public final int T() {
        float f;
        bd5 bd5Var = this.b;
        if (bd5Var != null) {
            f = bd5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean W() {
        ed2 ed2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            ed2Var = sharedInstance2.groupCall;
        } else {
            ed2Var = null;
        }
        if (sharedInstance != null && ed2Var != null && !sharedInstance.isHangingUp() && !ed2Var.k()) {
            TLRPC.GroupCall groupCall = ed2Var.b;
            if (groupCall == null || !groupCall.rtmp_stream) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final nj8 Z() {
        return null;
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final void e0() {
        this.a = null;
        lb5 lb5Var = lb5.s5;
        if (lb5Var != null && lb5Var.getWindow() != null) {
            lb5Var.getWindow().getDecorView().setVisibility(0);
        }
        hl.d3(new wm3((byte) 16));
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
        ((bd5) view).h();
        bd5 bd5Var = this.b;
        if (bd5Var == view) {
            this.c = bd5Var.n;
            this.b = null;
        }
        lb5 lb5Var = lb5.s5;
        if (lb5Var != null) {
            if (lb5Var.getWindow() != null) {
                lb5Var.getWindow().getDecorView().setVisibility(0);
            }
            lb5Var.o1();
        }
        tc5.k(view.getContext());
    }

    @Override
    public final void m0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        m91.a = z;
        this.b = (bd5) view;
        lb5 lb5Var = lb5.s5;
        if (lb5Var != null) {
            lb5Var.n1();
            if (lb5Var.getWindow() != null) {
                lb5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        bd5 bd5Var = this.b;
        if (!bd5Var.w) {
            bd5Var.w = true;
            bd5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            bd5Var.H = m91.c();
            bd5Var.f.a();
            bd5Var.i(true);
            hl.e3(bd5Var.J, 250L);
        }
        tc5.k(view.getContext());
    }

    @Override
    public final int o0() {
        return 1000;
    }

    @Override
    public final float p0() {
        return 0.0f;
    }

    @Override
    public final int q() {
        return 10;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void r0(int i, ArrayList arrayList) {
        m91.a(i, arrayList, true);
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final boolean z0() {
        return true;
    }

    @Override
    public final void M(View view) {
    }

    @Override
    public final void Q(xh8 xh8Var) {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void U(float f) {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}

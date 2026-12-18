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
public final class im5 implements wt8 {
    public static im5 e;
    public zt8 a;
    public fm5 b;
    public float c;
    public String d;

    public static ArrayList b(long j, bg2 bg2Var) {
        mi5 mi5Var;
        ArrayList arrayList = bg2Var.f;
        ArrayList arrayList2 = new ArrayList();
        rk5 rk5Var = rk5.r5;
        cg2 cg2Var = null;
        if (rk5Var != null && (mi5Var = rk5Var.S3) != null && mi5Var.b) {
            cg2Var = mi5Var.e;
        }
        if (cg2Var != null && d(bg2Var, cg2Var, j)) {
            arrayList2.add(cg2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            cg2 cg2Var2 = (cg2) arrayList.get(i);
            if (cg2Var2 != cg2Var && d(bg2Var, cg2Var2, j)) {
                arrayList2.add(cg2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean d(bg2 bg2Var, cg2 cg2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        if (cg2Var != bg2Var.z && (groupCallParticipant = cg2Var.a) != null && !groupCallParticipant.self) {
            long C1 = ug7.C1(groupCallParticipant.peer);
            if (C1 != j && bg2Var.d.f(C1) != null) {
                boolean z = cg2Var.b;
                TLRPC.GroupCallParticipant groupCallParticipant2 = cg2Var.a;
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
        zt8 zt8Var;
        ?? r4;
        im5 im5Var = e;
        if (im5Var != null && (zt8Var = im5Var.a) != null && zt8Var.f()) {
            yl5 yl5Var = yl5.i0;
            zt8 zt8Var2 = e.a;
            boolean z = false;
            if (yl5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (yl5Var != null && yl5Var.r) {
                z = true;
            }
            byte b = zt8Var2.c;
            if (b != 3) {
                zt8Var2.g = r4;
                zt8Var2.h = z;
                if (b == 2) {
                    zt8Var2.d = r4;
                } else {
                    zt8Var2.c = r4;
                }
                zt8Var2.b.d();
            }
        }
    }

    public static void f() {
        float f;
        String str;
        v7a.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        bg2 bg2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            im5 im5Var = e;
            im5 im5Var2 = im5Var;
            if (im5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                im5Var2 = obj;
            }
            zt8 zt8Var = im5Var2.a;
            if (zt8Var == null || !zt8Var.f()) {
                e.a = vg3.c().h(e);
                e();
            }
            im5 im5Var3 = e;
            if (im5Var3.b == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    bg2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && bg2Var != null) {
                    ArrayList b = b(sharedInstance2.getSelfId(), bg2Var);
                    int max = Math.max(1, b.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < b.size(); i++) {
                        cg2 cg2Var = (cg2) b.get(i);
                        float f2 = cg2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = cg2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        TLRPC.GroupCallParticipant groupCallParticipant = cg2Var.a;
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
                    if (!sb2.equals(im5Var3.d)) {
                        im5Var3.d = sb2;
                        im5Var3.c = cgf.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        im5 im5Var4 = e;
        if (im5Var4 != null) {
            e = null;
            zt8 zt8Var2 = im5Var4.a;
            if (zt8Var2 != null) {
                im5Var4.a = null;
                zt8Var2.h();
            }
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View E(LaunchActivity launchActivity) {
        return new fm5(this, launchActivity);
    }

    @Override
    public final void G(View view) {
        ((fm5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final View L() {
        return null;
    }

    @Override
    public final boolean M() {
        if (rk5.r5 != null && rk5.s5) {
            return true;
        }
        return false;
    }

    @Override
    public final int Q() {
        return 0;
    }

    @Override
    public final int V() {
        float f;
        fm5 fm5Var = this.b;
        if (fm5Var != null) {
            f = fm5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean X() {
        bg2 bg2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            bg2Var = sharedInstance2.groupCall;
        } else {
            bg2Var = null;
        }
        if (sharedInstance != null && bg2Var != null && !sharedInstance.isHangingUp() && !bg2Var.k()) {
            TLRPC.GroupCall groupCall = bg2Var.b;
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
    public final rv8 Z() {
        return null;
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final void e0() {
        this.a = null;
        rk5 rk5Var = rk5.r5;
        if (rk5Var != null && rk5Var.getWindow() != null) {
            rk5Var.getWindow().getDecorView().setVisibility(0);
        }
        cm.f3(new ur3((byte) 15));
    }

    @Override
    public final void f0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        pb1.a = z;
        this.b = (fm5) view;
        rk5 rk5Var = rk5.r5;
        if (rk5Var != null) {
            rk5Var.h1();
            if (rk5Var.getWindow() != null) {
                rk5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        fm5 fm5Var = this.b;
        if (!fm5Var.w) {
            fm5Var.w = true;
            fm5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            fm5Var.K = pb1.c();
            fm5Var.f.a();
            fm5Var.i(true);
            cm.g3(fm5Var.M, 250L);
        }
        yl5.k(view.getContext());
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
    public final int i0() {
        return 1000;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        pb1.a = false;
        ((fm5) view).h();
        fm5 fm5Var = this.b;
        if (fm5Var == view) {
            this.c = fm5Var.n;
            this.b = null;
        }
        rk5 rk5Var = rk5.r5;
        if (rk5Var != null) {
            if (rk5Var.getWindow() != null) {
                rk5Var.getWindow().getDecorView().setVisibility(0);
            }
            rk5Var.i1();
        }
        yl5.k(view.getContext());
    }

    @Override
    public final a5a o0() {
        return null;
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final float p0() {
        return 0.0f;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void q0(int i, ArrayList arrayList) {
        pb1.a(i, arrayList, true);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean y(boolean z, float f, vfa vfaVar) {
        return false;
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final void z0(int i) {
        pb1.b(i, true);
        cm.g3(new ur3((byte) 15), 300L);
    }

    @Override
    public final void T() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void J(View view) {
    }

    @Override
    public final void P(au8 au8Var) {
    }

    @Override
    public final void W(float f) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void t0(Canvas canvas, int i, int i2) {
    }
}

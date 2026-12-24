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
public final class pn5 implements iv8 {
    public static pn5 e;
    public lv8 a;
    public mn5 b;
    public float c;
    public String d;

    public static ArrayList b(long j, fh2 fh2Var) {
        tj5 tj5Var;
        ArrayList arrayList = fh2Var.f;
        ArrayList arrayList2 = new ArrayList();
        yl5 yl5Var = yl5.r5;
        gh2 gh2Var = null;
        if (yl5Var != null && (tj5Var = yl5Var.S3) != null && tj5Var.b) {
            gh2Var = tj5Var.e;
        }
        if (gh2Var != null && d(fh2Var, gh2Var, j)) {
            arrayList2.add(gh2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            gh2 gh2Var2 = (gh2) arrayList.get(i);
            if (gh2Var2 != gh2Var && d(fh2Var, gh2Var2, j)) {
                arrayList2.add(gh2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean d(fh2 fh2Var, gh2 gh2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        if (gh2Var != fh2Var.z && (groupCallParticipant = gh2Var.a) != null && !groupCallParticipant.self) {
            long F1 = fi7.F1(groupCallParticipant.peer);
            if (F1 != j && fh2Var.d.f(F1) != null) {
                boolean z = gh2Var.b;
                TLRPC.GroupCallParticipant groupCallParticipant2 = gh2Var.a;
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
        lv8 lv8Var;
        ?? r4;
        pn5 pn5Var = e;
        if (pn5Var != null && (lv8Var = pn5Var.a) != null && lv8Var.f()) {
            fn5 fn5Var = fn5.i0;
            lv8 lv8Var2 = e.a;
            boolean z = false;
            if (fn5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (fn5Var != null && fn5Var.r) {
                z = true;
            }
            byte b = lv8Var2.c;
            if (b != 3) {
                lv8Var2.g = r4;
                lv8Var2.h = z;
                if (b == 2) {
                    lv8Var2.d = r4;
                } else {
                    lv8Var2.c = r4;
                }
                lv8Var2.b.d();
            }
        }
    }

    public static void f() {
        float f;
        String str;
        j9a.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        fh2 fh2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            pn5 pn5Var = e;
            pn5 pn5Var2 = pn5Var;
            if (pn5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                pn5Var2 = obj;
            }
            lv8 lv8Var = pn5Var2.a;
            if (lv8Var == null || !lv8Var.f()) {
                e.a = zh3.c().h(e);
                e();
            }
            pn5 pn5Var3 = e;
            if (pn5Var3.b == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    fh2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && fh2Var != null) {
                    ArrayList b = b(sharedInstance2.getSelfId(), fh2Var);
                    int max = Math.max(1, b.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < b.size(); i++) {
                        gh2 gh2Var = (gh2) b.get(i);
                        float f2 = gh2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = gh2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        TLRPC.GroupCallParticipant groupCallParticipant = gh2Var.a;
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
                    if (!sb2.equals(pn5Var3.d)) {
                        pn5Var3.d = sb2;
                        pn5Var3.c = pif.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        pn5 pn5Var4 = e;
        if (pn5Var4 != null) {
            e = null;
            lv8 lv8Var2 = pn5Var4.a;
            if (lv8Var2 != null) {
                pn5Var4.a = null;
                lv8Var2.h();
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
    public final boolean C0() {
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
        oc1.b(i, true);
        cn.h3(new xs3((byte) 15), 300L);
    }

    @Override
    public final View H(LaunchActivity launchActivity) {
        return new mn5(this, launchActivity);
    }

    @Override
    public final void I(View view) {
        ((mn5) view).h();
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
        if (yl5.r5 != null && yl5.s5) {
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
        mn5 mn5Var = this.b;
        if (mn5Var != null) {
            f = mn5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean a0() {
        fh2 fh2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            fh2Var = sharedInstance2.groupCall;
        } else {
            fh2Var = null;
        }
        if (sharedInstance != null && fh2Var != null && !sharedInstance.isHangingUp() && !fh2Var.k()) {
            TLRPC.GroupCall groupCall = fh2Var.b;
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
    public final ex8 c0() {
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
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h0() {
        this.a = null;
        yl5 yl5Var = yl5.r5;
        if (yl5Var != null && yl5Var.getWindow() != null) {
            yl5Var.getWindow().getDecorView().setVisibility(0);
        }
        cn.g3(new xs3((byte) 15));
    }

    @Override
    public final void j0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        oc1.a = z;
        this.b = (mn5) view;
        yl5 yl5Var = yl5.r5;
        if (yl5Var != null) {
            yl5Var.i1();
            if (yl5Var.getWindow() != null) {
                yl5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        mn5 mn5Var = this.b;
        if (!mn5Var.w) {
            mn5Var.w = true;
            mn5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            mn5Var.K = oc1.c();
            mn5Var.f.a();
            mn5Var.i(true);
            cn.h3(mn5Var.M, 250L);
        }
        fn5.k(view.getContext());
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        oc1.a = false;
        ((mn5) view).h();
        mn5 mn5Var = this.b;
        if (mn5Var == view) {
            this.c = mn5Var.n;
            this.b = null;
        }
        yl5 yl5Var = yl5.r5;
        if (yl5Var != null) {
            if (yl5Var.getWindow() != null) {
                yl5Var.getWindow().getDecorView().setVisibility(0);
            }
            yl5Var.j1();
        }
        fn5.k(view.getContext());
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final int p0() {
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
    public final p6a s0() {
        return null;
    }

    @Override
    public final float t0() {
        return 0.0f;
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
        oc1.a(i, arrayList, true);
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
    public final void n0() {
    }

    @Override
    public final void O(View view) {
    }

    @Override
    public final void S(mv8 mv8Var) {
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

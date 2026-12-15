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
public final class nh5 implements en8 {
    public static nh5 e;
    public hn8 a;
    public kh5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, ze2 ze2Var) {
        rd5 rd5Var;
        ArrayList arrayList = ze2Var.f;
        ArrayList arrayList2 = new ArrayList();
        vf5 vf5Var = vf5.o5;
        af2 af2Var = null;
        if (vf5Var != null && (rd5Var = vf5Var.P3) != null && rd5Var.b) {
            af2Var = rd5Var.e;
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
            long C1 = bb7.C1(groupCallParticipant.peer);
            if (C1 != j && ze2Var.d.f(C1) != null) {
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

    public static void c() {
        hn8 hn8Var;
        ?? r4;
        nh5 nh5Var = e;
        if (nh5Var != null && (hn8Var = nh5Var.a) != null && hn8Var.f()) {
            dh5 dh5Var = dh5.f0;
            hn8 hn8Var2 = e.a;
            boolean z = false;
            if (dh5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (dh5Var != null && dh5Var.r) {
                z = true;
            }
            byte b = hn8Var2.c;
            if (b != 3) {
                hn8Var2.g = r4;
                hn8Var2.h = z;
                if (b == 2) {
                    hn8Var2.d = r4;
                } else {
                    hn8Var2.c = r4;
                }
                hn8Var2.b.d();
            }
        }
    }

    public static void d() {
        float f;
        String str;
        h0a.i();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ze2 ze2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            nh5 nh5Var = e;
            nh5 nh5Var2 = nh5Var;
            if (nh5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                nh5Var2 = obj;
            }
            hn8 hn8Var = nh5Var2.a;
            if (hn8Var == null || !hn8Var.f()) {
                e.a = bf3.c().k(e);
                c();
            }
            nh5 nh5Var3 = e;
            if (nh5Var3.b == null) {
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
                    if (!sb2.equals(nh5Var3.d)) {
                        nh5Var3.d = sb2;
                        nh5Var3.c = k5f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        nh5 nh5Var4 = e;
        if (nh5Var4 != null) {
            e = null;
            hn8 hn8Var2 = nh5Var4.a;
            if (hn8Var2 != null) {
                nh5Var4.a = null;
                hn8Var2.h();
            }
        }
    }

    @Override
    public final boolean C2() {
        return true;
    }

    @Override
    public final void D2(int i) {
        ya1.b(i, true);
        bm.g3(new fp3((byte) 15), 300L);
    }

    @Override
    public final View E0() {
        return null;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean J0() {
        if (vf5.o5 != null && vf5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final void K1(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ya1.a = z;
        this.b = (kh5) view;
        vf5 vf5Var = vf5.o5;
        if (vf5Var != null) {
            vf5Var.h1();
            if (vf5Var.getWindow() != null) {
                vf5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        kh5 kh5Var = this.b;
        if (!kh5Var.w) {
            kh5Var.w = true;
            kh5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            kh5Var.H = ya1.c();
            kh5Var.f.a();
            kh5Var.i(true);
            bm.g3(kh5Var.J, 250L);
        }
        dh5.k(view.getContext());
    }

    @Override
    public final int L0() {
        return 0;
    }

    @Override
    public final int R1() {
        return 1000;
    }

    @Override
    public final boolean S() {
        return true;
    }

    @Override
    public final boolean T(boolean z, float f, b8a b8aVar) {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int U0() {
        float f;
        kh5 kh5Var = this.b;
        if (kh5Var != null) {
            f = kh5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final float Z1() {
        return 0.0f;
    }

    @Override
    public final boolean d1() {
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
    public final boolean g1() {
        return false;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final yo8 m1() {
        return null;
    }

    @Override
    public final void m2(int i, ArrayList arrayList) {
        ya1.a(i, arrayList, true);
    }

    @Override
    public final long n() {
        return 0L;
    }

    @Override
    public final void o(View view) {
        ya1.a = false;
        ((kh5) view).h();
        kh5 kh5Var = this.b;
        if (kh5Var == view) {
            this.c = kh5Var.n;
            this.b = null;
        }
        vf5 vf5Var = vf5.o5;
        if (vf5Var != null) {
            if (vf5Var.getWindow() != null) {
                vf5Var.getWindow().getDecorView().setVisibility(0);
            }
            vf5Var.i1();
        }
        dh5.k(view.getContext());
    }

    @Override
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View r0(LaunchActivity launchActivity) {
        return new kh5(this, launchActivity);
    }

    @Override
    public final boolean r1() {
        return true;
    }

    @Override
    public final void s0(View view) {
        ((kh5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override
    public final int v() {
        return 10;
    }

    @Override
    public final void v1() {
        this.a = null;
        vf5 vf5Var = vf5.o5;
        if (vf5Var != null && vf5Var.getWindow() != null) {
            vf5Var.getWindow().getDecorView().setVisibility(0);
        }
        bm.f3(new fp3((byte) 15));
    }

    @Override
    public final boolean v2() {
        return true;
    }

    @Override
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void A0(View view) {
    }

    @Override
    public final void K0(in8 in8Var) {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void P0() {
    }

    @Override
    public final void W0(float f) {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void p2(Canvas canvas, int i, int i2) {
    }
}

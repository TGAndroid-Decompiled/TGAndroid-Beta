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
public final class mh5 implements dn8 {
    public static mh5 e;
    public gn8 a;
    public jh5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, ze2 ze2Var) {
        qd5 qd5Var;
        ArrayList arrayList = ze2Var.f;
        ArrayList arrayList2 = new ArrayList();
        uf5 uf5Var = uf5.o5;
        af2 af2Var = null;
        if (uf5Var != null && (qd5Var = uf5Var.P3) != null && qd5Var.b) {
            af2Var = qd5Var.e;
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
            long C1 = ab7.C1(groupCallParticipant.peer);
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
        gn8 gn8Var;
        ?? r4;
        mh5 mh5Var = e;
        if (mh5Var != null && (gn8Var = mh5Var.a) != null && gn8Var.f()) {
            ch5 ch5Var = ch5.f0;
            gn8 gn8Var2 = e.a;
            boolean z = false;
            if (ch5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (ch5Var != null && ch5Var.r) {
                z = true;
            }
            byte b = gn8Var2.c;
            if (b != 3) {
                gn8Var2.g = r4;
                gn8Var2.h = z;
                if (b == 2) {
                    gn8Var2.d = r4;
                } else {
                    gn8Var2.c = r4;
                }
                gn8Var2.b.d();
            }
        }
    }

    public static void d() {
        float f;
        String str;
        g0a.i();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ze2 ze2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            mh5 mh5Var = e;
            mh5 mh5Var2 = mh5Var;
            if (mh5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                mh5Var2 = obj;
            }
            gn8 gn8Var = mh5Var2.a;
            if (gn8Var == null || !gn8Var.f()) {
                e.a = bf3.c().k(e);
                c();
            }
            mh5 mh5Var3 = e;
            if (mh5Var3.b == null) {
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
                    if (!sb2.equals(mh5Var3.d)) {
                        mh5Var3.d = sb2;
                        mh5Var3.c = i5f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        mh5 mh5Var4 = e;
        if (mh5Var4 != null) {
            e = null;
            gn8 gn8Var2 = mh5Var4.a;
            if (gn8Var2 != null) {
                mh5Var4.a = null;
                gn8Var2.h();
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
        if (uf5.o5 != null && uf5.p5) {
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
        this.b = (jh5) view;
        uf5 uf5Var = uf5.o5;
        if (uf5Var != null) {
            uf5Var.h1();
            if (uf5Var.getWindow() != null) {
                uf5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        jh5 jh5Var = this.b;
        if (!jh5Var.w) {
            jh5Var.w = true;
            jh5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            jh5Var.H = ya1.c();
            jh5Var.f.a();
            jh5Var.i(true);
            bm.g3(jh5Var.J, 250L);
        }
        ch5.k(view.getContext());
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
    public final boolean T(boolean z, float f, a8a a8aVar) {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int U0() {
        float f;
        jh5 jh5Var = this.b;
        if (jh5Var != null) {
            f = jh5Var.n;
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
    public final xo8 m1() {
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
        ((jh5) view).h();
        jh5 jh5Var = this.b;
        if (jh5Var == view) {
            this.c = jh5Var.n;
            this.b = null;
        }
        uf5 uf5Var = uf5.o5;
        if (uf5Var != null) {
            if (uf5Var.getWindow() != null) {
                uf5Var.getWindow().getDecorView().setVisibility(0);
            }
            uf5Var.i1();
        }
        ch5.k(view.getContext());
    }

    @Override
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View r0(LaunchActivity launchActivity) {
        return new jh5(this, launchActivity);
    }

    @Override
    public final boolean r1() {
        return true;
    }

    @Override
    public final void s0(View view) {
        ((jh5) view).h();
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
        uf5 uf5Var = uf5.o5;
        if (uf5Var != null && uf5Var.getWindow() != null) {
            uf5Var.getWindow().getDecorView().setVisibility(0);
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
    public final void K0(hn8 hn8Var) {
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

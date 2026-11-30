package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;
public final class ib5 implements Runnable {
    public final byte a;
    public final Object b;

    public ib5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        xs5 xs5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pb5) obj).h(true);
                return;
            case 1:
                zb5 zb5Var = (zb5) obj;
                int i2 = zb5.W;
                ac5 ac5Var = zb5Var.V;
                xb5 xb5Var = ac5Var.b;
                if (xb5Var != null) {
                    if (xb5Var.a.contains(zb5Var) || ac5Var.b.c.contains(zb5Var)) {
                        ac5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                kc5 kc5Var = (kc5) obj;
                kc5Var.Q0 = null;
                kc5Var.setVisibleParticipant(true);
                return;
            case 3:
                vd5 vd5Var = (vd5) obj;
                vd5Var.E = null;
                vd5Var.F = null;
                vd5Var.G = null;
                vd5Var.H = null;
                vd5Var.J = null;
                vd5Var.I = null;
                vd5Var.K = 0.0d;
                vd5Var.c0(false, true);
                vd5Var.d.n(null, null, vd5Var.r, null);
                vd5Var.f.setAnimation(vd5Var.S);
                vd5Var.S.H(0);
                return;
            case 4:
                ks2.v(null, 2131749124, e31.b0(((ge5) obj).c), 2131624000, 36);
                return;
            case 5:
                kj3 kj3Var = ((qz9) ((cg5) obj)).f0;
                if (!kj3Var.x0.canScrollVertically(-1)) {
                    kj3Var.w0.g1(0, 0);
                    return;
                }
                return;
            case 6:
                ((gh5) obj).b.a();
                return;
            case 7:
                cm0 cm0Var = (cm0) obj;
                Utilities.g.c(new of4(cm0Var, new ArrayList(((mh5) cm0Var.c).f), ((mh5) cm0Var.c).r, (byte) 25));
                return;
            case 8:
                ((hk4) obj).Y();
                return;
            case 9:
                HttpGetFileTask.b((HttpGetFileTask) obj);
                return;
            case 10:
                ((ho5) ((zj) obj).b).e(null);
                return;
            case 11:
                ((ImageReceiver) obj).invalidate();
                return;
            case 12:
                dq5 dq5Var = (dq5) obj;
                m49 m49Var = dq5Var.p1;
                if (dq5Var.r1) {
                    m49Var.getAnimatedDrawable().F(0);
                    m49Var.setAnimation(dq5Var.s1);
                    m49Var.d();
                    return;
                }
                return;
            case 13:
                ys5 ys5Var = (ys5) obj;
                xs5 xs5Var2 = ys5Var.J;
                int i3 = pqb.d6;
                int w0 = pqb.w0(null, i3, false);
                int i4 = xs5.E;
                xs5Var2.a(2131231542, 17, w0, true);
                ys5Var.J.c();
                xs5 xs5Var3 = ys5Var.J;
                xs5Var3.b(xs5Var3.w, 23, true);
                ys5Var.J.d();
                Intro.a(pqb.w0(null, i3, false));
                return;
            case 14:
                long currentTimeMillis = System.currentTimeMillis();
                ys5 ys5Var2 = (ys5) ((ws5) obj).b;
                Intro.setPage(ys5Var2.I);
                Intro.setDate(((float) (currentTimeMillis - ys5Var2.K)) / 1000.0f);
                Intro.onDrawFrame(0);
                xs5 xs5Var4 = ys5Var2.J;
                if (xs5Var4 != null && xs5Var4.isAlive() && (eGLDisplay = (xs5Var = ys5Var2.J).c) != null && (eGLSurface = xs5Var.f) != null) {
                    try {
                        xs5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 15:
                ys5 ys5Var3 = (ys5) ((ou0) obj).c;
                ys5Var3.presentFragment(new vi6(), true);
                ys5Var3.N = true;
                return;
            case 16:
                ((xs5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 17:
                gt5 gt5Var = (gt5) obj;
                gt5Var.f.e.smoothScrollTo(0, gt5Var.getHeight());
                return;
            case 18:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 19:
                nk4 nk4Var = (nk4) obj;
                ty5 ty5Var = (ty5) nk4Var.c;
                if (ty5Var == ty5.b) {
                    nk4Var.a(ty5.a, true);
                    return;
                } else if (ty5Var == ty5.c) {
                    nk4Var.a(ty5.d, true);
                    return;
                } else {
                    return;
                }
            case 20:
                mz5 mz5Var = ((he8) obj).K1;
                if (mz5Var != null) {
                    mz5Var.J0();
                    return;
                }
                return;
            case 21:
                ((m01) obj).b();
                return;
            case 22:
                ((t26) obj).a.B0.setVisibility(8);
                return;
            case 23:
                e36 e36Var = (e36) obj;
                LaunchActivity launchActivity = e36Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    e36Var.requestLayout();
                    return;
                }
                return;
            case 24:
                o56 o56Var = ((g56) obj).c;
                o56Var.r1.presentFragment(k4b.c0(o56Var.f1(), true));
                return;
            case 25:
                f76 f76Var = (f76) obj;
                n29 n29Var = f76Var.d;
                if (n29Var != null) {
                    f76Var.g0(n29Var.getCurrentLink());
                    return;
                }
                return;
            case 26:
                DictationAsr.k0((xm3) ((zm3) obj).b, false, new Object());
                return;
            case 27:
                aa6 aa6Var = (aa6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = aa6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    z96 z96Var = (z96) obj2;
                    if (z96Var.b && uptimeMillis - z96Var.c > 5000) {
                        arrayList.remove(z96Var);
                        aa6Var.removeView(z96Var);
                    }
                }
                ib5 ib5Var = aa6Var.h;
                aa6Var.removeCallbacks(ib5Var);
                if (!arrayList.isEmpty()) {
                    aa6Var.postDelayed(ib5Var, 500L);
                    return;
                }
                return;
            case 28:
                sa6 sa6Var = (sa6) obj;
                ArrayList arrayList3 = sa6Var.s;
                ib5 ib5Var2 = sa6Var.F;
                if (ib5Var2 != null) {
                    gl.r(ib5Var2);
                    sa6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(sa6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    ra6 ra6Var = (ra6) arrayList3.get(size2);
                    ArrayList arrayList4 = ra6Var.f;
                    int size3 = arrayList4.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size3) {
                            Object obj3 = arrayList4.get(i5);
                            i5++;
                            qa6 qa6Var = (qa6) obj3;
                            long j = qa6Var.g;
                            if (j <= 0 || currentTime - qa6Var.d > ch5.b(ra6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new o03(sa6Var, (byte) 27));
                sa6Var.n.O(true);
                sa6Var.t(true);
                sa6Var.l();
                return;
            default:
                og8 og8Var = ((db6) obj).e.a;
                if (og8Var != null) {
                    og8Var.e();
                    return;
                }
                return;
        }
    }
}

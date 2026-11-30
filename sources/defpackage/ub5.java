package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;
public final class ub5 implements Runnable {
    public final byte a;
    public final Object b;

    public ub5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        au5 au5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                yb5 yb5Var = (yb5) obj;
                GroupCallMessage groupCallMessage = yb5Var.I;
                if (groupCallMessage != null) {
                    yb5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    yb5Var.b.a(yb5Var.I.isSendError(), true);
                    return;
                }
                return;
            case 1:
                ((mc5) obj).requestLayout();
                return;
            case 2:
                ((tc5) obj).h(true);
                return;
            case 3:
                dd5 dd5Var = (dd5) obj;
                int i2 = dd5.W;
                ed5 ed5Var = dd5Var.V;
                bd5 bd5Var = ed5Var.b;
                if (bd5Var != null) {
                    if (bd5Var.a.contains(dd5Var) || ed5Var.b.c.contains(dd5Var)) {
                        ed5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                od5 od5Var = (od5) obj;
                od5Var.Q0 = null;
                od5Var.setVisibleParticipant(true);
                return;
            case 5:
                ze5 ze5Var = (ze5) obj;
                ze5Var.E = null;
                ze5Var.F = null;
                ze5Var.G = null;
                ze5Var.H = null;
                ze5Var.J = null;
                ze5Var.I = null;
                ze5Var.K = 0.0d;
                ze5Var.d0(false, true);
                ze5Var.d.n(null, null, ze5Var.r, null);
                ze5Var.f.setAnimation(ze5Var.S);
                ze5Var.S.H(0);
                return;
            case 6:
                ls2.u(null, 2131749124, e31.b0(((kf5) obj).c), 2131624000, 36);
                return;
            case 7:
                mj3 mj3Var = ((x0a) ((gh5) obj)).f0;
                if (!mj3Var.x0.canScrollVertically(-1)) {
                    mj3Var.w0.g1(0, 0);
                    return;
                }
                return;
            case 8:
                ((ki5) obj).b.a();
                return;
            case 9:
                cm0 cm0Var = (cm0) obj;
                Utilities.g.c(new uf4(cm0Var, new ArrayList(((ri5) cm0Var.c).f), ((ri5) cm0Var.c).r, (byte) 25));
                return;
            case 10:
                ((bj4) obj).W();
                return;
            case 11:
                HttpGetFileTask.b((HttpGetFileTask) obj);
                return;
            case 12:
                ((lp5) ((ak) obj).b).e(null);
                return;
            case 13:
                ((ImageReceiver) obj).invalidate();
                return;
            case 14:
                hr5 hr5Var = (hr5) obj;
                s59 s59Var = hr5Var.p1;
                if (hr5Var.r1) {
                    s59Var.getAnimatedDrawable().F(0);
                    s59Var.setAnimation(hr5Var.s1);
                    s59Var.d();
                    return;
                }
                return;
            case 15:
                bu5 bu5Var = (bu5) obj;
                au5 au5Var2 = bu5Var.J;
                int i3 = xrb.d6;
                int w0 = xrb.w0(null, i3, false);
                int i4 = au5.E;
                au5Var2.a(2131231542, 17, w0, true);
                bu5Var.J.c();
                au5 au5Var3 = bu5Var.J;
                au5Var3.b(au5Var3.w, 23, true);
                bu5Var.J.d();
                Intro.a(xrb.w0(null, i3, false));
                return;
            case 16:
                long currentTimeMillis = System.currentTimeMillis();
                bu5 bu5Var2 = (bu5) ((zt5) obj).b;
                Intro.setPage(bu5Var2.I);
                Intro.setDate(((float) (currentTimeMillis - bu5Var2.K)) / 1000.0f);
                Intro.onDrawFrame(0);
                au5 au5Var4 = bu5Var2.J;
                if (au5Var4 != null && au5Var4.isAlive() && (eGLDisplay = (au5Var = bu5Var2.J).c) != null && (eGLSurface = au5Var.f) != null) {
                    try {
                        au5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 17:
                bu5 bu5Var3 = (bu5) ((ou0) obj).c;
                bu5Var3.presentFragment(new ak6(), true);
                bu5Var3.N = true;
                return;
            case 18:
                ((au5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 19:
                ju5 ju5Var = (ju5) obj;
                ju5Var.f.e.smoothScrollTo(0, ju5Var.getHeight());
                return;
            case 20:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 21:
                sk4 sk4Var = (sk4) obj;
                wz5 wz5Var = (wz5) sk4Var.c;
                if (wz5Var == wz5.b) {
                    sk4Var.a(wz5.a, true);
                    return;
                } else if (wz5Var == wz5.c) {
                    sk4Var.a(wz5.d, true);
                    return;
                } else {
                    return;
                }
            case 22:
                p06 p06Var = ((pf8) obj).Q1;
                if (p06Var != null) {
                    p06Var.J0();
                    return;
                }
                return;
            case 23:
                ((m01) obj).b();
                return;
            case 24:
                ((w36) obj).a.B0.setVisibility(8);
                return;
            case 25:
                h46 h46Var = (h46) obj;
                LaunchActivity launchActivity = h46Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    h46Var.requestLayout();
                    return;
                }
                return;
            case 26:
                s66 s66Var = ((k66) obj).c;
                s66Var.r1.presentFragment(q5b.d0(s66Var.f1(), true));
                return;
            case 27:
                i86 i86Var = (i86) obj;
                v39 v39Var = i86Var.d;
                if (v39Var != null) {
                    i86Var.h0(v39Var.getCurrentLink());
                    return;
                }
                return;
            case 28:
                DictationAsr.l0((an3) ((cn3) obj).b, false, new Object());
                return;
            default:
                db6 db6Var = (db6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = db6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    cb6 cb6Var = (cb6) obj2;
                    if (cb6Var.b && uptimeMillis - cb6Var.c > 5000) {
                        arrayList.remove(cb6Var);
                        db6Var.removeView(cb6Var);
                    }
                }
                ub5 ub5Var = db6Var.h;
                db6Var.removeCallbacks(ub5Var);
                if (!arrayList.isEmpty()) {
                    db6Var.postDelayed(ub5Var, 500L);
                    return;
                }
                return;
        }
    }
}

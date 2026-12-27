package defpackage;

import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.web.HttpGetFileTask;
public final class lb5 implements Runnable {
    public final byte a;
    public final Object b;

    public lb5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        je5 je5Var = (je5) this.b;
        synchronized (je5Var) {
            if (je5Var.a) {
                return;
            }
            je5Var.a = true;
            Runnable runnable = je5Var.b;
            if (runnable != null) {
                runnable.run();
                je5Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        n46 n46Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        switch (this.a) {
            case 0:
                ((pb5) this.b).k();
                return;
            case 1:
                he5 he5Var = (he5) this.b;
                synchronized (he5Var) {
                    if (!he5Var.a) {
                        he5Var.a = true;
                        Runnable runnable = he5Var.b;
                        if (runnable != null) {
                            runnable.run();
                            he5Var.b = null;
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ((re5) this.b).close();
                return;
            case 3:
                a();
                return;
            case 4:
                ie5 ie5Var = (ie5) this.b;
                ie5Var.c = true;
                ie5Var.a();
                return;
            case 5:
                mf5 mf5Var = (mf5) this.b;
                mf5Var.c("AUTH_CANCELED");
                mf5Var.e();
                if (zvg.b == mf5Var) {
                    zvg.b = null;
                    return;
                }
                return;
            case 6:
                ((uy7) this.b).dismiss();
                return;
            case 7:
                oh5 oh5Var = (oh5) this.b;
                oh5Var.b.j3.O(true);
                oh5Var.h0(true);
                return;
            case 8:
                xh5 xh5Var = (xh5) this.b;
                xh5Var.p = false;
                if (xh5Var.e != 0) {
                    xh5Var.n();
                    if (xh5Var.q) {
                        xh5Var.q = false;
                        xh5Var.c();
                        return;
                    }
                    if (xh5Var.e == 3) {
                        xh5Var.e();
                    } else {
                        xh5Var.d();
                    }
                    xh5Var.a.invalidate();
                    xh5Var.b.s();
                    return;
                }
                return;
            case 9:
                al5 al5Var = (al5) this.b;
                pl5 pl5Var = al5Var.f;
                mj5 mj5Var = pl5Var.k1;
                oz5 oz5Var = al5Var.d;
                if (oz5Var != null) {
                    mj5Var.O0 = oz5Var;
                    mj5Var.u1 = null;
                    mj5Var.v1 = null;
                    al5Var.d = null;
                }
                TLRPC.Chat O0 = kq7.w1(pl5Var.m1.a).O0(Long.valueOf(-al5Var.e));
                oz5 a = oz5.a(0, O0);
                oz5 a2 = oz5.a(1, O0);
                if (oz5.e(al5Var.b) == null) {
                    a2 = oz5.e(al5Var.c);
                }
                mj5Var.setCreateThumbFromParent(false);
                mj5Var.H(null, a, a2, true);
                al5Var.c = null;
                al5Var.b = null;
                an.a4(pl5Var.I1);
                al5Var.a(1.0f);
                return;
            case 10:
                wb wbVar = ((dl5) this.b).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    return;
                }
                return;
            case 11:
                ((rl5) this.b).invalidate();
                return;
            case 12:
                bm5 bm5Var = (bm5) this.b;
                GroupCallMessage groupCallMessage = bm5Var.L;
                if (groupCallMessage != null) {
                    bm5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    bm5Var.b.a(bm5Var.L.isSendError(), true);
                    return;
                }
                return;
            case 13:
                ((pm5) this.b).requestLayout();
                return;
            case 14:
                ((wm5) this.b).h(true);
                return;
            case 15:
                fn5 fn5Var = (fn5) this.b;
                int i = fn5.c0;
                gn5 gn5Var = fn5Var.b0;
                dn5 dn5Var = gn5Var.b;
                if (dn5Var != null) {
                    if (dn5Var.a.contains(fn5Var) || gn5Var.b.c.contains(fn5Var)) {
                        gn5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                qn5 qn5Var = (qn5) this.b;
                qn5Var.T0 = null;
                qn5Var.setVisibleParticipant(true);
                return;
            case 17:
                ap5 ap5Var = (ap5) this.b;
                ap5Var.x = null;
                ap5Var.y = null;
                ap5Var.H = null;
                ap5Var.I = null;
                ap5Var.K = null;
                ap5Var.J = null;
                ap5Var.L = 0.0d;
                ap5Var.m0(false, true);
                ap5Var.d.m(null, null, ap5Var.r, null);
                ap5Var.f.setAnimation(ap5Var.T);
                ap5Var.T.I(0);
                return;
            case 18:
                sw2.v(null, 2131749020, x51.b0(((kp5) this.b).c), 2131624000, 36);
                return;
            case 19:
                gp3 gp3Var = ((bfa) ((gr5) this.b)).i0;
                if (!gp3Var.A0.canScrollVertically(-1)) {
                    gp3Var.z0.g1(0, 0);
                    return;
                }
                return;
            case 20:
                ((ks5) this.b).b.a();
                return;
            case 21:
                yo0 yo0Var = (yo0) this.b;
                Utilities.g.b(new jn4(yo0Var, new ArrayList(((qs5) yo0Var.c).f), ((qs5) yo0Var.c).r, (byte) 24));
                return;
            case 22:
                ((kc5) this.b).b1();
                return;
            case 23:
                HttpGetFileTask.b((HttpGetFileTask) this.b);
                return;
            case 24:
                ((ba3) this.b).requestLayout();
                return;
            case 25:
                ((nz5) ((tl) this.b).b).e(null);
                return;
            case 26:
                i16 i16Var = (i16) this.b;
                tj9 tj9Var = i16Var.o1;
                if (i16Var.q1) {
                    tj9Var.getAnimatedDrawable().G(0);
                    tj9Var.setAnimation(i16Var.r1);
                    tj9Var.d();
                    return;
                }
                return;
            case 27:
                o46 o46Var = (o46) this.b;
                n46 n46Var2 = o46Var.M;
                int i2 = ord.X5;
                int v0 = ord.v0(null, i2, false);
                int i3 = n46.H;
                n46Var2.a(2131231545, 17, v0, true);
                o46Var.M.c();
                n46 n46Var3 = o46Var.M;
                n46Var3.b(n46Var3.w, 23, true);
                o46Var.M.d();
                Intro.a(ord.v0(null, i2, false));
                return;
            case 28:
                long currentTimeMillis = System.currentTimeMillis();
                o46 o46Var2 = (o46) ((l46) this.b).b;
                Intro.setPage(o46Var2.L);
                Intro.setDate(((float) (currentTimeMillis - o46Var2.N)) / 1000.0f);
                Intro.onDrawFrame(0);
                n46 n46Var4 = o46Var2.M;
                if (n46Var4 != null && n46Var4.isAlive() && (eGLDisplay = (n46Var = o46Var2.M).c) != null && (eGLSurface = n46Var.f) != null) {
                    try {
                        n46Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                o46 o46Var3 = (o46) ((fx0) this.b).c;
                o46Var3.presentFragment(new xu6(), true);
                o46Var3.Q = true;
                return;
        }
    }
}

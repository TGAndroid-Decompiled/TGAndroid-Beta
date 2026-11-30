package defpackage;

import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.m;
public final class m0 implements ed, it7, k8, jy2, a99, zr7, as7, a86, b1a, m22, no5, qec, gj, oz4 {
    public final byte a;
    public final Object b;

    public m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final void H() {
        om omVar = (om) this.b;
        omVar.b();
        omVar.f();
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        yc ycVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                lr5 I0 = gl.I0(i5dVar, false);
                lr5 I02 = gl.I0(i5dVar, true);
                actionBarLayout.u1 = I0;
                actionBarLayout.v1 = I02;
                actionBarLayout.t1 = i5dVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i), i5dVar);
                }
                return i5d.b;
            default:
                si4 si4Var = (si4) obj;
                si4Var.getClass();
                lr5 I03 = gl.I0(i5dVar, false);
                tb0 tb0Var = (tb0) si4Var.d;
                if (tb0Var == view && (ycVar = tb0Var.b) != null) {
                    ycVar.setPadding(I03.a, I03.b, I03.c, I03.d);
                }
                return i5d.b;
        }
    }

    @Override
    public final void a(int i, ArrayList arrayList) {
        gl.e3(new z20((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override
    public final void b(int i) {
        wd wdVar = (wd) this.b;
        if (i == 0) {
            wdVar.run();
        }
    }

    @Override
    public final void d(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.d(float, float, int, android.view.View):void");
    }

    @Override
    public final void e(boolean z) {
        m mVar = (m) this.b;
        sw swVar = mVar.M.L;
        if (swVar != null) {
            mVar.h = true;
            swVar.a(true);
        }
    }

    @Override
    public final void g(float f) {
        bu buVar = (bu) this.b;
        y57 y57Var = buVar.N;
        if (y57Var == null) {
            return;
        }
        y57Var.b0 = f;
        MediaController.z().l0(buVar.N, f);
    }

    @Override
    public final void i(cs7 cs7Var, int i) {
        ri riVar = (ri) this.b;
        try {
            if (i == 0) {
                riVar.setText(sc6.M0(2131751391, null));
            } else {
                riVar.setText(sc6.M0(2131745260, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void l(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((i9) obj).a(j, true);
                return;
            default:
                ((k9) obj).b(j);
                return;
        }
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean n(float f) {
        return false;
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        m8 m8Var;
        r7 r7Var = (r7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
            r7Var.d.d(true);
        }
    }

    @Override
    public final void q(int i) {
        boolean z;
        byte b;
        eg0 eg0Var = (eg0) this.b;
        sz4 sz4Var = eg0Var.a;
        gz4 gz4Var = eg0Var.g;
        if (Build.VERSION.SDK_INT >= 31 && gz4Var != null) {
            ArrayList arrayList = gz4Var.a;
            if (eg0Var.l || sz4.f().a) {
                if (svd.a(i, 4) || svd.a(i, 2)) {
                    c05 e = sz4Var.e();
                    ViewGroup viewGroup = eg0Var.n;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), eg0Var.m.getWidth(), eg0Var.n.getY() + eg0Var.n.getHeight());
                    }
                    gz4Var.b = e.b;
                    while (gz4Var.b > arrayList.size()) {
                        arrayList.add(new ez4(arrayList.size()));
                    }
                    for (int i2 = 0; i2 < gz4Var.b; i2++) {
                        ez4 ez4Var = (ez4) arrayList.get(i2);
                        ez4Var.a.set(e.c(i2));
                        ez4Var.b(gz4Var.m, gz4Var.n, gz4Var.o);
                        ez4Var.c(gz4Var.k);
                        int i3 = gz4Var.p;
                        int i4 = gz4Var.q;
                        int i5 = gz4Var.r;
                        int i6 = gz4Var.s;
                        ez4Var.u = i3;
                        ez4Var.v = i4;
                        ez4Var.w = i5;
                        ez4Var.x = i6;
                    }
                }
                gz4Var.c = eg0Var.o;
                gz4Var.d = eg0Var.m;
                byte b2 = 1;
                if (sz4Var.j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                if (gz4Var.l != z2) {
                    gz4Var.l = z2;
                    if (!z) {
                        b = 5;
                    } else {
                        b = 1;
                    }
                    gz4Var.m = b;
                    if (!z) {
                        b2 = 10;
                    }
                    gz4Var.n = b2;
                    gz4Var.o = Math.max((int) b, (int) b2);
                    for (int i7 = 0; i7 < gz4Var.b; i7++) {
                        ((ez4) arrayList.get(i7)).b(gz4Var.m, gz4Var.n, gz4Var.o);
                    }
                    gz4Var.f();
                }
                int i8 = sz4Var.k;
                int i9 = sz4Var.l;
                gz4Var.t = i8;
                gz4Var.u = i9;
                gz4Var.f();
                gz4Var.e();
                Runnable runnable = eg0Var.j;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((xx) obj, (byte) 8));
                duration.start();
                return;
            default:
                de0 de0Var = (de0) obj;
                if (z && !z2) {
                    de0Var.a();
                    return;
                }
                return;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                m01 g = hdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.e2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new hc((byte) 0), new p(s0Var, g, hdVar, (byte) 2));
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 9:
            case 15:
            default:
                ((vy) obj).run();
                return;
            case 6:
                bc bcVar = (bc) obj;
                bcVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = bcVar.getMessagesController().o1(bcVar.S);
                updatestarrefprogram.commission_permille = 0;
                hd hdVar2 = new hd(3, null, bcVar.getParentActivity());
                hdVar2.q(150L);
                bcVar.getConnectionsManager().sendRequest(updatestarrefprogram, new pb(bcVar, hdVar2, (byte) 0));
                return;
            case 7:
                ((ob) obj).run();
                return;
            case 8:
                hd hdVar3 = (hd) obj;
                DialogInterface.OnCancelListener onCancelListener = hdVar3.K;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(hdVar3);
                }
                hdVar3.dismiss();
                return;
            case 10:
                ((jt) obj).run();
                return;
            case 11:
                ((se) obj).run();
                return;
            case 12:
                ((te) obj).run();
                return;
            case 13:
                ((pe3) obj).run();
                return;
            case 14:
                ((k62) obj).run();
                hdVar.dismiss();
                return;
            case 16:
                ((af2) obj).run();
                return;
            case 17:
                ((va7) obj).run();
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        int i3;
        z60 z60Var = (z60) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        z60Var.H(i4, i3);
    }

    @Override
    public final void z(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void c() {
    }

    @Override
    public final void p() {
    }

    private final void s(ImageReceiver imageReceiver) {
    }

    private final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void j(boolean z) {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void k(int i, Drawable drawable) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}

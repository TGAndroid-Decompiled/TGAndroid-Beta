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
public final class m0 implements fd, qu7, k8, ly2, ga9, ht7, it7, d96, i2a, m22, rp5, xfc, hj, j05 {
    public final byte a;
    public final Object b;

    public m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A() {
        pm pmVar = (pm) this.b;
        pmVar.b();
        pmVar.f();
    }

    @Override
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        zc zcVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                os5 I0 = hl.I0(a7dVar, false);
                os5 I02 = hl.I0(a7dVar, true);
                actionBarLayout.u1 = I0;
                actionBarLayout.v1 = I02;
                actionBarLayout.t1 = a7dVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i), a7dVar);
                }
                return a7d.b;
            default:
                zi4 zi4Var = (zi4) obj;
                zi4Var.getClass();
                os5 I03 = hl.I0(a7dVar, false);
                tb0 tb0Var = (tb0) zi4Var.d;
                if (tb0Var == view && (zcVar = tb0Var.b) != null) {
                    zcVar.setPadding(I03.a, I03.b, I03.c, I03.d);
                }
                return a7d.b;
        }
    }

    @Override
    public final void a(int i, ArrayList arrayList) {
        hl.e3(new z20((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override
    public final void b(int i) {
        xd xdVar = (xd) this.b;
        if (i == 0) {
            xdVar.run();
        }
    }

    @Override
    public final void d(boolean z) {
        m mVar = (m) this.b;
        sw swVar = mVar.M.L;
        if (swVar != null) {
            mVar.h = true;
            swVar.a(true);
        }
    }

    @Override
    public final void e(kt7 kt7Var, int i) {
        si siVar = (si) this.b;
        try {
            if (i == 0) {
                siVar.setText(xd6.M0(2131751391, null));
            } else {
                siVar.setText(xd6.M0(2131745260, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void g(float f) {
        bu buVar = (bu) this.b;
        a77 a77Var = buVar.N;
        if (a77Var == null) {
            return;
        }
        a77Var.b0 = f;
        MediaController.z().k0(buVar.N, f);
    }

    @Override
    public final void h(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void j(int i) {
        boolean z;
        byte b;
        eg0 eg0Var = (eg0) this.b;
        n05 n05Var = eg0Var.a;
        b05 b05Var = eg0Var.g;
        if (Build.VERSION.SDK_INT >= 31 && b05Var != null) {
            ArrayList arrayList = b05Var.a;
            if (eg0Var.l || n05.f().a) {
                if (uxd.a(i, 4) || uxd.a(i, 2)) {
                    x05 e = n05Var.e();
                    ViewGroup viewGroup = eg0Var.n;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), eg0Var.m.getWidth(), eg0Var.n.getY() + eg0Var.n.getHeight());
                    }
                    b05Var.b = e.b;
                    while (b05Var.b > arrayList.size()) {
                        arrayList.add(new zz4(arrayList.size()));
                    }
                    for (int i2 = 0; i2 < b05Var.b; i2++) {
                        zz4 zz4Var = (zz4) arrayList.get(i2);
                        zz4Var.a.set(e.c(i2));
                        zz4Var.b(b05Var.m, b05Var.n, b05Var.o);
                        zz4Var.c(b05Var.k);
                        int i3 = b05Var.p;
                        int i4 = b05Var.q;
                        int i5 = b05Var.r;
                        int i6 = b05Var.s;
                        zz4Var.u = i3;
                        zz4Var.v = i4;
                        zz4Var.w = i5;
                        zz4Var.x = i6;
                    }
                }
                b05Var.c = eg0Var.o;
                b05Var.d = eg0Var.m;
                byte b2 = 1;
                if (n05Var.j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                if (b05Var.l != z2) {
                    b05Var.l = z2;
                    if (!z) {
                        b = 5;
                    } else {
                        b = 1;
                    }
                    b05Var.m = b;
                    if (!z) {
                        b2 = 10;
                    }
                    b05Var.n = b2;
                    b05Var.o = Math.max((int) b, (int) b2);
                    for (int i7 = 0; i7 < b05Var.b; i7++) {
                        ((zz4) arrayList.get(i7)).b(b05Var.m, b05Var.n, b05Var.o);
                    }
                    b05Var.f();
                }
                int i8 = n05Var.k;
                int i9 = n05Var.l;
                b05Var.t = i8;
                b05Var.u = i9;
                b05Var.f();
                b05Var.e();
                Runnable runnable = eg0Var.j;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean n(float f) {
        return false;
    }

    @Override
    public final void o(long j) {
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
    public final void q(KeyEvent keyEvent) {
        m8 m8Var;
        r7 r7Var = (r7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
            r7Var.d.d(true);
        }
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                m01 g = idVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.e2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new ic((byte) 0), new p(s0Var, g, idVar, (byte) 2));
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
                cc ccVar = (cc) obj;
                ccVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ccVar.getMessagesController().o1(ccVar.S);
                updatestarrefprogram.commission_permille = 0;
                id idVar2 = new id(3, null, ccVar.getParentActivity());
                idVar2.q(150L);
                ccVar.getConnectionsManager().sendRequest(updatestarrefprogram, new qb(ccVar, idVar2, (byte) 0));
                return;
            case 7:
                ((pb) obj).run();
                return;
            case 8:
                id idVar3 = (id) obj;
                DialogInterface.OnCancelListener onCancelListener = idVar3.K;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(idVar3);
                }
                idVar3.dismiss();
                return;
            case 10:
                ((jt) obj).run();
                return;
            case 11:
                ((te) obj).run();
                return;
            case 12:
                ((ue) obj).run();
                return;
            case 13:
                ((se3) obj).run();
                return;
            case 14:
                ((l62) obj).run();
                idVar.dismiss();
                return;
            case 16:
                ((bf2) obj).run();
                return;
            case 17:
                ((xb7) obj).run();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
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
    public final void y(int i, int i2, boolean z) {
        int i3;
        z60 z60Var = (z60) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        z60Var.A(i4, i3);
    }

    private final void v(ImageReceiver imageReceiver) {
    }

    private final void x(ImageReceiver imageReceiver) {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void p() {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void s(int i, Drawable drawable) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}

package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.k;
public final class l0 implements te, lx7, m8, iy2, gb9, wjf, qc, sv7, tv7, ia6, q2a, k22, xq5, hjf, qk {
    public final byte a;
    public final Object b;

    public l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        int i3;
        w80 w80Var = (w80) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        w80Var.J0(i4, i3);
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new f0((gz) this.b, (byte) 10));
        duration.start();
    }

    @Override
    public final defpackage.qbg V0(android.view.View r22, defpackage.qbg r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.V0(android.view.View, qbg):qbg");
    }

    @Override
    public final void b(int i, ArrayList arrayList) {
        pm.i3(new e20((o1) this.b, arrayList, (byte) 6), 100L);
    }

    @Override
    public final void c(int i) {
        yf yfVar = (yf) this.b;
        if (i == 0) {
            yfVar.run();
        }
    }

    @Override
    public final void d(boolean z) {
        k kVar = (k) this.b;
        wx wxVar = kVar.P.O;
        if (wxVar != null) {
            kVar.h = true;
            wxVar.a(true);
        }
    }

    @Override
    public final void e(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.e(float, float, int, android.view.View):void");
    }

    @Override
    public final void f(vv7 vv7Var, int i) {
        ek ekVar = (ek) this.b;
        try {
            if (i == 0) {
                ekVar.setText(rf6.M0(2131751357, null));
            } else {
                ekVar.setText(rf6.M0(2131745063, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void g(float f) {
        lv lvVar = (lv) this.b;
        z77 z77Var = lvVar.Q;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.x().f0(lvVar.Q, f);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lc lcVar = (lc) this.b;
        aff affVar = (aff) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (!lcVar.k2 && affVar.d == 1) {
            Object obj3 = affVar.H;
            if (obj3 instanceof vfd) {
                vfd vfdVar = (vfd) obj3;
                lcVar.j2 = vfdVar;
                lcVar.f2.setText("");
                lcVar.Y0(false);
                lcVar.i2.i(rf6.a0(null, null, 2131754282, vfdVar.title), false, true);
                lcVar.Z0();
                lcVar.a2.j3.O(false);
                lcVar.Y1.b(1, true);
                pm.i3(new ic(lcVar, (byte) 1), 250L);
            }
        }
    }

    @Override
    public final void k1() {
        xn xnVar = (xn) this.b;
        xnVar.b();
        xnVar.f();
    }

    @Override
    public final void l(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((l9) obj).a(j, true);
                return;
            default:
                ((n9) obj).b(j);
                return;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                t11 h = bfVar.h(-1, true, true);
                h.d();
                ?? tLMethod = new TLMethod();
                tLMethod.tone = kbi.b(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(tLMethod, new mc((byte) 0), new p(r0Var, h, bfVar, (byte) 2));
                return;
            case 6:
                ((sb) obj).run();
                return;
            case 7:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = fcVar.getMessagesController().s1(fcVar.V);
                tLMethod2.commission_permille = 0;
                bf bfVar2 = new bf(3, null, fcVar.getParentActivity());
                bfVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(tLMethod2, new tb(fcVar, bfVar2, (byte) 0));
                return;
            case 12:
                ((rg) obj).run();
                return;
            case 13:
                ((sg) obj).run();
                return;
            case 14:
                ((uu) obj).run();
                return;
            case 15:
                ((ag3) obj).run();
                return;
            case 16:
                ((n62) obj).run();
                bfVar.dismiss();
                return;
            case 18:
                ((ef2) obj).run();
                return;
            case 19:
                ((ic7) obj).run();
                return;
            default:
                ((t00) obj).run();
                return;
        }
    }

    @Override
    public final boolean r() {
        return false;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final boolean v(float f) {
        return false;
    }

    @Override
    public final void a() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}

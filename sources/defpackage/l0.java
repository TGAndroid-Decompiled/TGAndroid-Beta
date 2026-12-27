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
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.m;
public final class l0 implements ve, s78, m8, q23, do9, ohe, sc, z58, a68, xj6, rga, l52, tz5, zge, bl {
    public final byte a;
    public final Object b;

    public l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A() {
        jo joVar = (jo) this.b;
        joVar.b();
        joVar.f();
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        int i3;
        r90 r90Var = (r90) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        r90Var.o(i4, i3);
    }

    @Override
    public final defpackage.w9f D1(android.view.View r22, defpackage.w9f r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.D1(android.view.View, w9f):w9f");
    }

    @Override
    public final void Y(float f) {
        yv yvVar = (yv) this.b;
        vh7 vh7Var = yvVar.Q;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
        MediaController.x().f0(yvVar.Q, f);
    }

    @Override
    public final void b(int i) {
        tf tfVar = (tf) this.b;
        if (i == 0) {
            tfVar.run();
        }
    }

    @Override
    public final void c(int i, ArrayList arrayList) {
        an.i3(new y20((o1) this.b, arrayList, (byte) 6), 100L);
    }

    @Override
    public final void d(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.d(float, float, int, android.view.View):void");
    }

    @Override
    public final void e(boolean z) {
        m mVar = (m) this.b;
        qy qyVar = mVar.P.O;
        if (qyVar != null) {
            mVar.h = true;
            qyVar.a(true);
        }
    }

    @Override
    public final void f(c68 c68Var, int i) {
        mk mkVar = (mk) this.b;
        try {
            if (i == 0) {
                mkVar.setText(qo6.M0(2131751357, null));
            } else {
                mkVar.setText(qo6.M0(2131745096, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i(float f) {
        return false;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        nc ncVar = (nc) this.b;
        lce lceVar = (lce) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (!ncVar.k2 && lceVar.d == 1) {
            Object obj3 = lceVar.H;
            if (obj3 instanceof TL_agent.agentProvider) {
                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) obj3;
                ncVar.j2 = agentprovider;
                ncVar.f2.setText("");
                ncVar.Y0(false);
                ncVar.i2.i(qo6.a0(null, null, 2131754282, agentprovider.title), false, true);
                ncVar.Z0();
                ncVar.a2.j3.O(false);
                ncVar.Y1.b(1, true);
                an.i3(new jc(ncVar, (byte) 1), 250L);
            }
        }
    }

    @Override
    public final void m(long j) {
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
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                f31 h = dfVar.h(-1, true, true);
                h.d();
                ?? tLMethod = new TLMethod();
                tLMethod.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(tLMethod, new oc((byte) 0), new o(r0Var, h, dfVar, (byte) 2));
                return;
            case 6:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = fcVar.getMessagesController().s1(fcVar.V);
                tLMethod2.commission_permille = 0;
                df dfVar2 = new df(3, null, fcVar.getParentActivity());
                dfVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(tLMethod2, new tb(fcVar, dfVar2, (byte) 0));
                return;
            case 7:
                ((sb) obj).run();
                return;
            case 12:
                ((hv) obj).run();
                return;
            case 13:
                ((og) obj).run();
                return;
            case 14:
                ((pg) obj).run();
                return;
            case 15:
                ((mk3) obj).run();
                return;
            case 16:
                ((r92) obj).run();
                dfVar.dismiss();
                return;
            case 18:
                ((wi2) obj).run();
                return;
            case 19:
                ((dm7) obj).run();
                return;
            default:
                ((k10) obj).run();
                return;
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new f0((zz) this.b, (byte) 10));
        duration.start();
    }

    @Override
    public final void a() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void g(boolean z) {
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}

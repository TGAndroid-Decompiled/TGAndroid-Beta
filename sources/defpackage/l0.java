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
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tlgen.TLMethod_aicompose_deleteTone;
import org.telegram.tlgen.TLMethod_bots_updateStarRefProgram;
import org.telegram.ui.m;
public final class l0 implements we, a78, m8, w23, jn9, axc, sc, q58, r58, bk6, zfa, q52, xz5, lwc, cl {
    public final byte a;
    public final Object b;

    public l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        int i3;
        t90 t90Var = (t90) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        t90Var.f(i4, i3);
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void I() {
        lo loVar = (lo) this.b;
        loVar.b();
        loVar.f();
    }

    @Override
    public final void Y(float f) {
        aw awVar = (aw) this.b;
        qh7 qh7Var = awVar.Q;
        if (qh7Var == null) {
            return;
        }
        qh7Var.b0 = f;
        MediaController.x().f0(awVar.Q, f);
    }

    @Override
    public final void a(int i, ArrayList arrayList) {
        cn.h3(new a30((o1) this.b, arrayList, (byte) 6), 100L);
    }

    @Override
    public final void b(int i) {
        uf ufVar = (uf) this.b;
        if (i == 0) {
            ufVar.run();
        }
    }

    @Override
    public final void d(boolean z) {
        m mVar = (m) this.b;
        sy syVar = mVar.P.O;
        if (syVar != null) {
            mVar.h = true;
            syVar.a(true);
        }
    }

    @Override
    public final void f(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void g(t58 t58Var, int i) {
        nk nkVar = (nk) this.b;
        try {
            if (i == 0) {
                nkVar.setText(uo6.M0(2131751357, null));
            } else {
                nkVar.setText(uo6.M0(2131745096, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(float f) {
        return false;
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
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        nc ncVar = (nc) this.b;
        yrc yrcVar = (yrc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (!ncVar.k2 && yrcVar.d == 1) {
            Object obj3 = yrcVar.H;
            if (obj3 instanceof TL_agent.agentProvider) {
                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) obj3;
                ncVar.j2 = agentprovider;
                ncVar.f2.setText("");
                ncVar.Y0(false);
                ncVar.i2.i(uo6.a0(null, null, 2131754282, agentprovider.title), false, true);
                ncVar.Z0();
                ncVar.a2.j3.O(false);
                ncVar.Y1.b(1, true);
                cn.h3(new jc(ncVar, (byte) 1), 250L);
            }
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
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new f0((b00) this.b, (byte) 10));
        duration.start();
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                j31 h = efVar.h(-1, true, true);
                h.d();
                TLMethod_aicompose_deleteTone tLMethod_aicompose_deleteTone = new TLMethod_aicompose_deleteTone();
                tLMethod_aicompose_deleteTone.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(tLMethod_aicompose_deleteTone, new oc((byte) 0), new o(r0Var, h, efVar, (byte) 2));
                return;
            case 6:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                TLMethod_bots_updateStarRefProgram tLMethod_bots_updateStarRefProgram = new TLMethod_bots_updateStarRefProgram();
                tLMethod_bots_updateStarRefProgram.bot = fcVar.getMessagesController().s1(fcVar.V);
                tLMethod_bots_updateStarRefProgram.commission_permille = 0;
                ef efVar2 = new ef(3, null, fcVar.getParentActivity());
                efVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(tLMethod_bots_updateStarRefProgram, new tb(fcVar, efVar2, (byte) 0));
                return;
            case 7:
                ((sb) obj).run();
                return;
            case 12:
                ((jv) obj).run();
                return;
            case 13:
                ((pg) obj).run();
                return;
            case 14:
                ((qg) obj).run();
                return;
            case 15:
                ((sk3) obj).run();
                return;
            case 16:
                ((w92) obj).run();
                efVar.dismiss();
                return;
            case 18:
                ((dj2) obj).run();
                return;
            case 19:
                ((xl7) obj).run();
                return;
            default:
                ((m10) obj).run();
                return;
        }
    }

    @Override
    public final defpackage.ipd z1(android.view.View r22, defpackage.ipd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.z1(android.view.View, ipd):ipd");
    }

    @Override
    public final void c() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void G0(float f) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}

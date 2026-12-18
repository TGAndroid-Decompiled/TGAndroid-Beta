package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.m;
public final class l0 implements wd, i68, m8, w13, qm9, p48, q48, ui6, ifa, v42, uy5, hvc, ck {
    public final byte a;
    public final Object b;

    public l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        int i3;
        t80 t80Var = (t80) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        t80Var.e(i4, i3);
    }

    @Override
    public final void E(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final defpackage.cod J0(android.view.View r22, defpackage.cod r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.J0(android.view.View, cod):cod");
    }

    @Override
    public final void L() {
        kn knVar = (kn) this.b;
        knVar.b();
        knVar.f();
    }

    @Override
    public final void a(int i, ArrayList arrayList) {
        cm.g3(new n40((o1) this.b, arrayList, (byte) 5), 100L);
    }

    @Override
    public final void b(int i) {
        te teVar = (te) this.b;
        if (i == 0) {
            teVar.run();
        }
    }

    @Override
    public final void d(boolean z) {
        m mVar = (m) this.b;
        rx rxVar = mVar.P.O;
        if (rxVar != null) {
            mVar.h = true;
            rxVar.a(true);
        }
    }

    @Override
    public final void e(float f) {
        av avVar = (av) this.b;
        ug7 ug7Var = avVar.Q;
        if (ug7Var == null) {
            return;
        }
        ug7Var.b0 = f;
        MediaController.x().f0(avVar.Q, f);
    }

    @Override
    public final void f(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void h(s48 s48Var, int i) {
        nj njVar = (nj) this.b;
        try {
            if (i == 0) {
                njVar.setText(on6.M0(2131751393, null));
            } else {
                njVar.setText(on6.M0(2131745138, null));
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
    public final void l(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void n(long j) {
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
    public final void o(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                k21 h = eeVar.h(-1, true, true);
                h.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(deletetone, new tc((byte) 0), new o(r0Var, h, eeVar, (byte) 2));
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            case 9:
            case 15:
            default:
                ((m00) obj).run();
                return;
            case 6:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = fcVar.getMessagesController().o1(fcVar.V);
                updatestarrefprogram.commission_permille = 0;
                ee eeVar2 = new ee(3, null, fcVar.getParentActivity());
                eeVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(updatestarrefprogram, new tb(fcVar, eeVar2, (byte) 0));
                return;
            case 7:
                ((sb) obj).run();
                return;
            case 10:
                ((ju) obj).run();
                return;
            case 11:
                ((pf) obj).run();
                return;
            case 12:
                ((qf) obj).run();
                return;
            case 13:
                ((qj3) obj).run();
                return;
            case 14:
                ((b92) obj).run();
                eeVar.dismiss();
                return;
            case 16:
                ((bi2) obj).run();
                return;
            case 17:
                ((tl7) obj).run();
                return;
        }
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new f0((az) obj, (byte) 9));
                duration.start();
                return;
            default:
                xf0 xf0Var = (xf0) obj;
                if (z && !z2) {
                    xf0Var.b();
                    return;
                }
                return;
        }
    }

    @Override
    public final void c() {
    }

    @Override
    public final void q() {
    }

    private final void s(ImageReceiver imageReceiver) {
    }

    private final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void i(boolean z) {
    }

    private final void m(int i, Drawable drawable) {
    }

    private final void r(int i, Drawable drawable) {
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}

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
public final class m0 implements vd, sz7, m8, r03, pf9, iy7, jy7, ld6, l7a, u32, vt5, zlc, bk {
    public final byte a;
    public final Object b;

    public m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void C() {
        jn jnVar = (jn) this.b;
        jnVar.b();
        jnVar.f();
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        int i3;
        i80 i80Var = (i80) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        i80Var.u(i4, i3);
    }

    @Override
    public final void a(int i, ArrayList arrayList) {
        bm.g3(new d40((p1) this.b, arrayList, (byte) 5), 100L);
    }

    @Override
    public final void b(int i) {
        se seVar = (se) this.b;
        if (i == 0) {
            seVar.run();
        }
    }

    @Override
    public final void c(boolean z) {
        m mVar = (m) this.b;
        px pxVar = mVar.M.L;
        if (pxVar != null) {
            mVar.h = true;
            pxVar.a(true);
        }
    }

    @Override
    public final void f(float f) {
        yu yuVar = (yu) this.b;
        xa7 xa7Var = yuVar.N;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.y().f0(yuVar.N, f);
    }

    @Override
    public final void g(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.g(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void k(ly7 ly7Var, int i) {
        mj mjVar = (mj) this.b;
        try {
            if (i == 0) {
                mjVar.setText(fi6.M0(2131751393, null));
            } else {
                mjVar.setText(fi6.M0(2131745174, null));
            }
        } catch (Exception unused) {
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
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                u11 h = deVar.h(-1, true, true);
                h.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new tc((byte) 0), new p(s0Var, h, deVar, (byte) 2));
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
                ((g00) obj).run();
                return;
            case 6:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = fcVar.getMessagesController().o1(fcVar.S);
                updatestarrefprogram.commission_permille = 0;
                de deVar2 = new de(3, null, fcVar.getParentActivity());
                deVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(updatestarrefprogram, new tb(fcVar, deVar2, (byte) 0));
                return;
            case 7:
                ((sb) obj).run();
                return;
            case 10:
                ((hu) obj).run();
                return;
            case 11:
                ((of) obj).run();
                return;
            case 12:
                ((pf) obj).run();
                return;
            case 13:
                ((bh3) obj).run();
                return;
            case 14:
                ((y72) obj).run();
                deVar.dismiss();
                return;
            case 16:
                ((yg2) obj).run();
                return;
            case 17:
                ((yf7) obj).run();
                return;
        }
    }

    @Override
    public final boolean p(float f) {
        return false;
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final defpackage.edd r1(android.view.View r22, defpackage.edd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.r1(android.view.View, edd):edd");
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((vy) obj, (byte) 9));
                duration.start();
                return;
            default:
                mf0 mf0Var = (mf0) obj;
                if (z && !z2) {
                    mf0Var.b();
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    private final void u(ImageReceiver imageReceiver) {
    }

    private final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void r() {
    }

    private final void d(int i, Drawable drawable) {
    }

    private final void s(int i, Drawable drawable) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}

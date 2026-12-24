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
import org.telegram.tlgen.TLMethod_aicompose_deleteTone;
import org.telegram.tlgen.TLMethod_bots_updateStarRefProgram;
import org.telegram.ui.m;
public final class m0 implements vd, l18, m8, o03, qh9, rz7, sz7, ce6, m9a, n32, ku5, lpc, bk {
    public final byte a;
    public final Object b;

    public m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void D() {
        jn jnVar = (jn) this.b;
        jnVar.b();
        jnVar.f();
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        int i3;
        i80 i80Var = (i80) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        i80Var.j(i4, i3);
    }

    @Override
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final defpackage.bhd N1(android.view.View r22, defpackage.bhd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.N1(android.view.View, bhd):bhd");
    }

    @Override
    public final void b(int i) {
        se seVar = (se) this.b;
        if (i == 0) {
            seVar.run();
        }
    }

    @Override
    public final void c(float f) {
        yu yuVar = (yu) this.b;
        fc7 fc7Var = yuVar.N;
        if (fc7Var == null) {
            return;
        }
        fc7Var.b0 = f;
        MediaController.y().f0(yuVar.N, f);
    }

    @Override
    public final void d(int i, ArrayList arrayList) {
        bm.h3(new d40((p1) this.b, arrayList, (byte) 5), 100L);
    }

    @Override
    public final void e(uz7 uz7Var, int i) {
        mj mjVar = (mj) this.b;
        try {
            if (i == 0) {
                mjVar.setText(wi6.M0(2131751390, null));
            } else {
                mjVar.setText(wi6.M0(2131745124, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void f(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.f(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(float f) {
        return false;
    }

    @Override
    public final void k(long j) {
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
    public final void l(boolean z) {
        m mVar = (m) this.b;
        px pxVar = mVar.M.L;
        if (pxVar != null) {
            mVar.h = true;
            pxVar.a(true);
        }
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                r11 h = deVar.h(-1, true, true);
                h.d();
                TLMethod_aicompose_deleteTone tLMethod_aicompose_deleteTone = new TLMethod_aicompose_deleteTone();
                tLMethod_aicompose_deleteTone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(tLMethod_aicompose_deleteTone, new tc((byte) 0), new p(s0Var, h, deVar, (byte) 2));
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
                ((h00) obj).run();
                return;
            case 6:
                fc fcVar = (fc) obj;
                fcVar.getClass();
                TLMethod_bots_updateStarRefProgram tLMethod_bots_updateStarRefProgram = new TLMethod_bots_updateStarRefProgram();
                tLMethod_bots_updateStarRefProgram.bot = fcVar.getMessagesController().q1(fcVar.S);
                tLMethod_bots_updateStarRefProgram.commission_permille = 0;
                de deVar2 = new de(3, null, fcVar.getParentActivity());
                deVar2.r(150L);
                fcVar.getConnectionsManager().sendRequest(tLMethod_bots_updateStarRefProgram, new tb(fcVar, deVar2, (byte) 0));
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
                ((yg3) obj).run();
                return;
            case 14:
                ((t72) obj).run();
                deVar.dismiss();
                return;
            case 16:
                ((yg2) obj).run();
                return;
            case 17:
                ((og7) obj).run();
                return;
        }
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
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
    public final void a() {
    }

    @Override
    public final void n() {
    }

    private final void r(ImageReceiver imageReceiver) {
    }

    private final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void h(boolean z) {
    }

    private final void p(int i, Drawable drawable) {
    }

    private final void q(int i, Drawable drawable) {
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}

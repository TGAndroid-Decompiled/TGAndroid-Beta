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
public final class m0 implements vd, gz7, m8, h03, we9, yx7, zx7, qc6, n6a, y32, bt5, pkc, bk {
    public final byte a;
    public final Object b;

    public m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        int i3;
        h80 h80Var = (h80) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        h80Var.l(i4, i3);
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((vy) obj, (byte) 9));
                duration.start();
                return;
            default:
                lf0 lf0Var = (lf0) obj;
                if (z && !z2) {
                    lf0Var.b();
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(int i) {
        se seVar = (se) this.b;
        if (i == 0) {
            seVar.run();
        }
    }

    @Override
    public final void c(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.c(float, float, int, android.view.View):void");
    }

    @Override
    public final void d(int i, ArrayList arrayList) {
        bm.g3(new f40((p1) this.b, arrayList, (byte) 5), 100L);
    }

    @Override
    public final void e(boolean z) {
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
        pa7 pa7Var = yuVar.N;
        if (pa7Var == null) {
            return;
        }
        pa7Var.b0 = f;
        MediaController.z().k0(yuVar.N, f);
    }

    @Override
    public final defpackage.sbd f0(android.view.View r22, defpackage.sbd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.f0(android.view.View, sbd):sbd");
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override
    public final void i(by7 by7Var, int i) {
        mj mjVar = (mj) this.b;
        try {
            if (i == 0) {
                mjVar.setText(kh6.M0(2131751392, null));
            } else {
                mjVar.setText(kh6.M0(2131745204, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void k(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((k9) obj).a(j, true);
                return;
            default:
                ((m9) obj).b(j);
                return;
        }
    }

    @Override
    public final void m(de deVar, int i) {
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
                ((gu) obj).run();
                return;
            case 11:
                ((of) obj).run();
                return;
            case 12:
                ((pf) obj).run();
                return;
            case 13:
                ((qg3) obj).run();
                return;
            case 14:
                ((b82) obj).run();
                deVar.dismiss();
                return;
            case 16:
                ((qg2) obj).run();
                return;
            case 17:
                ((nf7) obj).run();
                return;
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void q0() {
        jn jnVar = (jn) this.b;
        jnVar.b();
        jnVar.f();
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean v(float f) {
        return false;
    }

    @Override
    public final void z0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void s(boolean z) {
    }

    @Override
    public final void z() {
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void l(int i, Drawable drawable) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}

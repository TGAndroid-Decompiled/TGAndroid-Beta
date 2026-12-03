package defpackage;

import android.animation.ValueAnimator;
import android.content.DialogInterface;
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
public final class m0 implements md, kw7, k8, xz2, ac9, bv7, cv7, ua6, a4a, p32, hr5, zhc, oj {
    public final byte a;
    public final Object b;

    public m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((ky) obj, (byte) 8));
                duration.start();
                return;
            default:
                af0 af0Var = (af0) obj;
                if (z && !z2) {
                    af0Var.a();
                    return;
                }
                return;
        }
    }

    @Override
    public final void H(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void K() {
        wm wmVar = (wm) this.b;
        wmVar.b();
        wmVar.e();
    }

    @Override
    public final void a(int i, ArrayList arrayList) {
        ol.e3(new w30((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override
    public final void b(int i) {
        ee eeVar = (ee) this.b;
        if (i == 0) {
            eeVar.run();
        }
    }

    @Override
    public final void c(boolean z) {
        m mVar = (m) this.b;
        ex exVar = mVar.M.L;
        if (exVar != null) {
            mVar.h = true;
            exVar.a(true);
        }
    }

    @Override
    public final void e(ev7 ev7Var, int i) {
        zi ziVar = (zi) this.b;
        try {
            if (i == 0) {
                ziVar.setText(of6.M0(2131751391, null));
            } else {
                ziVar.setText(of6.M0(2131745255, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void g(float f) {
        nu nuVar = (nu) this.b;
        s87 s87Var = nuVar.N;
        if (s87Var == null) {
            return;
        }
        s87Var.b0 = f;
        MediaController.y().j0(nuVar.N, f);
    }

    @Override
    public final void h(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        m8 m8Var;
        r7 r7Var = (r7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
            r7Var.d.d(true);
        }
    }

    @Override
    public final void k(long j) {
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
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                j11 g = pdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new pc((byte) 0), new p(s0Var, g, pdVar, (byte) 2));
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 9:
            case 15:
            default:
                ((uz) obj).run();
                return;
            case 6:
                cc ccVar = (cc) obj;
                ccVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ccVar.getMessagesController().o1(ccVar.S);
                updatestarrefprogram.commission_permille = 0;
                pd pdVar2 = new pd(3, null, ccVar.getParentActivity());
                pdVar2.q(150L);
                ccVar.getConnectionsManager().sendRequest(updatestarrefprogram, new qb(ccVar, pdVar2, (byte) 0));
                return;
            case 7:
                ((pb) obj).run();
                return;
            case 8:
                pd pdVar3 = (pd) obj;
                DialogInterface.OnCancelListener onCancelListener = pdVar3.K;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(pdVar3);
                }
                pdVar3.dismiss();
                return;
            case 10:
                ((vt) obj).run();
                return;
            case 11:
                ((af) obj).run();
                return;
            case 12:
                ((bf) obj).run();
                return;
            case 13:
                ((fg3) obj).run();
                return;
            case 14:
                ((s72) obj).run();
                pdVar.dismiss();
                return;
            case 16:
                ((hg2) obj).run();
                return;
            case 17:
                ((qd7) obj).run();
                return;
        }
    }

    @Override
    public final defpackage.d9d p0(android.view.View r22, defpackage.d9d r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.p0(android.view.View, d9d):d9d");
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final boolean r(float f) {
        return false;
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        int i3;
        w70 w70Var = (w70) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        w70Var.N(i4, i3);
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void u() {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void m(int i, Drawable drawable) {
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}

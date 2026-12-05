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
public final class m0 implements nd, ux7, l8, xz2, id9, mw7, nw7, gb6, j5a, p32, qr5, pjc, pj {
    public final byte a;
    public final Object b;

    public m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final defpackage.tad A0(android.view.View r22, defpackage.tad r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.A0(android.view.View, tad):tad");
    }

    @Override
    public final void E() {
        xm xmVar = (xm) this.b;
        xmVar.b();
        xmVar.e();
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(int i, ArrayList arrayList) {
        pl.f3(new x30((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override
    public final void b(int i) {
        fe feVar = (fe) this.b;
        if (i == 0) {
            feVar.run();
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((ly) obj, (byte) 8));
                duration.start();
                return;
            default:
                bf0 bf0Var = (bf0) obj;
                if (z && !z2) {
                    bf0Var.a();
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(boolean z) {
        m mVar = (m) this.b;
        fx fxVar = mVar.M.L;
        if (fxVar != null) {
            mVar.h = true;
            fxVar.a(true);
        }
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void g(float f) {
        ou ouVar = (ou) this.b;
        e97 e97Var = ouVar.N;
        if (e97Var == null) {
            return;
        }
        e97Var.b0 = f;
        MediaController.z().k0(ouVar.N, f);
    }

    @Override
    public final void i(pw7 pw7Var, int i) {
        aj ajVar = (aj) this.b;
        try {
            if (i == 0) {
                ajVar.setText(ag6.M0(2131751391, null));
            } else {
                ajVar.setText(ag6.M0(2131745212, null));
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
                ((j9) obj).a(j, true);
                return;
            default:
                ((l9) obj).b(j);
                return;
        }
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        n8 n8Var;
        s7 s7Var = (s7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = s7Var.d) != null && n8Var.isShowing()) {
            s7Var.d.d(true);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                k11 g = qdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new qc((byte) 0), new p(s0Var, g, qdVar, (byte) 2));
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 9:
            case 15:
            default:
                ((vz) obj).run();
                return;
            case 6:
                cc ccVar = (cc) obj;
                ccVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ccVar.getMessagesController().o1(ccVar.S);
                updatestarrefprogram.commission_permille = 0;
                qd qdVar2 = new qd(3, null, ccVar.getParentActivity());
                qdVar2.q(150L);
                ccVar.getConnectionsManager().sendRequest(updatestarrefprogram, new qb(ccVar, qdVar2, (byte) 0));
                return;
            case 7:
                ((pb) obj).run();
                return;
            case 8:
                qd qdVar3 = (qd) obj;
                DialogInterface.OnCancelListener onCancelListener = qdVar3.K;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(qdVar3);
                }
                qdVar3.dismiss();
                return;
            case 10:
                ((wt) obj).run();
                return;
            case 11:
                ((bf) obj).run();
                return;
            case 12:
                ((cf) obj).run();
                return;
            case 13:
                ((fg3) obj).run();
                return;
            case 14:
                ((s72) obj).run();
                qdVar.dismiss();
                return;
            case 16:
                ((hg2) obj).run();
                return;
            case 17:
                ((ed7) obj).run();
                return;
        }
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
    public final void y(int i, int i2, boolean z) {
        int i3;
        x70 x70Var = (x70) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        x70Var.x(i4, i3);
    }

    @Override
    public final void z0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void u() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void j(int i, Drawable drawable) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}

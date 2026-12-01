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
public final class m0 implements ed, rv7, k8, ez2, fb9, iu7, ju7, ba6, h3a, c32, nq5, zgc, gj {
    public final byte a;
    public final Object b;

    public m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void F() {
        om omVar = (om) this.b;
        omVar.b();
        omVar.e();
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(int i, ArrayList arrayList) {
        gl.e3(new j30((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override
    public final void b(int i) {
        wd wdVar = (wd) this.b;
        if (i == 0) {
            wdVar.run();
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((wx) obj, (byte) 8));
                duration.start();
                return;
            default:
                ne0 ne0Var = (ne0) obj;
                if (z && !z2) {
                    ne0Var.a();
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(boolean z) {
        m mVar = (m) this.b;
        rw rwVar = mVar.M.L;
        if (rwVar != null) {
            mVar.h = true;
            rwVar.a(true);
        }
    }

    @Override
    public final void e(lu7 lu7Var, int i) {
        ri riVar = (ri) this.b;
        try {
            if (i == 0) {
                riVar.setText(ue6.M0(2131751391, null));
            } else {
                riVar.setText(ue6.M0(2131745260, null));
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
        au auVar = (au) this.b;
        z77 z77Var = auVar.N;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.z().k0(auVar.N, f);
    }

    @Override
    public final void h(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void m(long j) {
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
    public final void n(KeyEvent keyEvent) {
        m8 m8Var;
        r7 r7Var = (r7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
            r7Var.d.d(true);
        }
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final boolean q(float f) {
        return false;
    }

    @Override
    public final defpackage.b8d q0(android.view.View r22, defpackage.b8d r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.q0(android.view.View, b8d):b8d");
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                x01 g = hdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new hc((byte) 0), new p(s0Var, g, hdVar, (byte) 2));
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 9:
            case 15:
            default:
                ((hz) obj).run();
                return;
            case 6:
                bc bcVar = (bc) obj;
                bcVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = bcVar.getMessagesController().o1(bcVar.S);
                updatestarrefprogram.commission_permille = 0;
                hd hdVar2 = new hd(3, null, bcVar.getParentActivity());
                hdVar2.q(150L);
                bcVar.getConnectionsManager().sendRequest(updatestarrefprogram, new pb(bcVar, hdVar2, (byte) 0));
                return;
            case 7:
                ((ob) obj).run();
                return;
            case 8:
                hd hdVar3 = (hd) obj;
                DialogInterface.OnCancelListener onCancelListener = hdVar3.K;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(hdVar3);
                }
                hdVar3.dismiss();
                return;
            case 10:
                ((ht) obj).run();
                return;
            case 11:
                ((se) obj).run();
                return;
            case 12:
                ((te) obj).run();
                return;
            case 13:
                ((mf3) obj).run();
                return;
            case 14:
                ((f72) obj).run();
                hdVar.dismiss();
                return;
            case 16:
                ((uf2) obj).run();
                return;
            case 17:
                ((yc7) obj).run();
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        int i3;
        j70 j70Var = (j70) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        j70Var.E(i4, i3);
    }

    @Override
    public final void d() {
    }

    @Override
    public final void t() {
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void l(boolean z) {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void j(int i, Drawable drawable) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}

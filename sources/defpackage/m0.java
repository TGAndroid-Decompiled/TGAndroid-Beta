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
public final class m0 implements ud, ty7, m8, e03, ne9, lx7, mx7, pc6, h6a, u32, at5, gkc, ak {
    public final byte a;
    public final Object b;

    public m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final defpackage.kbd F0(android.view.View r22, defpackage.kbd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.F0(android.view.View, kbd):kbd");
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
                duration.addUpdateListener(new g0((uy) obj, (byte) 9));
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
        re reVar = (re) this.b;
        if (i == 0) {
            reVar.run();
        }
    }

    @Override
    public final void c(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.c(float, float, int, android.view.View):void");
    }

    @Override
    public final void d(int i, ArrayList arrayList) {
        am.g3(new d40((p1) this.b, arrayList, (byte) 5), 100L);
    }

    @Override
    public final void e(boolean z) {
        m mVar = (m) this.b;
        ox oxVar = mVar.M.L;
        if (oxVar != null) {
            mVar.h = true;
            oxVar.a(true);
        }
    }

    @Override
    public final void f(float f) {
        xu xuVar = (xu) this.b;
        ca7 ca7Var = xuVar.N;
        if (ca7Var == null) {
            return;
        }
        ca7Var.b0 = f;
        MediaController.y().g0(xuVar.N, f);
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
    public final void i(ox7 ox7Var, int i) {
        lj ljVar = (lj) this.b;
        try {
            if (i == 0) {
                ljVar.setText(jh6.M0(2131751393, null));
            } else {
                ljVar.setText(jh6.M0(2131745190, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void l(long j) {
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
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                u11 h = ceVar.h(-1, true, true);
                h.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new sc((byte) 0), new p(s0Var, h, ceVar, (byte) 2));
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
                ((f00) obj).run();
                return;
            case 6:
                ec ecVar = (ec) obj;
                ecVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ecVar.getMessagesController().o1(ecVar.S);
                updatestarrefprogram.commission_permille = 0;
                ce ceVar2 = new ce(3, null, ecVar.getParentActivity());
                ceVar2.r(150L);
                ecVar.getConnectionsManager().sendRequest(updatestarrefprogram, new sb(ecVar, ceVar2, (byte) 0));
                return;
            case 7:
                ((rb) obj).run();
                return;
            case 10:
                ((gu) obj).run();
                return;
            case 11:
                ((nf) obj).run();
                return;
            case 12:
                ((of) obj).run();
                return;
            case 13:
                ((pg3) obj).run();
                return;
            case 14:
                ((y72) obj).run();
                ceVar.dismiss();
                return;
            case 16:
                ((pg2) obj).run();
                return;
            case 17:
                ((bf7) obj).run();
                return;
        }
    }

    @Override
    public final void p0() {
        in inVar = (in) this.b;
        inVar.b();
        inVar.f();
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        int i3;
        h80 h80Var = (h80) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        h80Var.p(i4, i3);
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final boolean u(float f) {
        return false;
    }

    @Override
    public final void y0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void m(ImageReceiver imageReceiver) {
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void r(boolean z) {
    }

    @Override
    public final void y() {
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void k(int i, Drawable drawable) {
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}

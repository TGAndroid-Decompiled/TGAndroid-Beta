package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class vr1 implements Runnable {
    public final byte a;
    public final rx1 b;

    public vr1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final void run() {
        eu1 eu1Var;
        wf2 wf2Var;
        vh7 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        wf2 wf2Var2 = null;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.i6 = null;
                if (rx1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var.Na, rx1Var.getParentActivity());
                    boolean T = yg2.T(rx1Var.e);
                    df dfVar = alertDialog$Builder.a;
                    if (T && !rx1Var.e.megagroup) {
                        dfVar.X = qo6.M0(2131748727, null);
                        dfVar.V = qo6.M0(2131748726, null);
                    } else {
                        dfVar.X = qo6.M0(2131748725, null);
                        dfVar.V = qo6.M0(2131748724, null);
                    }
                    alertDialog$Builder.j(qo6.M0(2131748723, null), new bo1(rx1Var, (byte) 5));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), new bo1(rx1Var, (byte) 6));
                    rx1Var.showDialog(dfVar);
                    return;
                }
                return;
            case 1:
                rx1Var.r5();
                return;
            case 2:
                rx1Var.d5();
                return;
            case 3:
                if (!e.hasSheets(rx1Var) && (eu1Var = rx1Var.e0) != null) {
                    eu1Var.setFieldFocused(true);
                    rx1Var.e0.u1();
                    return;
                }
                return;
            case 4:
                rx1Var.Wd();
                rx1Var.W7();
                an.e0(rx1Var.E0, new co1(rx1Var, (byte) 5));
                rx1Var.N5();
                vt1 vt1Var = rx1Var.q3;
                if (vt1Var != null) {
                    vt1Var.setTranslationX(rx1Var.x7() / 2.0f);
                }
                ut1 ut1Var = rx1Var.r3;
                if (ut1Var != null) {
                    ut1Var.setTranslationX(rx1Var.x7() / 2.0f);
                }
                FrameLayout frameLayout = rx1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(rx1Var.x7() / 2.0f);
                }
                rx1Var.l5();
                rx1Var.M5();
                return;
            case 5:
                a2e n0 = a2e.n0(-rx1Var.q6, 0L);
                n0.H = rx1Var;
                rx1Var.presentFragment(n0);
                return;
            case 6:
                FrameLayout.LayoutParams e = tzg.e(-1, -2, 87);
                e.bottomMargin = rx1Var.e0.getMeasuredHeight();
                rx1Var.q1.addView(rx1Var.R1, e);
                rx1Var.R1.setTranslationY(-an.n);
                rx1Var.R1.q(0.0f, rx1Var.e0.getEmojiButton().getX() + an.M(22.0f));
                rx1Var.R1.y();
                return;
            case 7:
                int i = rx1.Yd;
                rx1Var.s5();
                return;
            case 8:
                int i2 = rx1.Yd;
                if (rx1Var.S1 == null) {
                    for (int childCount = rx1Var.E0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = rx1Var.E0.getChildAt(childCount);
                        if ((childAt instanceof wf2) && (primaryMessageObject = (wf2Var = (wf2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            wf2Var2 = wf2Var;
                        }
                    }
                    rx1Var.kc(wf2Var2);
                    return;
                }
                return;
            case 9:
                int i3 = rx1.Yd;
                rx1Var.sb();
                return;
            default:
                if (rx1Var.getParentLayout() != null) {
                    u3e.U0(rx1Var);
                    return;
                }
                return;
        }
    }
}

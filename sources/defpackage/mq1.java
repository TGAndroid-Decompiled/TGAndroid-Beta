package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class mq1 implements Runnable {
    public final byte a;
    public final yv1 b;

    public mq1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void run() {
        ts1 ts1Var;
        pd2 pd2Var;
        dc7 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        pd2 pd2Var2 = null;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.i6 = null;
                if (yv1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.Na, yv1Var.getParentActivity());
                    boolean T = qe2.T(yv1Var.e);
                    ze zeVar = alertDialog$Builder.a;
                    if (T && !yv1Var.e.megagroup) {
                        zeVar.X = fj6.M0(2131748727, null);
                        zeVar.V = fj6.M0(2131748726, null);
                    } else {
                        zeVar.X = fj6.M0(2131748725, null);
                        zeVar.V = fj6.M0(2131748724, null);
                    }
                    alertDialog$Builder.j(fj6.M0(2131748723, null), new rm1(yv1Var, (byte) 5));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), new rm1(yv1Var, (byte) 6));
                    yv1Var.showDialog(zeVar);
                    return;
                }
                return;
            case 1:
                yv1Var.r5();
                return;
            case 2:
                yv1Var.d5();
                return;
            case 3:
                if (!e.hasSheets(yv1Var) && (ts1Var = yv1Var.e0) != null) {
                    ts1Var.setFieldFocused(true);
                    yv1Var.e0.u1();
                    return;
                }
                return;
            case 4:
                yv1Var.Yd();
                yv1Var.W7();
                nm.e0(yv1Var.E0, new sm1(yv1Var, (byte) 5));
                yv1Var.N5();
                ks1 ks1Var = yv1Var.q3;
                if (ks1Var != null) {
                    ks1Var.setTranslationX(yv1Var.x7() / 2.0f);
                }
                js1 js1Var = yv1Var.r3;
                if (js1Var != null) {
                    js1Var.setTranslationX(yv1Var.x7() / 2.0f);
                }
                FrameLayout frameLayout = yv1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(yv1Var.x7() / 2.0f);
                }
                yv1Var.l5();
                yv1Var.M5();
                return;
            case 5:
                cwe n0 = cwe.n0(-yv1Var.q6, 0L);
                n0.H = yv1Var;
                yv1Var.presentFragment(n0);
                return;
            case 6:
                FrameLayout.LayoutParams e = euh.e(-1, -2, 87);
                e.bottomMargin = yv1Var.e0.getMeasuredHeight();
                yv1Var.q1.addView(yv1Var.R1, e);
                yv1Var.R1.setTranslationY(-nm.n);
                yv1Var.R1.q(0.0f, yv1Var.e0.getEmojiButton().getX() + nm.M(22.0f));
                yv1Var.R1.y();
                return;
            case 7:
                int i = yv1.Yd;
                yv1Var.s5();
                return;
            case 8:
                int i2 = yv1.Yd;
                if (yv1Var.S1 == null) {
                    for (int childCount = yv1Var.E0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = yv1Var.E0.getChildAt(childCount);
                        if ((childAt instanceof pd2) && (primaryMessageObject = (pd2Var = (pd2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            pd2Var2 = pd2Var;
                        }
                    }
                    yv1Var.mc(pd2Var2);
                    return;
                }
                return;
            case 9:
                int i3 = yv1.Yd;
                yv1Var.sb();
                return;
            default:
                if (yv1Var.getParentLayout() != null) {
                    xxe.U0(yv1Var);
                    return;
                }
                return;
        }
    }
}

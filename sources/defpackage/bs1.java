package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class bs1 implements Runnable {
    public final byte a;
    public final yx1 b;

    public bs1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void run() {
        lu1 lu1Var;
        eg2 eg2Var;
        fi7 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        eg2 eg2Var2 = null;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.h6 = null;
                if (yx1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var.Ma, yx1Var.getParentActivity());
                    boolean T = hh2.T(yx1Var.e);
                    ef efVar = alertDialog$Builder.a;
                    if (T && !yx1Var.e.megagroup) {
                        efVar.X = xo6.M0(2131748724, null);
                        efVar.V = xo6.M0(2131748723, null);
                    } else {
                        efVar.X = xo6.M0(2131748722, null);
                        efVar.V = xo6.M0(2131748721, null);
                    }
                    alertDialog$Builder.j(xo6.M0(2131748720, null), new ho1(yx1Var, (byte) 5));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), new ho1(yx1Var, (byte) 6));
                    yx1Var.showDialog(efVar);
                    return;
                }
                return;
            case 1:
                yx1Var.q5();
                return;
            case 2:
                yx1Var.c5();
                return;
            case 3:
                if (!e.hasSheets(yx1Var) && (lu1Var = yx1Var.e0) != null) {
                    lu1Var.setFieldFocused(true);
                    yx1Var.e0.u1();
                    return;
                }
                return;
            case 4:
                yx1Var.Rd();
                yx1Var.T7();
                cn.e0(yx1Var.E0, new io1(yx1Var, (byte) 5));
                yx1Var.M5();
                cu1 cu1Var = yx1Var.q3;
                if (cu1Var != null) {
                    cu1Var.setTranslationX(yx1Var.u7() / 2.0f);
                }
                bu1 bu1Var = yx1Var.r3;
                if (bu1Var != null) {
                    bu1Var.setTranslationX(yx1Var.u7() / 2.0f);
                }
                FrameLayout frameLayout = yx1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(yx1Var.u7() / 2.0f);
                }
                yx1Var.k5();
                yx1Var.L5();
                return;
            case 5:
                wic m0 = wic.m0(-yx1Var.p6, 0L);
                m0.H = yx1Var;
                yx1Var.presentFragment(m0);
                return;
            case 6:
                FrameLayout.LayoutParams e = mgf.e(-1, -2, 87);
                e.bottomMargin = yx1Var.e0.getMeasuredHeight();
                yx1Var.q1.addView(yx1Var.R1, e);
                yx1Var.R1.setTranslationY(-cn.n);
                yx1Var.R1.q(0.0f, yx1Var.e0.getEmojiButton().getX() + cn.M(22.0f));
                yx1Var.R1.y();
                return;
            case 7:
                int i = yx1.Xd;
                yx1Var.r5();
                return;
            case 8:
                int i2 = yx1.Xd;
                if (yx1Var.S1 == null) {
                    for (int childCount = yx1Var.E0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = yx1Var.E0.getChildAt(childCount);
                        if ((childAt instanceof eg2) && (primaryMessageObject = (eg2Var = (eg2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            eg2Var2 = eg2Var;
                        }
                    }
                    yx1Var.gc(eg2Var2);
                    return;
                }
                return;
            case 9:
                int i3 = yx1.Xd;
                yx1Var.ob();
                return;
            default:
                if (yx1Var.getParentLayout() != null) {
                    qkc.U0(yx1Var);
                    return;
                }
                return;
        }
    }
}

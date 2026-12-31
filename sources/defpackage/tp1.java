package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class tp1 implements Runnable {
    public final byte a;
    public final wu1 b;

    public tp1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void run() {
        xr1 xr1Var;
        hc2 hc2Var;
        z77 primaryMessageObject;
        fac facVar;
        byte b = this.a;
        hc2 hc2Var2 = null;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.i6 = null;
                if (wu1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var.Na, wu1Var.getParentActivity());
                    boolean T = gd2.T(wu1Var.e);
                    bf bfVar = alertDialog$Builder.a;
                    if (T && !wu1Var.e.megagroup) {
                        bfVar.X = rf6.M0(2131748727, null);
                        bfVar.V = rf6.M0(2131748726, null);
                    } else {
                        bfVar.X = rf6.M0(2131748725, null);
                        bfVar.V = rf6.M0(2131748724, null);
                    }
                    alertDialog$Builder.j(rf6.M0(2131748723, null), new xl1(wu1Var, (byte) 6));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), new xl1(wu1Var, (byte) 7));
                    wu1Var.showDialog(bfVar);
                    return;
                }
                return;
            case 1:
                wu1Var.r5();
                return;
            case 2:
                wu1Var.d5();
                return;
            case 3:
                if (!e.hasSheets(wu1Var) && (xr1Var = wu1Var.e0) != null) {
                    xr1Var.setFieldFocused(true);
                    wu1Var.e0.v1();
                    return;
                }
                return;
            case 4:
                wu1Var.Yd();
                wu1Var.W7();
                pm.e0(wu1Var.E0, new zl1(wu1Var, (byte) 5));
                wu1Var.N5();
                pr1 pr1Var = wu1Var.q3;
                if (pr1Var != null) {
                    pr1Var.setTranslationX(wu1Var.x7() / 2.0f);
                }
                or1 or1Var = wu1Var.r3;
                if (or1Var != null) {
                    or1Var.setTranslationX(wu1Var.x7() / 2.0f);
                }
                FrameLayout frameLayout = wu1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(wu1Var.x7() / 2.0f);
                }
                wu1Var.l5();
                wu1Var.M5();
                return;
            case 5:
                y4f m0 = y4f.m0(-wu1Var.q6, 0L);
                m0.H = wu1Var;
                wu1Var.presentFragment(m0);
                return;
            case 6:
                FrameLayout.LayoutParams e = g2i.e(-1, -2, 87);
                e.bottomMargin = wu1Var.e0.getMeasuredHeight();
                wu1Var.q1.addView(wu1Var.R1, e);
                wu1Var.R1.setTranslationY(-pm.n);
                wu1Var.R1.q(0.0f, wu1Var.e0.getEmojiButton().getX() + pm.M(22.0f));
                wu1Var.R1.y();
                return;
            case 7:
                int i = wu1.Yd;
                wu1Var.s5();
                return;
            case 8:
                int i2 = wu1.Yd;
                if (wu1Var.S1 == null) {
                    for (int childCount = wu1Var.E0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = wu1Var.E0.getChildAt(childCount);
                        if ((childAt instanceof hc2) && (primaryMessageObject = (hc2Var = (hc2) childAt).getPrimaryMessageObject()) != null && (facVar = primaryMessageObject.k) != null && facVar.via_business_bot_id != 0) {
                            hc2Var2 = hc2Var;
                        }
                    }
                    wu1Var.mc(hc2Var2);
                    return;
                }
                return;
            case 9:
                int i3 = wu1.Yd;
                wu1Var.sb();
                return;
            default:
                if (wu1Var.getParentLayout() != null) {
                    l6f.U0(wu1Var);
                    return;
                }
                return;
        }
    }
}

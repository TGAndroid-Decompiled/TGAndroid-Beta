package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class eq1 implements Runnable {
    public final byte a;
    public final zv1 b;

    public eq1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void run() {
        ps1 ps1Var;
        yd2 yd2Var;
        fc7 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        yd2 yd2Var2 = null;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.e6 = null;
                if (zv1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ia, zv1Var.getParentActivity());
                    boolean T = bf2.T(zv1Var.e);
                    de deVar = alertDialog$Builder.a;
                    if (T && !zv1Var.e.megagroup) {
                        deVar.U = wi6.M0(2131748757, null);
                        deVar.S = wi6.M0(2131748756, null);
                    } else {
                        deVar.U = wi6.M0(2131748755, null);
                        deVar.S = wi6.M0(2131748754, null);
                    }
                    alertDialog$Builder.j(wi6.M0(2131748753, null), new km1(zv1Var, (byte) 5));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), new km1(zv1Var, (byte) 6));
                    zv1Var.showDialog(deVar);
                    return;
                }
                return;
            case 1:
                zv1Var.j5();
                return;
            case 2:
                zv1Var.V4();
                return;
            case 3:
                if (!e.hasSheets(zv1Var) && (ps1Var = zv1Var.b0) != null) {
                    ps1Var.setFieldFocused(true);
                    zv1Var.b0.o1();
                    return;
                }
                return;
            case 4:
                zv1Var.Id();
                zv1Var.L7();
                bm.e0(zv1Var.B0, new lm1(zv1Var, (byte) 5));
                zv1Var.F5();
                gs1 gs1Var = zv1Var.n3;
                if (gs1Var != null) {
                    gs1Var.setTranslationX(zv1Var.m7() / 2.0f);
                }
                fs1 fs1Var = zv1Var.o3;
                if (fs1Var != null) {
                    fs1Var.setTranslationX(zv1Var.m7() / 2.0f);
                }
                FrameLayout frameLayout = zv1Var.g1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(zv1Var.m7() / 2.0f);
                }
                zv1Var.d5();
                zv1Var.E5();
                return;
            case 5:
                yac f0 = yac.f0(-zv1Var.m6, 0L);
                f0.E = zv1Var;
                zv1Var.presentFragment(f0);
                return;
            case 6:
                FrameLayout.LayoutParams e = n6f.e(-1, -2, 87);
                e.bottomMargin = zv1Var.b0.getMeasuredHeight();
                zv1Var.n1.addView(zv1Var.O1, e);
                zv1Var.O1.setTranslationY(-bm.n);
                zv1Var.O1.p(0.0f, zv1Var.b0.getEmojiButton().getX() + bm.M(22.0f));
                zv1Var.O1.x();
                return;
            case 7:
                int i = zv1.Sd;
                zv1Var.k5();
                return;
            case 8:
                int i2 = zv1.Sd;
                if (zv1Var.P1 == null) {
                    for (int childCount = zv1Var.B0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = zv1Var.B0.getChildAt(childCount);
                        if ((childAt instanceof yd2) && (primaryMessageObject = (yd2Var = (yd2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            yd2Var2 = yd2Var;
                        }
                    }
                    zv1Var.Xb(yd2Var2);
                    return;
                }
                return;
            case 9:
                int i3 = zv1.Sd;
                zv1Var.gb();
                return;
            default:
                if (zv1Var.getParentLayout() != null) {
                    scc.N0(zv1Var);
                    return;
                }
                return;
        }
    }
}

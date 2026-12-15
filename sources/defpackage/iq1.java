package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class iq1 implements Runnable {
    public final byte a;
    public final gw1 b;

    public iq1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void run() {
        ws1 ws1Var;
        yd2 yd2Var;
        ab7 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.j5();
                return;
            case 1:
                gw1Var.V4();
                return;
            case 2:
                if (!e.hasSheets(gw1Var) && (ws1Var = gw1Var.a0) != null) {
                    ws1Var.setFieldFocused(true);
                    gw1Var.a0.n1();
                    return;
                }
                return;
            case 3:
                gw1Var.Ed();
                gw1Var.K7();
                bm.e0(gw1Var.A0, new pm1(gw1Var, (byte) 5));
                gw1Var.F5();
                ns1 ns1Var = gw1Var.m3;
                if (ns1Var != null) {
                    ns1Var.setTranslationX(gw1Var.l7() / 2.0f);
                }
                ms1 ms1Var = gw1Var.n3;
                if (ms1Var != null) {
                    ms1Var.setTranslationX(gw1Var.l7() / 2.0f);
                }
                FrameLayout frameLayout = gw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(gw1Var.l7() / 2.0f);
                }
                gw1Var.d5();
                gw1Var.E5();
                return;
            case 4:
                f8c g0 = f8c.g0(-gw1Var.l6, 0L);
                g0.E = gw1Var;
                gw1Var.presentFragment(g0);
                return;
            case 5:
                FrameLayout.LayoutParams e = h3f.e(-1, -2, 87);
                e.bottomMargin = gw1Var.a0.getMeasuredHeight();
                gw1Var.m1.addView(gw1Var.N1, e);
                gw1Var.N1.setTranslationY(-bm.n);
                gw1Var.N1.p(0.0f, gw1Var.a0.getEmojiButton().getX() + bm.M(22.0f));
                gw1Var.N1.w();
                return;
            case 6:
                int i = gw1.Pd;
                gw1Var.k5();
                return;
            case 7:
                int i2 = gw1.Pd;
                if (gw1Var.O1 == null) {
                    yd2 yd2Var2 = null;
                    for (int childCount = gw1Var.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = gw1Var.A0.getChildAt(childCount);
                        if ((childAt instanceof yd2) && (primaryMessageObject = (yd2Var = (yd2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            yd2Var2 = yd2Var;
                        }
                    }
                    gw1Var.Ub(yd2Var2);
                    return;
                }
                return;
            case 8:
                int i3 = gw1.Pd;
                gw1Var.eb();
                return;
            default:
                if (gw1Var.getParentLayout() != null) {
                    z9c.N0(gw1Var);
                    return;
                }
                return;
        }
    }
}

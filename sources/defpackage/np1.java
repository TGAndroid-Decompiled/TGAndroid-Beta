package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class np1 implements Runnable {
    public final byte a;
    public final ov1 b;

    public np1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void run() {
        as1 as1Var;
        yc2 yc2Var;
        z77 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.W4();
                return;
            case 1:
                if (!e.hasSheets(ov1Var) && (as1Var = ov1Var.a0) != null) {
                    as1Var.setFieldFocused(true);
                    ov1Var.a0.o1();
                    return;
                }
                return;
            case 2:
                ov1Var.Cd();
                ov1Var.N7();
                gl.e0(ov1Var.A0, new ul1(ov1Var, (byte) 4));
                ov1Var.G5();
                rr1 rr1Var = ov1Var.m3;
                if (rr1Var != null) {
                    rr1Var.setTranslationX(ov1Var.n7() / 2.0f);
                }
                qr1 qr1Var = ov1Var.n3;
                if (qr1Var != null) {
                    qr1Var.setTranslationX(ov1Var.n7() / 2.0f);
                }
                FrameLayout frameLayout = ov1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(ov1Var.n7() / 2.0f);
                }
                ov1Var.e5();
                ov1Var.F5();
                return;
            case 3:
                d3c f0 = d3c.f0(-ov1Var.l6, 0L);
                f0.E = ov1Var;
                ov1Var.presentFragment(f0);
                return;
            case 4:
                ov1Var.Gc(true);
                return;
            case 5:
                int i = ov1.Ed;
                ov1Var.l5();
                return;
            case 6:
                int i2 = ov1.Ed;
                if (ov1Var.O1 == null) {
                    yc2 yc2Var2 = null;
                    for (int childCount = ov1Var.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = ov1Var.A0.getChildAt(childCount);
                        if ((childAt instanceof yc2) && (primaryMessageObject = (yc2Var = (yc2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            yc2Var2 = yc2Var;
                        }
                    }
                    ov1Var.Vb(yc2Var2);
                    return;
                }
                return;
            case 7:
                int i3 = ov1.Ed;
                ov1Var.hb();
                return;
            default:
                if (ov1Var.getParentLayout() != null) {
                    y4c.M0(ov1Var);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class er1 implements Runnable {
    public final byte a;
    public final zw1 b;

    public er1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void run() {
        ot1 ot1Var;
        bf2 bf2Var;
        ug7 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.q5();
                return;
            case 1:
                zw1Var.c5();
                return;
            case 2:
                if (!e.hasSheets(zw1Var) && (ot1Var = zw1Var.d0) != null) {
                    ot1Var.setFieldFocused(true);
                    zw1Var.d0.q1();
                    return;
                }
                return;
            case 3:
                zw1Var.Ld();
                zw1Var.R7();
                cm.e0(zw1Var.D0, new kn1(zw1Var, (byte) 5));
                zw1Var.M5();
                ft1 ft1Var = zw1Var.p3;
                if (ft1Var != null) {
                    ft1Var.setTranslationX(zw1Var.s7() / 2.0f);
                }
                et1 et1Var = zw1Var.q3;
                if (et1Var != null) {
                    et1Var.setTranslationX(zw1Var.s7() / 2.0f);
                }
                FrameLayout frameLayout = zw1Var.i1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(zw1Var.s7() / 2.0f);
                }
                zw1Var.k5();
                zw1Var.L5();
                return;
            case 4:
                qgc m0 = qgc.m0(-zw1Var.o6, 0L);
                m0.H = zw1Var;
                zw1Var.presentFragment(m0);
                return;
            case 5:
                FrameLayout.LayoutParams e = zdf.e(-1, -2, 87);
                e.bottomMargin = zw1Var.d0.getMeasuredHeight();
                zw1Var.p1.addView(zw1Var.Q1, e);
                zw1Var.Q1.setTranslationY(-cm.n);
                zw1Var.Q1.q(0.0f, zw1Var.d0.getEmojiButton().getX() + cm.M(22.0f));
                zw1Var.Q1.x();
                return;
            case 6:
                int i = zw1.Td;
                zw1Var.r5();
                return;
            case 7:
                int i2 = zw1.Td;
                if (zw1Var.R1 == null) {
                    bf2 bf2Var2 = null;
                    for (int childCount = zw1Var.D0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = zw1Var.D0.getChildAt(childCount);
                        if ((childAt instanceof bf2) && (primaryMessageObject = (bf2Var = (bf2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            bf2Var2 = bf2Var;
                        }
                    }
                    zw1Var.cc(bf2Var2);
                    return;
                }
                return;
            case 8:
                int i3 = zw1.Td;
                zw1Var.lb();
                return;
            default:
                if (zw1Var.getParentLayout() != null) {
                    lic.U0(zw1Var);
                    return;
                }
                return;
        }
    }
}

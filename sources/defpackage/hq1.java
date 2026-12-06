package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hq1 implements Runnable {
    public final byte a;
    public final gw1 b;

    public hq1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void run() {
        ts1 ts1Var;
        qd2 qd2Var;
        k97 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.k5();
                return;
            case 1:
                gw1Var.W4();
                return;
            case 2:
                if (!e.hasSheets(gw1Var) && (ts1Var = gw1Var.a0) != null) {
                    ts1Var.setFieldFocused(true);
                    gw1Var.a0.n1();
                    return;
                }
                return;
            case 3:
                gw1Var.Fd();
                gw1Var.N7();
                ul.e0(gw1Var.A0, new om1(gw1Var, (byte) 5));
                gw1Var.G5();
                ks1 ks1Var = gw1Var.m3;
                if (ks1Var != null) {
                    ks1Var.setTranslationX(gw1Var.n7() / 2.0f);
                }
                js1 js1Var = gw1Var.n3;
                if (js1Var != null) {
                    js1Var.setTranslationX(gw1Var.n7() / 2.0f);
                }
                FrameLayout frameLayout = gw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(gw1Var.n7() / 2.0f);
                }
                gw1Var.e5();
                gw1Var.F5();
                return;
            case 4:
                r5c f0 = r5c.f0(-gw1Var.l6, 0L);
                f0.E = gw1Var;
                gw1Var.presentFragment(f0);
                return;
            case 5:
                FrameLayout.LayoutParams e = n0f.e(-1, -2, 87);
                e.bottomMargin = gw1Var.a0.getMeasuredHeight();
                gw1Var.m1.addView(gw1Var.N1, e);
                gw1Var.N1.setTranslationY(-ul.n);
                gw1Var.N1.p(0.0f, gw1Var.a0.getEmojiButton().getX() + ul.M(22.0f));
                gw1Var.N1.w();
                return;
            case 6:
                int i = gw1.Md;
                gw1Var.l5();
                return;
            case 7:
                int i2 = gw1.Md;
                if (gw1Var.O1 == null) {
                    qd2 qd2Var2 = null;
                    for (int childCount = gw1Var.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = gw1Var.A0.getChildAt(childCount);
                        if ((childAt instanceof qd2) && (primaryMessageObject = (qd2Var = (qd2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            qd2Var2 = qd2Var;
                        }
                    }
                    gw1Var.Wb(qd2Var2);
                    return;
                }
                return;
            case 8:
                int i3 = gw1.Md;
                gw1Var.hb();
                return;
            default:
                if (gw1Var.getParentLayout() != null) {
                    l7c.M0(gw1Var);
                    return;
                }
                return;
        }
    }
}

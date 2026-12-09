package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mq1 implements Runnable {
    public final byte a;
    public final kw1 b;

    public mq1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void run() {
        ys1 ys1Var;
        vd2 vd2Var;
        pa7 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.k5();
                return;
            case 1:
                kw1Var.W4();
                return;
            case 2:
                if (!e.hasSheets(kw1Var) && (ys1Var = kw1Var.a0) != null) {
                    ys1Var.setFieldFocused(true);
                    kw1Var.a0.n1();
                    return;
                }
                return;
            case 3:
                kw1Var.Fd();
                kw1Var.N7();
                bm.e0(kw1Var.A0, new tm1(kw1Var, (byte) 5));
                kw1Var.G5();
                ps1 ps1Var = kw1Var.m3;
                if (ps1Var != null) {
                    ps1Var.setTranslationX(kw1Var.n7() / 2.0f);
                }
                os1 os1Var = kw1Var.n3;
                if (os1Var != null) {
                    os1Var.setTranslationX(kw1Var.n7() / 2.0f);
                }
                FrameLayout frameLayout = kw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(kw1Var.n7() / 2.0f);
                }
                kw1Var.e5();
                kw1Var.F5();
                return;
            case 4:
                l6c f0 = l6c.f0(-kw1Var.l6, 0L);
                f0.E = kw1Var;
                kw1Var.presentFragment(f0);
                return;
            case 5:
                FrameLayout.LayoutParams e = k1f.e(-1, -2, 87);
                e.bottomMargin = kw1Var.a0.getMeasuredHeight();
                kw1Var.m1.addView(kw1Var.N1, e);
                kw1Var.N1.setTranslationY(-bm.n);
                kw1Var.N1.p(0.0f, kw1Var.a0.getEmojiButton().getX() + bm.M(22.0f));
                kw1Var.N1.w();
                return;
            case 6:
                int i = kw1.Md;
                kw1Var.l5();
                return;
            case 7:
                int i2 = kw1.Md;
                if (kw1Var.O1 == null) {
                    vd2 vd2Var2 = null;
                    for (int childCount = kw1Var.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = kw1Var.A0.getChildAt(childCount);
                        if ((childAt instanceof vd2) && (primaryMessageObject = (vd2Var = (vd2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            vd2Var2 = vd2Var;
                        }
                    }
                    kw1Var.Wb(vd2Var2);
                    return;
                }
                return;
            case 8:
                int i3 = kw1.Md;
                kw1Var.hb();
                return;
            default:
                if (kw1Var.getParentLayout() != null) {
                    f8c.M0(kw1Var);
                    return;
                }
                return;
        }
    }
}

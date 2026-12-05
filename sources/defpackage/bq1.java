package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bq1 implements Runnable {
    public final byte a;
    public final bw1 b;

    public bq1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void run() {
        ns1 ns1Var;
        ld2 ld2Var;
        e97 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.k5();
                return;
            case 1:
                bw1Var.W4();
                return;
            case 2:
                if (!e.hasSheets(bw1Var) && (ns1Var = bw1Var.a0) != null) {
                    ns1Var.setFieldFocused(true);
                    bw1Var.a0.n1();
                    return;
                }
                return;
            case 3:
                bw1Var.Ed();
                bw1Var.N7();
                pl.e0(bw1Var.A0, new im1(bw1Var, (byte) 5));
                bw1Var.G5();
                es1 es1Var = bw1Var.m3;
                if (es1Var != null) {
                    es1Var.setTranslationX(bw1Var.n7() / 2.0f);
                }
                ds1 ds1Var = bw1Var.n3;
                if (ds1Var != null) {
                    ds1Var.setTranslationX(bw1Var.n7() / 2.0f);
                }
                FrameLayout frameLayout = bw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(bw1Var.n7() / 2.0f);
                }
                bw1Var.e5();
                bw1Var.F5();
                return;
            case 4:
                k5c f0 = k5c.f0(-bw1Var.l6, 0L);
                f0.E = bw1Var;
                bw1Var.presentFragment(f0);
                return;
            case 5:
                FrameLayout.LayoutParams e = j0f.e(-1, -2, 87);
                e.bottomMargin = bw1Var.a0.getMeasuredHeight();
                bw1Var.m1.addView(bw1Var.N1, e);
                bw1Var.N1.setTranslationY(-pl.n);
                bw1Var.N1.p(0.0f, bw1Var.a0.getEmojiButton().getX() + pl.M(22.0f));
                bw1Var.N1.w();
                return;
            case 6:
                int i = bw1.Md;
                bw1Var.l5();
                return;
            case 7:
                int i2 = bw1.Md;
                if (bw1Var.O1 == null) {
                    ld2 ld2Var2 = null;
                    for (int childCount = bw1Var.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = bw1Var.A0.getChildAt(childCount);
                        if ((childAt instanceof ld2) && (primaryMessageObject = (ld2Var = (ld2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            ld2Var2 = ld2Var;
                        }
                    }
                    bw1Var.Wb(ld2Var2);
                    return;
                }
                return;
            case 8:
                int i3 = bw1.Md;
                bw1Var.hb();
                return;
            default:
                if (bw1Var.getParentLayout() != null) {
                    f7c.M0(bw1Var);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bq1 implements Runnable {
    public final byte a;
    public final cw1 b;

    public bq1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void run() {
        os1 os1Var;
        md2 md2Var;
        u87 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.W4();
                return;
            case 1:
                if (!e.hasSheets(cw1Var) && (os1Var = cw1Var.a0) != null) {
                    os1Var.setFieldFocused(true);
                    cw1Var.a0.n1();
                    return;
                }
                return;
            case 2:
                cw1Var.Dd();
                cw1Var.N7();
                pl.e0(cw1Var.A0, new im1(cw1Var, (byte) 6));
                cw1Var.G5();
                fs1 fs1Var = cw1Var.m3;
                if (fs1Var != null) {
                    fs1Var.setTranslationX(cw1Var.n7() / 2.0f);
                }
                es1 es1Var = cw1Var.n3;
                if (es1Var != null) {
                    es1Var.setTranslationX(cw1Var.n7() / 2.0f);
                }
                FrameLayout frameLayout = cw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(cw1Var.n7() / 2.0f);
                }
                cw1Var.e5();
                cw1Var.F5();
                return;
            case 3:
                w3c f0 = w3c.f0(-cw1Var.l6, 0L);
                f0.E = cw1Var;
                cw1Var.presentFragment(f0);
                return;
            case 4:
                cw1Var.Gc(true);
                return;
            case 5:
                int i = cw1.Hd;
                cw1Var.l5();
                return;
            case 6:
                int i2 = cw1.Hd;
                if (cw1Var.O1 == null) {
                    md2 md2Var2 = null;
                    for (int childCount = cw1Var.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = cw1Var.A0.getChildAt(childCount);
                        if ((childAt instanceof md2) && (primaryMessageObject = (md2Var = (md2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            md2Var2 = md2Var;
                        }
                    }
                    cw1Var.Vb(md2Var2);
                    return;
                }
                return;
            case 7:
                int i3 = cw1.Hd;
                cw1Var.hb();
                return;
            default:
                if (cw1Var.getParentLayout() != null) {
                    r5c.M0(cw1Var);
                    return;
                }
                return;
        }
    }
}

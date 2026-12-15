package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class rt7 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        String M0;
        String str;
        int i;
        eq6 eq6Var = (eq6) view;
        long j = gicVar.y;
        eq6Var.setDelegate(new m12((qmc) gicVar.H, j, (byte) 10));
        TLRPC.Chat M02 = lj7.s1(dlc.t0).M0(Long.valueOf(j));
        if (M02 != null && (i = M02.participants_count) > 0) {
            M0 = hi6.H(',', "Subscribers", i);
        } else {
            M0 = hi6.M0(2131752282, null);
        }
        if (M02 != null) {
            str = M02.title;
        } else {
            str = "";
        }
        eq6Var.c(M02, str, M0, z);
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (gicVar.y == gicVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        int i2;
        eq6 eq6Var = new eq6(context, 6, 2, true, yxbVar);
        for (int i3 = 0; i3 < eq6Var.getChildCount(); i3++) {
            View childAt = eq6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && hi6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (hi6.a0) {
                    i2 = bm.M(2.7f);
                } else {
                    i2 = -bm.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(cyb.c0(cyb.u0(cyb.c6, yxbVar), 1, -1));
            }
        }
        return eq6Var;
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.y == gicVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

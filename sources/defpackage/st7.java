package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class st7 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        String M0;
        String str;
        int i;
        fq6 fq6Var = (fq6) view;
        long j = iicVar.y;
        fq6Var.setDelegate(new m12((smc) iicVar.H, j, (byte) 10));
        TLRPC.Chat M02 = mj7.s1(glc.t0).M0(Long.valueOf(j));
        if (M02 != null && (i = M02.participants_count) > 0) {
            M0 = ii6.H(',', "Subscribers", i);
        } else {
            M0 = ii6.M0(2131752282, null);
        }
        if (M02 != null) {
            str = M02.title;
        } else {
            str = "";
        }
        fq6Var.c(M02, str, M0, z);
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (iicVar.y == iicVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        int i2;
        fq6 fq6Var = new fq6(context, 6, 2, true, aybVar);
        for (int i3 = 0; i3 < fq6Var.getChildCount(); i3++) {
            View childAt = fq6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && ii6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (ii6.a0) {
                    i2 = bm.M(2.7f);
                } else {
                    i2 = -bm.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(eyb.c0(eyb.u0(eyb.c6, aybVar), 1, -1));
            }
        }
        return fq6Var;
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.y == iicVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

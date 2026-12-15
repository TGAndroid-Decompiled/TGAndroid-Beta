package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class ot7 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        String M0;
        String str;
        int i;
        cq6 cq6Var = (cq6) view;
        long j = zhcVar.y;
        cq6Var.setDelegate(new m12((jmc) zhcVar.H, j, (byte) 10));
        TLRPC.Chat M02 = ij7.s1(wkc.t0).M0(Long.valueOf(j));
        if (M02 != null && (i = M02.participants_count) > 0) {
            M0 = fi6.H(',', "Subscribers", i);
        } else {
            M0 = fi6.M0(2131752282, null);
        }
        if (M02 != null) {
            str = M02.title;
        } else {
            str = "";
        }
        cq6Var.c(M02, str, M0, z);
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.y == zhcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        int i2;
        cq6 cq6Var = new cq6(context, 6, 2, true, rxbVar);
        for (int i3 = 0; i3 < cq6Var.getChildCount(); i3++) {
            View childAt = cq6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && fi6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (fi6.a0) {
                    i2 = bm.M(2.7f);
                } else {
                    i2 = -bm.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(vxb.c0(vxb.u0(vxb.c6, rxbVar), 1, -1));
            }
        }
        return cq6Var;
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.y == zhcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

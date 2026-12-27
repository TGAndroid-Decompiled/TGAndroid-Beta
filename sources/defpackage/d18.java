package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class d18 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        String M0;
        String str;
        int i;
        sw6 sw6Var = (sw6) view;
        long j = lceVar.y;
        sw6Var.setDelegate(new e32((jhe) lceVar.H, j, (byte) 11));
        TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(j));
        if (O0 != null && (i = O0.participants_count) > 0) {
            M0 = qo6.H(',', "Subscribers", i);
        } else {
            M0 = qo6.M0(2131752247, null);
        }
        if (O0 != null) {
            str = O0.title;
        } else {
            str = "";
        }
        sw6Var.c(O0, str, M0, z);
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.y == lceVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        int i2;
        sw6 sw6Var = new sw6(6, 2, krdVar, context, true);
        for (int i3 = 0; i3 < sw6Var.getChildCount(); i3++) {
            View childAt = sw6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && qo6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = an.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (qo6.a0) {
                    i2 = an.M(2.7f);
                } else {
                    i2 = -an.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(ord.d0(ord.u0(ord.c6, krdVar), 1, -1));
            }
        }
        return sw6Var;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.y == lceVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

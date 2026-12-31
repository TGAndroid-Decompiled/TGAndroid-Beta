package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class vq7 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        String M0;
        String str;
        int i;
        nn6 nn6Var = (nn6) view;
        long j = affVar.y;
        nn6Var.setDelegate(new g02((rjf) affVar.H, j, (byte) 11));
        iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(j));
        if (O0 != null && (i = O0.participants_count) > 0) {
            M0 = rf6.H(',', "Subscribers", i);
        } else {
            M0 = rf6.M0(2131752247, null);
        }
        if (O0 != null) {
            str = O0.title;
        } else {
            str = "";
        }
        nn6Var.c(O0, str, M0, z);
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        if (affVar.y == affVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        int i2;
        nn6 nn6Var = new nn6(6, 2, wueVar, context, true);
        for (int i3 = 0; i3 < nn6Var.getChildCount(); i3++) {
            View childAt = nn6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && rf6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = pm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (rf6.a0) {
                    i2 = pm.M(2.7f);
                } else {
                    i2 = -pm.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(ave.d0(ave.u0(ave.c6, wueVar), 1, -1));
            }
        }
        return nn6Var;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.y == affVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

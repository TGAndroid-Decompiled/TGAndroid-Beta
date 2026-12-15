package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class ut7 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        String M0;
        String str;
        int i;
        hq6 hq6Var = (hq6) view;
        long j = kicVar.y;
        hq6Var.setDelegate(new m12((vmc) kicVar.H, j, (byte) 10));
        TLRPC.Chat M02 = oj7.s1(ilc.t0).M0(Long.valueOf(j));
        if (M02 != null && (i = M02.participants_count) > 0) {
            M0 = ki6.H(',', "Subscribers", i);
        } else {
            M0 = ki6.M0(2131752282, null);
        }
        if (M02 != null) {
            str = M02.title;
        } else {
            str = "";
        }
        hq6Var.c(M02, str, M0, z);
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        if (kicVar.y == kicVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        int i2;
        hq6 hq6Var = new hq6(context, 6, 2, true, cybVar);
        for (int i3 = 0; i3 < hq6Var.getChildCount(); i3++) {
            View childAt = hq6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && ki6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (ki6.a0) {
                    i2 = bm.M(2.7f);
                } else {
                    i2 = -bm.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(gyb.c0(gyb.u0(gyb.c6, cybVar), 1, -1));
            }
        }
        return hq6Var;
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.y == kicVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

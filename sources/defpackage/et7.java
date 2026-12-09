package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class et7 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        String M0;
        String str;
        int i;
        jp6 jp6Var = (jp6) view;
        long j = sgcVar.y;
        jp6Var.setDelegate(new q12((zkc) sgcVar.H, j, (byte) 10));
        TLRPC.Chat M02 = xi7.s1(njc.t0).M0(Long.valueOf(j));
        if (M02 != null && (i = M02.participants_count) > 0) {
            M0 = kh6.H(',', "Subscribers", i);
        } else {
            M0 = kh6.M0(2131752281, null);
        }
        if (M02 != null) {
            str = M02.title;
        } else {
            str = "";
        }
        jp6Var.c(M02, str, M0, z);
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.y == sgcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        int i2;
        jp6 jp6Var = new jp6(context, 6, 2, true, iwbVar);
        for (int i3 = 0; i3 < jp6Var.getChildCount(); i3++) {
            View childAt = jp6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && kh6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (kh6.a0) {
                    i2 = bm.M(2.7f);
                } else {
                    i2 = -bm.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(nwb.f0(nwb.w0(nwb.i6, iwbVar), 1, -1));
            }
        }
        return jp6Var;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.y == sgcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

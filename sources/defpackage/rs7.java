package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class rs7 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        String M0;
        String str;
        int i;
        ip6 ip6Var = (ip6) view;
        long j = ggcVar.y;
        ip6Var.setDelegate(new m12((qkc) ggcVar.H, j, (byte) 10));
        TLRPC.Chat M02 = li7.s1(djc.t0).M0(Long.valueOf(j));
        if (M02 != null && (i = M02.participants_count) > 0) {
            M0 = jh6.H(',', "Subscribers", i);
        } else {
            M0 = jh6.M0(2131752282, null);
        }
        if (M02 != null) {
            str = M02.title;
        } else {
            str = "";
        }
        ip6Var.c(M02, str, M0, z);
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.y == ggcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        int i2;
        ip6 ip6Var = new ip6(context, 6, 2, true, ewbVar);
        for (int i3 = 0; i3 < ip6Var.getChildCount(); i3++) {
            View childAt = ip6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && jh6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = am.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (jh6.a0) {
                    i2 = am.M(2.7f);
                } else {
                    i2 = -am.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(jwb.f0(jwb.w0(jwb.i6, ewbVar), 1, -1));
            }
        }
        return ip6Var;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.y == ggcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

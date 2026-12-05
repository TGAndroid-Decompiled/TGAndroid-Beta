package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class rr7 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        String M0;
        String str;
        int i;
        wn6 wn6Var = (wn6) view;
        long j = rfcVar.y;
        wn6Var.setDelegate(new h12((yjc) rfcVar.H, j, (byte) 10));
        TLRPC.Chat M02 = kh7.s1(nic.t0).M0(Long.valueOf(j));
        if (M02 != null && (i = M02.participants_count) > 0) {
            M0 = ag6.H(',', "Subscribers", i);
        } else {
            M0 = ag6.M0(2131752280, null);
        }
        if (M02 != null) {
            str = M02.title;
        } else {
            str = "";
        }
        wn6Var.c(M02, str, M0, z);
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.y == rfcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        int i2;
        wn6 wn6Var = new wn6(context, 6, 2, true, hvbVar);
        for (int i3 = 0; i3 < wn6Var.getChildCount(); i3++) {
            View childAt = wn6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && ag6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = pl.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (ag6.a0) {
                    i2 = pl.M(2.7f);
                } else {
                    i2 = -pl.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(lvb.f0(lvb.v0(lvb.i6, hvbVar), 1, -1));
            }
        }
        return wn6Var;
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.y == rfcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

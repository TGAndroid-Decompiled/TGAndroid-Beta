package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class h18 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        String M0;
        String str;
        int i;
        yw6 yw6Var = (yw6) view;
        long j = htcVar.y;
        yw6Var.setDelegate(new l32((dyc) htcVar.H, j, (byte) 11));
        TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(j));
        if (N0 != null && (i = N0.participants_count) > 0) {
            M0 = xo6.H(',', "Subscribers", i);
        } else {
            M0 = xo6.M0(2131752247, null);
        }
        if (N0 != null) {
            str = N0.title;
        } else {
            str = "";
        }
        yw6Var.c(N0, str, M0, z);
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.y == htcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        int i2;
        yw6 yw6Var = new yw6(6, 2, h8cVar, context, true);
        for (int i3 = 0; i3 < yw6Var.getChildCount(); i3++) {
            View childAt = yw6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && xo6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = cn.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (xo6.a0) {
                    i2 = cn.M(2.7f);
                } else {
                    i2 = -cn.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(l8c.d0(l8c.u0(l8c.c6, h8cVar), 1, -1));
            }
        }
        return yw6Var;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.y == htcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

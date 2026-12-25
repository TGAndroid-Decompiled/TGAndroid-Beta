package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class t08 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        String M0;
        String str;
        int i;
        ww6 ww6Var = (ww6) view;
        long j = yrcVar.y;
        ww6Var.setDelegate(new j32((vwc) yrcVar.H, j, (byte) 10));
        TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(j));
        if (O0 != null && (i = O0.participants_count) > 0) {
            M0 = uo6.H(',', "Subscribers", i);
        } else {
            M0 = uo6.M0(2131752247, null);
        }
        if (O0 != null) {
            str = O0.title;
        } else {
            str = "";
        }
        ww6Var.c(O0, str, M0, z);
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.y == yrcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        int i2;
        ww6 ww6Var = new ww6(6, 2, z6cVar, context, true);
        for (int i3 = 0; i3 < ww6Var.getChildCount(); i3++) {
            View childAt = ww6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && uo6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = cn.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (uo6.a0) {
                    i2 = cn.M(2.7f);
                } else {
                    i2 = -cn.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(d7c.d0(d7c.u0(d7c.c6, z6cVar), 1, -1));
            }
        }
        return ww6Var;
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.y == yrcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

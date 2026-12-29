package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class cv7 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        String M0;
        String str;
        int i;
        fr6 fr6Var = (fr6) view;
        long j = v6fVar.y;
        fr6Var.setDelegate(new k12((nbf) v6fVar.H, j, (byte) 11));
        bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(j));
        if (O0 != null && (i = O0.participants_count) > 0) {
            M0 = fj6.H(',', "Subscribers", i);
        } else {
            M0 = fj6.M0(2131752247, null);
        }
        if (O0 != null) {
            str = O0.title;
        } else {
            str = "";
        }
        fr6Var.c(O0, str, M0, z);
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.y == v6fVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        int i2;
        fr6 fr6Var = new fr6(6, 2, uleVar, context, true);
        for (int i3 = 0; i3 < fr6Var.getChildCount(); i3++) {
            View childAt = fr6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && fj6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = nm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (fj6.a0) {
                    i2 = nm.M(2.7f);
                } else {
                    i2 = -nm.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(yle.d0(yle.u0(yle.c6, uleVar), 1, -1));
            }
        }
        return fr6Var;
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.y == v6fVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}

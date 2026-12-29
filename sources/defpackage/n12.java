package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class n12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public n12(c90 c90Var, int i, int i2, q32 q32Var, boolean z, ix0 ix0Var) {
        this.e = c90Var;
        this.c = i;
        this.d = i2;
        this.f = q32Var;
        this.b = z;
        this.g = ix0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.g;
        int i = this.d;
        int i2 = this.c;
        boolean z = this.b;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                q32 q32Var = (q32) obj2;
                ix0 ix0Var = (ix0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = so2.f(floatValue, i2, i);
                w22 w22Var = (w22) ((c90) obj3).e;
                k22 k22Var = w22Var.K1;
                a aVar = w22Var.j2;
                gva gvaVar = w22Var.k2;
                if (k22Var != q32Var && w22Var.L1 != q32Var) {
                    q32Var.setCustomActionBarBackground(i);
                    q32Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                w22Var.p3 = f;
                w22Var.o3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                w22Var.M4.a(f);
                w22Var.o1();
                r12 r12Var = w22Var.h1;
                if (r12Var != null) {
                    r12Var.invalidate();
                }
                q32Var.setCustomActionBarBackground(f);
                q32Var.setCustomActionBarColorsOverride(w22Var.e1);
                w22Var.K1.invalidate();
                w22Var.B2.invalidate();
                ix0Var.j(aVar, floatValue);
                if (gvaVar != null) {
                    int c = ix0Var.c(yle.A6);
                    gvaVar.setTitleColor(c);
                    gvaVar.e0(c, false);
                    gvaVar.d0(ix0Var.c(yle.o8), false);
                    gvaVar.i0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                t37 t37Var = ((eg9) obj3).e;
                ch9 ch9Var = (ch9) t37Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= ch9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - ch9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                ch9Var.invalidate();
                gg9 gg9Var = (gg9) t37Var.h;
                if (gg9Var != null) {
                    gg9Var.c();
                    return;
                }
                return;
        }
    }

    public n12(eg9 eg9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = eg9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

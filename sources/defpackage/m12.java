package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class m12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public m12(c90 c90Var, int i, int i2, p32 p32Var, boolean z, ix0 ix0Var) {
        this.e = c90Var;
        this.c = i;
        this.d = i2;
        this.f = p32Var;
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
                p32 p32Var = (p32) obj2;
                ix0 ix0Var = (ix0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = ro2.f(floatValue, i2, i);
                v22 v22Var = (v22) ((c90) obj3).e;
                j22 j22Var = v22Var.K1;
                a aVar = v22Var.j2;
                mta mtaVar = v22Var.k2;
                if (j22Var != p32Var && v22Var.L1 != p32Var) {
                    p32Var.setCustomActionBarBackground(i);
                    p32Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                v22Var.p3 = f;
                v22Var.o3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                v22Var.M4.a(f);
                v22Var.o1();
                q12 q12Var = v22Var.h1;
                if (q12Var != null) {
                    q12Var.invalidate();
                }
                p32Var.setCustomActionBarBackground(f);
                p32Var.setCustomActionBarColorsOverride(v22Var.e1);
                v22Var.K1.invalidate();
                v22Var.B2.invalidate();
                ix0Var.j(aVar, floatValue);
                if (mtaVar != null) {
                    int c = ix0Var.c(aje.A6);
                    mtaVar.setTitleColor(c);
                    mtaVar.e0(c, false);
                    mtaVar.d0(ix0Var.c(aje.o8), false);
                    mtaVar.i0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                m27 m27Var = ((me9) obj3).e;
                kf9 kf9Var = (kf9) m27Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= kf9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - kf9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                kf9Var.invalidate();
                oe9 oe9Var = (oe9) m27Var.h;
                if (oe9Var != null) {
                    oe9Var.c();
                    return;
                }
                return;
        }
    }

    public m12(me9 me9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = me9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class h32 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public h32(s32 s32Var, int i, int i2, n52 n52Var, boolean z, iy0 iy0Var) {
        this.e = s32Var;
        this.c = i;
        this.d = i2;
        this.f = n52Var;
        this.b = z;
        this.g = iy0Var;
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
                n52 n52Var = (n52) obj2;
                iy0 iy0Var = (iy0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = gr2.f(floatValue, i2, i);
                t42 t42Var = ((s32) obj3).e;
                h42 h42Var = t42Var.K1;
                a aVar = t42Var.j2;
                n4b n4bVar = t42Var.k2;
                if (h42Var != n52Var && t42Var.L1 != n52Var) {
                    n52Var.setCustomActionBarBackground(i);
                    n52Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                t42Var.p3 = f;
                t42Var.o3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                t42Var.M4.a(f);
                t42Var.o1();
                l32 l32Var = t42Var.h1;
                if (l32Var != null) {
                    l32Var.invalidate();
                }
                n52Var.setCustomActionBarBackground(f);
                n52Var.setCustomActionBarColorsOverride(t42Var.e1);
                t42Var.K1.invalidate();
                t42Var.B2.invalidate();
                iy0Var.b(aVar, floatValue);
                if (n4bVar != null) {
                    int a = iy0Var.a(ord.A6);
                    n4bVar.setTitleColor(a);
                    n4bVar.d0(a, false);
                    n4bVar.c0(iy0Var.a(ord.o8), false);
                    n4bVar.i0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                j97 j97Var = ((qn9) obj3).e;
                oo9 oo9Var = (oo9) j97Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= oo9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - oo9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                oo9Var.invalidate();
                sn9 sn9Var = (sn9) j97Var.h;
                if (sn9Var != null) {
                    sn9Var.f();
                    return;
                }
                return;
        }
    }

    public h32(qn9 qn9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = qn9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

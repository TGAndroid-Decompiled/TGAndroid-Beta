package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class r22 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public r22(c32 c32Var, int i, int i2, x42 x42Var, boolean z, ox0 ox0Var) {
        this.e = c32Var;
        this.c = i;
        this.d = i2;
        this.f = x42Var;
        this.b = z;
        this.g = ox0Var;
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
                x42 x42Var = (x42) obj2;
                ox0 ox0Var = (ox0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = lq2.f(floatValue, i2, i);
                d42 d42Var = ((c32) obj3).e;
                r32 r32Var = d42Var.K1;
                a aVar = d42Var.j2;
                z2b z2bVar = d42Var.k2;
                if (r32Var != x42Var && d42Var.L1 != x42Var) {
                    x42Var.setCustomActionBarBackground(i);
                    x42Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                d42Var.p3 = f;
                d42Var.o3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                d42Var.M4.a(f);
                d42Var.o1();
                v22 v22Var = d42Var.h1;
                if (v22Var != null) {
                    v22Var.invalidate();
                }
                x42Var.setCustomActionBarBackground(f);
                x42Var.setCustomActionBarColorsOverride(d42Var.e1);
                d42Var.K1.invalidate();
                d42Var.B2.invalidate();
                ox0Var.b(aVar, floatValue);
                if (z2bVar != null) {
                    int a = ox0Var.a(j6c.A6);
                    z2bVar.setTitleColor(a);
                    z2bVar.b0(a, false);
                    z2bVar.a0(ox0Var.a(j6c.o8), false);
                    z2bVar.f0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                f87 f87Var = ((cm9) obj3).e;
                bn9 bn9Var = (bn9) f87Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= bn9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - bn9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                bn9Var.invalidate();
                em9 em9Var = (em9) f87Var.h;
                if (em9Var != null) {
                    em9Var.e();
                    return;
                }
                return;
        }
    }

    public r22(cm9 cm9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = cm9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

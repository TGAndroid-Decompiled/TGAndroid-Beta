package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class p12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public p12(a22 a22Var, int i, int i2, w32 w32Var, boolean z, ax0 ax0Var) {
        this.e = a22Var;
        this.c = i;
        this.d = i2;
        this.f = w32Var;
        this.b = z;
        this.g = ax0Var;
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
                w32 w32Var = (w32) obj2;
                ax0 ax0Var = (ax0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = hp2.f(floatValue, i2, i);
                b32 b32Var = ((a22) obj3).e;
                p22 p22Var = b32Var.H1;
                a aVar = b32Var.g2;
                cva cvaVar = b32Var.h2;
                if (p22Var != w32Var && b32Var.I1 != w32Var) {
                    w32Var.setCustomActionBarBackground(i);
                    w32Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                b32Var.m3 = f;
                b32Var.l3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                b32Var.J4.a(f);
                b32Var.o1();
                t12 t12Var = b32Var.e1;
                if (t12Var != null) {
                    t12Var.invalidate();
                }
                w32Var.setCustomActionBarBackground(f);
                w32Var.setCustomActionBarColorsOverride(b32Var.b1);
                b32Var.H1.invalidate();
                b32Var.y2.invalidate();
                ax0Var.b(aVar, floatValue);
                if (cvaVar != null) {
                    int a = ax0Var.a(eyb.A6);
                    cvaVar.setTitleColor(a);
                    cvaVar.c0(a, false);
                    cvaVar.b0(ax0Var.a(eyb.o8), false);
                    cvaVar.g0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                l27 l27Var = ((ff9) obj3).e;
                eg9 eg9Var = (eg9) l27Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= eg9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - eg9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                eg9Var.invalidate();
                hf9 hf9Var = (hf9) l27Var.h;
                if (hf9Var != null) {
                    hf9Var.e();
                    return;
                }
                return;
        }
    }

    public p12(ff9 ff9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = ff9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

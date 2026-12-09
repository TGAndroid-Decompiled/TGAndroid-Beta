package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class t12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public t12(e22 e22Var, int i, int i2, a42 a42Var, boolean z, ax0 ax0Var) {
        this.e = e22Var;
        this.c = i;
        this.d = i2;
        this.f = a42Var;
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
                a42 a42Var = (a42) obj2;
                ax0 ax0Var = (ax0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = vo2.f(floatValue, i2, i);
                f32 f32Var = ((e22) obj3).e;
                t22 t22Var = f32Var.H1;
                a aVar = f32Var.g2;
                xta xtaVar = f32Var.h2;
                if (t22Var != a42Var && f32Var.I1 != a42Var) {
                    a42Var.setCustomActionBarBackground(i);
                    a42Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                f32Var.m3 = f;
                f32Var.l3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                f32Var.J4.a(f);
                f32Var.o1();
                x12 x12Var = f32Var.e1;
                if (x12Var != null) {
                    x12Var.invalidate();
                }
                a42Var.setCustomActionBarBackground(f);
                a42Var.setCustomActionBarColorsOverride(f32Var.b1);
                f32Var.H1.invalidate();
                f32Var.y2.invalidate();
                ax0Var.b(aVar, floatValue);
                if (xtaVar != null) {
                    int a = ax0Var.a(nwb.G6);
                    xtaVar.setTitleColor(a);
                    xtaVar.d0(a, false);
                    xtaVar.c0(ax0Var.a(nwb.u8), false);
                    xtaVar.h0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                z17 z17Var = ((ie9) obj3).e;
                hf9 hf9Var = (hf9) z17Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= hf9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - hf9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                hf9Var.invalidate();
                ke9 ke9Var = (ke9) z17Var.n;
                if (ke9Var != null) {
                    ke9Var.e();
                    return;
                }
                return;
        }
    }

    public t12(ie9 ie9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = ie9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

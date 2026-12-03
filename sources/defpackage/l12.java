package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class l12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public l12(w12 w12Var, int i, int i2, s32 s32Var, boolean z, qw0 qw0Var) {
        this.e = w12Var;
        this.c = i;
        this.d = i2;
        this.f = s32Var;
        this.b = z;
        this.g = qw0Var;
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
                s32 s32Var = (s32) obj2;
                qw0 qw0Var = (qw0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = mo2.f(floatValue, i2, i);
                x22 x22Var = ((w12) obj3).e;
                l22 l22Var = x22Var.H1;
                a aVar = x22Var.g2;
                bra braVar = x22Var.h2;
                if (l22Var != s32Var && x22Var.I1 != s32Var) {
                    s32Var.setCustomActionBarBackground(i);
                    s32Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                x22Var.m3 = f;
                x22Var.l3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                x22Var.J4.a(f);
                x22Var.o1();
                p12 p12Var = x22Var.e1;
                if (p12Var != null) {
                    p12Var.invalidate();
                }
                s32Var.setCustomActionBarBackground(f);
                s32Var.setCustomActionBarColorsOverride(x22Var.b1);
                x22Var.H1.invalidate();
                x22Var.y2.invalidate();
                qw0Var.b(aVar, floatValue);
                if (braVar != null) {
                    int a = qw0Var.a(wtb.G6);
                    braVar.setTitleColor(a);
                    braVar.c0(a, false);
                    braVar.b0(qw0Var.a(wtb.u8), false);
                    braVar.g0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                e07 e07Var = ((nb9) obj3).e;
                mc9 mc9Var = (mc9) e07Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= mc9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - mc9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                mc9Var.invalidate();
                pb9 pb9Var = (pb9) e07Var.n;
                if (pb9Var != null) {
                    pb9Var.e();
                    return;
                }
                return;
        }
    }

    public l12(nb9 nb9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = nb9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

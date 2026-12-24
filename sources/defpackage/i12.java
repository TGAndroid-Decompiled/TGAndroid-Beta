package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class i12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public i12(t12 t12Var, int i, int i2, p32 p32Var, boolean z, ww0 ww0Var) {
        this.e = t12Var;
        this.c = i;
        this.d = i2;
        this.f = p32Var;
        this.b = z;
        this.g = ww0Var;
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
                ww0 ww0Var = (ww0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = fp2.f(floatValue, i2, i);
                u22 u22Var = ((t12) obj3).e;
                i22 i22Var = u22Var.H1;
                a aVar = u22Var.g2;
                dxa dxaVar = u22Var.h2;
                if (i22Var != p32Var && u22Var.I1 != p32Var) {
                    p32Var.setCustomActionBarBackground(i);
                    p32Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                u22Var.m3 = f;
                u22Var.l3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                u22Var.J4.a(f);
                u22Var.o1();
                m12 m12Var = u22Var.e1;
                if (m12Var != null) {
                    m12Var.invalidate();
                }
                p32Var.setCustomActionBarBackground(f);
                p32Var.setCustomActionBarColorsOverride(u22Var.b1);
                u22Var.H1.invalidate();
                u22Var.y2.invalidate();
                ww0Var.b(aVar, floatValue);
                if (dxaVar != null) {
                    int a = ww0Var.a(p0c.A6);
                    dxaVar.setTitleColor(a);
                    dxaVar.b0(a, false);
                    dxaVar.a0(ww0Var.a(p0c.o8), false);
                    dxaVar.f0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                q37 q37Var = ((ch9) obj3).e;
                bi9 bi9Var = (bi9) q37Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= bi9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - bi9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                bi9Var.invalidate();
                eh9 eh9Var = (eh9) q37Var.h;
                if (eh9Var != null) {
                    eh9Var.d();
                    return;
                }
                return;
        }
    }

    public i12(ch9 ch9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = ch9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

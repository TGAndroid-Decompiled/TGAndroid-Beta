package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class j02 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public j02(x80 x80Var, int i, int i2, m22 m22Var, boolean z, xw0 xw0Var) {
        this.e = x80Var;
        this.c = i;
        this.d = i2;
        this.f = m22Var;
        this.b = z;
        this.g = xw0Var;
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
                m22 m22Var = (m22) obj2;
                xw0 xw0Var = (xw0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = en2.f(floatValue, i2, i);
                s12 s12Var = (s12) ((x80) obj3).e;
                g12 g12Var = s12Var.K1;
                a aVar = s12Var.j2;
                poa poaVar = s12Var.k2;
                if (g12Var != m22Var && s12Var.L1 != m22Var) {
                    m22Var.setCustomActionBarBackground(i);
                    m22Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                s12Var.p3 = f;
                s12Var.o3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                s12Var.M4.a(f);
                s12Var.o1();
                n02 n02Var = s12Var.h1;
                if (n02Var != null) {
                    n02Var.invalidate();
                }
                m22Var.setCustomActionBarBackground(f);
                m22Var.setCustomActionBarColorsOverride(s12Var.e1);
                s12Var.K1.invalidate();
                s12Var.B2.invalidate();
                xw0Var.j(aVar, floatValue);
                if (poaVar != null) {
                    int b2 = xw0Var.b(ave.A6);
                    poaVar.setTitleColor(b2);
                    poaVar.d0(b2, false);
                    poaVar.c0(xw0Var.b(ave.o8), false);
                    poaVar.h0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                vz6 vz6Var = ((ta9) obj3).e;
                rb9 rb9Var = (rb9) vz6Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= rb9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - rb9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                rb9Var.invalidate();
                va9 va9Var = (va9) vz6Var.h;
                if (va9Var != null) {
                    va9Var.b();
                    return;
                }
                return;
        }
    }

    public j02(ta9 ta9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = ta9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

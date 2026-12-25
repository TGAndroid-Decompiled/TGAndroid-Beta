package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class m32 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public m32(x32 x32Var, int i, int i2, s52 s52Var, boolean z, my0 my0Var) {
        this.e = x32Var;
        this.c = i;
        this.d = i2;
        this.f = s52Var;
        this.b = z;
        this.g = my0Var;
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
                s52 s52Var = (s52) obj2;
                my0 my0Var = (my0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = mr2.f(floatValue, i2, i);
                y42 y42Var = ((x32) obj3).e;
                m42 m42Var = y42Var.K1;
                a aVar = y42Var.j2;
                v3b v3bVar = y42Var.k2;
                if (m42Var != s52Var && y42Var.L1 != s52Var) {
                    s52Var.setCustomActionBarBackground(i);
                    s52Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                y42Var.p3 = f;
                y42Var.o3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                y42Var.M4.a(f);
                y42Var.o1();
                q32 q32Var = y42Var.h1;
                if (q32Var != null) {
                    q32Var.invalidate();
                }
                s52Var.setCustomActionBarBackground(f);
                s52Var.setCustomActionBarColorsOverride(y42Var.e1);
                y42Var.K1.invalidate();
                y42Var.B2.invalidate();
                my0Var.b(aVar, floatValue);
                if (v3bVar != null) {
                    int a = my0Var.a(d7c.A6);
                    v3bVar.setTitleColor(a);
                    v3bVar.d0(a, false);
                    v3bVar.c0(my0Var.a(d7c.o8), false);
                    v3bVar.h0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                c97 c97Var = ((wm9) obj3).e;
                un9 un9Var = (un9) c97Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= un9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - un9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                un9Var.invalidate();
                ym9 ym9Var = (ym9) c97Var.h;
                if (ym9Var != null) {
                    ym9Var.e();
                    return;
                }
                return;
        }
    }

    public m32(wm9 wm9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = wm9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

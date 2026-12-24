package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class o32 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public o32(z32 z32Var, int i, int i2, u52 u52Var, boolean z, ny0 ny0Var) {
        this.e = z32Var;
        this.c = i;
        this.d = i2;
        this.f = u52Var;
        this.b = z;
        this.g = ny0Var;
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
                u52 u52Var = (u52) obj2;
                ny0 ny0Var = (ny0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = or2.f(floatValue, i2, i);
                a52 a52Var = ((z32) obj3).e;
                o42 o42Var = a52Var.K1;
                a aVar = a52Var.j2;
                v4b v4bVar = a52Var.k2;
                if (o42Var != u52Var && a52Var.L1 != u52Var) {
                    u52Var.setCustomActionBarBackground(i);
                    u52Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                a52Var.p3 = f;
                a52Var.o3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                a52Var.M4.a(f);
                a52Var.o1();
                s32 s32Var = a52Var.h1;
                if (s32Var != null) {
                    s32Var.invalidate();
                }
                u52Var.setCustomActionBarBackground(f);
                u52Var.setCustomActionBarColorsOverride(a52Var.e1);
                a52Var.K1.invalidate();
                a52Var.B2.invalidate();
                ny0Var.b(aVar, floatValue);
                if (v4bVar != null) {
                    int a = ny0Var.a(l8c.A6);
                    v4bVar.setTitleColor(a);
                    v4bVar.c0(a, false);
                    v4bVar.b0(ny0Var.a(l8c.o8), false);
                    v4bVar.g0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                r97 r97Var = ((wn9) obj3).e;
                uo9 uo9Var = (uo9) r97Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= uo9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - uo9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                uo9Var.invalidate();
                yn9 yn9Var = (yn9) r97Var.h;
                if (yn9Var != null) {
                    yn9Var.e();
                    return;
                }
                return;
        }
    }

    public o32(wn9 wn9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = wn9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

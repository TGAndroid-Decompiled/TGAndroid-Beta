package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class k12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public k12(v12 v12Var, int i, int i2, r32 r32Var, boolean z, pw0 pw0Var) {
        this.e = v12Var;
        this.c = i;
        this.d = i2;
        this.f = r32Var;
        this.b = z;
        this.g = pw0Var;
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
                r32 r32Var = (r32) obj2;
                pw0 pw0Var = (pw0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = lo2.f(floatValue, i2, i);
                w22 w22Var = ((v12) obj3).e;
                k22 k22Var = w22Var.H1;
                a aVar = w22Var.g2;
                ara araVar = w22Var.h2;
                if (k22Var != r32Var && w22Var.I1 != r32Var) {
                    r32Var.setCustomActionBarBackground(i);
                    r32Var.setCustomActionBarColorsOverride(z);
                    valueAnimator.cancel();
                    return;
                }
                w22Var.m3 = f;
                w22Var.l3 = true;
                if (aVar != null) {
                    aVar.updateColors();
                    aVar.invalidate();
                }
                w22Var.J4.a(f);
                w22Var.o1();
                o12 o12Var = w22Var.e1;
                if (o12Var != null) {
                    o12Var.invalidate();
                }
                r32Var.setCustomActionBarBackground(f);
                r32Var.setCustomActionBarColorsOverride(w22Var.b1);
                w22Var.H1.invalidate();
                w22Var.y2.invalidate();
                pw0Var.b(aVar, floatValue);
                if (araVar != null) {
                    int a = pw0Var.a(wtb.G6);
                    araVar.setTitleColor(a);
                    araVar.d0(a, false);
                    araVar.c0(pw0Var.a(wtb.u8), false);
                    araVar.h0();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                d07 d07Var = ((mb9) obj3).e;
                lc9 lc9Var = (lc9) d07Var.e;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    View view = (View) arrayList.get(i3);
                    float y = view.getY();
                    if (view.getY() + view.getMeasuredHeight() >= 0.0f && y <= lc9Var.getMeasuredHeight()) {
                        if (z) {
                            view.setTranslationY((-i2) * floatValue2);
                        } else {
                            view.setTranslationY(i2 * floatValue2);
                        }
                    }
                }
                int paddingBottom = i - lc9Var.getPaddingBottom();
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    View view2 = (View) arrayList2.get(i4);
                    if (z) {
                        view2.setTranslationY(((1.0f - floatValue2) * i2) + paddingBottom);
                    } else {
                        view2.setTranslationY((1.0f - floatValue2) * (-i2));
                    }
                }
                lc9Var.invalidate();
                ob9 ob9Var = (ob9) d07Var.n;
                if (ob9Var != null) {
                    ob9Var.e();
                    return;
                }
                return;
        }
    }

    public k12(mb9 mb9Var, ArrayList arrayList, boolean z, int i, int i2, ArrayList arrayList2) {
        this.e = mb9Var;
        this.f = arrayList;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.g = arrayList2;
    }
}

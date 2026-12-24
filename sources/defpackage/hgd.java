package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class hgd implements View.OnApplyWindowInsetsListener {
    public final yfd a;
    public bhd b;

    public hgd(FrameLayout frameLayout, yfd yfdVar) {
        bhd bhdVar;
        rgd ngdVar;
        this.a = yfdVar;
        WeakHashMap weakHashMap = cvc.a;
        bhd a = vuc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                ngdVar = new qgd(a);
            } else if (i >= 30) {
                ngdVar = new pgd(a);
            } else if (i >= 29) {
                ngdVar = new ogd(a);
            } else {
                ngdVar = new ngd(a);
            }
            bhdVar = ngdVar.b();
        } else {
            bhdVar = null;
        }
        this.b = bhdVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = bhd.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        bhd h = bhd.h(view, windowInsets);
        ygd ygdVar = h.a;
        bhd bhdVar = this.b;
        if (bhdVar == null) {
            WeakHashMap weakHashMap = cvc.a;
            bhdVar = vuc.a(view);
            this.b = bhdVar;
        }
        if (bhdVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            yfd i = igd.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                bhd bhdVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    hx5 f = ygdVar.f(i2);
                    hx5 f2 = bhdVar2.a.f(i2);
                    int i3 = f.a;
                    int i4 = f.d;
                    int i5 = f.c;
                    int i6 = f.b;
                    int i7 = f2.a;
                    int i8 = f2.d;
                    int i9 = f2.c;
                    int i10 = f2.b;
                    if (i3 <= i7 && i6 <= i10 && i5 <= i9 && i4 <= i8) {
                        iArr = iArr2;
                        z = false;
                    } else {
                        iArr = iArr2;
                        z = true;
                    }
                    if (i3 >= i7 && i6 >= i10 && i5 >= i9 && i4 >= i8) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z != z2) {
                        if (z) {
                            iArr[0] = iArr[0] | i2;
                        } else {
                            iArr3[0] = iArr3[0] | i2;
                        }
                    }
                    i2 <<= 1;
                    iArr2 = iArr;
                }
                int i11 = iArr2[0];
                int i12 = iArr3[0];
                int i13 = i11 | i12;
                if (i13 == 0) {
                    this.b = h;
                    if (view.getTag(2131296689) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    bhd bhdVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = igd.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = igd.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = igd.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = igd.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    mgd mgdVar = new mgd(i13, interpolator, j);
                    mgdVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(mgdVar.a.a());
                    hx5 f3 = ygdVar.f(i13);
                    hx5 f4 = bhdVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    awb awbVar = new awb(hx5.b(min, min2, min3, Math.min(i18, i19)), hx5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), false, (byte) 5);
                    igd.f(view, mgdVar, h, false);
                    duration.addUpdateListener(new ggd(mgdVar, h, bhdVar3, i13, view));
                    duration.addListener(new sa8((Object) mgdVar, view, (byte) 27));
                    ne1 ne1Var = new ne1(view, mgdVar, awbVar, duration, (byte) 1);
                    if (view != null) {
                        s38 s38Var = new s38(view, ne1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(s38Var);
                        view.addOnAttachStateChangeListener(s38Var);
                    } else {
                        hed.f("view == null");
                    }
                    this.b = h;
                    if (view.getTag(2131296689) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            }
        }
        return windowInsets;
    }
}

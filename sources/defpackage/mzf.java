package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class mzf implements View.OnApplyWindowInsetsListener {
    public final ezf a;
    public g0g b;

    public mzf(FrameLayout frameLayout, ezf ezfVar) {
        g0g g0gVar;
        wzf szfVar;
        this.a = ezfVar;
        WeakHashMap weakHashMap = fef.a;
        g0g a = ydf.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                szfVar = new vzf(a);
            } else if (i >= 30) {
                szfVar = new uzf(a);
            } else if (i >= 29) {
                szfVar = new tzf(a);
            } else {
                szfVar = new szf(a);
            }
            g0gVar = szfVar.b();
        } else {
            g0gVar = null;
        }
        this.b = g0gVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = g0g.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        g0g h = g0g.h(view, windowInsets);
        d0g d0gVar = h.a;
        g0g g0gVar = this.b;
        if (g0gVar == null) {
            WeakHashMap weakHashMap = fef.a;
            g0gVar = ydf.a(view);
            this.b = g0gVar;
        }
        if (g0gVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            ezf i = nzf.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                g0g g0gVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    dx5 f = d0gVar.f(i2);
                    dx5 f2 = g0gVar2.a.f(i2);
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
                    g0g g0gVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = nzf.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = nzf.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = nzf.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = nzf.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    rzf rzfVar = new rzf(i13, interpolator, j);
                    rzfVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(rzfVar.a.a());
                    dx5 f3 = d0gVar.f(i13);
                    dx5 f4 = g0gVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    ck9 ck9Var = new ck9(dx5.b(min, min2, min3, Math.min(i18, i19)), dx5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), false, (byte) 15);
                    nzf.f(view, rzfVar, h, false);
                    duration.addUpdateListener(new lzf(rzfVar, h, g0gVar3, i13, view));
                    duration.addListener(new e98((Object) rzfVar, view, (byte) 28));
                    te1 te1Var = new te1(view, rzfVar, ck9Var, duration, (byte) 1);
                    if (view != null) {
                        k28 k28Var = new k28(view, te1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(k28Var);
                        view.addOnAttachStateChangeListener(k28Var);
                    } else {
                        i1g.h("view == null");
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

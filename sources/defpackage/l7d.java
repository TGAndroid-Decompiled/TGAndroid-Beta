package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class l7d implements View.OnApplyWindowInsetsListener {
    public final d7d a;
    public f8d b;

    public l7d(FrameLayout frameLayout, d7d d7dVar) {
        f8d f8dVar;
        v7d r7dVar;
        this.a = d7dVar;
        WeakHashMap weakHashMap = pmc.a;
        f8d a = imc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                r7dVar = new u7d(a);
            } else if (i >= 30) {
                r7dVar = new t7d(a);
            } else if (i >= 29) {
                r7dVar = new s7d(a);
            } else {
                r7dVar = new r7d(a);
            }
            f8dVar = r7dVar.b();
        } else {
            f8dVar = null;
        }
        this.b = f8dVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = f8d.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        f8d h = f8d.h(view, windowInsets);
        c8d c8dVar = h.a;
        f8d f8dVar = this.b;
        if (f8dVar == null) {
            WeakHashMap weakHashMap = pmc.a;
            f8dVar = imc.a(view);
            this.b = f8dVar;
        }
        if (f8dVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            d7d i = m7d.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                f8d f8dVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    kt5 f = c8dVar.f(i2);
                    kt5 f2 = f8dVar2.a.f(i2);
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
                    f8d f8dVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = m7d.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = m7d.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = m7d.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = m7d.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    q7d q7dVar = new q7d(i13, interpolator, j);
                    q7dVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(q7dVar.a.a());
                    kt5 f3 = c8dVar.f(i13);
                    kt5 f4 = f8dVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    xhb xhbVar = new xhb(kt5.b(min, min2, min3, Math.min(i18, i19)), kt5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), false, (byte) 7);
                    m7d.f(view, q7dVar, h, false);
                    duration.addUpdateListener(new k7d(q7dVar, h, f8dVar3, i13, view));
                    duration.addListener(new ki8((Object) q7dVar, view, (byte) 25));
                    rd1 rd1Var = new rd1(view, q7dVar, xhbVar, duration, (byte) 1);
                    if (view != null) {
                        yx7 yx7Var = new yx7(view, rd1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(yx7Var);
                        view.addOnAttachStateChangeListener(yx7Var);
                    } else {
                        u5d.j("view == null");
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

package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class tcd implements View.OnApplyWindowInsetsListener {
    public final lcd a;
    public ndd b;

    public tcd(FrameLayout frameLayout, lcd lcdVar) {
        ndd nddVar;
        ddd zcdVar;
        this.a = lcdVar;
        WeakHashMap weakHashMap = rrc.a;
        ndd a = krc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                zcdVar = new cdd(a);
            } else if (i >= 30) {
                zcdVar = new bdd(a);
            } else if (i >= 29) {
                zcdVar = new add(a);
            } else {
                zcdVar = new zcd(a);
            }
            nddVar = zcdVar.b();
        } else {
            nddVar = null;
        }
        this.b = nddVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = ndd.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        ndd h = ndd.h(view, windowInsets);
        kdd kddVar = h.a;
        ndd nddVar = this.b;
        if (nddVar == null) {
            WeakHashMap weakHashMap = rrc.a;
            nddVar = krc.a(view);
            this.b = nddVar;
        }
        if (nddVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            lcd i = ucd.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                ndd nddVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    uw5 f = kddVar.f(i2);
                    uw5 f2 = nddVar2.a.f(i2);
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
                    ndd nddVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = ucd.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = ucd.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = ucd.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = ucd.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    ycd ycdVar = new ycd(i13, interpolator, j);
                    ycdVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(ycdVar.a.a());
                    uw5 f3 = kddVar.f(i13);
                    uw5 f4 = nddVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    eza ezaVar = new eza(uw5.b(min, min2, min3, Math.min(i18, i19)), uw5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 8);
                    ucd.f(view, ycdVar, h, false);
                    duration.addUpdateListener(new scd(ycdVar, h, nddVar3, i13, view));
                    duration.addListener(new z88((Object) ycdVar, view, (byte) 27));
                    re1 re1Var = new re1(view, ycdVar, ezaVar, duration, (byte) 1);
                    if (view != null) {
                        c28 c28Var = new c28(view, re1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(c28Var);
                        view.addOnAttachStateChangeListener(c28Var);
                    } else {
                        xad.f("view == null");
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

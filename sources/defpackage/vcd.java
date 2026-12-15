package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class vcd implements View.OnApplyWindowInsetsListener {
    public final ncd a;
    public pdd b;

    public vcd(FrameLayout frameLayout, ncd ncdVar) {
        pdd pddVar;
        fdd bddVar;
        this.a = ncdVar;
        WeakHashMap weakHashMap = trc.a;
        pdd a = mrc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                bddVar = new edd(a);
            } else if (i >= 30) {
                bddVar = new ddd(a);
            } else if (i >= 29) {
                bddVar = new cdd(a);
            } else {
                bddVar = new bdd(a);
            }
            pddVar = bddVar.b();
        } else {
            pddVar = null;
        }
        this.b = pddVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = pdd.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        pdd h = pdd.h(view, windowInsets);
        mdd mddVar = h.a;
        pdd pddVar = this.b;
        if (pddVar == null) {
            WeakHashMap weakHashMap = trc.a;
            pddVar = mrc.a(view);
            this.b = pddVar;
        }
        if (pddVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            ncd i = wcd.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                pdd pddVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    vw5 f = mddVar.f(i2);
                    vw5 f2 = pddVar2.a.f(i2);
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
                    pdd pddVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = wcd.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = wcd.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = wcd.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = wcd.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    add addVar = new add(i13, interpolator, j);
                    addVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(addVar.a.a());
                    vw5 f3 = mddVar.f(i13);
                    vw5 f4 = pddVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    fza fzaVar = new fza(vw5.b(min, min2, min3, Math.min(i18, i19)), vw5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 8);
                    wcd.f(view, addVar, h, false);
                    duration.addUpdateListener(new ucd(addVar, h, pddVar3, i13, view));
                    duration.addListener(new a98((Object) addVar, view, (byte) 27));
                    re1 re1Var = new re1(view, addVar, fzaVar, duration, (byte) 1);
                    if (view != null) {
                        d28 d28Var = new d28(view, re1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(d28Var);
                        view.addOnAttachStateChangeListener(d28Var);
                    } else {
                        zad.f("view == null");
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

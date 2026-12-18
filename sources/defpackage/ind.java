package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class ind implements View.OnApplyWindowInsetsListener {
    public final and a;
    public cod b;

    public ind(FrameLayout frameLayout, and andVar) {
        cod codVar;
        snd ondVar;
        this.a = andVar;
        WeakHashMap weakHashMap = c2d.a;
        cod a = v1d.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                ondVar = new rnd(a);
            } else if (i >= 30) {
                ondVar = new qnd(a);
            } else if (i >= 29) {
                ondVar = new pnd(a);
            } else {
                ondVar = new ond(a);
            }
            codVar = ondVar.b();
        } else {
            codVar = null;
        }
        this.b = codVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = cod.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        cod h = cod.h(view, windowInsets);
        znd zndVar = h.a;
        cod codVar = this.b;
        if (codVar == null) {
            WeakHashMap weakHashMap = c2d.a;
            codVar = v1d.a(view);
            this.b = codVar;
        }
        if (codVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            and i = jnd.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                cod codVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    u16 f = zndVar.f(i2);
                    u16 f2 = codVar2.a.f(i2);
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
                    cod codVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = jnd.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = jnd.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = jnd.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = jnd.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    nnd nndVar = new nnd(i13, interpolator, j);
                    nndVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(nndVar.a.a());
                    u16 f3 = zndVar.f(i13);
                    u16 f4 = codVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    hsa hsaVar = new hsa(u16.b(min, min2, min3, Math.min(i18, i19)), u16.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 10);
                    jnd.f(view, nndVar, h, false);
                    duration.addUpdateListener(new hnd(nndVar, h, codVar3, i13, view));
                    duration.addListener(new sf8((Object) nndVar, view, (byte) 27));
                    if1 if1Var = new if1(view, nndVar, hsaVar, duration, (byte) 1);
                    if (view != null) {
                        r88 r88Var = new r88(view, if1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(r88Var);
                        view.addOnAttachStateChangeListener(r88Var);
                    } else {
                        ild.c("view == null");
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

package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class c9f implements View.OnApplyWindowInsetsListener {
    public final u8f a;
    public w9f b;

    public c9f(FrameLayout frameLayout, u8f u8fVar) {
        w9f w9fVar;
        m9f i9fVar;
        this.a = u8fVar;
        WeakHashMap weakHashMap = sne.a;
        w9f a = lne.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                i9fVar = new l9f(a);
            } else if (i >= 30) {
                i9fVar = new k9f(a);
            } else if (i >= 29) {
                i9fVar = new j9f(a);
            } else {
                i9fVar = new i9f(a);
            }
            w9fVar = i9fVar.b();
        } else {
            w9fVar = null;
        }
        this.b = w9fVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = w9f.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        w9f h = w9f.h(view, windowInsets);
        t9f t9fVar = h.a;
        w9f w9fVar = this.b;
        if (w9fVar == null) {
            WeakHashMap weakHashMap = sne.a;
            w9fVar = lne.a(view);
            this.b = w9fVar;
        }
        if (w9fVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            u8f i = d9f.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                w9f w9fVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    t26 f = t9fVar.f(i2);
                    t26 f2 = w9fVar2.a.f(i2);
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
                    w9f w9fVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = d9f.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = d9f.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = d9f.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = d9f.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    h9f h9fVar = new h9f(i13, interpolator, j);
                    h9fVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(h9fVar.a.a());
                    t26 f3 = t9fVar.f(i13);
                    t26 f4 = w9fVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    x5b x5bVar = new x5b(t26.b(min, min2, min3, Math.min(i18, i19)), t26.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 9);
                    d9f.f(view, h9fVar, h, false);
                    duration.addUpdateListener(new b9f(h9fVar, h, w9fVar3, i13, view));
                    duration.addListener(new ah8((Object) h9fVar, view, (byte) 27));
                    cg1 cg1Var = new cg1(view, h9fVar, x5bVar, duration, (byte) 1);
                    if (view != null) {
                        ba8 ba8Var = new ba8(view, cg1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(ba8Var);
                        view.addOnAttachStateChangeListener(ba8Var);
                    } else {
                        yaf.i("view == null");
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

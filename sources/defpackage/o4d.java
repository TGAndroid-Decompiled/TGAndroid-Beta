package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class o4d implements View.OnApplyWindowInsetsListener {
    public final g4d a;
    public i5d b;

    public o4d(FrameLayout frameLayout, g4d g4dVar) {
        i5d i5dVar;
        y4d u4dVar;
        this.a = g4dVar;
        WeakHashMap weakHashMap = zjc.a;
        i5d a = sjc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                u4dVar = new x4d(a);
            } else if (i >= 30) {
                u4dVar = new w4d(a);
            } else if (i >= 29) {
                u4dVar = new v4d(a);
            } else {
                u4dVar = new u4d(a);
            }
            i5dVar = u4dVar.b();
        } else {
            i5dVar = null;
        }
        this.b = i5dVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = i5d.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        i5d h = i5d.h(view, windowInsets);
        f5d f5dVar = h.a;
        i5d i5dVar = this.b;
        if (i5dVar == null) {
            WeakHashMap weakHashMap = zjc.a;
            i5dVar = sjc.a(view);
            this.b = i5dVar;
        }
        if (i5dVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            g4d i = p4d.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                i5d i5dVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    lr5 f = f5dVar.f(i2);
                    lr5 f2 = i5dVar2.a.f(i2);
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
                    i5d i5dVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = p4d.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = p4d.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = p4d.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = p4d.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    t4d t4dVar = new t4d(i13, interpolator, j);
                    t4dVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(t4dVar.a.a());
                    lr5 f3 = f5dVar.f(i13);
                    lr5 f4 = i5dVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    z9b z9bVar = new z9b(lr5.b(min, min2, min3, Math.min(i18, i19)), lr5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 8);
                    p4d.f(view, h, false);
                    duration.addUpdateListener(new n4d(t4dVar, h, i5dVar3, i13, view));
                    duration.addListener(new xf8((Object) t4dVar, view, (byte) 25));
                    xy1 xy1Var = new xy1(view, t4dVar, z9bVar, duration);
                    if (view != null) {
                        mv7 mv7Var = new mv7(view, xy1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(mv7Var);
                        view.addOnAttachStateChangeListener(mv7Var);
                    } else {
                        m6d.h("view == null");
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

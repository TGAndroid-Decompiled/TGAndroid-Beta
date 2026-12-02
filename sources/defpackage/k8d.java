package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class k8d implements View.OnApplyWindowInsetsListener {
    public final c8d a;
    public e9d b;

    public k8d(FrameLayout frameLayout, c8d c8dVar) {
        e9d e9dVar;
        u8d q8dVar;
        this.a = c8dVar;
        WeakHashMap weakHashMap = knc.a;
        e9d a = dnc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                q8dVar = new t8d(a);
            } else if (i >= 30) {
                q8dVar = new s8d(a);
            } else if (i >= 29) {
                q8dVar = new r8d(a);
            } else {
                q8dVar = new q8d(a);
            }
            e9dVar = q8dVar.b();
        } else {
            e9dVar = null;
        }
        this.b = e9dVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = e9d.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        e9d h = e9d.h(view, windowInsets);
        b9d b9dVar = h.a;
        e9d e9dVar = this.b;
        if (e9dVar == null) {
            WeakHashMap weakHashMap = knc.a;
            e9dVar = dnc.a(view);
            this.b = e9dVar;
        }
        if (e9dVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            c8d i = l8d.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                e9d e9dVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    fu5 f = b9dVar.f(i2);
                    fu5 f2 = e9dVar2.a.f(i2);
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
                    e9d e9dVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = l8d.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = l8d.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = l8d.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = l8d.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    p8d p8dVar = new p8d(i13, interpolator, j);
                    p8dVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(p8dVar.a.a());
                    fu5 f3 = b9dVar.f(i13);
                    fu5 f4 = e9dVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    jpb jpbVar = new jpb(fu5.b(min, min2, min3, Math.min(i18, i19)), fu5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), false, (byte) 5);
                    l8d.f(view, p8dVar, h, false);
                    duration.addUpdateListener(new j8d(p8dVar, h, e9dVar3, i13, view));
                    duration.addListener(new aj8((Object) p8dVar, view, (byte) 25));
                    de1 de1Var = new de1(view, p8dVar, jpbVar, duration, (byte) 1);
                    if (view != null) {
                        oy7 oy7Var = new oy7(view, de1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(oy7Var);
                        view.addOnAttachStateChangeListener(oy7Var);
                    } else {
                        h7d.j("view == null");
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

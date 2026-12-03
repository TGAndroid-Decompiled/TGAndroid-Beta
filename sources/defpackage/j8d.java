package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class j8d implements View.OnApplyWindowInsetsListener {
    public final b8d a;
    public d9d b;

    public j8d(FrameLayout frameLayout, b8d b8dVar) {
        d9d d9dVar;
        t8d p8dVar;
        this.a = b8dVar;
        WeakHashMap weakHashMap = jnc.a;
        d9d a = cnc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                p8dVar = new s8d(a);
            } else if (i >= 30) {
                p8dVar = new r8d(a);
            } else if (i >= 29) {
                p8dVar = new q8d(a);
            } else {
                p8dVar = new p8d(a);
            }
            d9dVar = p8dVar.b();
        } else {
            d9dVar = null;
        }
        this.b = d9dVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = d9d.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        d9d h = d9d.h(view, windowInsets);
        a9d a9dVar = h.a;
        d9d d9dVar = this.b;
        if (d9dVar == null) {
            WeakHashMap weakHashMap = jnc.a;
            d9dVar = cnc.a(view);
            this.b = d9dVar;
        }
        if (d9dVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            b8d i = k8d.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                d9d d9dVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    eu5 f = a9dVar.f(i2);
                    eu5 f2 = d9dVar2.a.f(i2);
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
                    d9d d9dVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = k8d.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = k8d.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = k8d.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = k8d.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    o8d o8dVar = new o8d(i13, interpolator, j);
                    o8dVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(o8dVar.a.a());
                    eu5 f3 = a9dVar.f(i13);
                    eu5 f4 = d9dVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    ipb ipbVar = new ipb(eu5.b(min, min2, min3, Math.min(i18, i19)), eu5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), false, (byte) 5);
                    k8d.f(view, o8dVar, h, false);
                    duration.addUpdateListener(new i8d(o8dVar, h, d9dVar3, i13, view));
                    duration.addListener(new zi8((Object) o8dVar, view, (byte) 25));
                    de1 de1Var = new de1(view, o8dVar, ipbVar, duration, (byte) 1);
                    if (view != null) {
                        ny7 ny7Var = new ny7(view, de1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(ny7Var);
                        view.addOnAttachStateChangeListener(ny7Var);
                    } else {
                        g7d.j("view == null");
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

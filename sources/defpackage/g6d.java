package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class g6d implements View.OnApplyWindowInsetsListener {
    public final y5d a;
    public a7d b;

    public g6d(FrameLayout frameLayout, y5d y5dVar) {
        a7d a7dVar;
        q6d m6dVar;
        this.a = y5dVar;
        WeakHashMap weakHashMap = hlc.a;
        a7d a = alc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                m6dVar = new p6d(a);
            } else if (i >= 30) {
                m6dVar = new o6d(a);
            } else if (i >= 29) {
                m6dVar = new n6d(a);
            } else {
                m6dVar = new m6d(a);
            }
            a7dVar = m6dVar.b();
        } else {
            a7dVar = null;
        }
        this.b = a7dVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = a7d.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        a7d h = a7d.h(view, windowInsets);
        x6d x6dVar = h.a;
        a7d a7dVar = this.b;
        if (a7dVar == null) {
            WeakHashMap weakHashMap = hlc.a;
            a7dVar = alc.a(view);
            this.b = a7dVar;
        }
        if (a7dVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            y5d i = h6d.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                a7d a7dVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    os5 f = x6dVar.f(i2);
                    os5 f2 = a7dVar2.a.f(i2);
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
                    a7d a7dVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = h6d.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = h6d.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = h6d.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = h6d.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    l6d l6dVar = new l6d(i13, interpolator, j);
                    l6dVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(l6dVar.a.a());
                    os5 f3 = x6dVar.f(i13);
                    os5 f4 = a7dVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    gbb gbbVar = new gbb(os5.b(min, min2, min3, Math.min(i18, i19)), os5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 8);
                    h6d.f(view, h, false);
                    duration.addUpdateListener(new f6d(l6dVar, h, a7dVar3, i13, view));
                    duration.addListener(new fh8((Object) l6dVar, view, (byte) 25));
                    xy1 xy1Var = new xy1(view, l6dVar, gbbVar, duration);
                    if (view != null) {
                        tw7 tw7Var = new tw7(view, xy1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(tw7Var);
                        view.addOnAttachStateChangeListener(tw7Var);
                    } else {
                        p4d.j("view == null");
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

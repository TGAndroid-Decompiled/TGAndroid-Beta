package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class k7d implements View.OnApplyWindowInsetsListener {
    public final c7d a;
    public e8d b;

    public k7d(FrameLayout frameLayout, c7d c7dVar) {
        e8d e8dVar;
        u7d q7dVar;
        this.a = c7dVar;
        WeakHashMap weakHashMap = lmc.a;
        e8d a = emc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                q7dVar = new t7d(a);
            } else if (i >= 30) {
                q7dVar = new s7d(a);
            } else if (i >= 29) {
                q7dVar = new r7d(a);
            } else {
                q7dVar = new q7d(a);
            }
            e8dVar = q7dVar.b();
        } else {
            e8dVar = null;
        }
        this.b = e8dVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = e8d.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        e8d h = e8d.h(view, windowInsets);
        b8d b8dVar = h.a;
        e8d e8dVar = this.b;
        if (e8dVar == null) {
            WeakHashMap weakHashMap = lmc.a;
            e8dVar = emc.a(view);
            this.b = e8dVar;
        }
        if (e8dVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            c7d i = l7d.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                e8d e8dVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    lt5 f = b8dVar.f(i2);
                    lt5 f2 = e8dVar2.a.f(i2);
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
                    e8d e8dVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = l7d.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = l7d.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = l7d.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = l7d.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    p7d p7dVar = new p7d(i13, interpolator, j);
                    p7dVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(p7dVar.a.a());
                    lt5 f3 = b8dVar.f(i13);
                    lt5 f4 = e8dVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    whb whbVar = new whb(lt5.b(min, min2, min3, Math.min(i18, i19)), lt5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), false, (byte) 7);
                    l7d.f(view, p7dVar, h, false);
                    duration.addUpdateListener(new j7d(p7dVar, h, e8dVar3, i13, view));
                    duration.addListener(new ji8((Object) p7dVar, view, (byte) 25));
                    rd1 rd1Var = new rd1(view, p7dVar, whbVar, duration, (byte) 1);
                    if (view != null) {
                        xx7 xx7Var = new xx7(view, rd1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(xx7Var);
                        view.addOnAttachStateChangeListener(xx7Var);
                    } else {
                        s5d.j("view == null");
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

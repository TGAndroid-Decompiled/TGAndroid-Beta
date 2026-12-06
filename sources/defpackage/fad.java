package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class fad implements View.OnApplyWindowInsetsListener {
    public final x9d a;
    public zad b;

    public fad(FrameLayout frameLayout, x9d x9dVar) {
        zad zadVar;
        pad ladVar;
        this.a = x9dVar;
        WeakHashMap weakHashMap = gpc.a;
        zad a = zoc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                ladVar = new oad(a);
            } else if (i >= 30) {
                ladVar = new nad(a);
            } else if (i >= 29) {
                ladVar = new mad(a);
            } else {
                ladVar = new lad(a);
            }
            zadVar = ladVar.b();
        } else {
            zadVar = null;
        }
        this.b = zadVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = zad.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        zad h = zad.h(view, windowInsets);
        wad wadVar = h.a;
        zad zadVar = this.b;
        if (zadVar == null) {
            WeakHashMap weakHashMap = gpc.a;
            zadVar = zoc.a(view);
            this.b = zadVar;
        }
        if (zadVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            x9d i = gad.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                zad zadVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    uu5 f = wadVar.f(i2);
                    uu5 f2 = zadVar2.a.f(i2);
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
                    zad zadVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = gad.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = gad.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = gad.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = gad.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    kad kadVar = new kad(i13, interpolator, j);
                    kadVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(kadVar.a.a());
                    uu5 f3 = wadVar.f(i13);
                    uu5 f4 = zadVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    cxa cxaVar = new cxa(uu5.b(min, min2, min3, Math.min(i18, i19)), uu5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 8);
                    gad.f(view, kadVar, h, false);
                    duration.addUpdateListener(new ead(kadVar, h, zadVar3, i13, view));
                    duration.addListener(new li8((Object) kadVar, view, (byte) 26));
                    je1 je1Var = new je1(view, kadVar, cxaVar, duration, (byte) 1);
                    if (view != null) {
                        d08 d08Var = new d08(view, je1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(d08Var);
                        view.addOnAttachStateChangeListener(d08Var);
                    } else {
                        i8d.i("view == null");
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

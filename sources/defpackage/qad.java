package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class qad implements View.OnApplyWindowInsetsListener {
    public final iad a;
    public kbd b;

    public qad(FrameLayout frameLayout, iad iadVar) {
        kbd kbdVar;
        abd wadVar;
        this.a = iadVar;
        WeakHashMap weakHashMap = qpc.a;
        kbd a = jpc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                wadVar = new zad(a);
            } else if (i >= 30) {
                wadVar = new yad(a);
            } else if (i >= 29) {
                wadVar = new xad(a);
            } else {
                wadVar = new wad(a);
            }
            kbdVar = wadVar.b();
        } else {
            kbdVar = null;
        }
        this.b = kbdVar;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        int[] iArr;
        boolean z;
        boolean z2;
        if (!view.isLaidOut()) {
            this.b = kbd.h(view, windowInsets);
            if (view.getTag(2131296689) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }
        kbd h = kbd.h(view, windowInsets);
        hbd hbdVar = h.a;
        kbd kbdVar = this.b;
        if (kbdVar == null) {
            WeakHashMap weakHashMap = qpc.a;
            kbdVar = jpc.a(view);
            this.b = kbdVar;
        }
        if (kbdVar == null) {
            this.b = h;
            if (view.getTag(2131296689) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            iad i = rad.i(view);
            if (i != null && Objects.equals(i.a, h)) {
                if (view.getTag(2131296689) == null) {
                    return view.onApplyWindowInsets(windowInsets);
                }
            } else {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                kbd kbdVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    xv5 f = hbdVar.f(i2);
                    xv5 f2 = kbdVar2.a.f(i2);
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
                    kbd kbdVar3 = this.b;
                    if ((i11 & 8) != 0) {
                        interpolator = rad.e;
                    } else if ((i12 & 8) != 0) {
                        interpolator = rad.f;
                    } else if ((i11 & 519) != 0) {
                        interpolator = rad.g;
                    } else if ((i12 & 519) != 0) {
                        interpolator = rad.h;
                    } else {
                        interpolator = null;
                    }
                    if ((i13 & 8) != 0) {
                        j = 160;
                    } else {
                        j = 250;
                    }
                    vad vadVar = new vad(i13, interpolator, j);
                    vadVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(vadVar.a.a());
                    xv5 f3 = hbdVar.f(i13);
                    xv5 f4 = kbdVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    sxa sxaVar = new sxa(xv5.b(min, min2, min3, Math.min(i18, i19)), xv5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 8);
                    rad.f(view, vadVar, h, false);
                    duration.addUpdateListener(new pad(vadVar, h, kbdVar3, i13, view));
                    duration.addListener(new hj8((Object) vadVar, view, (byte) 26));
                    ne1 ne1Var = new ne1(view, vadVar, sxaVar, duration, (byte) 1);
                    if (view != null) {
                        x08 x08Var = new x08(view, ne1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(x08Var);
                        view.addOnAttachStateChangeListener(x08Var);
                    } else {
                        t8d.i("view == null");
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

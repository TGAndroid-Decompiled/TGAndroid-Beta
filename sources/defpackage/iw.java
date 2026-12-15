package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class iw implements nsc {
    public final byte a;
    public final Object b;

    public iw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mw mwVar = (mw) obj;
                mwVar.x = i;
                mwVar.d.invalidate();
                return;
            case 1:
                ((jy5) obj).I = i;
                return;
            case 2:
                l38 l38Var = (l38) obj;
                LinearLayout linearLayout = l38Var.d;
                nsc nscVar = l38Var.c;
                if (nscVar != null) {
                    nscVar.a(i);
                }
                for (int i2 = 0; i2 < linearLayout.getChildCount(); i2++) {
                    View childAt = linearLayout.getChildAt(i2);
                    if (i2 == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    childAt.setSelected(z);
                }
                return;
            case 3:
            case 4:
                return;
            default:
                ((y0c) obj).c0.invalidate();
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        LinearLayout linearLayout;
        int i3;
        int i4;
        float f2;
        int i5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mw mwVar = (mw) obj;
                float measuredWidth = mwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    mwVar.w = o40.c(mwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    mwVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                jy5 jy5Var = (jy5) obj;
                hy0 hy0Var = jy5Var.e;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                float measuredWidth2 = jy5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (jy5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                l38 l38Var = (l38) obj;
                l38Var.h = i;
                l38Var.n = f;
                if (l38Var.d.getChildAt(i) != null) {
                    l38Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    l38Var.invalidate();
                    nsc nscVar = l38Var.c;
                    if (nscVar != null) {
                        nscVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                c29 c29Var = (c29) obj;
                if (!c29Var.a && Math.abs(i - c29Var.x) == 1) {
                    int i6 = c29Var.x;
                    if (i > i6) {
                        c29Var.i(0, 1, 1);
                    } else if (i < i6) {
                        c29Var.i(1, 0, 0);
                        c29Var.i(2, 0, -1);
                    }
                }
                int i7 = c29Var.x;
                int i8 = c29Var.y;
                c29Var.x = i;
                c29Var.y = i2;
                if (i7 != i || i8 != i2) {
                    c29Var.I = true;
                    c29Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                fda fdaVar = (fda) obj;
                if (fdaVar.x) {
                    zca zcaVar = fdaVar.h;
                    zcaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = zcaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            zcaVar.N = null;
                        }
                        float f3 = (zcaVar.s / 2.0f) + ((-zcaVar.getMeasuredWidth()) / 2.0f) + ((i3 + zcaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (zcaVar.s / 2.0f) + ((-zcaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + zcaVar.n));
                        } else {
                            f2 = (zcaVar.s / 2.0f) + ((-zcaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + zcaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            zcaVar.e = f3;
                        } else {
                            zcaVar.e = bm.U1(f3, f2, f);
                        }
                        zcaVar.M = false;
                        zcaVar.invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return;
            case 1:
                jy5 jy5Var = (jy5) obj;
                if (i == 1) {
                    jy5Var.L = true;
                    jy5Var.d.getCurrentItem();
                    jy5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (jy5Var.L) {
                        jy5Var.L = false;
                    }
                    if (jy5Var.x != jy5Var.d.getCurrentItem()) {
                        jy5Var.x = jy5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                l38 l38Var = (l38) obj;
                if (i == 0) {
                    l38Var.d(l38Var.e.getCurrentItem(), 0);
                }
                nsc nscVar = l38Var.c;
                if (nscVar != null) {
                    nscVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                fda fdaVar = (fda) obj;
                if (i == 1) {
                    fdaVar.x = true;
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void d(int i) {
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }

    private final void h(int i) {
    }

    private final void i(int i) {
    }

    private final void g(float f, int i, int i2) {
    }
}

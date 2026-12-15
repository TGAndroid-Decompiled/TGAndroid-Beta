package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class iw implements lsc {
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
                ((iy5) obj).I = i;
                return;
            case 2:
                k38 k38Var = (k38) obj;
                LinearLayout linearLayout = k38Var.d;
                lsc lscVar = k38Var.c;
                if (lscVar != null) {
                    lscVar.a(i);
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
                ((w0c) obj).c0.invalidate();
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
                iy5 iy5Var = (iy5) obj;
                hy0 hy0Var = iy5Var.e;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                float measuredWidth2 = iy5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (iy5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                k38 k38Var = (k38) obj;
                k38Var.h = i;
                k38Var.n = f;
                if (k38Var.d.getChildAt(i) != null) {
                    k38Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    k38Var.invalidate();
                    lsc lscVar = k38Var.c;
                    if (lscVar != null) {
                        lscVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                b29 b29Var = (b29) obj;
                if (!b29Var.a && Math.abs(i - b29Var.x) == 1) {
                    int i6 = b29Var.x;
                    if (i > i6) {
                        b29Var.i(0, 1, 1);
                    } else if (i < i6) {
                        b29Var.i(1, 0, 0);
                        b29Var.i(2, 0, -1);
                    }
                }
                int i7 = b29Var.x;
                int i8 = b29Var.y;
                b29Var.x = i;
                b29Var.y = i2;
                if (i7 != i || i8 != i2) {
                    b29Var.I = true;
                    b29Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                eda edaVar = (eda) obj;
                if (edaVar.x) {
                    yca ycaVar = edaVar.h;
                    ycaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = ycaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ycaVar.N = null;
                        }
                        float f3 = (ycaVar.s / 2.0f) + ((-ycaVar.getMeasuredWidth()) / 2.0f) + ((i3 + ycaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (ycaVar.s / 2.0f) + ((-ycaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + ycaVar.n));
                        } else {
                            f2 = (ycaVar.s / 2.0f) + ((-ycaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + ycaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            ycaVar.e = f3;
                        } else {
                            ycaVar.e = bm.U1(f3, f2, f);
                        }
                        ycaVar.M = false;
                        ycaVar.invalidate();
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
                iy5 iy5Var = (iy5) obj;
                if (i == 1) {
                    iy5Var.L = true;
                    iy5Var.d.getCurrentItem();
                    iy5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (iy5Var.L) {
                        iy5Var.L = false;
                    }
                    if (iy5Var.x != iy5Var.d.getCurrentItem()) {
                        iy5Var.x = iy5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                k38 k38Var = (k38) obj;
                if (i == 0) {
                    k38Var.d(k38Var.e.getCurrentItem(), 0);
                }
                lsc lscVar = k38Var.c;
                if (lscVar != null) {
                    lscVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                eda edaVar = (eda) obj;
                if (i == 1) {
                    edaVar.x = true;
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

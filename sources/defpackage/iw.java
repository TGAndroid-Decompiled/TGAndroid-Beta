package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class iw implements uqc {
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
                ((mx5) obj).I = i;
                return;
            case 2:
                q28 q28Var = (q28) obj;
                LinearLayout linearLayout = q28Var.d;
                uqc uqcVar = q28Var.c;
                if (uqcVar != null) {
                    uqcVar.a(i);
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
                ((dzb) obj).c0.invalidate();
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
                    mwVar.w = k10.c(mwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    mwVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                mx5 mx5Var = (mx5) obj;
                hy0 hy0Var = mx5Var.e;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                float measuredWidth2 = mx5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (mx5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                q28 q28Var = (q28) obj;
                q28Var.h = i;
                q28Var.n = f;
                if (q28Var.d.getChildAt(i) != null) {
                    q28Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    q28Var.invalidate();
                    uqc uqcVar = q28Var.c;
                    if (uqcVar != null) {
                        uqcVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                g19 g19Var = (g19) obj;
                if (!g19Var.a && Math.abs(i - g19Var.x) == 1) {
                    int i6 = g19Var.x;
                    if (i > i6) {
                        g19Var.i(0, 1, 1);
                    } else if (i < i6) {
                        g19Var.i(1, 0, 0);
                        g19Var.i(2, 0, -1);
                    }
                }
                int i7 = g19Var.x;
                int i8 = g19Var.y;
                g19Var.x = i;
                g19Var.y = i2;
                if (i7 != i || i8 != i2) {
                    g19Var.I = true;
                    g19Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                eca ecaVar = (eca) obj;
                if (ecaVar.x) {
                    yba ybaVar = ecaVar.h;
                    ybaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = ybaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ybaVar.N = null;
                        }
                        float f3 = (ybaVar.s / 2.0f) + ((-ybaVar.getMeasuredWidth()) / 2.0f) + ((i3 + ybaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (ybaVar.s / 2.0f) + ((-ybaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + ybaVar.n));
                        } else {
                            f2 = (ybaVar.s / 2.0f) + ((-ybaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + ybaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            ybaVar.e = f3;
                        } else {
                            ybaVar.e = bm.U1(f3, f2, f);
                        }
                        ybaVar.M = false;
                        ybaVar.invalidate();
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
                mx5 mx5Var = (mx5) obj;
                if (i == 1) {
                    mx5Var.L = true;
                    mx5Var.d.getCurrentItem();
                    mx5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (mx5Var.L) {
                        mx5Var.L = false;
                    }
                    if (mx5Var.x != mx5Var.d.getCurrentItem()) {
                        mx5Var.x = mx5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                q28 q28Var = (q28) obj;
                if (i == 0) {
                    q28Var.d(q28Var.e.getCurrentItem(), 0);
                }
                uqc uqcVar = q28Var.c;
                if (uqcVar != null) {
                    uqcVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                eca ecaVar = (eca) obj;
                if (i == 1) {
                    ecaVar.x = true;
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

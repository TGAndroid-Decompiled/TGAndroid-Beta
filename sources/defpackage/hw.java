package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class hw implements kqc {
    public final byte a;
    public final Object b;

    public hw(Object obj, byte b) {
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
                lw lwVar = (lw) obj;
                lwVar.x = i;
                lwVar.d.invalidate();
                return;
            case 1:
                ((kx5) obj).I = i;
                return;
            case 2:
                e28 e28Var = (e28) obj;
                LinearLayout linearLayout = e28Var.d;
                kqc kqcVar = e28Var.c;
                if (kqcVar != null) {
                    kqcVar.a(i);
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
                ((zyb) obj).c0.invalidate();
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
                lw lwVar = (lw) obj;
                float measuredWidth = lwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    lwVar.w = j10.c(lwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    lwVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                kx5 kx5Var = (kx5) obj;
                hy0 hy0Var = kx5Var.e;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                float measuredWidth2 = kx5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (kx5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                e28 e28Var = (e28) obj;
                e28Var.h = i;
                e28Var.n = f;
                if (e28Var.d.getChildAt(i) != null) {
                    e28Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    e28Var.invalidate();
                    kqc kqcVar = e28Var.c;
                    if (kqcVar != null) {
                        kqcVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                w09 w09Var = (w09) obj;
                if (!w09Var.a && Math.abs(i - w09Var.x) == 1) {
                    int i6 = w09Var.x;
                    if (i > i6) {
                        w09Var.i(0, 1, 1);
                    } else if (i < i6) {
                        w09Var.i(1, 0, 0);
                        w09Var.i(2, 0, -1);
                    }
                }
                int i7 = w09Var.x;
                int i8 = w09Var.y;
                w09Var.x = i;
                w09Var.y = i2;
                if (i7 != i || i8 != i2) {
                    w09Var.I = true;
                    w09Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                xba xbaVar = (xba) obj;
                if (xbaVar.x) {
                    rba rbaVar = xbaVar.h;
                    rbaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = rbaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            rbaVar.N = null;
                        }
                        float f3 = (rbaVar.s / 2.0f) + ((-rbaVar.getMeasuredWidth()) / 2.0f) + ((i3 + rbaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (rbaVar.s / 2.0f) + ((-rbaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + rbaVar.n));
                        } else {
                            f2 = (rbaVar.s / 2.0f) + ((-rbaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + rbaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            rbaVar.e = f3;
                        } else {
                            rbaVar.e = am.U1(f3, f2, f);
                        }
                        rbaVar.M = false;
                        rbaVar.invalidate();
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
                kx5 kx5Var = (kx5) obj;
                if (i == 1) {
                    kx5Var.L = true;
                    kx5Var.d.getCurrentItem();
                    kx5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (kx5Var.L) {
                        kx5Var.L = false;
                    }
                    if (kx5Var.x != kx5Var.d.getCurrentItem()) {
                        kx5Var.x = kx5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                e28 e28Var = (e28) obj;
                if (i == 0) {
                    e28Var.d(e28Var.e.getCurrentItem(), 0);
                }
                kqc kqcVar = e28Var.c;
                if (kqcVar != null) {
                    kqcVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                xba xbaVar = (xba) obj;
                if (i == 1) {
                    xbaVar.x = true;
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

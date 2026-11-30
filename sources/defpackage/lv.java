package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class lv implements cmc {
    public final byte a;
    public final Object b;

    public lv(Object obj, byte b) {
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
                pv pvVar = (pv) obj;
                pvVar.x = i;
                pvVar.d.invalidate();
                return;
            case 1:
                ((bu5) obj).I = i;
                return;
            case 2:
                by7 by7Var = (by7) obj;
                LinearLayout linearLayout = by7Var.d;
                cmc cmcVar = by7Var.c;
                if (cmcVar != null) {
                    cmcVar.a(i);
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
                ((nub) obj).c0.invalidate();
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
                pv pvVar = (pv) obj;
                float measuredWidth = pvVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    pvVar.w = b00.c(pvVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    pvVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                bu5 bu5Var = (bu5) obj;
                zw0 zw0Var = bu5Var.e;
                zw0Var.b = f;
                zw0Var.c = i;
                zw0Var.invalidate();
                float measuredWidth2 = bu5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (bu5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                by7 by7Var = (by7) obj;
                by7Var.h = i;
                by7Var.n = f;
                if (by7Var.d.getChildAt(i) != null) {
                    by7Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    by7Var.invalidate();
                    cmc cmcVar = by7Var.c;
                    if (cmcVar != null) {
                        cmcVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                lw8 lw8Var = (lw8) obj;
                if (!lw8Var.a && Math.abs(i - lw8Var.x) == 1) {
                    int i6 = lw8Var.x;
                    if (i > i6) {
                        lw8Var.i(0, 1, 1);
                    } else if (i < i6) {
                        lw8Var.i(1, 0, 0);
                        lw8Var.i(2, 0, -1);
                    }
                }
                int i7 = lw8Var.x;
                int i8 = lw8Var.y;
                lw8Var.x = i;
                lw8Var.y = i2;
                if (i7 != i || i8 != i2) {
                    lw8Var.I = true;
                    lw8Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                y7a y7aVar = (y7a) obj;
                if (y7aVar.x) {
                    s7a s7aVar = y7aVar.h;
                    s7aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = s7aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            s7aVar.N = null;
                        }
                        float f3 = (s7aVar.s / 2.0f) + ((-s7aVar.getMeasuredWidth()) / 2.0f) + ((i3 + s7aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (s7aVar.s / 2.0f) + ((-s7aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + s7aVar.n));
                        } else {
                            f2 = (s7aVar.s / 2.0f) + ((-s7aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + s7aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            s7aVar.e = f3;
                        } else {
                            s7aVar.e = hl.S1(f3, f2, f);
                        }
                        s7aVar.M = false;
                        s7aVar.invalidate();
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
                bu5 bu5Var = (bu5) obj;
                if (i == 1) {
                    bu5Var.L = true;
                    bu5Var.d.getCurrentItem();
                    bu5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (bu5Var.L) {
                        bu5Var.L = false;
                    }
                    if (bu5Var.x != bu5Var.d.getCurrentItem()) {
                        bu5Var.x = bu5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                by7 by7Var = (by7) obj;
                if (i == 0) {
                    by7Var.d(by7Var.e.getCurrentItem(), 0);
                }
                cmc cmcVar = by7Var.c;
                if (cmcVar != null) {
                    cmcVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                y7a y7aVar = (y7a) obj;
                if (i == 1) {
                    y7aVar.x = true;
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

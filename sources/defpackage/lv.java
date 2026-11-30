package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class lv implements ukc {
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
                ((ys5) obj).I = i;
                return;
            case 2:
                uw7 uw7Var = (uw7) obj;
                LinearLayout linearLayout = uw7Var.d;
                ukc ukcVar = uw7Var.c;
                if (ukcVar != null) {
                    ukcVar.a(i);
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
                ((ftb) obj).c0.invalidate();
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
                ys5 ys5Var = (ys5) obj;
                zw0 zw0Var = ys5Var.e;
                zw0Var.b = f;
                zw0Var.c = i;
                zw0Var.invalidate();
                float measuredWidth2 = ys5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (ys5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                uw7 uw7Var = (uw7) obj;
                uw7Var.h = i;
                uw7Var.n = f;
                if (uw7Var.d.getChildAt(i) != null) {
                    uw7Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    uw7Var.invalidate();
                    ukc ukcVar = uw7Var.c;
                    if (ukcVar != null) {
                        ukcVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cv8 cv8Var = (cv8) obj;
                if (!cv8Var.a && Math.abs(i - cv8Var.x) == 1) {
                    int i6 = cv8Var.x;
                    if (i > i6) {
                        cv8Var.i(0, 1, 1);
                    } else if (i < i6) {
                        cv8Var.i(1, 0, 0);
                        cv8Var.i(2, 0, -1);
                    }
                }
                int i7 = cv8Var.x;
                int i8 = cv8Var.y;
                cv8Var.x = i;
                cv8Var.y = i2;
                if (i7 != i || i8 != i2) {
                    cv8Var.I = true;
                    cv8Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                r6a r6aVar = (r6a) obj;
                if (r6aVar.x) {
                    l6a l6aVar = r6aVar.h;
                    l6aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = l6aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            l6aVar.N = null;
                        }
                        float f3 = (l6aVar.s / 2.0f) + ((-l6aVar.getMeasuredWidth()) / 2.0f) + ((i3 + l6aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (l6aVar.s / 2.0f) + ((-l6aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + l6aVar.n));
                        } else {
                            f2 = (l6aVar.s / 2.0f) + ((-l6aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + l6aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            l6aVar.e = f3;
                        } else {
                            l6aVar.e = gl.S1(f3, f2, f);
                        }
                        l6aVar.M = false;
                        l6aVar.invalidate();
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
                ys5 ys5Var = (ys5) obj;
                if (i == 1) {
                    ys5Var.L = true;
                    ys5Var.d.getCurrentItem();
                    ys5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (ys5Var.L) {
                        ys5Var.L = false;
                    }
                    if (ys5Var.x != ys5Var.d.getCurrentItem()) {
                        ys5Var.x = ys5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                uw7 uw7Var = (uw7) obj;
                if (i == 0) {
                    uw7Var.d(uw7Var.e.getCurrentItem(), 0);
                }
                ukc ukcVar = uw7Var.c;
                if (ukcVar != null) {
                    ukcVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                r6a r6aVar = (r6a) obj;
                if (i == 1) {
                    r6aVar.x = true;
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

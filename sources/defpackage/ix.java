package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class ix implements noe {
    public final byte a;
    public final Object b;

    public ix(Object obj, byte b) {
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
                mx mxVar = (mx) obj;
                mxVar.x = i;
                mxVar.d.invalidate();
                return;
            case 1:
                ((o46) obj).L = i;
                return;
            case 2:
                lb8 lb8Var = (lb8) obj;
                LinearLayout linearLayout = lb8Var.d;
                noe noeVar = lb8Var.c;
                if (noeVar != null) {
                    noeVar.a(i);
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
                ((jud) obj).f0.invalidate();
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
                mx mxVar = (mx) obj;
                float measuredWidth = mxVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    mxVar.w = w50.c(mxVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    mxVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                o46 o46Var = (o46) obj;
                pz0 pz0Var = o46Var.e;
                pz0Var.b = f;
                pz0Var.c = i;
                pz0Var.invalidate();
                float measuredWidth2 = o46Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (o46Var.L * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                lb8 lb8Var = (lb8) obj;
                lb8Var.h = i;
                lb8Var.n = f;
                if (lb8Var.d.getChildAt(i) != null) {
                    lb8Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    lb8Var.invalidate();
                    noe noeVar = lb8Var.c;
                    if (noeVar != null) {
                        noeVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                da9 da9Var = (da9) obj;
                if (!da9Var.a && Math.abs(i - da9Var.x) == 1) {
                    int i6 = da9Var.x;
                    if (i > i6) {
                        da9Var.i(0, 1, 1);
                    } else if (i < i6) {
                        da9Var.i(1, 0, 0);
                        da9Var.i(2, 0, -1);
                    }
                }
                int i7 = da9Var.x;
                int i8 = da9Var.y;
                da9Var.x = i;
                da9Var.y = i2;
                if (i7 != i || i8 != i2) {
                    da9Var.L = true;
                    da9Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                lma lmaVar = (lma) obj;
                if (lmaVar.x) {
                    fma fmaVar = lmaVar.h;
                    fmaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = fmaVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            fmaVar.Q = null;
                        }
                        float f3 = (fmaVar.s / 2.0f) + ((-fmaVar.getMeasuredWidth()) / 2.0f) + ((i3 + fmaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (fmaVar.s / 2.0f) + ((-fmaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + fmaVar.n));
                        } else {
                            f2 = (fmaVar.s / 2.0f) + ((-fmaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + fmaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            fmaVar.e = f3;
                        } else {
                            fmaVar.e = an.V1(f3, f2, f);
                        }
                        fmaVar.P = false;
                        fmaVar.invalidate();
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
                o46 o46Var = (o46) obj;
                if (i == 1) {
                    o46Var.O = true;
                    o46Var.d.getCurrentItem();
                    o46Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (o46Var.O) {
                        o46Var.O = false;
                    }
                    if (o46Var.x != o46Var.d.getCurrentItem()) {
                        o46Var.x = o46Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                lb8 lb8Var = (lb8) obj;
                if (i == 0) {
                    lb8Var.d(lb8Var.e.getCurrentItem(), 0);
                }
                noe noeVar = lb8Var.c;
                if (noeVar != null) {
                    noeVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                lma lmaVar = (lma) obj;
                if (i == 1) {
                    lmaVar.x = true;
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

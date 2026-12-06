package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class dw implements aqc {
    public final byte a;
    public final Object b;

    public dw(Object obj, byte b) {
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
                hw hwVar = (hw) obj;
                hwVar.x = i;
                hwVar.d.invalidate();
                return;
            case 1:
                ((hw5) obj).I = i;
                return;
            case 2:
                k18 k18Var = (k18) obj;
                LinearLayout linearLayout = k18Var.d;
                aqc aqcVar = k18Var.c;
                if (aqcVar != null) {
                    aqcVar.a(i);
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
                ((jyb) obj).c0.invalidate();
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
                hw hwVar = (hw) obj;
                float measuredWidth = hwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    hwVar.w = f10.c(hwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    hwVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                hw5 hw5Var = (hw5) obj;
                cy0 cy0Var = hw5Var.e;
                cy0Var.b = f;
                cy0Var.c = i;
                cy0Var.invalidate();
                float measuredWidth2 = hw5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (hw5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                k18 k18Var = (k18) obj;
                k18Var.h = i;
                k18Var.n = f;
                if (k18Var.d.getChildAt(i) != null) {
                    k18Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    k18Var.invalidate();
                    aqc aqcVar = k18Var.c;
                    if (aqcVar != null) {
                        aqcVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                yz8 yz8Var = (yz8) obj;
                if (!yz8Var.a && Math.abs(i - yz8Var.x) == 1) {
                    int i6 = yz8Var.x;
                    if (i > i6) {
                        yz8Var.i(0, 1, 1);
                    } else if (i < i6) {
                        yz8Var.i(1, 0, 0);
                        yz8Var.i(2, 0, -1);
                    }
                }
                int i7 = yz8Var.x;
                int i8 = yz8Var.y;
                yz8Var.x = i;
                yz8Var.y = i2;
                if (i7 != i || i8 != i2) {
                    yz8Var.I = true;
                    yz8Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                kba kbaVar = (kba) obj;
                if (kbaVar.x) {
                    eba ebaVar = kbaVar.h;
                    ebaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = ebaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ebaVar.N = null;
                        }
                        float f3 = (ebaVar.s / 2.0f) + ((-ebaVar.getMeasuredWidth()) / 2.0f) + ((i3 + ebaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (ebaVar.s / 2.0f) + ((-ebaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + ebaVar.n));
                        } else {
                            f2 = (ebaVar.s / 2.0f) + ((-ebaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + ebaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            ebaVar.e = f3;
                        } else {
                            ebaVar.e = ul.T1(f3, f2, f);
                        }
                        ebaVar.M = false;
                        ebaVar.invalidate();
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
                hw5 hw5Var = (hw5) obj;
                if (i == 1) {
                    hw5Var.L = true;
                    hw5Var.d.getCurrentItem();
                    hw5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (hw5Var.L) {
                        hw5Var.L = false;
                    }
                    if (hw5Var.x != hw5Var.d.getCurrentItem()) {
                        hw5Var.x = hw5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                k18 k18Var = (k18) obj;
                if (i == 0) {
                    k18Var.d(k18Var.e.getCurrentItem(), 0);
                }
                aqc aqcVar = k18Var.c;
                if (aqcVar != null) {
                    aqcVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                kba kbaVar = (kba) obj;
                if (i == 1) {
                    kbaVar.x = true;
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

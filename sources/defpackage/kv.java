package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class kv implements cnc {
    public final byte a;
    public final Object b;

    public kv(Object obj, byte b) {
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
                ov ovVar = (ov) obj;
                ovVar.x = i;
                ovVar.d.invalidate();
                return;
            case 1:
                ((yu5) obj).I = i;
                return;
            case 2:
                cz7 cz7Var = (cz7) obj;
                LinearLayout linearLayout = cz7Var.d;
                cnc cncVar = cz7Var.c;
                if (cncVar != null) {
                    cncVar.a(i);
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
                ((pvb) obj).c0.invalidate();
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
                ov ovVar = (ov) obj;
                float measuredWidth = ovVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    ovVar.w = m00.c(ovVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    ovVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                yu5 yu5Var = (yu5) obj;
                kx0 kx0Var = yu5Var.e;
                kx0Var.b = f;
                kx0Var.c = i;
                kx0Var.invalidate();
                float measuredWidth2 = yu5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (yu5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                cz7 cz7Var = (cz7) obj;
                cz7Var.h = i;
                cz7Var.n = f;
                if (cz7Var.d.getChildAt(i) != null) {
                    cz7Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    cz7Var.invalidate();
                    cnc cncVar = cz7Var.c;
                    if (cncVar != null) {
                        cncVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                lx8 lx8Var = (lx8) obj;
                if (!lx8Var.a && Math.abs(i - lx8Var.x) == 1) {
                    int i6 = lx8Var.x;
                    if (i > i6) {
                        lx8Var.i(0, 1, 1);
                    } else if (i < i6) {
                        lx8Var.i(1, 0, 0);
                        lx8Var.i(2, 0, -1);
                    }
                }
                int i7 = lx8Var.x;
                int i8 = lx8Var.y;
                lx8Var.x = i;
                lx8Var.y = i2;
                if (i7 != i || i8 != i2) {
                    lx8Var.I = true;
                    lx8Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                y8a y8aVar = (y8a) obj;
                if (y8aVar.x) {
                    s8a s8aVar = y8aVar.h;
                    s8aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = s8aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            s8aVar.N = null;
                        }
                        float f3 = (s8aVar.s / 2.0f) + ((-s8aVar.getMeasuredWidth()) / 2.0f) + ((i3 + s8aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (s8aVar.s / 2.0f) + ((-s8aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + s8aVar.n));
                        } else {
                            f2 = (s8aVar.s / 2.0f) + ((-s8aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + s8aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            s8aVar.e = f3;
                        } else {
                            s8aVar.e = gl.S1(f3, f2, f);
                        }
                        s8aVar.M = false;
                        s8aVar.invalidate();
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
                yu5 yu5Var = (yu5) obj;
                if (i == 1) {
                    yu5Var.L = true;
                    yu5Var.d.getCurrentItem();
                    yu5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (yu5Var.L) {
                        yu5Var.L = false;
                    }
                    if (yu5Var.x != yu5Var.d.getCurrentItem()) {
                        yu5Var.x = yu5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                cz7 cz7Var = (cz7) obj;
                if (i == 0) {
                    cz7Var.d(cz7Var.e.getCurrentItem(), 0);
                }
                cnc cncVar = cz7Var.c;
                if (cncVar != null) {
                    cncVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                y8a y8aVar = (y8a) obj;
                if (i == 1) {
                    y8aVar.x = true;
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

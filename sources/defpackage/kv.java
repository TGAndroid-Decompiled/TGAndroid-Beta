package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class kv implements fnc {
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
                ((zu5) obj).I = i;
                return;
            case 2:
                fz7 fz7Var = (fz7) obj;
                LinearLayout linearLayout = fz7Var.d;
                fnc fncVar = fz7Var.c;
                if (fncVar != null) {
                    fncVar.a(i);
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
                ((svb) obj).c0.invalidate();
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
                zu5 zu5Var = (zu5) obj;
                kx0 kx0Var = zu5Var.e;
                kx0Var.b = f;
                kx0Var.c = i;
                kx0Var.invalidate();
                float measuredWidth2 = zu5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (zu5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                fz7 fz7Var = (fz7) obj;
                fz7Var.h = i;
                fz7Var.n = f;
                if (fz7Var.d.getChildAt(i) != null) {
                    fz7Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    fz7Var.invalidate();
                    fnc fncVar = fz7Var.c;
                    if (fncVar != null) {
                        fncVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ox8 ox8Var = (ox8) obj;
                if (!ox8Var.a && Math.abs(i - ox8Var.x) == 1) {
                    int i6 = ox8Var.x;
                    if (i > i6) {
                        ox8Var.i(0, 1, 1);
                    } else if (i < i6) {
                        ox8Var.i(1, 0, 0);
                        ox8Var.i(2, 0, -1);
                    }
                }
                int i7 = ox8Var.x;
                int i8 = ox8Var.y;
                ox8Var.x = i;
                ox8Var.y = i2;
                if (i7 != i || i8 != i2) {
                    ox8Var.I = true;
                    ox8Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                b9a b9aVar = (b9a) obj;
                if (b9aVar.x) {
                    v8a v8aVar = b9aVar.h;
                    v8aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = v8aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            v8aVar.N = null;
                        }
                        float f3 = (v8aVar.s / 2.0f) + ((-v8aVar.getMeasuredWidth()) / 2.0f) + ((i3 + v8aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (v8aVar.s / 2.0f) + ((-v8aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + v8aVar.n));
                        } else {
                            f2 = (v8aVar.s / 2.0f) + ((-v8aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + v8aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            v8aVar.e = f3;
                        } else {
                            v8aVar.e = gl.S1(f3, f2, f);
                        }
                        v8aVar.M = false;
                        v8aVar.invalidate();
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
                zu5 zu5Var = (zu5) obj;
                if (i == 1) {
                    zu5Var.L = true;
                    zu5Var.d.getCurrentItem();
                    zu5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (zu5Var.L) {
                        zu5Var.L = false;
                    }
                    if (zu5Var.x != zu5Var.d.getCurrentItem()) {
                        zu5Var.x = zu5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                fz7 fz7Var = (fz7) obj;
                if (i == 0) {
                    fz7Var.d(fz7Var.e.getCurrentItem(), 0);
                }
                fnc fncVar = fz7Var.c;
                if (fncVar != null) {
                    fncVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                b9a b9aVar = (b9a) obj;
                if (i == 1) {
                    b9aVar.x = true;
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

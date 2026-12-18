package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class kw implements x2d {
    public final byte a;
    public final Object b;

    public kw(Object obj, byte b) {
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
                ow owVar = (ow) obj;
                owVar.x = i;
                owVar.d.invalidate();
                return;
            case 1:
                ((o36) obj).L = i;
                return;
            case 2:
                aa8 aa8Var = (aa8) obj;
                LinearLayout linearLayout = aa8Var.d;
                x2d x2dVar = aa8Var.c;
                if (x2dVar != null) {
                    x2dVar.a(i);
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
                ((f9c) obj).f0.invalidate();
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
                ow owVar = (ow) obj;
                float measuredWidth = owVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    owVar.w = y40.c(owVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    owVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                o36 o36Var = (o36) obj;
                vy0 vy0Var = o36Var.e;
                vy0Var.b = f;
                vy0Var.c = i;
                vy0Var.invalidate();
                float measuredWidth2 = o36Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (o36Var.L * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                aa8 aa8Var = (aa8) obj;
                aa8Var.h = i;
                aa8Var.n = f;
                if (aa8Var.d.getChildAt(i) != null) {
                    aa8Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    aa8Var.invalidate();
                    x2d x2dVar = aa8Var.c;
                    if (x2dVar != null) {
                        x2dVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                w89 w89Var = (w89) obj;
                if (!w89Var.a && Math.abs(i - w89Var.x) == 1) {
                    int i6 = w89Var.x;
                    if (i > i6) {
                        w89Var.i(0, 1, 1);
                    } else if (i < i6) {
                        w89Var.i(1, 0, 0);
                        w89Var.i(2, 0, -1);
                    }
                }
                int i7 = w89Var.x;
                int i8 = w89Var.y;
                w89Var.x = i;
                w89Var.y = i2;
                if (i7 != i || i8 != i2) {
                    w89Var.L = true;
                    w89Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                bla blaVar = (bla) obj;
                if (blaVar.x) {
                    vka vkaVar = blaVar.h;
                    vkaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = vkaVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            vkaVar.Q = null;
                        }
                        float f3 = (vkaVar.s / 2.0f) + ((-vkaVar.getMeasuredWidth()) / 2.0f) + ((i3 + vkaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (vkaVar.s / 2.0f) + ((-vkaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + vkaVar.n));
                        } else {
                            f2 = (vkaVar.s / 2.0f) + ((-vkaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + vkaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            vkaVar.e = f3;
                        } else {
                            vkaVar.e = cm.U1(f3, f2, f);
                        }
                        vkaVar.P = false;
                        vkaVar.invalidate();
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
                o36 o36Var = (o36) obj;
                if (i == 1) {
                    o36Var.O = true;
                    o36Var.d.getCurrentItem();
                    o36Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (o36Var.O) {
                        o36Var.O = false;
                    }
                    if (o36Var.x != o36Var.d.getCurrentItem()) {
                        o36Var.x = o36Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                aa8 aa8Var = (aa8) obj;
                if (i == 0) {
                    aa8Var.d(aa8Var.e.getCurrentItem(), 0);
                }
                x2d x2dVar = aa8Var.c;
                if (x2dVar != null) {
                    x2dVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                bla blaVar = (bla) obj;
                if (i == 1) {
                    blaVar.x = true;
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

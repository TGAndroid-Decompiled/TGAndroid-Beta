package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class kv implements jnc {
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
                gz7 gz7Var = (gz7) obj;
                LinearLayout linearLayout = gz7Var.d;
                jnc jncVar = gz7Var.c;
                if (jncVar != null) {
                    jncVar.a(i);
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
                ((uvb) obj).c0.invalidate();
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
                gz7 gz7Var = (gz7) obj;
                gz7Var.h = i;
                gz7Var.n = f;
                if (gz7Var.d.getChildAt(i) != null) {
                    gz7Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    gz7Var.invalidate();
                    jnc jncVar = gz7Var.c;
                    if (jncVar != null) {
                        jncVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                px8 px8Var = (px8) obj;
                if (!px8Var.a && Math.abs(i - px8Var.x) == 1) {
                    int i6 = px8Var.x;
                    if (i > i6) {
                        px8Var.i(0, 1, 1);
                    } else if (i < i6) {
                        px8Var.i(1, 0, 0);
                        px8Var.i(2, 0, -1);
                    }
                }
                int i7 = px8Var.x;
                int i8 = px8Var.y;
                px8Var.x = i;
                px8Var.y = i2;
                if (i7 != i || i8 != i2) {
                    px8Var.I = true;
                    px8Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                c9a c9aVar = (c9a) obj;
                if (c9aVar.x) {
                    w8a w8aVar = c9aVar.h;
                    w8aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = w8aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            w8aVar.N = null;
                        }
                        float f3 = (w8aVar.s / 2.0f) + ((-w8aVar.getMeasuredWidth()) / 2.0f) + ((i3 + w8aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (w8aVar.s / 2.0f) + ((-w8aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + w8aVar.n));
                        } else {
                            f2 = (w8aVar.s / 2.0f) + ((-w8aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + w8aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            w8aVar.e = f3;
                        } else {
                            w8aVar.e = gl.S1(f3, f2, f);
                        }
                        w8aVar.M = false;
                        w8aVar.invalidate();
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
                gz7 gz7Var = (gz7) obj;
                if (i == 0) {
                    gz7Var.d(gz7Var.e.getCurrentItem(), 0);
                }
                jnc jncVar = gz7Var.c;
                if (jncVar != null) {
                    jncVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                c9a c9aVar = (c9a) obj;
                if (i == 1) {
                    c9aVar.x = true;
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

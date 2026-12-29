package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class uw implements yif {
    public final byte a;
    public final Object b;

    public uw(Object obj, byte b) {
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
                yw ywVar = (yw) obj;
                ywVar.x = i;
                ywVar.d.invalidate();
                return;
            case 1:
                og5 og5Var = (og5) obj;
                og5Var.k1.H0.k(i);
                ze5 ze5Var = og5Var.s4;
                ze5Var.N = ze5Var.P;
                ze5Var.O = ze5Var.Q;
                ze5Var.R = 0.0f;
                ze5Var.S = 1;
                ze5Var.invalidate();
                return;
            case 2:
                return;
            case 3:
                ((bz5) obj).L = i;
                return;
            case 4:
                l58 l58Var = (l58) obj;
                LinearLayout linearLayout = l58Var.d;
                yif yifVar = l58Var.c;
                if (yifVar != null) {
                    yifVar.a(i);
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
            case 5:
            case 6:
                return;
            default:
                ((ooe) obj).f0.invalidate();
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
                yw ywVar = (yw) obj;
                float measuredWidth = ywVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    ywVar.w = h50.c(ywVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    ywVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                return;
            case 2:
                pf5 pf5Var = (pf5) obj;
                pf5Var.p1 = i;
                pf5Var.o1 = f;
                pf5Var.A0();
                return;
            case 3:
                bz5 bz5Var = (bz5) obj;
                py0 py0Var = bz5Var.e;
                py0Var.b = f;
                py0Var.c = i;
                py0Var.invalidate();
                float measuredWidth2 = bz5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (bz5Var.L * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 4:
                l58 l58Var = (l58) obj;
                l58Var.h = i;
                l58Var.n = f;
                if (l58Var.d.getChildAt(i) != null) {
                    l58Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    l58Var.invalidate();
                    yif yifVar = l58Var.c;
                    if (yifVar != null) {
                        yifVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                a39 a39Var = (a39) obj;
                if (!a39Var.a && Math.abs(i - a39Var.x) == 1) {
                    int i6 = a39Var.x;
                    if (i > i6) {
                        a39Var.i(0, 1, 1);
                    } else if (i < i6) {
                        a39Var.i(1, 0, 0);
                        a39Var.i(2, 0, -1);
                    }
                }
                int i7 = a39Var.x;
                int i8 = a39Var.y;
                a39Var.x = i;
                a39Var.y = i2;
                if (i7 != i || i8 != i2) {
                    a39Var.L = true;
                    a39Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 6:
                dea deaVar = (dea) obj;
                if (deaVar.x) {
                    xda xdaVar = deaVar.h;
                    xdaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = xdaVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            xdaVar.Q = null;
                        }
                        float f3 = (xdaVar.s / 2.0f) + ((-xdaVar.getMeasuredWidth()) / 2.0f) + ((i3 + xdaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (xdaVar.s / 2.0f) + ((-xdaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + xdaVar.n));
                        } else {
                            f2 = (xdaVar.s / 2.0f) + ((-xdaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + xdaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            xdaVar.e = f3;
                        } else {
                            xdaVar.e = nm.V1(f3, f2, f);
                        }
                        xdaVar.P = false;
                        xdaVar.invalidate();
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
            case 1:
            case 2:
                return;
            case 3:
                bz5 bz5Var = (bz5) obj;
                if (i == 1) {
                    bz5Var.O = true;
                    bz5Var.d.getCurrentItem();
                    bz5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (bz5Var.O) {
                        bz5Var.O = false;
                    }
                    if (bz5Var.x != bz5Var.d.getCurrentItem()) {
                        bz5Var.x = bz5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 4:
                l58 l58Var = (l58) obj;
                if (i == 0) {
                    l58Var.d(l58Var.e.getCurrentItem(), 0);
                }
                yif yifVar = l58Var.c;
                if (yifVar != null) {
                    yifVar.c(i);
                    return;
                }
                return;
            case 5:
                return;
            case 6:
                dea deaVar = (dea) obj;
                if (i == 1) {
                    deaVar.x = true;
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

    private final void g(int i) {
    }

    private final void h(int i) {
    }

    private final void k(int i) {
    }

    private final void l(int i) {
    }

    private final void m(int i) {
    }

    private final void i(float f, int i, int i2) {
    }

    private final void j(float f, int i, int i2) {
    }
}

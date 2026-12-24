package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class iw implements wvc {
    public final byte a;
    public final Object b;

    public iw(Object obj, byte b) {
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
                mw mwVar = (mw) obj;
                mwVar.x = i;
                mwVar.d.invalidate();
                return;
            case 1:
                ((wy5) obj).I = i;
                return;
            case 2:
                c58 c58Var = (c58) obj;
                LinearLayout linearLayout = c58Var.d;
                wvc wvcVar = c58Var.c;
                if (wvcVar != null) {
                    wvcVar.a(i);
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
                ((k3c) obj).c0.invalidate();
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
                mw mwVar = (mw) obj;
                float measuredWidth = mwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    mwVar.w = o40.c(mwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    mwVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                wy5 wy5Var = (wy5) obj;
                dy0 dy0Var = wy5Var.e;
                dy0Var.b = f;
                dy0Var.c = i;
                dy0Var.invalidate();
                float measuredWidth2 = wy5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (wy5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                c58 c58Var = (c58) obj;
                c58Var.h = i;
                c58Var.n = f;
                if (c58Var.d.getChildAt(i) != null) {
                    c58Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    c58Var.invalidate();
                    wvc wvcVar = c58Var.c;
                    if (wvcVar != null) {
                        wvcVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                p39 p39Var = (p39) obj;
                if (!p39Var.a && Math.abs(i - p39Var.x) == 1) {
                    int i6 = p39Var.x;
                    if (i > i6) {
                        p39Var.i(0, 1, 1);
                    } else if (i < i6) {
                        p39Var.i(1, 0, 0);
                        p39Var.i(2, 0, -1);
                    }
                }
                int i7 = p39Var.x;
                int i8 = p39Var.y;
                p39Var.x = i;
                p39Var.y = i2;
                if (i7 != i || i8 != i2) {
                    p39Var.I = true;
                    p39Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                dfa dfaVar = (dfa) obj;
                if (dfaVar.x) {
                    xea xeaVar = dfaVar.h;
                    xeaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = xeaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            xeaVar.N = null;
                        }
                        float f3 = (xeaVar.s / 2.0f) + ((-xeaVar.getMeasuredWidth()) / 2.0f) + ((i3 + xeaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (xeaVar.s / 2.0f) + ((-xeaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + xeaVar.n));
                        } else {
                            f2 = (xeaVar.s / 2.0f) + ((-xeaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + xeaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            xeaVar.e = f3;
                        } else {
                            xeaVar.e = bm.V1(f3, f2, f);
                        }
                        xeaVar.M = false;
                        xeaVar.invalidate();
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
                wy5 wy5Var = (wy5) obj;
                if (i == 1) {
                    wy5Var.L = true;
                    wy5Var.d.getCurrentItem();
                    wy5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (wy5Var.L) {
                        wy5Var.L = false;
                    }
                    if (wy5Var.x != wy5Var.d.getCurrentItem()) {
                        wy5Var.x = wy5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                c58 c58Var = (c58) obj;
                if (i == 0) {
                    c58Var.d(c58Var.e.getCurrentItem(), 0);
                }
                wvc wvcVar = c58Var.c;
                if (wvcVar != null) {
                    wvcVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                dfa dfaVar = (dfa) obj;
                if (i == 1) {
                    dfaVar.x = true;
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

package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class iw implements psc {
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
                ((ly5) obj).I = i;
                return;
            case 2:
                n38 n38Var = (n38) obj;
                LinearLayout linearLayout = n38Var.d;
                psc pscVar = n38Var.c;
                if (pscVar != null) {
                    pscVar.a(i);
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
                ((a1c) obj).c0.invalidate();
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
                ly5 ly5Var = (ly5) obj;
                hy0 hy0Var = ly5Var.e;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                float measuredWidth2 = ly5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (ly5Var.I * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                n38 n38Var = (n38) obj;
                n38Var.h = i;
                n38Var.n = f;
                if (n38Var.d.getChildAt(i) != null) {
                    n38Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    n38Var.invalidate();
                    psc pscVar = n38Var.c;
                    if (pscVar != null) {
                        pscVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                e29 e29Var = (e29) obj;
                if (!e29Var.a && Math.abs(i - e29Var.x) == 1) {
                    int i6 = e29Var.x;
                    if (i > i6) {
                        e29Var.i(0, 1, 1);
                    } else if (i < i6) {
                        e29Var.i(1, 0, 0);
                        e29Var.i(2, 0, -1);
                    }
                }
                int i7 = e29Var.x;
                int i8 = e29Var.y;
                e29Var.x = i;
                e29Var.y = i2;
                if (i7 != i || i8 != i2) {
                    e29Var.I = true;
                    e29Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                hda hdaVar = (hda) obj;
                if (hdaVar.x) {
                    bda bdaVar = hdaVar.h;
                    bdaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = bdaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            bdaVar.N = null;
                        }
                        float f3 = (bdaVar.s / 2.0f) + ((-bdaVar.getMeasuredWidth()) / 2.0f) + ((i3 + bdaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (bdaVar.s / 2.0f) + ((-bdaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + bdaVar.n));
                        } else {
                            f2 = (bdaVar.s / 2.0f) + ((-bdaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + bdaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            bdaVar.e = f3;
                        } else {
                            bdaVar.e = bm.U1(f3, f2, f);
                        }
                        bdaVar.M = false;
                        bdaVar.invalidate();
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
                ly5 ly5Var = (ly5) obj;
                if (i == 1) {
                    ly5Var.L = true;
                    ly5Var.d.getCurrentItem();
                    ly5Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (ly5Var.L) {
                        ly5Var.L = false;
                    }
                    if (ly5Var.x != ly5Var.d.getCurrentItem()) {
                        ly5Var.x = ly5Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                n38 n38Var = (n38) obj;
                if (i == 0) {
                    n38Var.d(n38Var.e.getCurrentItem(), 0);
                }
                psc pscVar = n38Var.c;
                if (pscVar != null) {
                    pscVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                hda hdaVar = (hda) obj;
                if (i == 1) {
                    hdaVar.x = true;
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

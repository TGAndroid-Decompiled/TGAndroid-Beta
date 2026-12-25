package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;
public final class kx implements w3d {
    public final byte a;
    public final Object b;

    public kx(Object obj, byte b) {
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
                ox oxVar = (ox) obj;
                oxVar.x = i;
                oxVar.d.invalidate();
                return;
            case 1:
                ((t46) obj).L = i;
                return;
            case 2:
                qa8 qa8Var = (qa8) obj;
                LinearLayout linearLayout = qa8Var.d;
                w3d w3dVar = qa8Var.c;
                if (w3dVar != null) {
                    w3dVar.a(i);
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
                ((y9c) obj).f0.invalidate();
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
                ox oxVar = (ox) obj;
                float measuredWidth = oxVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    oxVar.w = y50.c(oxVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    oxVar.d.invalidate();
                    return;
                }
                return;
            case 1:
                t46 t46Var = (t46) obj;
                tz0 tz0Var = t46Var.e;
                tz0Var.b = f;
                tz0Var.c = i;
                tz0Var.invalidate();
                float measuredWidth2 = t46Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (t46Var.L * measuredWidth2)) / measuredWidth2);
                    return;
                }
                return;
            case 2:
                qa8 qa8Var = (qa8) obj;
                qa8Var.h = i;
                qa8Var.n = f;
                if (qa8Var.d.getChildAt(i) != null) {
                    qa8Var.d(i, (int) (linearLayout.getChildAt(i).getWidth() * f));
                    qa8Var.invalidate();
                    w3d w3dVar = qa8Var.c;
                    if (w3dVar != null) {
                        w3dVar.b(f, i, i2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                i99 i99Var = (i99) obj;
                if (!i99Var.a && Math.abs(i - i99Var.x) == 1) {
                    int i6 = i99Var.x;
                    if (i > i6) {
                        i99Var.i(0, 1, 1);
                    } else if (i < i6) {
                        i99Var.i(1, 0, 0);
                        i99Var.i(2, 0, -1);
                    }
                }
                int i7 = i99Var.x;
                int i8 = i99Var.y;
                i99Var.x = i;
                i99Var.y = i2;
                if (i7 != i || i8 != i2) {
                    i99Var.L = true;
                    i99Var.postInvalidateOnAnimation();
                    return;
                }
                return;
            case 4:
                tla tlaVar = (tla) obj;
                if (tlaVar.x) {
                    nla nlaVar = tlaVar.h;
                    nlaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = nlaVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            nlaVar.Q = null;
                        }
                        float f3 = (nlaVar.s / 2.0f) + ((-nlaVar.getMeasuredWidth()) / 2.0f) + ((i3 + nlaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (nlaVar.s / 2.0f) + ((-nlaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (i5 + nlaVar.n));
                        } else {
                            f2 = (nlaVar.s / 2.0f) + ((-nlaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (i4 + nlaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            nlaVar.e = f3;
                        } else {
                            nlaVar.e = cn.V1(f3, f2, f);
                        }
                        nlaVar.P = false;
                        nlaVar.invalidate();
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
                t46 t46Var = (t46) obj;
                if (i == 1) {
                    t46Var.O = true;
                    t46Var.d.getCurrentItem();
                    t46Var.d.getMeasuredWidth();
                    return;
                } else if (i == 0 || i == 2) {
                    if (t46Var.O) {
                        t46Var.O = false;
                    }
                    if (t46Var.x != t46Var.d.getCurrentItem()) {
                        t46Var.x = t46Var.d.getCurrentItem();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                qa8 qa8Var = (qa8) obj;
                if (i == 0) {
                    qa8Var.d(qa8Var.e.getCurrentItem(), 0);
                }
                w3d w3dVar = qa8Var.c;
                if (w3dVar != null) {
                    w3dVar.c(i);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                tla tlaVar = (tla) obj;
                if (i == 1) {
                    tlaVar.x = true;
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

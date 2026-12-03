package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class ks0 implements um5 {
    public final byte a;
    public final Object b;

    public ks0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(nkb nkbVar, RectF rectF) {
        byte b = this.a;
        nkbVar.b = true;
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        float min;
        View view;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ps0 ps0Var = (ps0) obj;
                RectF rectF2 = ps0Var.E;
                if (ps0Var.s == null) {
                    qs0 qs0Var = ps0Var.d;
                    sl0.a(qs0Var, canvas, rectF, qs0Var, ps0Var.c);
                    return;
                }
                ps0Var.i0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                qs0 qs0Var2 = ps0Var.d;
                fu fuVar = ps0Var.c;
                if (ps0Var.s == null) {
                    min = 1.0f;
                } else {
                    min = Math.min(1.0f, ps0Var.x / 0.22f);
                }
                sl0.b(qs0Var2, canvas, rectF, qs0Var2, fuVar, (int) (min * 255.0f));
                canvas.restore();
                return;
            case 1:
                ly0 ly0Var = (ly0) obj;
                ViewGroup viewGroup = ly0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == ly0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 2:
                ((wg1) obj).Z(canvas, rectF);
                return;
            case 3:
                x22 x22Var = (x22) obj;
                Paint paint = x22Var.d4;
                if (x22Var.d != null) {
                    yy yyVar = x22Var.f3;
                    float f = yyVar.h;
                    float f2 = yyVar.u;
                    float f3 = yyVar.i;
                    float max = Math.max(f2, rectF.bottom);
                    if (max > f2 && f3 > f) {
                        paint.setColor(x22Var.f4);
                        paint.setAlpha((int) (Color.alpha(x22Var.f4) * 1.0f));
                        canvas.drawRect(f, f2, f3, max, paint);
                    }
                    int childCount = x22Var.d.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = x22Var.d.getChildAt(i);
                        if (childAt instanceof l22) {
                            l22 l22Var = (l22) childAt;
                            k22 k22Var = l22Var.I;
                            if (l22Var.getVisibility() == 0 && l22Var.getAlpha() > 0.0f) {
                                if (yyVar.m) {
                                    canvas.save();
                                    float f4 = yyVar.u;
                                    canvas.clipRect(yyVar.h, f4, yyVar.i, Math.max(f4, rectF.bottom));
                                    sl0.c(canvas, rectF, l22Var, k22Var);
                                    canvas.restore();
                                } else {
                                    sl0.c(canvas, rectF, l22Var, k22Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 4:
                s44 s44Var = (s44) obj;
                f34 f34Var = s44Var.Q;
                sl0.a(f34Var, canvas, rectF, f34Var, s44Var);
                v14 v14Var = s44Var.i0;
                sl0.a(v14Var, canvas, rectF, v14Var, s44Var);
                a24 a24Var = s44Var.E0;
                sl0.a(a24Var, canvas, rectF, a24Var, s44Var);
                return;
            case 5:
                ((wg6) obj).e0(canvas, rectF);
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                mc9 mc9Var = premiumPreviewFragment.a;
                sl0.a(mc9Var, canvas, rectF, mc9Var, premiumPreviewFragment.e0);
                return;
            case 7:
                RectF rectF3 = ProfileActivity.a7;
                canvas.save();
                canvas.translate(-view.getScrollX(), -view.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                return;
            case 8:
                RectF rectF4 = ProfileActivity.a7;
                tx8 tx8Var = ((ProfileActivity) obj).d1;
                int i2 = tx8.R;
                tx8Var.P = true;
                tx8Var.draw(canvas);
                tx8Var.P = false;
                return;
            case 9:
                iv8 iv8Var = (iv8) obj;
                xk0 xk0Var = iv8Var.S2;
                if (xk0Var != null) {
                    xk0Var.e(canvas, rectF);
                    return;
                }
                yb9 yb9Var = iv8Var.H2;
                if (yb9Var != null) {
                    yb9Var.e(canvas, rectF);
                    return;
                }
                return;
            case 10:
                c7a c7aVar = (c7a) obj;
                mc9 mc9Var2 = c7aVar.j1;
                sl0.b(mc9Var2, canvas, rectF, mc9Var2, c7aVar.b, 255);
                return;
            case 11:
                zja zjaVar = (zja) obj;
                zia ziaVar = zjaVar.w1;
                sl0.a(ziaVar, canvas, rectF, ziaVar, zjaVar.b);
                return;
            default:
                ywc ywcVar = (ywc) obj;
                wa waVar = ywcVar.a;
                sl0.a(waVar, canvas, rectF, waVar, (ViewGroup) ywcVar.fragmentView);
                mwc mwcVar = ywcVar.e;
                if (mwcVar != null && ywcVar.n != null && mwcVar.getVisibility() == 0 && ywcVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(ywcVar.n.getX() + ywcVar.e.getLeft(), ywcVar.n.getY() + ywcVar.e.getTop());
                    canvas.concat(ywcVar.e.getMatrix());
                    if (ywcVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, ywcVar.e.getWidth(), ywcVar.e.getHeight(), (int) (ywcVar.e.getAlpha() * 255.0f));
                    }
                    ywcVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
        }
    }
}

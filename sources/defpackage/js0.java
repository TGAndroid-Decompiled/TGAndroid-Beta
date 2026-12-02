package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class js0 implements tm5 {
    public final byte a;
    public final Object b;

    public js0(Object obj, byte b) {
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
                os0 os0Var = (os0) obj;
                RectF rectF2 = os0Var.E;
                if (os0Var.s == null) {
                    ps0 ps0Var = os0Var.d;
                    rl0.a(ps0Var, canvas, rectF, ps0Var, os0Var.c);
                    return;
                }
                os0Var.i0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                ps0 ps0Var2 = os0Var.d;
                eu euVar = os0Var.c;
                if (os0Var.s == null) {
                    min = 1.0f;
                } else {
                    min = Math.min(1.0f, os0Var.x / 0.22f);
                }
                rl0.b(ps0Var2, canvas, rectF, ps0Var2, euVar, (int) (min * 255.0f));
                canvas.restore();
                return;
            case 1:
                ky0 ky0Var = (ky0) obj;
                ViewGroup viewGroup = ky0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == ky0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 2:
                ((vg1) obj).Z(canvas, rectF);
                return;
            case 3:
                w22 w22Var = (w22) obj;
                Paint paint = w22Var.d4;
                if (w22Var.d != null) {
                    xy xyVar = w22Var.f3;
                    float f = xyVar.h;
                    float f2 = xyVar.u;
                    float f3 = xyVar.i;
                    float max = Math.max(f2, rectF.bottom);
                    if (max > f2 && f3 > f) {
                        paint.setColor(w22Var.f4);
                        paint.setAlpha((int) (Color.alpha(w22Var.f4) * 1.0f));
                        canvas.drawRect(f, f2, f3, max, paint);
                    }
                    int childCount = w22Var.d.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = w22Var.d.getChildAt(i);
                        if (childAt instanceof k22) {
                            k22 k22Var = (k22) childAt;
                            j22 j22Var = k22Var.I;
                            if (k22Var.getVisibility() == 0 && k22Var.getAlpha() > 0.0f) {
                                if (xyVar.m) {
                                    canvas.save();
                                    float f4 = xyVar.u;
                                    canvas.clipRect(xyVar.h, f4, xyVar.i, Math.max(f4, rectF.bottom));
                                    rl0.c(canvas, rectF, k22Var, j22Var);
                                    canvas.restore();
                                } else {
                                    rl0.c(canvas, rectF, k22Var, j22Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 4:
                r44 r44Var = (r44) obj;
                e34 e34Var = r44Var.Q;
                rl0.a(e34Var, canvas, rectF, e34Var, r44Var);
                u14 u14Var = r44Var.i0;
                rl0.a(u14Var, canvas, rectF, u14Var, r44Var);
                z14 z14Var = r44Var.E0;
                rl0.a(z14Var, canvas, rectF, z14Var, r44Var);
                return;
            case 5:
                ((vg6) obj).e0(canvas, rectF);
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                mc9 mc9Var = premiumPreviewFragment.a;
                rl0.a(mc9Var, canvas, rectF, mc9Var, premiumPreviewFragment.e0);
                return;
            case 7:
                RectF rectF3 = ProfileActivity.Z6;
                canvas.save();
                canvas.translate(-view.getScrollX(), -view.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                return;
            case 8:
                RectF rectF4 = ProfileActivity.Z6;
                sx8 sx8Var = ((ProfileActivity) obj).d1;
                int i2 = sx8.R;
                sx8Var.P = true;
                sx8Var.draw(canvas);
                sx8Var.P = false;
                return;
            case 9:
                iv8 iv8Var = (iv8) obj;
                wk0 wk0Var = iv8Var.S2;
                if (wk0Var != null) {
                    wk0Var.e(canvas, rectF);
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
                rl0.b(mc9Var2, canvas, rectF, mc9Var2, c7aVar.b, 255);
                return;
            case 11:
                zja zjaVar = (zja) obj;
                zia ziaVar = zjaVar.w1;
                rl0.a(ziaVar, canvas, rectF, ziaVar, zjaVar.b);
                return;
            default:
                ywc ywcVar = (ywc) obj;
                wa waVar = ywcVar.a;
                rl0.a(waVar, canvas, rectF, waVar, (ViewGroup) ywcVar.fragmentView);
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

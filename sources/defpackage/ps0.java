package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class ps0 implements hn5 {
    public final byte a;
    public final Object b;

    public ps0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(imb imbVar, RectF rectF) {
        byte b = this.a;
        imbVar.b = true;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        float min;
        View view;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                us0 us0Var = (us0) obj;
                RectF rectF2 = us0Var.E;
                if (us0Var.s == null) {
                    vs0 vs0Var = us0Var.d;
                    yl0.a(vs0Var, canvas, rectF, vs0Var, us0Var.c);
                    return;
                }
                us0Var.i0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                vs0 vs0Var2 = us0Var.d;
                ku kuVar = us0Var.c;
                if (us0Var.s == null) {
                    min = 1.0f;
                } else {
                    min = Math.min(1.0f, us0Var.x / 0.22f);
                }
                yl0.b(vs0Var2, canvas, rectF, vs0Var2, kuVar, (int) (min * 255.0f));
                canvas.restore();
                return;
            case 1:
                qy0 qy0Var = (qy0) obj;
                ViewGroup viewGroup = qy0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == qy0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 2:
                ((bh1) obj).R(canvas, rectF);
                return;
            case 3:
                b32 b32Var = (b32) obj;
                Paint paint = b32Var.d4;
                if (b32Var.d != null) {
                    dz dzVar = b32Var.f3;
                    float f = dzVar.h;
                    float f2 = dzVar.u;
                    float f3 = dzVar.i;
                    float max = Math.max(f2, rectF.bottom);
                    if (max > f2 && f3 > f) {
                        paint.setColor(b32Var.f4);
                        paint.setAlpha((int) (Color.alpha(b32Var.f4) * 1.0f));
                        canvas.drawRect(f, f2, f3, max, paint);
                    }
                    int childCount = b32Var.d.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = b32Var.d.getChildAt(i);
                        if (childAt instanceof p22) {
                            p22 p22Var = (p22) childAt;
                            o22 o22Var = p22Var.I;
                            if (p22Var.getVisibility() == 0 && p22Var.getAlpha() > 0.0f) {
                                if (dzVar.m) {
                                    canvas.save();
                                    float f4 = dzVar.u;
                                    canvas.clipRect(dzVar.h, f4, dzVar.i, Math.max(f4, rectF.bottom));
                                    yl0.c(canvas, rectF, p22Var, o22Var);
                                    canvas.restore();
                                } else {
                                    yl0.c(canvas, rectF, p22Var, o22Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 4:
                w44 w44Var = (w44) obj;
                j34 j34Var = w44Var.Q;
                yl0.a(j34Var, canvas, rectF, j34Var, w44Var);
                z14 z14Var = w44Var.i0;
                yl0.a(z14Var, canvas, rectF, z14Var, w44Var);
                e24 e24Var = w44Var.E0;
                yl0.a(e24Var, canvas, rectF, e24Var, w44Var);
                return;
            case 5:
                ((lh6) obj).e0(canvas, rectF);
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ce9 ce9Var = premiumPreviewFragment.a;
                yl0.a(ce9Var, canvas, rectF, ce9Var, premiumPreviewFragment.e0);
                return;
            case 7:
                RectF rectF3 = ProfileActivity.s7;
                canvas.save();
                canvas.translate(-view.getScrollX(), -view.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                return;
            case 8:
                RectF rectF4 = ProfileActivity.s7;
                jz8 jz8Var = ((ProfileActivity) obj).d1;
                int i2 = jz8.R;
                jz8Var.P = true;
                jz8Var.draw(canvas);
                jz8Var.P = false;
                return;
            case 9:
                xw8 xw8Var = (xw8) obj;
                dl0 dl0Var = xw8Var.S2;
                if (dl0Var != null) {
                    dl0Var.f(canvas, rectF);
                    return;
                }
                od9 od9Var = xw8Var.H2;
                if (od9Var != null) {
                    od9Var.f(canvas, rectF);
                    return;
                }
                return;
            case 10:
                v8a v8aVar = (v8a) obj;
                ce9 ce9Var2 = v8aVar.j1;
                yl0.b(ce9Var2, canvas, rectF, ce9Var2, v8aVar.b, 255);
                return;
            case 11:
                qla qlaVar = (qla) obj;
                rka rkaVar = qlaVar.w1;
                yl0.a(rkaVar, canvas, rectF, rkaVar, qlaVar.b);
                return;
            default:
                wyc wycVar = (wyc) obj;
                ya yaVar = wycVar.a;
                yl0.a(yaVar, canvas, rectF, yaVar, (ViewGroup) wycVar.fragmentView);
                kyc kycVar = wycVar.e;
                if (kycVar != null && wycVar.n != null && kycVar.getVisibility() == 0 && wycVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(wycVar.n.getX() + wycVar.e.getLeft(), wycVar.n.getY() + wycVar.e.getTop());
                    canvas.concat(wycVar.e.getMatrix());
                    if (wycVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, wycVar.e.getWidth(), wycVar.e.getHeight(), (int) (wycVar.e.getAlpha() * 255.0f));
                    }
                    wycVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
        }
    }
}

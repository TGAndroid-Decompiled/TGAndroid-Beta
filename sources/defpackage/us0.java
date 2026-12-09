package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class us0 implements lo5 {
    public final byte a;
    public final Object b;

    public us0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(enb enbVar, RectF rectF) {
        byte b = this.a;
        enbVar.b = true;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        float min;
        View view;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zs0 zs0Var = (zs0) obj;
                RectF rectF2 = zs0Var.E;
                if (zs0Var.s == null) {
                    at0 at0Var = zs0Var.d;
                    dm0.a(at0Var, canvas, rectF, at0Var, zs0Var.c);
                    return;
                }
                zs0Var.i0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                at0 at0Var2 = zs0Var.d;
                pu puVar = zs0Var.c;
                if (zs0Var.s == null) {
                    min = 1.0f;
                } else {
                    min = Math.min(1.0f, zs0Var.x / 0.22f);
                }
                dm0.b(at0Var2, canvas, rectF, at0Var2, puVar, (int) (min * 255.0f));
                canvas.restore();
                return;
            case 1:
                vy0 vy0Var = (vy0) obj;
                ViewGroup viewGroup = vy0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == vy0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 2:
                ((fh1) obj).R(canvas, rectF);
                return;
            case 3:
                f32 f32Var = (f32) obj;
                Paint paint = f32Var.d4;
                if (f32Var.d != null) {
                    jz jzVar = f32Var.f3;
                    float f = jzVar.h;
                    float f2 = jzVar.u;
                    float f3 = jzVar.i;
                    float max = Math.max(f2, rectF.bottom);
                    if (max > f2 && f3 > f) {
                        paint.setColor(f32Var.f4);
                        paint.setAlpha((int) (Color.alpha(f32Var.f4) * 1.0f));
                        canvas.drawRect(f, f2, f3, max, paint);
                    }
                    int childCount = f32Var.d.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = f32Var.d.getChildAt(i);
                        if (childAt instanceof t22) {
                            t22 t22Var = (t22) childAt;
                            s22 s22Var = t22Var.I;
                            if (t22Var.getVisibility() == 0 && t22Var.getAlpha() > 0.0f) {
                                if (jzVar.m) {
                                    canvas.save();
                                    float f4 = jzVar.u;
                                    canvas.clipRect(jzVar.h, f4, jzVar.i, Math.max(f4, rectF.bottom));
                                    dm0.c(canvas, rectF, t22Var, s22Var);
                                    canvas.restore();
                                } else {
                                    dm0.c(canvas, rectF, t22Var, s22Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 4:
                a54 a54Var = (a54) obj;
                n34 n34Var = a54Var.Q;
                dm0.a(n34Var, canvas, rectF, n34Var, a54Var);
                e24 e24Var = a54Var.i0;
                dm0.a(e24Var, canvas, rectF, e24Var, a54Var);
                j24 j24Var = a54Var.E0;
                dm0.a(j24Var, canvas, rectF, j24Var, a54Var);
                return;
            case 5:
                ((qi6) obj).e0(canvas, rectF);
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                hf9 hf9Var = premiumPreviewFragment.a;
                dm0.a(hf9Var, canvas, rectF, hf9Var, premiumPreviewFragment.e0);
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
                r09 r09Var = ((ProfileActivity) obj).d1;
                int i2 = r09.R;
                r09Var.P = true;
                r09Var.draw(canvas);
                r09Var.P = false;
                return;
            case 9:
                dy8 dy8Var = (dy8) obj;
                il0 il0Var = dy8Var.S2;
                if (il0Var != null) {
                    il0Var.f(canvas, rectF);
                    return;
                }
                te9 te9Var = dy8Var.H2;
                if (te9Var != null) {
                    te9Var.f(canvas, rectF);
                    return;
                }
                return;
            case 10:
                q9a q9aVar = (q9a) obj;
                hf9 hf9Var2 = q9aVar.j1;
                dm0.b(hf9Var2, canvas, rectF, hf9Var2, q9aVar.b, 255);
                return;
            case 11:
                nma nmaVar = (nma) obj;
                nla nlaVar = nmaVar.w1;
                dm0.a(nlaVar, canvas, rectF, nlaVar, nmaVar.b);
                return;
            default:
                ozc ozcVar = (ozc) obj;
                za zaVar = ozcVar.a;
                dm0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) ozcVar.fragmentView);
                czc czcVar = ozcVar.e;
                if (czcVar != null && ozcVar.n != null && czcVar.getVisibility() == 0 && ozcVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(ozcVar.n.getX() + ozcVar.e.getLeft(), ozcVar.n.getY() + ozcVar.e.getTop());
                    canvas.concat(ozcVar.e.getMatrix());
                    if (ozcVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, ozcVar.e.getWidth(), ozcVar.e.getHeight(), (int) (ozcVar.e.getAlpha() * 255.0f));
                    }
                    ozcVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
        }
    }
}

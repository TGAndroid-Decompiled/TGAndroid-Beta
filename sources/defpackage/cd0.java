package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class cd0 implements np5 {
    public final byte a;
    public final Object b;

    public cd0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(epb epbVar, RectF rectF) {
        byte b = this.a;
        epbVar.b = true;
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        int i;
        float f;
        View view;
        byte b = this.a;
        float f2 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                qd0 qd0Var = (qd0) obj;
                Paint paint = qd0Var.b0;
                paint.setColor(qd0Var.getThemedColor(yle.U6));
                canvas.drawRect(rectF, paint);
                if (!qd0Var.W) {
                    hd0 hd0Var = qd0Var.a;
                    b95 b95Var = hd0Var.d;
                    b95 b95Var2 = hd0Var.e;
                    qd0 qd0Var2 = hd0Var.S;
                    if (hd0Var.h != null && !Float.isNaN(hd0Var.L)) {
                        canvas.save();
                        canvas.translate(hd0Var.J, hd0Var.K);
                        canvas.clipRect(0.0f, (-i) / 2.0f, hd0Var.getMeasuredWidth(), (((qd0Var2.d - qd0Var2.c) / 2.0f) * qd0Var2.I) + hd0Var.getMeasuredHeight());
                        float M = nm.M(50.0f);
                        if (hd0Var.f != 1.0f) {
                            b95Var2.c.setAlpha(255);
                            f = M;
                            hd0Var.a(canvas, hd0Var.H, hd0Var.I, f, hd0Var.y, b95Var2.c);
                        } else {
                            f = M;
                        }
                        b95Var.c.setAlpha((int) (hd0Var.f * 255.0f));
                        hd0Var.a(canvas, hd0Var.H, hd0Var.I, f, hd0Var.y, b95Var.c);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                kt0 kt0Var = (kt0) obj;
                RectF rectF2 = kt0Var.H;
                if (kt0Var.s == null) {
                    lt0 lt0Var = kt0Var.d;
                    vm0.a(lt0Var, canvas, rectF, lt0Var, kt0Var.c);
                    return;
                }
                kt0Var.q0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                lt0 lt0Var2 = kt0Var.d;
                p8a p8aVar = kt0Var.c;
                if (kt0Var.s != null) {
                    f2 = Math.min(1.0f, kt0Var.x / 0.22f);
                }
                vm0.b(lt0Var2, canvas, rectF, lt0Var2, p8aVar, (int) (f2 * 255.0f));
                canvas.restore();
                return;
            case 2:
                dz0 dz0Var = (dz0) obj;
                ViewGroup viewGroup = dz0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == dz0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 3:
                ((ch1) obj).Q(canvas, rectF);
                return;
            case 4:
                w22 w22Var = (w22) obj;
                Paint paint2 = w22Var.g4;
                if (w22Var.d != null) {
                    yz yzVar = w22Var.i3;
                    float f3 = yzVar.h;
                    float f4 = yzVar.u;
                    float f5 = yzVar.i;
                    float max = Math.max(f4, rectF.bottom);
                    if (max > f4 && f5 > f3) {
                        paint2.setColor(w22Var.i4);
                        paint2.setAlpha((int) (Color.alpha(w22Var.i4) * 1.0f));
                        canvas.drawRect(f3, f4, f5, max, paint2);
                    }
                    int childCount = w22Var.d.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = w22Var.d.getChildAt(i2);
                        if (childAt instanceof k22) {
                            k22 k22Var = (k22) childAt;
                            j22 j22Var = k22Var.L;
                            if (k22Var.getVisibility() == 0 && k22Var.getAlpha() > 0.0f) {
                                if (yzVar.m) {
                                    canvas.save();
                                    float f6 = yzVar.u;
                                    canvas.clipRect(yzVar.h, f6, yzVar.i, Math.max(f6, rectF.bottom));
                                    vm0.c(canvas, rectF, k22Var, j22Var);
                                    canvas.restore();
                                } else {
                                    vm0.c(canvas, rectF, k22Var, j22Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                u54 u54Var = (u54) obj;
                i44 i44Var = u54Var.T;
                vm0.a(i44Var, canvas, rectF, i44Var, u54Var);
                k34 k34Var = u54Var.l0;
                vm0.a(k34Var, canvas, rectF, k34Var, u54Var);
                k34 k34Var2 = u54Var.H0;
                vm0.a(k34Var2, canvas, rectF, k34Var2, u54Var);
                return;
            case 6:
                ((lk6) obj).m0(canvas, rectF);
                return;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ch9 ch9Var = premiumPreviewFragment.a;
                vm0.a(ch9Var, canvas, rectF, ch9Var, premiumPreviewFragment.h0);
                return;
            case 8:
                RectF rectF3 = ProfileActivity.o7;
                canvas.save();
                canvas.translate(-view.getScrollX(), -view.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                return;
            case 9:
                RectF rectF4 = ProfileActivity.o7;
                m29 m29Var = ((ProfileActivity) obj).g1;
                int i3 = m29.V;
                m29Var.S = true;
                m29Var.draw(canvas);
                m29Var.S = false;
                return;
            case 10:
                g09 g09Var = (g09) obj;
                vl0 vl0Var = g09Var.V2;
                if (vl0Var != null) {
                    vl0Var.e(canvas, rectF);
                    return;
                }
                og9 og9Var = g09Var.K2;
                if (og9Var != null) {
                    og9Var.e(canvas, rectF);
                    return;
                }
                return;
            case 11:
                uba ubaVar = (uba) obj;
                ch9 ch9Var2 = ubaVar.m1;
                vm0.b(ch9Var2, canvas, rectF, ch9Var2, ubaVar.b, 255);
                return;
            case 12:
                noa noaVar = (noa) obj;
                ona onaVar = noaVar.z1;
                vm0.a(onaVar, canvas, rectF, onaVar, noaVar.b);
                return;
            case 13:
                wrf wrfVar = (wrf) obj;
                xa xaVar = wrfVar.a;
                vm0.a(xaVar, canvas, rectF, xaVar, (ViewGroup) wrfVar.fragmentView);
                jrf jrfVar = wrfVar.e;
                if (jrfVar != null && wrfVar.n != null && jrfVar.getVisibility() == 0 && wrfVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(wrfVar.n.getX() + wrfVar.e.getLeft(), wrfVar.n.getY() + wrfVar.e.getTop());
                    canvas.concat(wrfVar.e.getMatrix());
                    if (wrfVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, wrfVar.e.getWidth(), wrfVar.e.getHeight(), (int) (wrfVar.e.getAlpha() * 255.0f));
                    }
                    wrfVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
            case 14:
                ((gvf) obj).w.draw(canvas);
                return;
            default:
                ((xvf) obj).r.draw(canvas);
                return;
        }
    }
}

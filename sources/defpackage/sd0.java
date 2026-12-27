package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class sd0 implements av5 {
    public final byte a;
    public final Object b;

    public sd0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(tyb tybVar, RectF rectF) {
        byte b = this.a;
        tybVar.b = true;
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
                ge0 ge0Var = (ge0) obj;
                Paint paint = ge0Var.b0;
                paint.setColor(ge0Var.getThemedColor(ord.U6));
                canvas.drawRect(rectF, paint);
                if (!ge0Var.W) {
                    xd0 xd0Var = ge0Var.a;
                    dd5 dd5Var = xd0Var.d;
                    dd5 dd5Var2 = xd0Var.e;
                    ge0 ge0Var2 = xd0Var.S;
                    if (xd0Var.h != null && !Float.isNaN(xd0Var.L)) {
                        canvas.save();
                        canvas.translate(xd0Var.J, xd0Var.K);
                        canvas.clipRect(0.0f, (-i) / 2.0f, xd0Var.getMeasuredWidth(), (((ge0Var2.d - ge0Var2.c) / 2.0f) * ge0Var2.I) + xd0Var.getMeasuredHeight());
                        float M = an.M(50.0f);
                        if (xd0Var.f != 1.0f) {
                            dd5Var2.c.setAlpha(255);
                            f = M;
                            xd0Var.a(canvas, xd0Var.H, xd0Var.I, f, xd0Var.y, dd5Var2.c);
                        } else {
                            f = M;
                        }
                        dd5Var.c.setAlpha((int) (xd0Var.f * 255.0f));
                        xd0Var.a(canvas, xd0Var.H, xd0Var.I, f, xd0Var.y, dd5Var.c);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                iu0 iu0Var = (iu0) obj;
                RectF rectF2 = iu0Var.H;
                if (iu0Var.s == null) {
                    ju0 ju0Var = iu0Var.d;
                    rn0.a(ju0Var, canvas, rectF, ju0Var, iu0Var.c);
                    return;
                }
                iu0Var.q0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                ju0 ju0Var2 = iu0Var.d;
                pga pgaVar = iu0Var.c;
                if (iu0Var.s != null) {
                    f2 = Math.min(1.0f, iu0Var.x / 0.22f);
                }
                rn0.b(ju0Var2, canvas, rectF, ju0Var2, pgaVar, (int) (f2 * 255.0f));
                canvas.restore();
                return;
            case 2:
                d01 d01Var = (d01) obj;
                ViewGroup viewGroup = d01Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == d01Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 3:
                ((si1) obj).R(canvas, rectF);
                return;
            case 4:
                t42 t42Var = (t42) obj;
                Paint paint2 = t42Var.g4;
                if (t42Var.d != null) {
                    n00 n00Var = t42Var.i3;
                    float f3 = n00Var.h;
                    float f4 = n00Var.u;
                    float f5 = n00Var.i;
                    float max = Math.max(f4, rectF.bottom);
                    if (max > f4 && f5 > f3) {
                        paint2.setColor(t42Var.i4);
                        paint2.setAlpha((int) (Color.alpha(t42Var.i4) * 1.0f));
                        canvas.drawRect(f3, f4, f5, max, paint2);
                    }
                    int childCount = t42Var.d.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = t42Var.d.getChildAt(i2);
                        if (childAt instanceof h42) {
                            h42 h42Var = (h42) childAt;
                            g42 g42Var = h42Var.L;
                            if (h42Var.getVisibility() == 0 && h42Var.getAlpha() > 0.0f) {
                                if (n00Var.m) {
                                    canvas.save();
                                    float f6 = n00Var.u;
                                    canvas.clipRect(n00Var.h, f6, n00Var.i, Math.max(f6, rectF.bottom));
                                    rn0.c(canvas, rectF, h42Var, g42Var);
                                    canvas.restore();
                                } else {
                                    rn0.c(canvas, rectF, h42Var, g42Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                j94 j94Var = (j94) obj;
                w74 w74Var = j94Var.T;
                rn0.a(w74Var, canvas, rectF, w74Var, j94Var);
                o64 o64Var = j94Var.l0;
                rn0.a(o64Var, canvas, rectF, o64Var, j94Var);
                t64 t64Var = j94Var.H0;
                rn0.a(t64Var, canvas, rectF, t64Var, j94Var);
                return;
            case 6:
                ((xp6) obj).m0(canvas, rectF);
                return;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                oo9 oo9Var = premiumPreviewFragment.a;
                rn0.a(oo9Var, canvas, rectF, oo9Var, premiumPreviewFragment.h0);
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
                p99 p99Var = ((ProfileActivity) obj).g1;
                int i3 = p99.V;
                p99Var.S = true;
                p99Var.draw(canvas);
                p99Var.S = false;
                return;
            case 10:
                c79 c79Var = (c79) obj;
                rm0 rm0Var = c79Var.V2;
                if (rm0Var != null) {
                    rm0Var.e(canvas, rectF);
                    return;
                }
                ao9 ao9Var = c79Var.K2;
                if (ao9Var != null) {
                    ao9Var.e(canvas, rectF);
                    return;
                }
                return;
            case 11:
                vja vjaVar = (vja) obj;
                oo9 oo9Var2 = vjaVar.m1;
                rn0.b(oo9Var2, canvas, rectF, oo9Var2, vjaVar.b, 255);
                return;
            case 12:
                bxa bxaVar = (bxa) obj;
                cwa cwaVar = bxaVar.z1;
                rn0.a(cwaVar, canvas, rectF, cwaVar, bxaVar.b);
                return;
            case 13:
                pxe pxeVar = (pxe) obj;
                za zaVar = pxeVar.a;
                rn0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) pxeVar.fragmentView);
                cxe cxeVar = pxeVar.e;
                if (cxeVar != null && pxeVar.n != null && cxeVar.getVisibility() == 0 && pxeVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(pxeVar.n.getX() + pxeVar.e.getLeft(), pxeVar.n.getY() + pxeVar.e.getTop());
                    canvas.concat(pxeVar.e.getMatrix());
                    if (pxeVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, pxeVar.e.getWidth(), pxeVar.e.getHeight(), (int) (pxeVar.e.getAlpha() * 255.0f));
                    }
                    pxeVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
            case 14:
                ((c1f) obj).w.draw(canvas);
                return;
            default:
                ((r1f) obj).r.draw(canvas);
                return;
        }
    }
}

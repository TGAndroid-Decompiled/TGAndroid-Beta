package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class ud0 implements jv5 {
    public final byte a;
    public final Object b;

    public ud0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(zyb zybVar, RectF rectF) {
        byte b = this.a;
        zybVar.b = true;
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
                ie0 ie0Var = (ie0) obj;
                Paint paint = ie0Var.b0;
                paint.setColor(ie0Var.getThemedColor(l8c.U6));
                canvas.drawRect(rectF, paint);
                if (!ie0Var.W) {
                    zd0 zd0Var = ie0Var.a;
                    jd5 jd5Var = zd0Var.d;
                    jd5 jd5Var2 = zd0Var.e;
                    ie0 ie0Var2 = zd0Var.S;
                    if (zd0Var.h != null && !Float.isNaN(zd0Var.L)) {
                        canvas.save();
                        canvas.translate(zd0Var.J, zd0Var.K);
                        canvas.clipRect(0.0f, (-i) / 2.0f, zd0Var.getMeasuredWidth(), (((ie0Var2.d - ie0Var2.c) / 2.0f) * ie0Var2.I) + zd0Var.getMeasuredHeight());
                        float M = cn.M(50.0f);
                        if (zd0Var.f != 1.0f) {
                            jd5Var2.c.setAlpha(255);
                            f = M;
                            zd0Var.a(canvas, zd0Var.H, zd0Var.I, f, zd0Var.y, jd5Var2.c);
                        } else {
                            f = M;
                        }
                        jd5Var.c.setAlpha((int) (zd0Var.f * 255.0f));
                        zd0Var.a(canvas, zd0Var.H, zd0Var.I, f, zd0Var.y, jd5Var.c);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                nu0 nu0Var = (nu0) obj;
                RectF rectF2 = nu0Var.H;
                if (nu0Var.s == null) {
                    ou0 ou0Var = nu0Var.d;
                    vn0.a(ou0Var, canvas, rectF, ou0Var, nu0Var.c);
                    return;
                }
                nu0Var.p0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                ou0 ou0Var2 = nu0Var.d;
                wga wgaVar = nu0Var.c;
                if (nu0Var.s != null) {
                    f2 = Math.min(1.0f, nu0Var.x / 0.22f);
                }
                vn0.b(ou0Var2, canvas, rectF, ou0Var2, wgaVar, (int) (f2 * 255.0f));
                canvas.restore();
                return;
            case 2:
                i01 i01Var = (i01) obj;
                ViewGroup viewGroup = i01Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == i01Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 3:
                ((yi1) obj).R(canvas, rectF);
                return;
            case 4:
                a52 a52Var = (a52) obj;
                Paint paint2 = a52Var.g4;
                if (a52Var.d != null) {
                    p00 p00Var = a52Var.i3;
                    float f3 = p00Var.h;
                    float f4 = p00Var.u;
                    float f5 = p00Var.i;
                    float max = Math.max(f4, rectF.bottom);
                    if (max > f4 && f5 > f3) {
                        paint2.setColor(a52Var.i4);
                        paint2.setAlpha((int) (Color.alpha(a52Var.i4) * 1.0f));
                        canvas.drawRect(f3, f4, f5, max, paint2);
                    }
                    int childCount = a52Var.d.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = a52Var.d.getChildAt(i2);
                        if (childAt instanceof o42) {
                            o42 o42Var = (o42) childAt;
                            n42 n42Var = o42Var.L;
                            if (o42Var.getVisibility() == 0 && o42Var.getAlpha() > 0.0f) {
                                if (p00Var.m) {
                                    canvas.save();
                                    float f6 = p00Var.u;
                                    canvas.clipRect(p00Var.h, f6, p00Var.i, Math.max(f6, rectF.bottom));
                                    vn0.c(canvas, rectF, o42Var, n42Var);
                                    canvas.restore();
                                } else {
                                    vn0.c(canvas, rectF, o42Var, n42Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                p94 p94Var = (p94) obj;
                c84 c84Var = p94Var.T;
                vn0.a(c84Var, canvas, rectF, c84Var, p94Var);
                u64 u64Var = p94Var.l0;
                vn0.a(u64Var, canvas, rectF, u64Var, p94Var);
                z64 z64Var = p94Var.H0;
                vn0.a(z64Var, canvas, rectF, z64Var, p94Var);
                return;
            case 6:
                ((eq6) obj).l0(canvas, rectF);
                return;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                uo9 uo9Var = premiumPreviewFragment.a;
                vn0.a(uo9Var, canvas, rectF, uo9Var, premiumPreviewFragment.h0);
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
                t99 t99Var = ((ProfileActivity) obj).g1;
                int i3 = t99.V;
                t99Var.S = true;
                t99Var.draw(canvas);
                t99Var.S = false;
                return;
            case 10:
                h79 h79Var = (h79) obj;
                vm0 vm0Var = h79Var.V2;
                if (vm0Var != null) {
                    vm0Var.e(canvas, rectF);
                    return;
                }
                go9 go9Var = h79Var.K2;
                if (go9Var != null) {
                    go9Var.e(canvas, rectF);
                    return;
                }
                return;
            case 11:
                cka ckaVar = (cka) obj;
                uo9 uo9Var2 = ckaVar.m1;
                vn0.b(uo9Var2, canvas, rectF, uo9Var2, ckaVar.b, 255);
                return;
            case 12:
                jxa jxaVar = (jxa) obj;
                kwa kwaVar = jxaVar.z1;
                vn0.a(kwaVar, canvas, rectF, kwaVar, jxaVar.b);
                return;
            case 13:
                ied iedVar = (ied) obj;
                za zaVar = iedVar.a;
                vn0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) iedVar.fragmentView);
                wdd wddVar = iedVar.e;
                if (wddVar != null && iedVar.n != null && wddVar.getVisibility() == 0 && iedVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(iedVar.n.getX() + iedVar.e.getLeft(), iedVar.n.getY() + iedVar.e.getTop());
                    canvas.concat(iedVar.e.getMatrix());
                    if (iedVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, iedVar.e.getWidth(), iedVar.e.getHeight(), (int) (iedVar.e.getAlpha() * 255.0f));
                    }
                    iedVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
            case 14:
                ((thd) obj).w.draw(canvas);
                return;
            default:
                ((jid) obj).r.draw(canvas);
                return;
        }
    }
}

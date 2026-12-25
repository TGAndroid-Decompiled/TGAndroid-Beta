package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class ud0 implements fv5 {
    public final byte a;
    public final Object b;

    public ud0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(txb txbVar, RectF rectF) {
        byte b = this.a;
        txbVar.b = true;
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
                paint.setColor(ie0Var.getThemedColor(d7c.U6));
                canvas.drawRect(rectF, paint);
                if (!ie0Var.W) {
                    zd0 zd0Var = ie0Var.a;
                    gd5 gd5Var = zd0Var.d;
                    gd5 gd5Var2 = zd0Var.e;
                    ie0 ie0Var2 = zd0Var.S;
                    if (zd0Var.h != null && !Float.isNaN(zd0Var.L)) {
                        canvas.save();
                        canvas.translate(zd0Var.J, zd0Var.K);
                        canvas.clipRect(0.0f, (-i) / 2.0f, zd0Var.getMeasuredWidth(), (((ie0Var2.d - ie0Var2.c) / 2.0f) * ie0Var2.I) + zd0Var.getMeasuredHeight());
                        float M = cn.M(50.0f);
                        if (zd0Var.f != 1.0f) {
                            gd5Var2.c.setAlpha(255);
                            f = M;
                            zd0Var.a(canvas, zd0Var.H, zd0Var.I, f, zd0Var.y, gd5Var2.c);
                        } else {
                            f = M;
                        }
                        gd5Var.c.setAlpha((int) (zd0Var.f * 255.0f));
                        zd0Var.a(canvas, zd0Var.H, zd0Var.I, f, zd0Var.y, gd5Var.c);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                mu0 mu0Var = (mu0) obj;
                RectF rectF2 = mu0Var.H;
                if (mu0Var.s == null) {
                    nu0 nu0Var = mu0Var.d;
                    un0.a(nu0Var, canvas, rectF, nu0Var, mu0Var.c);
                    return;
                }
                mu0Var.p0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                nu0 nu0Var2 = mu0Var.d;
                xfa xfaVar = mu0Var.c;
                if (mu0Var.s != null) {
                    f2 = Math.min(1.0f, mu0Var.x / 0.22f);
                }
                un0.b(nu0Var2, canvas, rectF, nu0Var2, xfaVar, (int) (f2 * 255.0f));
                canvas.restore();
                return;
            case 2:
                h01 h01Var = (h01) obj;
                ViewGroup viewGroup = h01Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == h01Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 3:
                ((wi1) obj).R(canvas, rectF);
                return;
            case 4:
                y42 y42Var = (y42) obj;
                Paint paint2 = y42Var.g4;
                if (y42Var.d != null) {
                    p00 p00Var = y42Var.i3;
                    float f3 = p00Var.h;
                    float f4 = p00Var.u;
                    float f5 = p00Var.i;
                    float max = Math.max(f4, rectF.bottom);
                    if (max > f4 && f5 > f3) {
                        paint2.setColor(y42Var.i4);
                        paint2.setAlpha((int) (Color.alpha(y42Var.i4) * 1.0f));
                        canvas.drawRect(f3, f4, f5, max, paint2);
                    }
                    int childCount = y42Var.d.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = y42Var.d.getChildAt(i2);
                        if (childAt instanceof m42) {
                            m42 m42Var = (m42) childAt;
                            l42 l42Var = m42Var.L;
                            if (m42Var.getVisibility() == 0 && m42Var.getAlpha() > 0.0f) {
                                if (p00Var.m) {
                                    canvas.save();
                                    float f6 = p00Var.u;
                                    canvas.clipRect(p00Var.h, f6, p00Var.i, Math.max(f6, rectF.bottom));
                                    un0.c(canvas, rectF, m42Var, l42Var);
                                    canvas.restore();
                                } else {
                                    un0.c(canvas, rectF, m42Var, l42Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                n94 n94Var = (n94) obj;
                a84 a84Var = n94Var.T;
                un0.a(a84Var, canvas, rectF, a84Var, n94Var);
                s64 s64Var = n94Var.l0;
                un0.a(s64Var, canvas, rectF, s64Var, n94Var);
                x64 x64Var = n94Var.H0;
                un0.a(x64Var, canvas, rectF, x64Var, n94Var);
                return;
            case 6:
                ((bq6) obj).l0(canvas, rectF);
                return;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                un9 un9Var = premiumPreviewFragment.a;
                un0.a(un9Var, canvas, rectF, un9Var, premiumPreviewFragment.h0);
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
                u89 u89Var = ((ProfileActivity) obj).g1;
                int i3 = u89.V;
                u89Var.S = true;
                u89Var.draw(canvas);
                u89Var.S = false;
                return;
            case 10:
                i69 i69Var = (i69) obj;
                um0 um0Var = i69Var.V2;
                if (um0Var != null) {
                    um0Var.e(canvas, rectF);
                    return;
                }
                gn9 gn9Var = i69Var.K2;
                if (gn9Var != null) {
                    gn9Var.e(canvas, rectF);
                    return;
                }
                return;
            case 11:
                cja cjaVar = (cja) obj;
                un9 un9Var2 = cjaVar.m1;
                un0.b(un9Var2, canvas, rectF, un9Var2, cjaVar.b, 255);
                return;
            case 12:
                jwa jwaVar = (jwa) obj;
                kva kvaVar = jwaVar.z1;
                un0.a(kvaVar, canvas, rectF, kvaVar, jwaVar.b);
                return;
            case 13:
                ycd ycdVar = (ycd) obj;
                za zaVar = ycdVar.a;
                un0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) ycdVar.fragmentView);
                lcd lcdVar = ycdVar.e;
                if (lcdVar != null && ycdVar.n != null && lcdVar.getVisibility() == 0 && ycdVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(ycdVar.n.getX() + ycdVar.e.getLeft(), ycdVar.n.getY() + ycdVar.e.getTop());
                    canvas.concat(ycdVar.e.getMatrix());
                    if (ycdVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, ycdVar.e.getWidth(), ycdVar.e.getHeight(), (int) (ycdVar.e.getAlpha() * 255.0f));
                    }
                    ycdVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
            case 14:
                ((kgd) obj).w.draw(canvas);
                return;
            default:
                ((ahd) obj).r.draw(canvas);
                return;
        }
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class jc0 implements vp5 {
    public final byte a;
    public final Object b;

    public jc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(erb erbVar, RectF rectF) {
        byte b = this.a;
        erbVar.b = true;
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
                xc0 xc0Var = (xc0) obj;
                Paint paint = xc0Var.Y;
                paint.setColor(xc0Var.getThemedColor(p0c.U6));
                canvas.drawRect(rectF, paint);
                if (!xc0Var.T) {
                    oc0 oc0Var = xc0Var.a;
                    u75 u75Var = oc0Var.d;
                    u75 u75Var2 = oc0Var.e;
                    xc0 xc0Var2 = oc0Var.P;
                    if (oc0Var.h != null && !Float.isNaN(oc0Var.I)) {
                        canvas.save();
                        canvas.translate(oc0Var.G, oc0Var.H);
                        canvas.clipRect(0.0f, (-i) / 2.0f, oc0Var.getMeasuredWidth(), (((xc0Var2.d - xc0Var2.c) / 2.0f) * xc0Var2.F) + oc0Var.getMeasuredHeight());
                        float M = bm.M(50.0f);
                        if (oc0Var.f != 1.0f) {
                            u75Var2.c.setAlpha(255);
                            f = M;
                            oc0Var.a(canvas, oc0Var.E, oc0Var.F, f, oc0Var.y, u75Var2.c);
                        } else {
                            f = M;
                        }
                        u75Var.c.setAlpha((int) (oc0Var.f * 255.0f));
                        oc0Var.a(canvas, oc0Var.E, oc0Var.F, f, oc0Var.y, u75Var.c);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vs0 vs0Var = (vs0) obj;
                RectF rectF2 = vs0Var.E;
                if (vs0Var.s == null) {
                    ws0 ws0Var = vs0Var.d;
                    dm0.a(ws0Var, canvas, rectF, ws0Var, vs0Var.c);
                    return;
                }
                vs0Var.i0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                ws0 ws0Var2 = vs0Var.d;
                k9a k9aVar = vs0Var.c;
                if (vs0Var.s != null) {
                    f2 = Math.min(1.0f, vs0Var.x / 0.22f);
                }
                dm0.b(ws0Var2, canvas, rectF, ws0Var2, k9aVar, (int) (f2 * 255.0f));
                canvas.restore();
                return;
            case 2:
                ry0 ry0Var = (ry0) obj;
                ViewGroup viewGroup = ry0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == ry0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 3:
                ((dh1) obj).R(canvas, rectF);
                return;
            case 4:
                u22 u22Var = (u22) obj;
                Paint paint2 = u22Var.d4;
                if (u22Var.d != null) {
                    iz izVar = u22Var.f3;
                    float f3 = izVar.h;
                    float f4 = izVar.u;
                    float f5 = izVar.i;
                    float max = Math.max(f4, rectF.bottom);
                    if (max > f4 && f5 > f3) {
                        paint2.setColor(u22Var.f4);
                        paint2.setAlpha((int) (Color.alpha(u22Var.f4) * 1.0f));
                        canvas.drawRect(f3, f4, f5, max, paint2);
                    }
                    int childCount = u22Var.d.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = u22Var.d.getChildAt(i2);
                        if (childAt instanceof i22) {
                            i22 i22Var = (i22) childAt;
                            h22 h22Var = i22Var.I;
                            if (i22Var.getVisibility() == 0 && i22Var.getAlpha() > 0.0f) {
                                if (izVar.m) {
                                    canvas.save();
                                    float f6 = izVar.u;
                                    canvas.clipRect(izVar.h, f6, izVar.i, Math.max(f6, rectF.bottom));
                                    dm0.c(canvas, rectF, i22Var, h22Var);
                                    canvas.restore();
                                } else {
                                    dm0.c(canvas, rectF, i22Var, h22Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                n54 n54Var = (n54) obj;
                a44 a44Var = n54Var.Q;
                dm0.a(a44Var, canvas, rectF, a44Var, n54Var);
                r24 r24Var = n54Var.i0;
                dm0.a(r24Var, canvas, rectF, r24Var, n54Var);
                w24 w24Var = n54Var.E0;
                dm0.a(w24Var, canvas, rectF, w24Var, n54Var);
                return;
            case 6:
                ((ck6) obj).e0(canvas, rectF);
                return;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                bi9 bi9Var = premiumPreviewFragment.a;
                dm0.a(bi9Var, canvas, rectF, bi9Var, premiumPreviewFragment.e0);
                return;
            case 8:
                RectF rectF3 = ProfileActivity.g7;
                canvas.save();
                canvas.translate(-view.getScrollX(), -view.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                return;
            case 9:
                RectF rectF4 = ProfileActivity.g7;
                b39 b39Var = ((ProfileActivity) obj).d1;
                int i3 = b39.S;
                b39Var.P = true;
                b39Var.draw(canvas);
                b39Var.P = false;
                return;
            case 10:
                q09 q09Var = (q09) obj;
                il0 il0Var = q09Var.S2;
                if (il0Var != null) {
                    il0Var.e(canvas, rectF);
                    return;
                }
                nh9 nh9Var = q09Var.H2;
                if (nh9Var != null) {
                    nh9Var.e(canvas, rectF);
                    return;
                }
                return;
            case 11:
                oca ocaVar = (oca) obj;
                bi9 bi9Var2 = ocaVar.j1;
                dm0.b(bi9Var2, canvas, rectF, bi9Var2, ocaVar.b, 255);
                return;
            case 12:
                tpa tpaVar = (tpa) obj;
                uoa uoaVar = tpaVar.w1;
                dm0.a(uoaVar, canvas, rectF, uoaVar, tpaVar.b);
                return;
            case 13:
                s4d s4dVar = (s4d) obj;
                za zaVar = s4dVar.a;
                dm0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) s4dVar.fragmentView);
                g4d g4dVar = s4dVar.e;
                if (g4dVar != null && s4dVar.n != null && g4dVar.getVisibility() == 0 && s4dVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(s4dVar.n.getX() + s4dVar.e.getLeft(), s4dVar.n.getY() + s4dVar.e.getTop());
                    canvas.concat(s4dVar.e.getMatrix());
                    if (s4dVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, s4dVar.e.getWidth(), s4dVar.e.getHeight(), (int) (s4dVar.e.getAlpha() * 255.0f));
                    }
                    s4dVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
            case 14:
                ((e8d) obj).w.draw(canvas);
                return;
            default:
                ((u8d) obj).r.draw(canvas);
                return;
        }
    }
}

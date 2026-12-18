package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class uc0 implements cu5 {
    public final byte a;
    public final Object b;

    public uc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(xwb xwbVar, RectF rectF) {
        byte b = this.a;
        xwbVar.b = true;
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
                id0 id0Var = (id0) obj;
                Paint paint = id0Var.b0;
                paint.setColor(id0Var.getThemedColor(j6c.U6));
                canvas.drawRect(rectF, paint);
                if (!id0Var.W) {
                    zc0 zc0Var = id0Var.a;
                    ac5 ac5Var = zc0Var.d;
                    ac5 ac5Var2 = zc0Var.e;
                    id0 id0Var2 = zc0Var.S;
                    if (zc0Var.h != null && !Float.isNaN(zc0Var.L)) {
                        canvas.save();
                        canvas.translate(zc0Var.J, zc0Var.K);
                        canvas.clipRect(0.0f, (-i) / 2.0f, zc0Var.getMeasuredWidth(), (((id0Var2.d - id0Var2.c) / 2.0f) * id0Var2.I) + zc0Var.getMeasuredHeight());
                        float M = cm.M(50.0f);
                        if (zc0Var.f != 1.0f) {
                            ac5Var2.c.setAlpha(255);
                            f = M;
                            zc0Var.a(canvas, zc0Var.H, zc0Var.I, f, zc0Var.y, ac5Var2.c);
                        } else {
                            f = M;
                        }
                        ac5Var.c.setAlpha((int) (zc0Var.f * 255.0f));
                        zc0Var.a(canvas, zc0Var.H, zc0Var.I, f, zc0Var.y, ac5Var.c);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                nt0 nt0Var = (nt0) obj;
                RectF rectF2 = nt0Var.H;
                if (nt0Var.s == null) {
                    ot0 ot0Var = nt0Var.d;
                    um0.a(ot0Var, canvas, rectF, ot0Var, nt0Var.c);
                    return;
                }
                nt0Var.p0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                ot0 ot0Var2 = nt0Var.d;
                gfa gfaVar = nt0Var.c;
                if (nt0Var.s != null) {
                    f2 = Math.min(1.0f, nt0Var.x / 0.22f);
                }
                um0.b(ot0Var2, canvas, rectF, ot0Var2, gfaVar, (int) (f2 * 255.0f));
                canvas.restore();
                return;
            case 2:
                jz0 jz0Var = (jz0) obj;
                ViewGroup viewGroup = jz0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == jz0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 3:
                ((ai1) obj).R(canvas, rectF);
                return;
            case 4:
                d42 d42Var = (d42) obj;
                Paint paint2 = d42Var.g4;
                if (d42Var.d != null) {
                    nz nzVar = d42Var.i3;
                    float f3 = nzVar.h;
                    float f4 = nzVar.u;
                    float f5 = nzVar.i;
                    float max = Math.max(f4, rectF.bottom);
                    if (max > f4 && f5 > f3) {
                        paint2.setColor(d42Var.i4);
                        paint2.setAlpha((int) (Color.alpha(d42Var.i4) * 1.0f));
                        canvas.drawRect(f3, f4, f5, max, paint2);
                    }
                    int childCount = d42Var.d.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = d42Var.d.getChildAt(i2);
                        if (childAt instanceof r32) {
                            r32 r32Var = (r32) childAt;
                            q32 q32Var = r32Var.L;
                            if (r32Var.getVisibility() == 0 && r32Var.getAlpha() > 0.0f) {
                                if (nzVar.m) {
                                    canvas.save();
                                    float f6 = nzVar.u;
                                    canvas.clipRect(nzVar.h, f6, nzVar.i, Math.max(f6, rectF.bottom));
                                    um0.c(canvas, rectF, r32Var, q32Var);
                                    canvas.restore();
                                } else {
                                    um0.c(canvas, rectF, r32Var, q32Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                i84 i84Var = (i84) obj;
                v64 v64Var = i84Var.T;
                um0.a(v64Var, canvas, rectF, v64Var, i84Var);
                n54 n54Var = i84Var.l0;
                um0.a(n54Var, canvas, rectF, n54Var, i84Var);
                s54 s54Var = i84Var.H0;
                um0.a(s54Var, canvas, rectF, s54Var, i84Var);
                return;
            case 6:
                ((vo6) obj).l0(canvas, rectF);
                return;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                bn9 bn9Var = premiumPreviewFragment.a;
                um0.a(bn9Var, canvas, rectF, bn9Var, premiumPreviewFragment.h0);
                return;
            case 8:
                RectF rectF3 = ProfileActivity.v7;
                canvas.save();
                canvas.translate(-view.getScrollX(), -view.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                return;
            case 9:
                RectF rectF4 = ProfileActivity.v7;
                h89 h89Var = ((ProfileActivity) obj).g1;
                int i3 = h89.U;
                h89Var.S = true;
                h89Var.draw(canvas);
                h89Var.S = false;
                return;
            case 10:
                u59 u59Var = (u59) obj;
                ul0 ul0Var = u59Var.V2;
                if (ul0Var != null) {
                    ul0Var.e(canvas, rectF);
                    return;
                }
                nm9 nm9Var = u59Var.K2;
                if (nm9Var != null) {
                    nm9Var.e(canvas, rectF);
                    return;
                }
                return;
            case 11:
                mia miaVar = (mia) obj;
                bn9 bn9Var2 = miaVar.m1;
                um0.b(bn9Var2, canvas, rectF, bn9Var2, miaVar.b, 255);
                return;
            case 12:
                tva tvaVar = (tva) obj;
                uua uuaVar = tvaVar.z1;
                um0.a(uuaVar, canvas, rectF, uuaVar, tvaVar.b);
                return;
            default:
                vbd vbdVar = (vbd) obj;
                za zaVar = vbdVar.a;
                um0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) vbdVar.fragmentView);
                jbd jbdVar = vbdVar.e;
                if (jbdVar != null && vbdVar.n != null && jbdVar.getVisibility() == 0 && vbdVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(vbdVar.n.getX() + vbdVar.e.getLeft(), vbdVar.n.getY() + vbdVar.e.getTop());
                    canvas.concat(vbdVar.e.getMatrix());
                    if (vbdVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, vbdVar.e.getWidth(), vbdVar.e.getHeight(), (int) (vbdVar.e.getAlpha() * 255.0f));
                    }
                    vbdVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
        }
    }
}

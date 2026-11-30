package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class mr0 implements bl5 {
    public final byte a;
    public final Object b;

    public mr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(oib oibVar, RectF rectF) {
        byte b = this.a;
        oibVar.b = true;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        k12 k12Var;
        float alpha;
        k12 k12Var2;
        View view;
        byte b = this.a;
        float f = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                rr0 rr0Var = (rr0) obj;
                RectF rectF2 = rr0Var.E;
                if (rr0Var.s == null) {
                    sr0 sr0Var = rr0Var.d;
                    uk0.a(sr0Var, canvas, rectF, sr0Var, rr0Var.c);
                    return;
                }
                rr0Var.h0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                sr0 sr0Var2 = rr0Var.d;
                st stVar = rr0Var.c;
                if (rr0Var.s != null) {
                    f = Math.min(1.0f, rr0Var.x / 0.22f);
                }
                uk0.b(sr0Var2, canvas, rectF, sr0Var2, stVar, (int) (f * 255.0f));
                canvas.restore();
                return;
            case 1:
                nx0 nx0Var = (nx0) obj;
                ViewGroup viewGroup = nx0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == nx0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 2:
                ((wf1) obj).X(canvas, rectF);
                return;
            case 3:
                s12 s12Var = (s12) obj;
                for (int i = 0; i < 2; i++) {
                    if (i == 0) {
                        k12Var = s12Var.v2;
                    } else {
                        k12Var = s12Var.w2;
                    }
                    if (k12Var != null && k12Var.c != null && k12Var.getVisibility() == 0) {
                        if (i == 0 && (k12Var2 = s12Var.w2) != null && k12Var2.getVisibility() == 0) {
                            alpha = (1.0f - s12Var.w2.getAlpha()) * k12Var.getAlpha();
                        } else {
                            alpha = k12Var.getAlpha();
                        }
                        uk0.b(k12Var.c, canvas, rectF, k12Var.d, s12Var.b, (int) (alpha * 255.0f));
                    }
                }
                return;
            case 4:
                a34 a34Var = (a34) obj;
                n14 n14Var = a34Var.Q;
                uk0.a(n14Var, canvas, rectF, n14Var, a34Var);
                d04 d04Var = a34Var.i0;
                uk0.a(d04Var, canvas, rectF, d04Var, a34Var);
                i04 i04Var = a34Var.E0;
                uk0.a(i04Var, canvas, rectF, i04Var, a34Var);
                return;
            case 5:
                ((df6) obj).d0(canvas, rectF);
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ra9 ra9Var = premiumPreviewFragment.a;
                uk0.a(ra9Var, canvas, rectF, ra9Var, premiumPreviewFragment.e0);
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
                xv8 xv8Var = ((ProfileActivity) obj).d1;
                int i2 = xv8.R;
                xv8Var.P = true;
                xv8Var.draw(canvas);
                xv8Var.P = false;
                return;
            case 9:
                nt8 nt8Var = (nt8) obj;
                zj0 zj0Var = nt8Var.S2;
                if (zj0Var != null) {
                    zj0Var.f(canvas, rectF);
                    return;
                }
                da9 da9Var = nt8Var.H2;
                if (da9Var != null) {
                    da9Var.f(canvas, rectF);
                    return;
                }
                return;
            case 10:
                j5a j5aVar = (j5a) obj;
                ra9 ra9Var2 = j5aVar.n1;
                uk0.b(ra9Var2, canvas, rectF, ra9Var2, j5aVar.b, 255);
                return;
            case 11:
                dia diaVar = (dia) obj;
                eha ehaVar = diaVar.A1;
                uk0.a(ehaVar, canvas, rectF, ehaVar, diaVar.b);
                return;
            default:
                zuc zucVar = (zuc) obj;
                wa waVar = zucVar.a;
                uk0.a(waVar, canvas, rectF, waVar, (ViewGroup) zucVar.fragmentView);
                nuc nucVar = zucVar.e;
                if (nucVar != null && zucVar.n != null && nucVar.getVisibility() == 0 && zucVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(zucVar.n.getX() + zucVar.e.getLeft(), zucVar.n.getY() + zucVar.e.getTop());
                    canvas.concat(zucVar.e.getMatrix());
                    if (zucVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, zucVar.e.getWidth(), zucVar.e.getHeight(), (int) (zucVar.e.getAlpha() * 255.0f));
                    }
                    zucVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
        }
    }
}

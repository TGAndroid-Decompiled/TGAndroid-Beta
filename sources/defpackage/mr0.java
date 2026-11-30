package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class mr0 implements xj5 {
    public final byte a;
    public final Object b;

    public mr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(hhb hhbVar, RectF rectF) {
        byte b = this.a;
        hhbVar.b = true;
    }

    @Override
    public final void g(Canvas canvas, RectF rectF) {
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
                rr0Var.g0(rectF2);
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
                x24 x24Var = (x24) obj;
                k14 k14Var = x24Var.Q;
                uk0.a(k14Var, canvas, rectF, k14Var, x24Var);
                a04 a04Var = x24Var.i0;
                uk0.a(a04Var, canvas, rectF, a04Var, x24Var);
                f04 f04Var = x24Var.E0;
                uk0.a(f04Var, canvas, rectF, f04Var, x24Var);
                return;
            case 5:
                ((yd6) obj).c0(canvas, rectF);
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                l99 l99Var = premiumPreviewFragment.a;
                uk0.a(l99Var, canvas, rectF, l99Var, premiumPreviewFragment.e0);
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
                ou8 ou8Var = ((ProfileActivity) obj).d1;
                int i2 = ou8.R;
                ou8Var.P = true;
                ou8Var.draw(canvas);
                ou8Var.P = false;
                return;
            case 9:
                es8 es8Var = (es8) obj;
                zj0 zj0Var = es8Var.S2;
                if (zj0Var != null) {
                    zj0Var.g(canvas, rectF);
                    return;
                }
                x89 x89Var = es8Var.H2;
                if (x89Var != null) {
                    x89Var.g(canvas, rectF);
                    return;
                }
                return;
            case 10:
                c4a c4aVar = (c4a) obj;
                l99 l99Var2 = c4aVar.n1;
                uk0.b(l99Var2, canvas, rectF, l99Var2, c4aVar.b, 255);
                return;
            case 11:
                xga xgaVar = (xga) obj;
                yfa yfaVar = xgaVar.A1;
                uk0.a(yfaVar, canvas, rectF, yfaVar, xgaVar.b);
                return;
            default:
                otc otcVar = (otc) obj;
                va vaVar = otcVar.a;
                uk0.a(vaVar, canvas, rectF, vaVar, (ViewGroup) otcVar.fragmentView);
                ctc ctcVar = otcVar.e;
                if (ctcVar != null && otcVar.n != null && ctcVar.getVisibility() == 0 && otcVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(otcVar.n.getX() + otcVar.e.getLeft(), otcVar.n.getY() + otcVar.e.getTop());
                    canvas.concat(otcVar.e.getMatrix());
                    if (otcVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, otcVar.e.getWidth(), otcVar.e.getHeight(), (int) (otcVar.e.getAlpha() * 255.0f));
                    }
                    otcVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
        }
    }
}

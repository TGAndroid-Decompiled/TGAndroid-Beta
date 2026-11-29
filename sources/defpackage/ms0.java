package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class ms0 implements sk5 {
    public final byte a;
    public final Object b;

    public ms0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(rhb rhbVar, RectF rectF) {
        byte b = this.a;
        rhbVar.b = true;
    }

    @Override
    public final void g(Canvas canvas, RectF rectF) {
        g22 g22Var;
        float alpha;
        g22 g22Var2;
        View view;
        byte b = this.a;
        float f = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                rs0 rs0Var = (rs0) obj;
                RectF rectF2 = rs0Var.E;
                if (rs0Var.s == null) {
                    ss0 ss0Var = rs0Var.d;
                    ul0.a(ss0Var, canvas, rectF, ss0Var, rs0Var.c);
                    return;
                }
                rs0Var.i0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                ss0 ss0Var2 = rs0Var.d;
                su suVar = rs0Var.c;
                if (rs0Var.s != null) {
                    f = Math.min(1.0f, rs0Var.x / 0.22f);
                }
                ul0.b(ss0Var2, canvas, rectF, ss0Var2, suVar, (int) (f * 255.0f));
                canvas.restore();
                return;
            case 1:
                my0 my0Var = (my0) obj;
                ViewGroup viewGroup = my0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == my0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 2:
                ((ug1) obj).X(canvas, rectF);
                return;
            case 3:
                o22 o22Var = (o22) obj;
                for (int i = 0; i < 2; i++) {
                    if (i == 0) {
                        g22Var = o22Var.v2;
                    } else {
                        g22Var = o22Var.w2;
                    }
                    if (g22Var != null && g22Var.c != null && g22Var.getVisibility() == 0) {
                        if (i == 0 && (g22Var2 = o22Var.w2) != null && g22Var2.getVisibility() == 0) {
                            alpha = (1.0f - o22Var.w2.getAlpha()) * g22Var.getAlpha();
                        } else {
                            alpha = g22Var.getAlpha();
                        }
                        ul0.b(g22Var.c, canvas, rectF, g22Var.d, o22Var.b, (int) (alpha * 255.0f));
                    }
                }
                return;
            case 4:
                t34 t34Var = (t34) obj;
                g24 g24Var = t34Var.Q;
                ul0.a(g24Var, canvas, rectF, g24Var, t34Var);
                w04 w04Var = t34Var.i0;
                ul0.a(w04Var, canvas, rectF, w04Var, t34Var);
                b14 b14Var = t34Var.E0;
                ul0.a(b14Var, canvas, rectF, b14Var, t34Var);
                return;
            case 5:
                ((te6) obj).e0(canvas, rectF);
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                u99 u99Var = premiumPreviewFragment.a;
                ul0.a(u99Var, canvas, rectF, u99Var, premiumPreviewFragment.e0);
                return;
            case 7:
                RectF rectF3 = ProfileActivity.e7;
                canvas.save();
                canvas.translate(-view.getScrollX(), -view.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                return;
            case 8:
                RectF rectF4 = ProfileActivity.e7;
                xu8 xu8Var = ((ProfileActivity) obj).d1;
                int i2 = xu8.R;
                xu8Var.P = true;
                xu8Var.draw(canvas);
                xu8Var.P = false;
                return;
            case 9:
                os8 os8Var = (os8) obj;
                zk0 zk0Var = os8Var.S2;
                if (zk0Var != null) {
                    zk0Var.g(canvas, rectF);
                    return;
                }
                g99 g99Var = os8Var.H2;
                if (g99Var != null) {
                    g99Var.g(canvas, rectF);
                    return;
                }
                return;
            case 10:
                k4a k4aVar = (k4a) obj;
                u99 u99Var2 = k4aVar.n1;
                ul0.b(u99Var2, canvas, rectF, u99Var2, k4aVar.b, 255);
                return;
            case 11:
                dha dhaVar = (dha) obj;
                ega egaVar = dhaVar.A1;
                ul0.a(egaVar, canvas, rectF, egaVar, dhaVar.b);
                return;
            default:
                ytc ytcVar = (ytc) obj;
                wa waVar = ytcVar.a;
                ul0.a(waVar, canvas, rectF, waVar, (ViewGroup) ytcVar.fragmentView);
                mtc mtcVar = ytcVar.e;
                if (mtcVar != null && ytcVar.n != null && mtcVar.getVisibility() == 0 && ytcVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(ytcVar.n.getX() + ytcVar.e.getLeft(), ytcVar.n.getY() + ytcVar.e.getTop());
                    canvas.concat(ytcVar.e.getMatrix());
                    if (ytcVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, ytcVar.e.getWidth(), ytcVar.e.getHeight(), (int) (ytcVar.e.getAlpha() * 255.0f));
                    }
                    ytcVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
        }
    }
}

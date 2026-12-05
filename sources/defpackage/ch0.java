package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class ch0 implements bn5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ch0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(amb ambVar, RectF rectF) {
        byte b = this.a;
        ambVar.b = true;
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        float f;
        float f2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                g5a g5aVar = (g5a) obj2;
                sl0.a(g5aVar, canvas, rectF3, g5aVar, (FrameLayout) obj);
                return;
            case 1:
                td9 td9Var = (td9) obj2;
                sl0.a(td9Var, canvas, rectF3, td9Var, (FrameLayout) obj);
                return;
            case 2:
                ((zt0) obj2).f.d(canvas, rectF3, (sd) obj);
                return;
            case 3:
                ((y71) obj2).c0.d(canvas, rectF3, (bh0) obj);
                return;
            case 4:
                za3 za3Var = (za3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = za3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = za3Var.a.getChildAt(i);
                    if (childAt instanceof td9) {
                        td9 td9Var2 = (td9) childAt;
                        sl0.a(td9Var2, canvas, rectF3, td9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((xi5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((pq6) obj2).S.x(canvas, rectF3, (k66) obj);
                return;
            case 7:
                lr7 lr7Var = (lr7) obj2;
                k66 k66Var = (k66) obj;
                hr7[] hr7VarArr = lr7Var.b;
                int length = hr7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    hr7 hr7Var = hr7VarArr[i2];
                    gr7 gr7Var = hr7Var.g;
                    if (gr7Var != null && gr7Var.H && gr7Var.getVisibility() == 0 && gr7Var.getAlpha() > 0.0f) {
                        float alpha = gr7Var.getAlpha();
                        if (hr7Var != hr7VarArr[2]) {
                            if (lr7Var.x.getVisibility() == 0 && lr7Var.x.getAlpha() > 0.0f) {
                                alpha *= lr7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        sl0.b(gr7Var, canvas, rectF2, gr7Var, k66Var, (int) (Math.min(1.0f, alpha) * 255.0f));
                        i2++;
                        rectF3 = rectF2;
                    }
                    rectF2 = rectF3;
                    i2++;
                    rectF3 = rectF2;
                }
                return;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                cpc cpcVar = (cpc) obj;
                RectF rectF4 = ProfileActivity.a7;
                Paint paint = profileActivity.U6;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                wx8 wx8Var = profileActivity.O;
                if (wx8Var != null && wx8Var.getParent() == profileActivity.a) {
                    f = profileActivity.W5;
                } else {
                    f = 0.0f;
                }
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i3 < 0) {
                    az8 az8Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.a7;
                    if (pqc.c(az8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        sl0.a(new ks0(profileActivity, (byte) 8), canvas, rectF3, profileActivity.d1, viewGroup);
                    }
                    pw8 pw8Var = profileActivity.a;
                    Objects.requireNonNull(pw8Var);
                    sl0.a(new ks0(pw8Var, (byte) 9), canvas, rectF3, profileActivity.a, viewGroup);
                    cpcVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    if (i3 < 0) {
                        f2 = profileActivity.O.getY() + profileActivity.a.getY();
                    } else {
                        f2 = Float.MAX_VALUE;
                    }
                    paint.setColor(lvb.v0(lvb.a7, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f2), paint);
                }
                profileActivity.O.x(canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.u0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.o0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.n0, canvas, rectF3, viewGroup);
                return;
            case 9:
                ((t6b) obj2).V.d(canvas, rectF3, (o5b) obj);
                return;
            default:
                ((cpb) obj2).V.d(canvas, rectF3, (o5b) obj);
                return;
        }
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class og0 implements zl5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public og0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(tjb tjbVar, RectF rectF) {
        byte b = this.a;
        tjbVar.b = true;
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
                h3a h3aVar = (h3a) obj2;
                fl0.a(h3aVar, canvas, rectF3, h3aVar, (FrameLayout) obj);
                return;
            case 1:
                tb9 tb9Var = (tb9) obj2;
                fl0.a(tb9Var, canvas, rectF3, tb9Var, (FrameLayout) obj);
                return;
            case 2:
                ((mt0) obj2).f.d(canvas, rectF3, (jd) obj);
                return;
            case 3:
                ((l71) obj2).c0.d(canvas, rectF3, (ng0) obj);
                return;
            case 4:
                ga3 ga3Var = (ga3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = ga3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ga3Var.a.getChildAt(i);
                    if (childAt instanceof tb9) {
                        tb9 tb9Var2 = (tb9) childAt;
                        fl0.a(tb9Var2, canvas, rectF3, tb9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((uh5) obj2).n.v(canvas, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((kp6) obj2).S.v(canvas, rectF3, (g56) obj);
                return;
            case 7:
                gq7 gq7Var = (gq7) obj2;
                g56 g56Var = (g56) obj;
                dq7[] dq7VarArr = gq7Var.b;
                int length = dq7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    dq7 dq7Var = dq7VarArr[i2];
                    cq7 cq7Var = dq7Var.f;
                    if (cq7Var != null && cq7Var.H && cq7Var.getVisibility() == 0 && cq7Var.getAlpha() > 0.0f) {
                        float alpha = cq7Var.getAlpha();
                        if (dq7Var != dq7VarArr[2]) {
                            if (gq7Var.w.getVisibility() == 0 && gq7Var.w.getAlpha() > 0.0f) {
                                alpha *= gq7Var.w.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        fl0.b(cq7Var, canvas, rectF2, cq7Var, g56Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                omc omcVar = (omc) obj;
                RectF rectF4 = ProfileActivity.Z6;
                Paint paint = profileActivity.T6;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                yv8 yv8Var = profileActivity.O;
                if (yv8Var != null && yv8Var.getParent() == profileActivity.a) {
                    f = profileActivity.W5;
                } else {
                    f = 0.0f;
                }
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i3 < 0) {
                    ax8 ax8Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.Z6;
                    if (aoc.c(ax8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        fl0.a(new xr0(profileActivity, (byte) 8), canvas, rectF3, profileActivity.d1, viewGroup);
                    }
                    ru8 ru8Var = profileActivity.a;
                    Objects.requireNonNull(ru8Var);
                    fl0.a(new xr0(ru8Var, (byte) 9), canvas, rectF3, profileActivity.a, viewGroup);
                    omcVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    if (i3 < 0) {
                        f2 = profileActivity.O.getY() + profileActivity.a.getY();
                    } else {
                        f2 = Float.MAX_VALUE;
                    }
                    paint.setColor(ctb.v0(ctb.a7, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f2), paint);
                }
                profileActivity.O.v(canvas, rectF3, viewGroup);
                ProfileActivity.E1(profileActivity.u0, canvas, rectF3, viewGroup);
                ProfileActivity.E1(profileActivity.o0, canvas, rectF3, viewGroup);
                ProfileActivity.E1(profileActivity.n0, canvas, rectF3, viewGroup);
                return;
            case 9:
                ((l4b) obj2).V.d(canvas, rectF3, (i3b) obj);
                return;
            default:
                ((vmb) obj2).V.d(canvas, rectF3, (i3b) obj);
                return;
        }
    }
}

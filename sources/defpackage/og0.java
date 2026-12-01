package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class og0 implements yl5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public og0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(ujb ujbVar, RectF rectF) {
        byte b = this.a;
        ujbVar.b = true;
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
                i3a i3aVar = (i3a) obj2;
                fl0.a(i3aVar, canvas, rectF3, i3aVar, (FrameLayout) obj);
                return;
            case 1:
                ub9 ub9Var = (ub9) obj2;
                fl0.a(ub9Var, canvas, rectF3, ub9Var, (FrameLayout) obj);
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
                    if (childAt instanceof ub9) {
                        ub9 ub9Var2 = (ub9) childAt;
                        fl0.a(ub9Var2, canvas, rectF3, ub9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((th5) obj2).n.v(canvas, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((jp6) obj2).S.v(canvas, rectF3, (f56) obj);
                return;
            case 7:
                hq7 hq7Var = (hq7) obj2;
                f56 f56Var = (f56) obj;
                eq7[] eq7VarArr = hq7Var.b;
                int length = eq7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    eq7 eq7Var = eq7VarArr[i2];
                    dq7 dq7Var = eq7Var.g;
                    if (dq7Var != null && dq7Var.H && dq7Var.getVisibility() == 0 && dq7Var.getAlpha() > 0.0f) {
                        float alpha = dq7Var.getAlpha();
                        if (eq7Var != eq7VarArr[2]) {
                            if (hq7Var.w.getVisibility() == 0 && hq7Var.w.getAlpha() > 0.0f) {
                                alpha *= hq7Var.w.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        fl0.b(dq7Var, canvas, rectF2, dq7Var, f56Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                smc smcVar = (smc) obj;
                RectF rectF4 = ProfileActivity.Z6;
                Paint paint = profileActivity.T6;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                zv8 zv8Var = profileActivity.O;
                if (zv8Var != null && zv8Var.getParent() == profileActivity.a) {
                    f = profileActivity.W5;
                } else {
                    f = 0.0f;
                }
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i3 < 0) {
                    bx8 bx8Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.Z6;
                    if (eoc.c(bx8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        fl0.a(new xr0(profileActivity, (byte) 8), canvas, rectF3, profileActivity.d1, viewGroup);
                    }
                    su8 su8Var = profileActivity.a;
                    Objects.requireNonNull(su8Var);
                    fl0.a(new xr0(su8Var, (byte) 9), canvas, rectF3, profileActivity.a, viewGroup);
                    smcVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    if (i3 < 0) {
                        f2 = profileActivity.O.getY() + profileActivity.a.getY();
                    } else {
                        f2 = Float.MAX_VALUE;
                    }
                    paint.setColor(etb.v0(etb.a7, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f2), paint);
                }
                profileActivity.O.v(canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.u0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.o0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.n0, canvas, rectF3, viewGroup);
                return;
            case 9:
                ((m4b) obj2).V.d(canvas, rectF3, (j3b) obj);
                return;
            default:
                ((wmb) obj2).V.d(canvas, rectF3, (j3b) obj);
                return;
        }
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class bh0 implements tm5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public bh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(nkb nkbVar, RectF rectF) {
        byte b = this.a;
        nkbVar.b = true;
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
                y3a y3aVar = (y3a) obj2;
                rl0.a(y3aVar, canvas, rectF3, y3aVar, (FrameLayout) obj);
                return;
            case 1:
                mc9 mc9Var = (mc9) obj2;
                rl0.a(mc9Var, canvas, rectF3, mc9Var, (FrameLayout) obj);
                return;
            case 2:
                ((yt0) obj2).f.d(canvas, rectF3, (rd) obj);
                return;
            case 3:
                ((x71) obj2).c0.d(canvas, rectF3, (ah0) obj);
                return;
            case 4:
                za3 za3Var = (za3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = za3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = za3Var.a.getChildAt(i);
                    if (childAt instanceof mc9) {
                        mc9 mc9Var2 = (mc9) childAt;
                        rl0.a(mc9Var2, canvas, rectF3, mc9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((oi5) obj2).n.w(canvas, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((dq6) obj2).S.w(canvas, rectF3, (a66) obj);
                return;
            case 7:
                xq7 xq7Var = (xq7) obj2;
                a66 a66Var = (a66) obj;
                uq7[] uq7VarArr = xq7Var.b;
                int length = uq7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    uq7 uq7Var = uq7VarArr[i2];
                    tq7 tq7Var = uq7Var.g;
                    if (tq7Var != null && tq7Var.H && tq7Var.getVisibility() == 0 && tq7Var.getAlpha() > 0.0f) {
                        float alpha = tq7Var.getAlpha();
                        if (uq7Var != uq7VarArr[2]) {
                            if (xq7Var.x.getVisibility() == 0 && xq7Var.x.getAlpha() > 0.0f) {
                                alpha *= xq7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        rl0.b(tq7Var, canvas, rectF2, tq7Var, a66Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                nnc nncVar = (nnc) obj;
                RectF rectF4 = ProfileActivity.Z6;
                Paint paint = profileActivity.T6;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                qw8 qw8Var = profileActivity.O;
                if (qw8Var != null && qw8Var.getParent() == profileActivity.a) {
                    f = profileActivity.W5;
                } else {
                    f = 0.0f;
                }
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i3 < 0) {
                    sx8 sx8Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.Z6;
                    if (zoc.c(sx8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        rl0.a(new js0(profileActivity, (byte) 8), canvas, rectF3, profileActivity.d1, viewGroup);
                    }
                    iv8 iv8Var = profileActivity.a;
                    Objects.requireNonNull(iv8Var);
                    rl0.a(new js0(iv8Var, (byte) 9), canvas, rectF3, profileActivity.a, viewGroup);
                    nncVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    if (i3 < 0) {
                        f2 = profileActivity.O.getY() + profileActivity.a.getY();
                    } else {
                        f2 = Float.MAX_VALUE;
                    }
                    paint.setColor(xtb.v0(xtb.a7, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f2), paint);
                }
                profileActivity.O.w(canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.u0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.o0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.n0, canvas, rectF3, viewGroup);
                return;
            case 9:
                ((f5b) obj2).V.d(canvas, rectF3, (c4b) obj);
                return;
            default:
                ((pnb) obj2).V.d(canvas, rectF3, (c4b) obj);
                return;
        }
    }
}

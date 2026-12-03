package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class bh0 implements sm5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public bh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(mkb mkbVar, RectF rectF) {
        byte b = this.a;
        mkbVar.b = true;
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
                x3a x3aVar = (x3a) obj2;
                rl0.a(x3aVar, canvas, rectF3, x3aVar, (FrameLayout) obj);
                return;
            case 1:
                lc9 lc9Var = (lc9) obj2;
                rl0.a(lc9Var, canvas, rectF3, lc9Var, (FrameLayout) obj);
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
                    if (childAt instanceof lc9) {
                        lc9 lc9Var2 = (lc9) childAt;
                        rl0.a(lc9Var2, canvas, rectF3, lc9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((ni5) obj2).n.w(canvas, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((cq6) obj2).S.w(canvas, rectF3, (z56) obj);
                return;
            case 7:
                wq7 wq7Var = (wq7) obj2;
                z56 z56Var = (z56) obj;
                tq7[] tq7VarArr = wq7Var.b;
                int length = tq7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    tq7 tq7Var = tq7VarArr[i2];
                    sq7 sq7Var = tq7Var.g;
                    if (sq7Var != null && sq7Var.H && sq7Var.getVisibility() == 0 && sq7Var.getAlpha() > 0.0f) {
                        float alpha = sq7Var.getAlpha();
                        if (tq7Var != tq7VarArr[2]) {
                            if (wq7Var.x.getVisibility() == 0 && wq7Var.x.getAlpha() > 0.0f) {
                                alpha *= wq7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        rl0.b(sq7Var, canvas, rectF2, sq7Var, z56Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                mnc mncVar = (mnc) obj;
                RectF rectF4 = ProfileActivity.Z6;
                Paint paint = profileActivity.T6;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                pw8 pw8Var = profileActivity.O;
                if (pw8Var != null && pw8Var.getParent() == profileActivity.a) {
                    f = profileActivity.W5;
                } else {
                    f = 0.0f;
                }
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i3 < 0) {
                    rx8 rx8Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.Z6;
                    if (yoc.c(rx8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        rl0.a(new js0(profileActivity, (byte) 8), canvas, rectF3, profileActivity.d1, viewGroup);
                    }
                    hv8 hv8Var = profileActivity.a;
                    Objects.requireNonNull(hv8Var);
                    rl0.a(new js0(hv8Var, (byte) 9), canvas, rectF3, profileActivity.a, viewGroup);
                    mncVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    if (i3 < 0) {
                        f2 = profileActivity.O.getY() + profileActivity.a.getY();
                    } else {
                        f2 = Float.MAX_VALUE;
                    }
                    paint.setColor(wtb.v0(wtb.a7, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f2), paint);
                }
                profileActivity.O.w(canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.u0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.o0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.n0, canvas, rectF3, viewGroup);
                return;
            case 9:
                ((e5b) obj2).V.d(canvas, rectF3, (b4b) obj);
                return;
            default:
                ((onb) obj2).V.d(canvas, rectF3, (b4b) obj);
                return;
        }
    }
}

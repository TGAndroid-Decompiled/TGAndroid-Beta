package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class vi0 implements av5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public vi0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(tyb tybVar, RectF rectF) {
        byte b = this.a;
        tybVar.b = true;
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
                lga lgaVar = (lga) obj2;
                rn0.a(lgaVar, canvas, rectF3, lgaVar, (FrameLayout) obj);
                return;
            case 1:
                oo9 oo9Var = (oo9) obj2;
                rn0.a(oo9Var, canvas, rectF3, oo9Var, (FrameLayout) obj);
                return;
            case 2:
                ((rv0) obj2).f.d(canvas, rectF3, (ff) obj);
                return;
            case 3:
                ((x91) obj2).f0.d(canvas, rectF3, (tg0) obj);
                return;
            case 4:
                xd3 xd3Var = (xd3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = xd3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = xd3Var.a.getChildAt(i);
                    if (childAt instanceof oo9) {
                        oo9 oo9Var2 = (oo9) childAt;
                        rn0.a(oo9Var2, canvas, rectF3, oo9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((wq5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((xz6) obj2).V.x(canvas, rectF3, (af6) obj);
                return;
            case 7:
                y08 y08Var = (y08) obj2;
                af6 af6Var = (af6) obj;
                u08[] u08VarArr = y08Var.b;
                int length = u08VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    u08 u08Var = u08VarArr[i2];
                    t08 t08Var = u08Var.h;
                    if (t08Var != null && t08Var.K && t08Var.getVisibility() == 0 && t08Var.getAlpha() > 0.0f) {
                        float alpha = t08Var.getAlpha();
                        if (u08Var != u08VarArr[2]) {
                            if (y08Var.x.getVisibility() == 0 && y08Var.x.getAlpha() > 0.0f) {
                                alpha *= y08Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        rn0.b(t08Var, canvas, rectF2, t08Var, af6Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                vne vneVar = (vne) obj;
                RectF rectF4 = ProfileActivity.o7;
                Paint paint = profileActivity.i7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                a79 a79Var = profileActivity.R;
                if (a79Var != null && a79Var.getParent() == profileActivity.a) {
                    f = profileActivity.i6;
                } else {
                    f = 0.0f;
                }
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i3 < 0) {
                    p99 p99Var = profileActivity.g1;
                    RectF rectF5 = ProfileActivity.o7;
                    if (ipe.c(p99Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        rn0.a(new sd0(profileActivity, (byte) 9), canvas, rectF3, profileActivity.g1, viewGroup);
                    }
                    c79 c79Var = profileActivity.a;
                    Objects.requireNonNull(c79Var);
                    rn0.a(new sd0(c79Var, (byte) 10), canvas, rectF3, profileActivity.a, viewGroup);
                    vneVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    if (i3 < 0) {
                        f2 = profileActivity.R.getY() + profileActivity.a.getY();
                    } else {
                        f2 = Float.MAX_VALUE;
                    }
                    paint.setColor(ord.u0(ord.U6, profileActivity.D0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f2), paint);
                }
                profileActivity.R.x(canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.x0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.r0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.q0, canvas, rectF3, viewGroup);
                return;
            case 9:
                ((wib) obj2).Y.d(canvas, rectF3, (shb) obj);
                return;
            case 10:
                ((ild) obj2).Y.d(canvas, rectF3, (shb) obj);
                return;
            case 11:
                c1f c1fVar = (c1f) obj2;
                rn0.a(new sd0(c1fVar, (byte) 14), canvas, rectF3, c1fVar.w, (FrameLayout) obj);
                return;
            default:
                r1f r1fVar = (r1f) obj2;
                rn0.a(new sd0(r1fVar, (byte) 15), canvas, rectF3, r1fVar.r, (FrameLayout) obj);
                return;
        }
    }
}

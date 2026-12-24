package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class nh0 implements vp5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public nh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(erb erbVar, RectF rectF) {
        byte b = this.a;
        erbVar.b = true;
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
                h9a h9aVar = (h9a) obj2;
                dm0.a(h9aVar, canvas, rectF3, h9aVar, (FrameLayout) obj);
                return;
            case 1:
                bi9 bi9Var = (bi9) obj2;
                dm0.a(bi9Var, canvas, rectF3, bi9Var, (FrameLayout) obj);
                return;
            case 2:
                ((fu0) obj2).f.d(canvas, rectF3, (fe) obj);
                return;
            case 3:
                ((i81) obj2).c0.d(canvas, rectF3, (mh0) obj);
                return;
            case 4:
                qb3 qb3Var = (qb3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = qb3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = qb3Var.a.getChildAt(i);
                    if (childAt instanceof bi9) {
                        bi9 bi9Var2 = (bi9) childAt;
                        dm0.a(bi9Var2, canvas, rectF3, bi9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((rl5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((bu6) obj2).S.x(canvas, rectF3, (bm6) obj);
                return;
            case 7:
                su7 su7Var = (su7) obj2;
                bm6 bm6Var = (bm6) obj;
                ou7[] ou7VarArr = su7Var.b;
                int length = ou7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    ou7 ou7Var = ou7VarArr[i2];
                    nu7 nu7Var = ou7Var.h;
                    if (nu7Var != null && nu7Var.H && nu7Var.getVisibility() == 0 && nu7Var.getAlpha() > 0.0f) {
                        float alpha = nu7Var.getAlpha();
                        if (ou7Var != ou7VarArr[2]) {
                            if (su7Var.x.getVisibility() == 0 && su7Var.x.getAlpha() > 0.0f) {
                                alpha *= su7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        dm0.b(nu7Var, canvas, rectF2, nu7Var, bm6Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                fvc fvcVar = (fvc) obj;
                RectF rectF4 = ProfileActivity.g7;
                Paint paint = profileActivity.a7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                o09 o09Var = profileActivity.O;
                if (o09Var != null && o09Var.getParent() == profileActivity.a) {
                    f = profileActivity.a6;
                } else {
                    f = 0.0f;
                }
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i3 < 0) {
                    b39 b39Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.g7;
                    if (rwc.c(b39Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        dm0.a(new jc0(profileActivity, (byte) 9), canvas, rectF3, profileActivity.d1, viewGroup);
                    }
                    q09 q09Var = profileActivity.a;
                    Objects.requireNonNull(q09Var);
                    dm0.a(new jc0(q09Var, (byte) 10), canvas, rectF3, profileActivity.a, viewGroup);
                    fvcVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    if (i3 < 0) {
                        f2 = profileActivity.O.getY() + profileActivity.a.getY();
                    } else {
                        f2 = Float.MAX_VALUE;
                    }
                    paint.setColor(p0c.u0(p0c.U6, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f2), paint);
                }
                profileActivity.O.x(canvas, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.u0, canvas, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.o0, canvas, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.n0, canvas, rectF3, viewGroup);
                return;
            case 9:
                ((fbb) obj2).V.d(canvas, rectF3, (aab) obj);
                return;
            case 10:
                ((hub) obj2).V.d(canvas, rectF3, (aab) obj);
                return;
            case 11:
                e8d e8dVar = (e8d) obj2;
                dm0.a(new jc0(e8dVar, (byte) 14), canvas, rectF3, e8dVar.w, (FrameLayout) obj);
                return;
            default:
                u8d u8dVar = (u8d) obj2;
                dm0.a(new jc0(u8dVar, (byte) 15), canvas, rectF3, u8dVar.r, (FrameLayout) obj);
                return;
        }
    }
}

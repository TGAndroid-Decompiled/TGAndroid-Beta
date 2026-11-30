package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class dg0 implements bl5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public dg0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(oib oibVar, RectF rectF) {
        byte b = this.a;
        oibVar.b = true;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        RectF rectF2;
        float f;
        float f2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                f2a f2aVar = (f2a) obj2;
                uk0.a(f2aVar, canvas, rectF3, f2aVar, (FrameLayout) obj);
                return;
            case 1:
                ra9 ra9Var = (ra9) obj2;
                uk0.a(ra9Var, canvas, rectF3, ra9Var, (FrameLayout) obj);
                return;
            case 2:
                ((at0) obj2).f.d(canvas, rectF3, (kd) obj);
                return;
            case 3:
                ((a71) obj2).c0.d(canvas, rectF3, (tg0) obj);
                return;
            case 4:
                m93 m93Var = (m93) obj2;
                b6 b6Var = (b6) obj;
                int childCount = m93Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = m93Var.a.getChildAt(i);
                    if (childAt instanceof ra9) {
                        ra9 ra9Var2 = (ra9) childAt;
                        uk0.a(ra9Var2, canvas, rectF3, ra9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((wg5) obj2).n.w(canvas, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((lo6) obj2).S.w(canvas, rectF3, (i46) obj);
                return;
            case 7:
                ep7 ep7Var = (ep7) obj2;
                i46 i46Var = (i46) obj;
                bp7[] bp7VarArr = ep7Var.b;
                int length = bp7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    bp7 bp7Var = bp7VarArr[i2];
                    ap7 ap7Var = bp7Var.f;
                    if (ap7Var != null && ap7Var.H && ap7Var.getVisibility() == 0 && ap7Var.getAlpha() > 0.0f) {
                        float alpha = ap7Var.getAlpha();
                        if (bp7Var != bp7VarArr[2]) {
                            if (ep7Var.w.getVisibility() == 0 && ep7Var.w.getAlpha() > 0.0f) {
                                alpha *= ep7Var.w.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        uk0.b(ap7Var, canvas, rectF2, ap7Var, i46Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                klc klcVar = (klc) obj;
                RectF rectF4 = ProfileActivity.Z6;
                Paint paint = profileActivity.T6;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                vu8 vu8Var = profileActivity.O;
                if (vu8Var != null && vu8Var.getParent() == profileActivity.a) {
                    f = profileActivity.W5;
                } else {
                    f = 0.0f;
                }
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i3 < 0) {
                    xv8 xv8Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.Z6;
                    if (xmc.c(xv8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        uk0.a(new mr0(profileActivity, (byte) 8), canvas, rectF3, profileActivity.d1, viewGroup);
                    }
                    nt8 nt8Var = profileActivity.a;
                    Objects.requireNonNull(nt8Var);
                    uk0.a(new mr0(nt8Var, (byte) 9), canvas, rectF3, profileActivity.a, viewGroup);
                    klcVar.f(canvas, rectF3);
                }
                if (f > 0.0f) {
                    if (i3 < 0) {
                        f2 = profileActivity.O.getY() + profileActivity.a.getY();
                    } else {
                        f2 = Float.MAX_VALUE;
                    }
                    paint.setColor(xrb.v0(xrb.a7, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f2), paint);
                }
                profileActivity.O.w(canvas, rectF3, viewGroup);
                ProfileActivity.E1(profileActivity.u0, canvas, rectF3, viewGroup);
                ProfileActivity.E1(profileActivity.o0, canvas, rectF3, viewGroup);
                ProfileActivity.E1(profileActivity.n0, canvas, rectF3, viewGroup);
                return;
            case 9:
                ((h3b) obj2).V.d(canvas, rectF3, (e2b) obj);
                return;
            default:
                ((qlb) obj2).V.d(canvas, rectF3, (e2b) obj);
                return;
        }
    }
}

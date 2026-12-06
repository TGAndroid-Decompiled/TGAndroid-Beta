package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class gh0 implements hn5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public gh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(imb imbVar, RectF rectF) {
        byte b = this.a;
        imbVar.b = true;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        RectF rectF2;
        float f;
        float f2;
        float f3;
        Canvas canvas2 = canvas;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                q5a q5aVar = (q5a) obj2;
                yl0.a(q5aVar, canvas2, rectF3, q5aVar, (FrameLayout) obj);
                return;
            case 1:
                ce9 ce9Var = (ce9) obj2;
                yl0.a(ce9Var, canvas2, rectF3, ce9Var, (FrameLayout) obj);
                return;
            case 2:
                ((eu0) obj2).f.d(canvas2, rectF3, (yd) obj);
                return;
            case 3:
                ((d81) obj2).c0.d(canvas2, rectF3, (wh0) obj);
                return;
            case 4:
                eb3 eb3Var = (eb3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = eb3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = eb3Var.a.getChildAt(i);
                    if (childAt instanceof ce9) {
                        ce9 ce9Var2 = (ce9) childAt;
                        yl0.a(ce9Var2, canvas2, rectF3, ce9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((dj5) obj2).n.x(canvas2, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((vq6) obj2).S.x(canvas2, rectF3, (p66) obj);
                return;
            case 7:
                rr7 rr7Var = (rr7) obj2;
                p66 p66Var = (p66) obj;
                nr7[] nr7VarArr = rr7Var.b;
                int length = nr7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    nr7 nr7Var = nr7VarArr[i2];
                    mr7 mr7Var = nr7Var.g;
                    if (mr7Var != null && mr7Var.H && mr7Var.getVisibility() == 0 && mr7Var.getAlpha() > 0.0f) {
                        float alpha = mr7Var.getAlpha();
                        if (nr7Var != nr7VarArr[2]) {
                            if (rr7Var.x.getVisibility() == 0 && rr7Var.x.getAlpha() > 0.0f) {
                                alpha *= rr7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        yl0.b(mr7Var, canvas2, rectF2, mr7Var, p66Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                jpc jpcVar = (jpc) obj;
                RectF rectF4 = ProfileActivity.s7;
                kz8 kz8Var = profileActivity.G5;
                Paint paint = profileActivity.m7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                float f22 = profileActivity.f2();
                int i3 = (f22 > 0.0f ? 1 : (f22 == 0.0f ? 0 : -1));
                if (i3 > 0) {
                    kz8Var.a(canvas2, f22);
                }
                vw8 vw8Var = profileActivity.O;
                if (vw8Var != null && vw8Var.getParent() == profileActivity.a) {
                    f = profileActivity.n6;
                } else {
                    f = 0.0f;
                }
                int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i4 < 0) {
                    jz8 jz8Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.s7;
                    if (wqc.c(jz8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        yl0.a(new ps0(profileActivity, (byte) 8), canvas2, rectF3, profileActivity.d1, viewGroup);
                    }
                    xw8 xw8Var = profileActivity.a;
                    Objects.requireNonNull(xw8Var);
                    f2 = 255.0f;
                    yl0.a(new ps0(xw8Var, (byte) 9), canvas2, rectF3, profileActivity.a, viewGroup);
                    jpcVar.f(canvas2, rectF3);
                } else {
                    f2 = 255.0f;
                }
                if (f > 0.0f) {
                    if (i4 < 0) {
                        f3 = profileActivity.O.getY() + profileActivity.a.getY();
                    } else {
                        f3 = Float.MAX_VALUE;
                    }
                    if (i3 > 0) {
                        canvas2.save();
                        canvas2.clipRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f3));
                        kz8Var.a(canvas2, f);
                        canvas2.restore();
                    }
                    if (f22 < 1.0f) {
                        paint.setColor(svb.w0(svb.a7, profileActivity.A0));
                        paint.setAlpha((int) ((1.0f - f22) * f * f2));
                        canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f3), paint);
                        canvas2 = canvas;
                    }
                }
                profileActivity.O.x(canvas2, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.u0, canvas2, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.o0, canvas2, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.n0, canvas2, rectF3, viewGroup);
                return;
            case 9:
                ((c7b) obj2).V.d(canvas2, rectF3, (x5b) obj);
                return;
            default:
                ((kpb) obj2).V.d(canvas2, rectF3, (x5b) obj);
                return;
        }
    }
}

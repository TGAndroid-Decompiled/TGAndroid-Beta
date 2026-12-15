package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class nh0 implements kp5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public nh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(xob xobVar, RectF rectF) {
        byte b = this.a;
        xobVar.b = true;
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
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
                m7a m7aVar = (m7a) obj2;
                em0.a(m7aVar, canvas2, rectF3, m7aVar, (FrameLayout) obj);
                return;
            case 1:
                gg9 gg9Var = (gg9) obj2;
                em0.a(gg9Var, canvas2, rectF3, gg9Var, (FrameLayout) obj);
                return;
            case 2:
                ((ju0) obj2).f.d(canvas2, rectF3, (fe) obj);
                return;
            case 3:
                ((l81) obj2).c0.d(canvas2, rectF3, (mh0) obj);
                return;
            case 4:
                vb3 vb3Var = (vb3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = vb3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = vb3Var.a.getChildAt(i);
                    if (childAt instanceof gg9) {
                        gg9 gg9Var2 = (gg9) childAt;
                        em0.a(gg9Var2, canvas2, rectF3, gg9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((gl5) obj2).n.x(canvas2, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((zs6) obj2).S.x(canvas2, rectF3, (v86) obj);
                return;
            case 7:
                pt7 pt7Var = (pt7) obj2;
                v86 v86Var = (v86) obj;
                lt7[] lt7VarArr = pt7Var.b;
                int length = lt7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    lt7 lt7Var = lt7VarArr[i2];
                    kt7 kt7Var = lt7Var.g;
                    if (kt7Var != null && kt7Var.H && kt7Var.getVisibility() == 0 && kt7Var.getAlpha() > 0.0f) {
                        float alpha = kt7Var.getAlpha();
                        if (lt7Var != lt7VarArr[2]) {
                            if (pt7Var.x.getVisibility() == 0 && pt7Var.x.getAlpha() > 0.0f) {
                                alpha *= pt7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        em0.b(kt7Var, canvas2, rectF2, kt7Var, v86Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                yrc yrcVar = (yrc) obj;
                RectF rectF4 = ProfileActivity.s7;
                q19 q19Var = profileActivity.G5;
                Paint paint = profileActivity.m7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                float g2 = profileActivity.g2();
                int i3 = (g2 > 0.0f ? 1 : (g2 == 0.0f ? 0 : -1));
                if (i3 > 0) {
                    q19Var.a(canvas2, g2);
                }
                zy8 zy8Var = profileActivity.O;
                if (zy8Var != null && zy8Var.getParent() == profileActivity.a) {
                    f = profileActivity.n6;
                } else {
                    f = 0.0f;
                }
                int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i4 < 0) {
                    p19 p19Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.s7;
                    if (ktc.c(p19Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        em0.a(new jc0(profileActivity, (byte) 9), canvas2, rectF3, profileActivity.d1, viewGroup);
                    }
                    bz8 bz8Var = profileActivity.a;
                    Objects.requireNonNull(bz8Var);
                    f2 = 255.0f;
                    em0.a(new jc0(bz8Var, (byte) 10), canvas2, rectF3, profileActivity.a, viewGroup);
                    yrcVar.e(canvas2, rectF3);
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
                        q19Var.a(canvas2, f);
                        canvas2.restore();
                    }
                    if (g2 < 1.0f) {
                        paint.setColor(gyb.u0(gyb.U6, profileActivity.A0));
                        paint.setAlpha((int) ((1.0f - g2) * f * f2));
                        canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f3), paint);
                        canvas2 = canvas;
                    }
                }
                profileActivity.O.x(canvas2, rectF3, viewGroup);
                ProfileActivity.L1(profileActivity.u0, canvas2, rectF3, viewGroup);
                ProfileActivity.L1(profileActivity.o0, canvas2, rectF3, viewGroup);
                ProfileActivity.L1(profileActivity.n0, canvas2, rectF3, viewGroup);
                return;
            case 9:
                ((m9b) obj2).V.d(canvas2, rectF3, (h8b) obj);
                return;
            default:
                ((bsb) obj2).V.d(canvas2, rectF3, (h8b) obj);
                return;
        }
    }
}

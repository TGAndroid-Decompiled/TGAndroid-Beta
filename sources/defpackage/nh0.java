package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class nh0 implements hp5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public nh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(sob sobVar, RectF rectF) {
        byte b = this.a;
        sobVar.b = true;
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
                j7a j7aVar = (j7a) obj2;
                em0.a(j7aVar, canvas2, rectF3, j7aVar, (FrameLayout) obj);
                return;
            case 1:
                dg9 dg9Var = (dg9) obj2;
                em0.a(dg9Var, canvas2, rectF3, dg9Var, (FrameLayout) obj);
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
                    if (childAt instanceof dg9) {
                        dg9 dg9Var2 = (dg9) childAt;
                        em0.a(dg9Var2, canvas2, rectF3, dg9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((dl5) obj2).n.x(canvas2, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((ws6) obj2).S.x(canvas2, rectF3, (s86) obj);
                return;
            case 7:
                mt7 mt7Var = (mt7) obj2;
                s86 s86Var = (s86) obj;
                it7[] it7VarArr = mt7Var.b;
                int length = it7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    it7 it7Var = it7VarArr[i2];
                    ht7 ht7Var = it7Var.g;
                    if (ht7Var != null && ht7Var.H && ht7Var.getVisibility() == 0 && ht7Var.getAlpha() > 0.0f) {
                        float alpha = ht7Var.getAlpha();
                        if (it7Var != it7VarArr[2]) {
                            if (mt7Var.x.getVisibility() == 0 && mt7Var.x.getAlpha() > 0.0f) {
                                alpha *= mt7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        em0.b(ht7Var, canvas2, rectF2, ht7Var, s86Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                urc urcVar = (urc) obj;
                RectF rectF4 = ProfileActivity.s7;
                n19 n19Var = profileActivity.G5;
                Paint paint = profileActivity.m7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                float g2 = profileActivity.g2();
                int i3 = (g2 > 0.0f ? 1 : (g2 == 0.0f ? 0 : -1));
                if (i3 > 0) {
                    n19Var.a(canvas2, g2);
                }
                wy8 wy8Var = profileActivity.O;
                if (wy8Var != null && wy8Var.getParent() == profileActivity.a) {
                    f = profileActivity.n6;
                } else {
                    f = 0.0f;
                }
                int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i4 < 0) {
                    m19 m19Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.s7;
                    if (gtc.c(m19Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        em0.a(new jc0(profileActivity, (byte) 9), canvas2, rectF3, profileActivity.d1, viewGroup);
                    }
                    yy8 yy8Var = profileActivity.a;
                    Objects.requireNonNull(yy8Var);
                    f2 = 255.0f;
                    em0.a(new jc0(yy8Var, (byte) 10), canvas2, rectF3, profileActivity.a, viewGroup);
                    urcVar.e(canvas2, rectF3);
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
                        n19Var.a(canvas2, f);
                        canvas2.restore();
                    }
                    if (g2 < 1.0f) {
                        paint.setColor(cyb.u0(cyb.U6, profileActivity.A0));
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
                ((j9b) obj2).V.d(canvas2, rectF3, (d8b) obj);
                return;
            default:
                ((urb) obj2).V.d(canvas2, rectF3, (d8b) obj);
                return;
        }
    }
}

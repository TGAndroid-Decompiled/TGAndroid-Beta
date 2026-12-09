package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class mh0 implements lo5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public mh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(enb enbVar, RectF rectF) {
        byte b = this.a;
        enbVar.b = true;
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
                k6a k6aVar = (k6a) obj2;
                dm0.a(k6aVar, canvas2, rectF3, k6aVar, (FrameLayout) obj);
                return;
            case 1:
                hf9 hf9Var = (hf9) obj2;
                dm0.a(hf9Var, canvas2, rectF3, hf9Var, (FrameLayout) obj);
                return;
            case 2:
                ((ju0) obj2).f.d(canvas2, rectF3, (fe) obj);
                return;
            case 3:
                ((i81) obj2).c0.d(canvas2, rectF3, (lh0) obj);
                return;
            case 4:
                jb3 jb3Var = (jb3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = jb3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = jb3Var.a.getChildAt(i);
                    if (childAt instanceof hf9) {
                        hf9 hf9Var2 = (hf9) childAt;
                        dm0.a(hf9Var2, canvas2, rectF3, hf9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((hk5) obj2).n.x(canvas2, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((as6) obj2).S.x(canvas2, rectF3, (i46) obj);
                return;
            case 7:
                zs7 zs7Var = (zs7) obj2;
                i46 i46Var = (i46) obj;
                vs7[] vs7VarArr = zs7Var.b;
                int length = vs7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    vs7 vs7Var = vs7VarArr[i2];
                    us7 us7Var = vs7Var.g;
                    if (us7Var != null && us7Var.H && us7Var.getVisibility() == 0 && us7Var.getAlpha() > 0.0f) {
                        float alpha = us7Var.getAlpha();
                        if (vs7Var != vs7VarArr[2]) {
                            if (zs7Var.x.getVisibility() == 0 && zs7Var.x.getAlpha() > 0.0f) {
                                alpha *= zs7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        dm0.b(us7Var, canvas2, rectF2, us7Var, i46Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                dqc dqcVar = (dqc) obj;
                RectF rectF4 = ProfileActivity.s7;
                s09 s09Var = profileActivity.G5;
                Paint paint = profileActivity.m7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                float f22 = profileActivity.f2();
                int i3 = (f22 > 0.0f ? 1 : (f22 == 0.0f ? 0 : -1));
                if (i3 > 0) {
                    s09Var.a(canvas2, f22);
                }
                by8 by8Var = profileActivity.O;
                if (by8Var != null && by8Var.getParent() == profileActivity.a) {
                    f = profileActivity.n6;
                } else {
                    f = 0.0f;
                }
                int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i4 < 0) {
                    r09 r09Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.s7;
                    if (prc.c(r09Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        dm0.a(new us0(profileActivity, (byte) 8), canvas2, rectF3, profileActivity.d1, viewGroup);
                    }
                    dy8 dy8Var = profileActivity.a;
                    Objects.requireNonNull(dy8Var);
                    f2 = 255.0f;
                    dm0.a(new us0(dy8Var, (byte) 9), canvas2, rectF3, profileActivity.a, viewGroup);
                    dqcVar.f(canvas2, rectF3);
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
                        s09Var.a(canvas2, f);
                        canvas2.restore();
                    }
                    if (f22 < 1.0f) {
                        paint.setColor(nwb.w0(nwb.a7, profileActivity.A0));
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
                ((y7b) obj2).V.d(canvas2, rectF3, (s6b) obj);
                return;
            default:
                ((gqb) obj2).V.d(canvas2, rectF3, (s6b) obj);
                return;
        }
    }
}

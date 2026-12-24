package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.StateSet;
public abstract class d8c {
    public static final int a = l8c.X5;
    public static float[] b;

    public static float[] a(float... fArr) {
        if (fArr.length == 0) {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        return fArr.length == 1 ? new float[]{cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0])} : fArr.length == 2 ? new float[]{cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[1]), cn.M(fArr[1]), cn.M(fArr[1]), cn.M(fArr[1])} : fArr.length == 3 ? new float[]{cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[1]), cn.M(fArr[1]), cn.M(fArr[2]), cn.M(fArr[2]), cn.M(fArr[2]), cn.M(fArr[2])} : fArr.length < 8 ? new float[]{cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[1]), cn.M(fArr[1]), cn.M(fArr[2]), cn.M(fArr[2]), cn.M(fArr[3]), cn.M(fArr[3])} : new float[]{cn.M(fArr[0]), cn.M(fArr[1]), cn.M(fArr[2]), cn.M(fArr[3]), cn.M(fArr[4]), cn.M(fArr[5]), cn.M(fArr[6]), cn.M(fArr[7])};
    }

    public static int b(int i) {
        float f;
        float f2;
        float f3;
        float[] fArr = b;
        if (fArr == null) {
            fArr = new float[3];
            b = fArr;
        }
        Color.colorToHSV(i, fArr);
        float[] fArr2 = b;
        float f4 = fArr2[1];
        if (f4 > 0.01f) {
            if (l8c.I.o()) {
                f2 = 0.25f;
            } else {
                f2 = -0.25f;
            }
            fArr2[1] = Math.min(1.0f, Math.max(0.0f, f4 + f2));
            float[] fArr3 = b;
            float f5 = fArr3[2];
            if (l8c.I.o()) {
                f3 = 0.05f;
            } else {
                f3 = -0.05f;
            }
            fArr3[2] = Math.min(1.0f, Math.max(0.0f, f5 + f3));
        } else {
            float f6 = fArr2[2];
            if (l8c.I.o()) {
                f = 0.1f;
            } else {
                f = -0.1f;
            }
            fArr2[2] = Math.min(1.0f, Math.max(0.0f, f6 + f));
        }
        return Color.HSVToColor(127, b);
    }

    public static l4a c(vs5 vs5Var, int i) {
        ColorStateList colorStateList = new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i});
        vs5 vs5Var2 = new vs5();
        if (vs5.c == null) {
            Paint paint = new Paint(1);
            vs5.c = paint;
            paint.setColor(-1);
        }
        vs5Var2.b = vs5.c;
        return new RippleDrawable(colorStateList, vs5Var, vs5Var2);
    }

    public static l4a d(int i, int i2, float... fArr) {
        ShapeDrawable shapeDrawable;
        ShapeDrawable shapeDrawable2;
        if (i != 0) {
            int i3 = 0;
            while (true) {
                if (i3 < Math.min(8, fArr.length)) {
                    if (fArr[i3] > 0.0f) {
                        ShapeDrawable shapeDrawable3 = new ShapeDrawable(new RoundRectShape(a(fArr), null, null));
                        shapeDrawable3.getPaint().setColor(i);
                        shapeDrawable = shapeDrawable3;
                        break;
                    }
                    i3++;
                } else {
                    shapeDrawable = new ColorDrawable(i);
                    break;
                }
            }
        } else {
            shapeDrawable = null;
        }
        int i4 = 0;
        while (true) {
            if (i4 < Math.min(8, fArr.length)) {
                if (fArr[i4] > 0.0f) {
                    shapeDrawable2 = new ShapeDrawable(new RoundRectShape(a(fArr), null, null));
                    shapeDrawable2.getPaint().setColor(-1);
                    break;
                }
                i4++;
            } else {
                shapeDrawable2 = new ShapeDrawable(new RectShape());
                shapeDrawable2.getPaint().setColor(-1);
                break;
            }
        }
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i2}), shapeDrawable, shapeDrawable2);
    }

    public static l4a e(int i, float... fArr) {
        return d(i, b(i), fArr);
    }

    public static l4a f(int i, float... fArr) {
        return e(l8c.v0(null, i, false), fArr);
    }
}

package defpackage;

import android.graphics.PointF;
public final class f39 {
    public final String a;
    public final PointF[] b;
    public final float c;
    public final float d;

    public f39(String str, PointF[] pointFArr) {
        this.a = str;
        this.b = pointFArr;
        float f = 0.0f;
        float f2 = 0.0f;
        for (PointF pointF : pointFArr) {
            f += pointF.x;
            f2 += pointF.y;
        }
        this.c = f / pointFArr.length;
        this.d = f2 / pointFArr.length;
    }
}

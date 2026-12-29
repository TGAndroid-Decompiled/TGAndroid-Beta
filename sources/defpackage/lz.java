package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class lz {
    public final Drawable a;
    public final int b;
    public final Paint c = new Paint();
    public final Paint d = new Paint(1);
    public final RectF e = new RectF();
    private final Path f = new Path();
    public final float[] g = new float[8];
    public float h = Float.NaN;
    public float i;
    public float j;
    public float k;
    public float l;

    public lz(int i, Drawable drawable) {
        this.a = drawable;
        this.b = i;
    }

    public final void a(Canvas canvas, yz yzVar) {
        float M = nm.M(12.0f) * yzVar.v;
        float M2 = nm.M(45.0f) + yzVar.e;
        if (M < 1.0f) {
            canvas.clipRect(yzVar.h, yzVar.u, yzVar.i, M2);
            return;
        }
        float f = this.h;
        float f2 = yzVar.u;
        if (f != f2 || this.i != M || this.j != yzVar.h || this.k != yzVar.i || this.l != M2) {
            this.h = f2;
            this.i = M;
            this.j = yzVar.h;
            this.k = yzVar.i;
            this.l = M2;
            this.f.rewind();
            RectF rectF = this.e;
            rectF.set(yzVar.h, yzVar.u, yzVar.i, M2);
            float[] fArr = this.g;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        canvas.clipPath(this.f);
    }

    public final void b(Canvas canvas, yz yzVar, int i, int i2) {
        int i3;
        int i4;
        Drawable drawable = this.a;
        drawable.setAlpha(255);
        int i5 = this.b;
        drawable.setBounds(0, i2 - i5, i, y69.v(45.0f, yzVar.e, i5));
        drawable.draw(canvas);
        if (yzVar.v < 1.0f) {
            int i6 = yzVar.w;
            Paint paint = this.c;
            paint.setColor(i6);
            paint.setAlpha((int) ((1.0f - yzVar.v) * Color.alpha(yzVar.w)));
            int M = nm.M(24.0f);
            float f = i2;
            float f2 = i2 + M;
            canvas.drawRect(yzVar.h, f, i3 + M, f2, paint);
            canvas.drawRect(i4 - M, f, yzVar.i, f2, paint);
        }
    }

    public final void c(Canvas canvas, yz yzVar, int i, int i2, float f, float f2, float f3, float f4) {
        if (f3 > f && f4 > f2) {
            canvas.save();
            canvas.clipRect(f, f2, f3, f4);
            b(canvas, yzVar, i, i2);
            canvas.restore();
        }
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class e02 extends ok5 {
    public final RectF l1;
    private final Path m1;
    private final Path n1;
    public float o1;
    public float p1;
    public float q1;
    public float r1;
    public int s1;
    public float t1;
    public final Paint u1;

    public e02(Context context) {
        super(context, 2);
        this.l1 = new RectF();
        this.m1 = new Path();
        this.n1 = new Path();
        this.o1 = -1.0f;
        this.p1 = -1.0f;
        this.q1 = -1.0f;
        this.s1 = -1;
        this.t1 = pl.O(7.0f);
        this.u1 = new Paint(1);
        this.E = pl.O(8.0f);
        this.F = pl.O(7.0f);
    }

    public static void A(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        double acos = Math.acos(Utilities.i((f4 * f6) + (f3 * f5), 1.0f, -1.0f));
        float tan = (float) (Math.tan(acos / 2.0d) * f7);
        float tan2 = ((float) (Math.tan(acos / 4.0d) * 1.3333333333333333d)) * f7;
        float f8 = f - (f3 * tan);
        float f9 = f2 - (f4 * tan);
        float f10 = (f5 * tan) + f;
        float f11 = (tan * f6) + f2;
        path.lineTo(f8, f9);
        path.cubicTo((f3 * tan2) + f8, (f4 * tan2) + f9, f10 - (f5 * tan2), f11 - (f6 * tan2), f10, f11);
    }

    @Override
    public final void c(Canvas canvas, float f) {
        float O;
        Paint paint;
        if (-1 != this.s1) {
            this.s1 = -1;
            this.I.u(-1);
            this.K.setColor(-1);
        }
        Path path = this.F0;
        RectF rectF = this.l1;
        path.computeBounds(rectF, true);
        rectF.right -= this.t1;
        if (rectF.height() < pl.O(44.0f)) {
            O = Math.round(rectF.height() * 0.36f);
        } else {
            O = pl.O(7.0f);
        }
        if (Math.abs(O - this.t1) > 0.5f) {
            this.t1 = O;
            float f2 = O / pl.p;
            this.E = pl.O(8.0f);
            this.F = pl.O(f2);
            p(0.0f, this.r1 + 0.01f);
            this.o1 = -1.0f;
            invalidate();
            return;
        }
        float i = Utilities.i(this.r1, rectF.bottom - pl.O(8.0f), pl.O(8.0f) + rectF.top) - rectF.top;
        if (Math.abs(rectF.width() - this.o1) > 0.5f || Math.abs(rectF.height() - this.p1) > 0.5f || Math.abs(i - this.q1) > 0.5f) {
            float width = rectF.width();
            float height = rectF.height();
            this.o1 = width;
            this.p1 = height;
            this.q1 = i;
            if (height < pl.O(44.0f)) {
                float f3 = height / 2.0f;
                float f4 = this.t1;
                float O2 = pl.O(7.0f);
                float O3 = pl.O(4.0f);
                double d = f3;
                double d2 = O3;
                float O4 = ((f4 + width) - pl.O(2.0f)) + ((float) ((d2 / Math.sin(Math.atan2(f4, d))) - d2));
                float f5 = O4 - width;
                float hypot = (float) Math.hypot(f5, d);
                float f6 = f5 / hypot;
                float f7 = f3 / hypot;
                Path path2 = this.m1;
                path2.rewind();
                path2.moveTo(f3, 0.0f);
                A(path2, width, 0.0f, 1.0f, 0.0f, f6, f7, O2);
                float f8 = -f6;
                A(path2, O4, f3, f6, f7, f8, f7, O3);
                A(path2, width, height, f8, f7, -1.0f, 0.0f, O2);
                path2.lineTo(f3, height);
                path2.arcTo(0.0f, 0.0f, f3 * 2.0f, height, 90.0f, 180.0f, false);
                path2.close();
            } else {
                float O5 = pl.O(8.0f);
                float O6 = pl.O(7.0f);
                float min = Math.min(height / 2.0f, pl.O(18.0f));
                float f9 = i - O5;
                float max = Math.max(pl.O(4.0f), Math.min(min, Math.min(f9, (height - i) - O5)));
                Path path3 = this.m1;
                path3.rewind();
                path3.moveTo(min, 0.0f);
                float f10 = width - max;
                path3.lineTo(f10, 0.0f);
                path3.quadTo(width, 0.0f, width, max);
                float max2 = Math.max(max, f9);
                float f11 = height - max;
                float min2 = Math.min(f11, i + O5);
                path3.lineTo(width, max2);
                float O7 = pl.O(2.0f);
                float O8 = pl.O(1.5f);
                double d3 = O7;
                float O9 = ((O6 + width) - pl.O(2.0f)) + ((float) ((d3 / Math.sin(Math.atan2(O5, O6))) - d3));
                float f12 = O9 - width;
                double d4 = f12;
                float f13 = i - max2;
                float hypot2 = (float) Math.hypot(d4, f13);
                float f14 = f12 / hypot2;
                float f15 = f13 / hypot2;
                float f16 = min2 - i;
                float hypot3 = (float) Math.hypot(d4, f16);
                float f17 = (-f12) / hypot3;
                float f18 = f16 / hypot3;
                A(path3, width, max2, 0.0f, 1.0f, f14, f15, O8);
                A(path3, O9, i, f14, f15, f17, f18, O7);
                A(path3, width, min2, f17, f18, 0.0f, 1.0f, O8);
                path3.lineTo(width, f11);
                path3.quadTo(width, height, f10, height);
                path3.lineTo(min, height);
                float f19 = min * 2.0f;
                path3.arcTo(0.0f, height - f19, f19, height, 90.0f, 90.0f, false);
                path3.lineTo(0.0f, min);
                path3.arcTo(0.0f, 0.0f, f19, f19, 180.0f, 90.0f, false);
                path3.close();
            }
        }
        this.m1.offset(rectF.left, rectF.top, this.n1);
        int color = this.G.getColor();
        Paint paint2 = this.u1;
        paint2.setColor(color);
        paint2.setAlpha((int) (Color.alpha(paint.getColor()) * f));
        canvas.drawPath(this.n1, paint2);
    }

    @Override
    public final void p(float f, float f2) {
        this.r1 = f2;
        super.p(f, f2);
    }
}

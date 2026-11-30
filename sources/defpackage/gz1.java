package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class gz1 extends ni5 {
    public final RectF X0;
    private final Path Y0;
    private final Path Z0;
    public float a1;
    public float b1;
    public float c1;
    public float d1;
    public int e1;
    public float f1;
    public final Paint g1;

    public gz1(Context context) {
        super(context, 2);
        this.X0 = new RectF();
        this.Y0 = new Path();
        this.Z0 = new Path();
        this.a1 = -1.0f;
        this.b1 = -1.0f;
        this.c1 = -1.0f;
        this.e1 = -1;
        this.f1 = hl.O(7.0f);
        this.g1 = new Paint(1);
        this.E = hl.O(8.0f);
        this.F = hl.O(7.0f);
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
        if (-1 != this.e1) {
            this.e1 = -1;
            this.I.u(-1);
            this.K.setColor(-1);
        }
        Path path = this.F0;
        RectF rectF = this.X0;
        path.computeBounds(rectF, true);
        rectF.right -= this.f1;
        if (rectF.height() < hl.O(44.0f)) {
            O = Math.round(rectF.height() * 0.36f);
        } else {
            O = hl.O(7.0f);
        }
        if (Math.abs(O - this.f1) > 0.5f) {
            this.f1 = O;
            float f2 = O / hl.p;
            this.E = hl.O(8.0f);
            this.F = hl.O(f2);
            p(0.0f, this.d1 + 0.01f);
            this.a1 = -1.0f;
            invalidate();
            return;
        }
        float i = Utilities.i(this.d1, rectF.bottom - hl.O(8.0f), hl.O(8.0f) + rectF.top) - rectF.top;
        if (Math.abs(rectF.width() - this.a1) > 0.5f || Math.abs(rectF.height() - this.b1) > 0.5f || Math.abs(i - this.c1) > 0.5f) {
            float width = rectF.width();
            float height = rectF.height();
            this.a1 = width;
            this.b1 = height;
            this.c1 = i;
            if (height < hl.O(44.0f)) {
                float f3 = height / 2.0f;
                float f4 = this.f1;
                float O2 = hl.O(7.0f);
                float O3 = hl.O(4.0f);
                double d = f3;
                double d2 = O3;
                float O4 = ((f4 + width) - hl.O(2.0f)) + ((float) ((d2 / Math.sin(Math.atan2(f4, d))) - d2));
                float f5 = O4 - width;
                float hypot = (float) Math.hypot(f5, d);
                float f6 = f5 / hypot;
                float f7 = f3 / hypot;
                Path path2 = this.Y0;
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
                float O5 = hl.O(8.0f);
                float O6 = hl.O(7.0f);
                float min = Math.min(height / 2.0f, hl.O(18.0f));
                float f9 = i - O5;
                float max = Math.max(hl.O(4.0f), Math.min(min, Math.min(f9, (height - i) - O5)));
                Path path3 = this.Y0;
                path3.rewind();
                path3.moveTo(min, 0.0f);
                float f10 = width - max;
                path3.lineTo(f10, 0.0f);
                path3.quadTo(width, 0.0f, width, max);
                float max2 = Math.max(max, f9);
                float f11 = height - max;
                float min2 = Math.min(f11, i + O5);
                path3.lineTo(width, max2);
                float O7 = hl.O(2.0f);
                float O8 = hl.O(1.5f);
                double d3 = O7;
                float O9 = ((O6 + width) - hl.O(2.0f)) + ((float) ((d3 / Math.sin(Math.atan2(O5, O6))) - d3));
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
        this.Y0.offset(rectF.left, rectF.top, this.Z0);
        int color = this.G.getColor();
        Paint paint2 = this.g1;
        paint2.setColor(color);
        paint2.setAlpha((int) (Color.alpha(paint.getColor()) * f));
        canvas.drawPath(this.Z0, paint2);
    }

    @Override
    public final void p(float f, float f2) {
        this.d1 = f2;
        super.p(f, f2);
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class kl2 extends Drawable {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Path d;
    public final float[] e;
    public final boolean f;

    public kl2(jl2 jl2Var, boolean z) {
        float f;
        float f2;
        float f3;
        jl2 jl2Var2 = jl2Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        Path path = new Path();
        this.d = path;
        this.e = new float[8];
        this.f = z;
        paint.setColor(-1);
        float O = gl.O(13.333333f);
        float O2 = gl.O(18.666666f);
        float O3 = gl.O(3.0f);
        float O4 = gl.O(10.0f);
        float O5 = gl.O(15.333333f);
        float O6 = gl.O(1.0f);
        float f4 = 1.33f;
        float O7 = gl.O(1.33f);
        path.setFillType(Path.FillType.EVEN_ODD);
        RectF rectF = gl.P;
        float f5 = 2.0f;
        rectF.set((-O) / 2.0f, (-O2) / 2.0f, O / 2.0f, O2 / 2.0f);
        path.addRoundRect(rectF, O3, O3, Path.Direction.CW);
        ArrayList arrayList = jl2Var2.e;
        int i = jl2Var2.c;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            int i4 = i3 + 1;
            il2 il2Var = (il2) obj;
            int[] iArr = jl2Var2.d;
            float f6 = f4;
            int i5 = il2Var.c;
            int i6 = il2Var.b;
            int i7 = iArr[i5];
            float f7 = f5;
            int i8 = i7 - 1;
            float max = (O4 - (Math.max(i2, i8) * O7)) / i7;
            int i9 = i - 1;
            int i10 = i2;
            float max2 = (O5 - (Math.max(i2, i9) * O7)) / i;
            RectF rectF2 = gl.P;
            ArrayList arrayList2 = arrayList;
            float f8 = (-O4) / f7;
            int i11 = i;
            float f9 = i6;
            float f10 = f9 * O7;
            int i12 = size;
            float f11 = (-O5) / f7;
            float f12 = O4;
            float f13 = i5;
            float f14 = f13 * O7;
            float f15 = O5;
            float f16 = O6;
            rectF2.set(f10 + (max * f9) + f8, f14 + (max2 * f13) + f11, ks2.i(max, i6 + 1, f8, f10), ks2.i(max2, i5 + 1, f11, f14));
            float[] fArr = this.e;
            float f17 = 0.0f;
            if (i6 == 0 && i5 == 0) {
                f = f16;
            } else {
                f = 0.0f;
            }
            fArr[1] = f;
            fArr[i10] = f;
            if (i6 == i8 && i5 == 0) {
                f2 = f16;
            } else {
                f2 = 0.0f;
            }
            fArr[3] = f2;
            fArr[2] = f2;
            if (i6 == i8 && i5 == i9) {
                f3 = f16;
            } else {
                f3 = 0.0f;
            }
            fArr[5] = f3;
            fArr[4] = f3;
            if (i6 == 0 && i5 == i9) {
                f17 = f16;
            }
            fArr[7] = f17;
            fArr[6] = f17;
            this.d.addRoundRect(rectF2, fArr, Path.Direction.CW);
            jl2Var2 = jl2Var;
            f4 = f6;
            f5 = f7;
            i2 = i10;
            arrayList = arrayList2;
            i = i11;
            i3 = i4;
            size = i12;
            O4 = f12;
            O6 = f16;
            O5 = f15;
        }
        Paint paint2 = this.b;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.b.setStrokeWidth(gl.M(3.33f));
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.c.setStyle(style);
        this.c.setStrokeWidth(gl.M(f4));
        this.c.setColor(-1);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.c.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.f;
        if (z) {
            canvas.saveLayerAlpha(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, 255, 31);
        } else {
            canvas.save();
        }
        canvas.translate(getBounds().centerX(), getBounds().centerY());
        canvas.drawPath(this.d, this.a);
        if (z) {
            canvas.drawLine(-gl.M(8.66f), -gl.M(8.66f), gl.M(8.66f), gl.M(8.66f), this.b);
            canvas.drawLine(-gl.M(8.66f), -gl.M(8.66f), gl.M(8.66f), gl.M(8.66f), this.c);
        }
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return gl.M(32.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return gl.M(32.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}

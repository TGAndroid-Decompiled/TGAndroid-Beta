package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
public final class m15 extends pte {
    public final boolean a;
    public final Paint b = new Paint();
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public final q15 g;

    public m15(q15 q15Var, boolean z) {
        this.g = q15Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        this.e = -1;
        this.f = -1;
        this.a = z;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override
    public final void b() {
        this.e = -1;
    }

    @Override
    public final void c(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        Paint paint2;
        float f2;
        Paint paint3;
        q15 q15Var;
        float f3;
        float f4;
        q15 q15Var2 = this.g;
        Rect bounds = q15Var2.getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f5 = width;
        int ceil = (int) Math.ceil(f5 / 5.0f);
        float f6 = height;
        int ceil2 = (int) Math.ceil(f6 / 5.0f);
        boolean z2 = this.a;
        if (z2) {
            z = q15Var2.w;
        } else {
            z = q15Var2.x;
        }
        Paint paint4 = this.c;
        Paint paint5 = this.d;
        if (!z && this.e == width && this.f == height) {
            q15Var = q15Var2;
            paint2 = paint4;
            f2 = f5;
            paint3 = paint5;
        } else {
            int i = q15Var2.y;
            if (i != 1 && i != 4) {
                paint = paint4;
                f = f5;
            } else {
                paint = paint4;
                f = f6;
            }
            if (z2) {
                r15 r15Var = q15Var2.E;
                r15Var.getClass();
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                paint2.setShader(q15Var2.l(r15Var, f, 0.0f, -1, 5));
                r15 r15Var2 = q15Var2.F;
                r15Var2.getClass();
                paint3.setShader(q15Var2.l(r15Var2, f, 0.0f, q15Var2.I, 5));
                q15Var = q15Var2;
            } else {
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                r15 r15Var3 = q15Var2.G;
                r15Var3.getClass();
                q15Var = q15Var2;
                paint3.setShader(q15Var2.l(r15Var3, f, 0.0f, q15Var2.K, 1));
            }
            this.e = width;
            this.f = height;
            if (z2) {
                q15Var.w = false;
            } else {
                q15Var.x = false;
            }
        }
        Paint paint6 = this.b;
        if (!z2) {
            paint3.setAlpha(paint6.getAlpha());
            canvas.drawRect(0.0f, 0.0f, f2, f6, paint3);
            return;
        }
        Paint paint7 = paint3;
        canvas.save();
        canvas.scale(5.0f, 5.0f);
        float f7 = ceil;
        float f8 = ceil2;
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, f7, f8, paint6);
        if (z2) {
            canvas.drawColor((q15Var.I & 16777215) | (-16777216));
            canvas.save();
            canvas.scale(0.2f, 0.2f);
            float f9 = q15Var.d;
            float f10 = bounds.left + f9;
            float f11 = q15Var.e;
            float f12 = bounds.top + f11;
            canvas.translate(-f10, -f12);
            q15Var.f.e(f10, f12, bounds.right + f9, f11 + bounds.bottom, canvas);
            canvas.restore();
            f3 = f7;
            f4 = f8;
            canvas.drawRect(0.0f, 0.0f, f3, f4, paint2);
        } else {
            f3 = f7;
            f4 = f8;
        }
        canvas.drawRect(0.0f, 0.0f, f3, f4, paint7);
        canvas.restoreToCount(saveLayer);
        canvas.restore();
    }

    @Override
    public final void e(float f) {
        this.b.setAlpha(Math.round(f * 255.0f));
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
public final class l35 extends qyh {
    public final boolean a;
    public final Paint b = new Paint();
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public final p35 g;

    public l35(p35 p35Var, boolean z) {
        this.g = p35Var;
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
        p35 p35Var;
        float f3;
        float f4;
        p35 p35Var2 = this.g;
        Rect bounds = p35Var2.getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f5 = width;
        int ceil = (int) Math.ceil(f5 / 5.0f);
        float f6 = height;
        int ceil2 = (int) Math.ceil(f6 / 5.0f);
        boolean z2 = this.a;
        if (z2) {
            z = p35Var2.w;
        } else {
            z = p35Var2.x;
        }
        Paint paint4 = this.c;
        Paint paint5 = this.d;
        if (!z && this.e == width && this.f == height) {
            p35Var = p35Var2;
            paint2 = paint4;
            f2 = f5;
            paint3 = paint5;
        } else {
            int i = p35Var2.y;
            if (i != 1 && i != 4) {
                paint = paint4;
                f = f5;
            } else {
                paint = paint4;
                f = f6;
            }
            if (z2) {
                q35 q35Var = p35Var2.H;
                q35Var.getClass();
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                paint2.setShader(p35Var2.l(q35Var, f, 0.0f, -1, 5));
                q35 q35Var2 = p35Var2.I;
                q35Var2.getClass();
                paint3.setShader(p35Var2.l(q35Var2, f, 0.0f, p35Var2.L, 5));
                p35Var = p35Var2;
            } else {
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                q35 q35Var3 = p35Var2.J;
                q35Var3.getClass();
                p35Var = p35Var2;
                paint3.setShader(p35Var2.l(q35Var3, f, 0.0f, p35Var2.N, 1));
            }
            this.e = width;
            this.f = height;
            if (z2) {
                p35Var.w = false;
            } else {
                p35Var.x = false;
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
            canvas.drawColor((p35Var.L & 16777215) | (-16777216));
            canvas.save();
            canvas.scale(0.2f, 0.2f);
            float f9 = p35Var.d;
            float f10 = bounds.left + f9;
            float f11 = p35Var.e;
            float f12 = bounds.top + f11;
            canvas.translate(-f10, -f12);
            p35Var.f.f(f10, f12, bounds.right + f9, f11 + bounds.bottom, canvas);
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

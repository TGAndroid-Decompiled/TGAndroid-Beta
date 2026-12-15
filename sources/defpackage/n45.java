package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
public final class n45 extends gze {
    public final boolean a;
    public final Paint b = new Paint();
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public final r45 g;

    public n45(r45 r45Var, boolean z) {
        this.g = r45Var;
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
        r45 r45Var;
        float f3;
        float f4;
        r45 r45Var2 = this.g;
        Rect bounds = r45Var2.getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f5 = width;
        int ceil = (int) Math.ceil(f5 / 5.0f);
        float f6 = height;
        int ceil2 = (int) Math.ceil(f6 / 5.0f);
        boolean z2 = this.a;
        if (z2) {
            z = r45Var2.w;
        } else {
            z = r45Var2.x;
        }
        Paint paint4 = this.c;
        Paint paint5 = this.d;
        if (!z && this.e == width && this.f == height) {
            r45Var = r45Var2;
            paint2 = paint4;
            f2 = f5;
            paint3 = paint5;
        } else {
            int i = r45Var2.y;
            if (i != 1 && i != 4) {
                paint = paint4;
                f = f5;
            } else {
                paint = paint4;
                f = f6;
            }
            if (z2) {
                s45 s45Var = r45Var2.E;
                s45Var.getClass();
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                paint2.setShader(r45Var2.l(s45Var, f, 0.0f, -1, 5));
                s45 s45Var2 = r45Var2.F;
                s45Var2.getClass();
                paint3.setShader(r45Var2.l(s45Var2, f, 0.0f, r45Var2.I, 5));
                r45Var = r45Var2;
            } else {
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                s45 s45Var3 = r45Var2.G;
                s45Var3.getClass();
                r45Var = r45Var2;
                paint3.setShader(r45Var2.l(s45Var3, f, 0.0f, r45Var2.K, 1));
            }
            this.e = width;
            this.f = height;
            if (z2) {
                r45Var.w = false;
            } else {
                r45Var.x = false;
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
            canvas.drawColor((r45Var.I & 16777215) | (-16777216));
            canvas.save();
            canvas.scale(0.2f, 0.2f);
            float f9 = r45Var.d;
            float f10 = bounds.left + f9;
            float f11 = r45Var.e;
            float f12 = bounds.top + f11;
            canvas.translate(-f10, -f12);
            r45Var.f.J(f10, f12, bounds.right + f9, f11 + bounds.bottom, canvas);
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

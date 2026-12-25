package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.a;
public final class e19 {
    public static e19 j;
    public final d19 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public c19 f;
    public c19 g;
    public final c19 h;
    public int i;

    public e19() {
        d19 d19Var = new d19(d7c.uk, d7c.vk, d7c.wk, d7c.xk, null);
        this.a = d19Var;
        d19 d19Var2 = new d19(d7c.Ok, d7c.Pk, -1, -1, null);
        this.b = d19Var.f;
        this.e = a.b.getDrawable(2131232322).mutate();
        this.f = c(a.b.getDrawable(2131232377), d19Var);
        this.h = c(a.b.getDrawable(2131232377), d19Var2);
        this.g = c(a.b.getDrawable(2131232324), d19Var);
        this.d = a.b.getDrawable(2131232322).mutate();
        d19Var.a();
        b();
    }

    public static c19 c(Drawable drawable, d19 d19Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        d19Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        d19Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, d19Var.f);
        d19Var.f.setXfermode(null);
        int[] iArr = d19Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static e19 d() {
        e19 e19Var = j;
        if (e19Var == null) {
            e19 e19Var2 = new e19();
            j = e19Var2;
            return e19Var2;
        }
        return e19Var;
    }

    public final c19 a(c19 c19Var) {
        d19 d19Var = this.a;
        int[] iArr = d19Var.l;
        int i = iArr[0];
        int[] iArr2 = c19Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return c19Var;
        }
        return c(c19Var.b, d19Var);
    }

    public final void b() {
        int i = d7c.t9;
        if (d7c.v0(null, i, false) != this.i) {
            this.i = d7c.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (cq7.w1(yuc.w0).S3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(d7c.v0(null, d7c.xi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

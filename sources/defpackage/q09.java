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
public final class q09 {
    public static q09 j;
    public final p09 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public o09 f;
    public o09 g;
    public final o09 h;
    public int i;

    public q09() {
        p09 p09Var = new p09(j6c.uk, j6c.vk, j6c.wk, j6c.xk, null);
        this.a = p09Var;
        p09 p09Var2 = new p09(j6c.Ok, j6c.Pk, -1, -1, null);
        this.b = p09Var.f;
        this.e = a.b.getDrawable(2131232321).mutate();
        this.f = c(a.b.getDrawable(2131232376), p09Var);
        this.h = c(a.b.getDrawable(2131232376), p09Var2);
        this.g = c(a.b.getDrawable(2131232323), p09Var);
        this.d = a.b.getDrawable(2131232321).mutate();
        p09Var.a();
        b();
    }

    public static o09 c(Drawable drawable, p09 p09Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        p09Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        p09Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, p09Var.f);
        p09Var.f.setXfermode(null);
        int[] iArr = p09Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static q09 d() {
        q09 q09Var = j;
        if (q09Var == null) {
            q09 q09Var2 = new q09();
            j = q09Var2;
            return q09Var2;
        }
        return q09Var;
    }

    public final o09 a(o09 o09Var) {
        p09 p09Var = this.a;
        int[] iArr = p09Var.l;
        int i = iArr[0];
        int[] iArr2 = o09Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return o09Var;
        }
        return c(o09Var.b, p09Var);
    }

    public final void b() {
        int i = j6c.t9;
        if (j6c.v0(null, i, false) != this.i) {
            this.i = j6c.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (ep7.s1(ztc.w0).N3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(j6c.v0(null, j6c.xi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

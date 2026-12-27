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
public final class a29 {
    public static a29 j;
    public final z19 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public y19 f;
    public y19 g;
    public final y19 h;
    public int i;

    public a29() {
        z19 z19Var = new z19(ord.uk, ord.vk, ord.wk, ord.xk, null);
        this.a = z19Var;
        z19 z19Var2 = new z19(ord.Ok, ord.Pk, -1, -1, null);
        this.b = z19Var.f;
        this.e = a.b.getDrawable(2131232322).mutate();
        this.f = c(a.b.getDrawable(2131232377), z19Var);
        this.h = c(a.b.getDrawable(2131232377), z19Var2);
        this.g = c(a.b.getDrawable(2131232324), z19Var);
        this.d = a.b.getDrawable(2131232322).mutate();
        z19Var.a();
        b();
    }

    public static y19 c(Drawable drawable, z19 z19Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        z19Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        z19Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, z19Var.f);
        z19Var.f.setXfermode(null);
        int[] iArr = z19Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static a29 d() {
        a29 a29Var = j;
        if (a29Var == null) {
            a29 a29Var2 = new a29();
            j = a29Var2;
            return a29Var2;
        }
        return a29Var;
    }

    public final y19 a(y19 y19Var) {
        z19 z19Var = this.a;
        int[] iArr = z19Var.l;
        int i = iArr[0];
        int[] iArr2 = y19Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return y19Var;
        }
        return c(y19Var.b, z19Var);
    }

    public final void b() {
        int i = ord.t9;
        if (ord.v0(null, i, false) != this.i) {
            this.i = ord.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (kq7.w1(mfe.w0).T3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(ord.v0(null, ord.xi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

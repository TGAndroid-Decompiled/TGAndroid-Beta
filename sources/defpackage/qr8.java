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
public final class qr8 {
    public static qr8 j;
    public final pr8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public or8 f;
    public or8 g;
    public final or8 h;
    public int i;

    public qr8() {
        pr8 pr8Var = new pr8(lvb.Ck, lvb.Dk, lvb.Ek, lvb.Fk, null);
        this.a = pr8Var;
        pr8 pr8Var2 = new pr8(lvb.Wk, lvb.Xk, -1, -1, null);
        this.b = pr8Var.f;
        this.e = a.b.getDrawable(2131232315).mutate();
        this.f = c(a.b.getDrawable(2131232370), pr8Var);
        this.h = c(a.b.getDrawable(2131232370), pr8Var2);
        this.g = c(a.b.getDrawable(2131232317), pr8Var);
        this.d = a.b.getDrawable(2131232315).mutate();
        pr8Var.a();
        b();
    }

    public static or8 c(Drawable drawable, pr8 pr8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        pr8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        pr8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, pr8Var.f);
        pr8Var.f.setXfermode(null);
        int[] iArr = pr8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static qr8 d() {
        qr8 qr8Var = j;
        if (qr8Var == null) {
            qr8 qr8Var2 = new qr8();
            j = qr8Var2;
            return qr8Var2;
        }
        return qr8Var;
    }

    public final or8 a(or8 or8Var) {
        pr8 pr8Var = this.a;
        int[] iArr = pr8Var.l;
        int i = iArr[0];
        int[] iArr2 = or8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return or8Var;
        }
        return c(or8Var.b, pr8Var);
    }

    public final void b() {
        int i = lvb.z9;
        if (lvb.w0(null, i, false) != this.i) {
            this.i = lvb.w0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (kh7.s1(nic.t0).N3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(lvb.w0(null, lvb.Fi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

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
public final class op8 {
    public static op8 j;
    public final np8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public mp8 f;
    public mp8 g;
    public final mp8 h;
    public int i;

    public op8() {
        np8 np8Var = new np8(zsb.Ck, zsb.Dk, zsb.Ek, zsb.Fk, null);
        this.a = np8Var;
        np8 np8Var2 = new np8(zsb.Wk, zsb.Xk, -1, -1, null);
        this.b = np8Var.f;
        this.e = a.b.getDrawable(2131232315).mutate();
        this.f = c(a.b.getDrawable(2131232370), np8Var);
        this.h = c(a.b.getDrawable(2131232370), np8Var2);
        this.g = c(a.b.getDrawable(2131232317), np8Var);
        this.d = a.b.getDrawable(2131232315).mutate();
        np8Var.a();
        b();
    }

    public static mp8 c(Drawable drawable, np8 np8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        np8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        np8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, np8Var.f);
        np8Var.f.setXfermode(null);
        int[] iArr = np8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static op8 d() {
        op8 op8Var = j;
        if (op8Var == null) {
            op8 op8Var2 = new op8();
            j = op8Var2;
            return op8Var2;
        }
        return op8Var;
    }

    public final mp8 a(mp8 mp8Var) {
        np8 np8Var = this.a;
        int[] iArr = np8Var.l;
        int i = iArr[0];
        int[] iArr2 = mp8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return mp8Var;
        }
        return c(mp8Var.b, np8Var);
    }

    public final void b() {
        int i = zsb.z9;
        if (zsb.w0(null, i, false) != this.i) {
            this.i = zsb.w0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (fg7.s1(yfc.t0).M3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(zsb.w0(null, zsb.Fi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

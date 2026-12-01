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
public final class sp8 {
    public static sp8 j;
    public final rp8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public qp8 f;
    public qp8 g;
    public final qp8 h;
    public int i;

    public sp8() {
        rp8 rp8Var = new rp8(etb.Ck, etb.Dk, etb.Ek, etb.Fk, null);
        this.a = rp8Var;
        rp8 rp8Var2 = new rp8(etb.Wk, etb.Xk, -1, -1, null);
        this.b = rp8Var.f;
        this.e = a.b.getDrawable(2131232315).mutate();
        this.f = c(a.b.getDrawable(2131232370), rp8Var);
        this.h = c(a.b.getDrawable(2131232370), rp8Var2);
        this.g = c(a.b.getDrawable(2131232317), rp8Var);
        this.d = a.b.getDrawable(2131232315).mutate();
        rp8Var.a();
        b();
    }

    public static qp8 c(Drawable drawable, rp8 rp8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        rp8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        rp8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, rp8Var.f);
        rp8Var.f.setXfermode(null);
        int[] iArr = rp8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static sp8 d() {
        sp8 sp8Var = j;
        if (sp8Var == null) {
            sp8 sp8Var2 = new sp8();
            j = sp8Var2;
            return sp8Var2;
        }
        return sp8Var;
    }

    public final qp8 a(qp8 qp8Var) {
        rp8 rp8Var = this.a;
        int[] iArr = rp8Var.l;
        int i = iArr[0];
        int[] iArr2 = qp8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return qp8Var;
        }
        return c(qp8Var.b, rp8Var);
    }

    public final void b() {
        int i = etb.z9;
        if (etb.w0(null, i, false) != this.i) {
            this.i = etb.w0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (fg7.s1(dgc.t0).M3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(etb.w0(null, etb.Fi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

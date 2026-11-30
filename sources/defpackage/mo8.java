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
public final class mo8 {
    public static mo8 j;
    public final lo8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public ko8 f;
    public ko8 g;
    public final ko8 h;
    public int i;

    public mo8() {
        lo8 lo8Var = new lo8(xrb.Ck, xrb.Dk, xrb.Ek, xrb.Fk, null);
        this.a = lo8Var;
        lo8 lo8Var2 = new lo8(xrb.Wk, xrb.Xk, -1, -1, null);
        this.b = lo8Var.f;
        this.e = a.b.getDrawable(2131232315).mutate();
        this.f = c(a.b.getDrawable(2131232370), lo8Var);
        this.h = c(a.b.getDrawable(2131232370), lo8Var2);
        this.g = c(a.b.getDrawable(2131232317), lo8Var);
        this.d = a.b.getDrawable(2131232315).mutate();
        lo8Var.a();
        b();
    }

    public static ko8 c(Drawable drawable, lo8 lo8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        lo8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        lo8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, lo8Var.f);
        lo8Var.f.setXfermode(null);
        int[] iArr = lo8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static mo8 d() {
        mo8 mo8Var = j;
        if (mo8Var == null) {
            mo8 mo8Var2 = new mo8();
            j = mo8Var2;
            return mo8Var2;
        }
        return mo8Var;
    }

    public final ko8 a(ko8 ko8Var) {
        lo8 lo8Var = this.a;
        int[] iArr = lo8Var.l;
        int i = iArr[0];
        int[] iArr2 = ko8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return ko8Var;
        }
        return c(ko8Var.b, lo8Var);
    }

    public final void b() {
        int i = xrb.z9;
        if (xrb.w0(null, i, false) != this.i) {
            this.i = xrb.w0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (ef7.s1(wec.t0).M3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(xrb.w0(null, xrb.Fi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

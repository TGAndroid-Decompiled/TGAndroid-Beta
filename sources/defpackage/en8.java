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
public final class en8 {
    public static en8 j;
    public final dn8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public cn8 f;
    public cn8 g;
    public final cn8 h;
    public int i;

    public en8() {
        dn8 dn8Var = new dn8(pqb.Ck, pqb.Dk, pqb.Ek, pqb.Fk, null);
        this.a = dn8Var;
        dn8 dn8Var2 = new dn8(pqb.Wk, pqb.Xk, -1, -1, null);
        this.b = dn8Var.f;
        this.e = a.b.getDrawable(2131232315).mutate();
        this.f = c(a.b.getDrawable(2131232370), dn8Var);
        this.h = c(a.b.getDrawable(2131232370), dn8Var2);
        this.g = c(a.b.getDrawable(2131232317), dn8Var);
        this.d = a.b.getDrawable(2131232315).mutate();
        dn8Var.a();
        b();
    }

    public static cn8 c(Drawable drawable, dn8 dn8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        dn8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        dn8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, dn8Var.f);
        dn8Var.f.setXfermode(null);
        int[] iArr = dn8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static en8 d() {
        en8 en8Var = j;
        if (en8Var == null) {
            en8 en8Var2 = new en8();
            j = en8Var2;
            return en8Var2;
        }
        return en8Var;
    }

    public final cn8 a(cn8 cn8Var) {
        dn8 dn8Var = this.a;
        int[] iArr = dn8Var.l;
        int i = iArr[0];
        int[] iArr2 = cn8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return cn8Var;
        }
        return c(cn8Var.b, dn8Var);
    }

    public final void b() {
        int i = pqb.z9;
        if (pqb.w0(null, i, false) != this.i) {
            this.i = pqb.w0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (ce7.s1(pdc.t0).M3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(pqb.w0(null, pqb.Fi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

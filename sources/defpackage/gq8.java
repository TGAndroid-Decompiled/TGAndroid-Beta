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
public final class gq8 {
    public static gq8 j;
    public final fq8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public eq8 f;
    public eq8 g;
    public final eq8 h;
    public int i;

    public gq8() {
        fq8 fq8Var = new fq8(wtb.Ck, wtb.Dk, wtb.Ek, wtb.Fk, null);
        this.a = fq8Var;
        fq8 fq8Var2 = new fq8(wtb.Wk, wtb.Xk, -1, -1, null);
        this.b = fq8Var.f;
        this.e = a.b.getDrawable(2131232315).mutate();
        this.f = c(a.b.getDrawable(2131232370), fq8Var);
        this.h = c(a.b.getDrawable(2131232370), fq8Var2);
        this.g = c(a.b.getDrawable(2131232317), fq8Var);
        this.d = a.b.getDrawable(2131232315).mutate();
        fq8Var.a();
        b();
    }

    public static eq8 c(Drawable drawable, fq8 fq8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        fq8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        fq8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, fq8Var.f);
        fq8Var.f.setXfermode(null);
        int[] iArr = fq8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static gq8 d() {
        gq8 gq8Var = j;
        if (gq8Var == null) {
            gq8 gq8Var2 = new gq8();
            j = gq8Var2;
            return gq8Var2;
        }
        return gq8Var;
    }

    public final eq8 a(eq8 eq8Var) {
        fq8 fq8Var = this.a;
        int[] iArr = fq8Var.l;
        int i = iArr[0];
        int[] iArr2 = eq8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return eq8Var;
        }
        return c(eq8Var.b, fq8Var);
    }

    public final void b() {
        int i = wtb.z9;
        if (wtb.w0(null, i, false) != this.i) {
            this.i = wtb.w0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (yg7.s1(xgc.t0).L3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(wtb.w0(null, wtb.Fi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

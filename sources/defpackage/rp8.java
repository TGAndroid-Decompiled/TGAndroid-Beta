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
public final class rp8 {
    public static rp8 j;
    public final qp8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public pp8 f;
    public pp8 g;
    public final pp8 h;
    public int i;

    public rp8() {
        qp8 qp8Var = new qp8(ctb.Ck, ctb.Dk, ctb.Ek, ctb.Fk, null);
        this.a = qp8Var;
        qp8 qp8Var2 = new qp8(ctb.Wk, ctb.Xk, -1, -1, null);
        this.b = qp8Var.f;
        this.e = a.b.getDrawable(2131232315).mutate();
        this.f = c(a.b.getDrawable(2131232370), qp8Var);
        this.h = c(a.b.getDrawable(2131232370), qp8Var2);
        this.g = c(a.b.getDrawable(2131232317), qp8Var);
        this.d = a.b.getDrawable(2131232315).mutate();
        qp8Var.a();
        b();
    }

    public static pp8 c(Drawable drawable, qp8 qp8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        qp8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        qp8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, qp8Var.f);
        qp8Var.f.setXfermode(null);
        int[] iArr = qp8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static rp8 d() {
        rp8 rp8Var = j;
        if (rp8Var == null) {
            rp8 rp8Var2 = new rp8();
            j = rp8Var2;
            return rp8Var2;
        }
        return rp8Var;
    }

    public final pp8 a(pp8 pp8Var) {
        qp8 qp8Var = this.a;
        int[] iArr = qp8Var.l;
        int i = iArr[0];
        int[] iArr2 = pp8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return pp8Var;
        }
        return c(pp8Var.b, qp8Var);
    }

    public final void b() {
        int i = ctb.z9;
        if (ctb.w0(null, i, false) != this.i) {
            this.i = ctb.w0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (fg7.s1(bgc.t0).M3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(ctb.w0(null, ctb.Fi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

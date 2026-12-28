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
public final class pt8 {
    public static pt8 j;
    public final ot8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public nt8 f;
    public nt8 g;
    public final nt8 h;
    public int i;

    public pt8() {
        ot8 ot8Var = new ot8(aje.uk, aje.vk, aje.wk, aje.xk, null);
        this.a = ot8Var;
        ot8 ot8Var2 = new ot8(aje.Ok, aje.Pk, -1, -1, null);
        this.b = ot8Var.f;
        this.e = a.b.getDrawable(2131232322).mutate();
        this.f = c(a.b.getDrawable(2131232377), ot8Var);
        this.h = c(a.b.getDrawable(2131232377), ot8Var2);
        this.g = c(a.b.getDrawable(2131232324), ot8Var);
        this.d = a.b.getDrawable(2131232322).mutate();
        ot8Var.a();
        b();
    }

    public static nt8 c(Drawable drawable, ot8 ot8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        ot8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        ot8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, ot8Var.f);
        ot8Var.f.setXfermode(null);
        int[] iArr = ot8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static pt8 d() {
        pt8 pt8Var = j;
        if (pt8Var == null) {
            pt8 pt8Var2 = new pt8();
            j = pt8Var2;
            return pt8Var2;
        }
        return pt8Var;
    }

    public final nt8 a(nt8 nt8Var) {
        ot8 ot8Var = this.a;
        int[] iArr = ot8Var.l;
        int i = iArr[0];
        int[] iArr2 = nt8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return nt8Var;
        }
        return c(nt8Var.b, ot8Var);
    }

    public final void b() {
        int i = aje.t9;
        if (aje.v0(null, i, false) != this.i) {
            this.i = aje.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (gj7.w1(b6f.w0).T3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(aje.v0(null, aje.xi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

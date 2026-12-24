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
public final class pv8 {
    public static pv8 j;
    public final ov8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public nv8 f;
    public nv8 g;
    public final nv8 h;
    public int i;

    public pv8() {
        ov8 ov8Var = new ov8(p0c.uk, p0c.vk, p0c.wk, p0c.xk, null);
        this.a = ov8Var;
        ov8 ov8Var2 = new ov8(p0c.Ok, p0c.Pk, -1, -1, null);
        this.b = ov8Var.f;
        this.e = a.b.getDrawable(2131232321).mutate();
        this.f = c(a.b.getDrawable(2131232376), ov8Var);
        this.h = c(a.b.getDrawable(2131232376), ov8Var2);
        this.g = c(a.b.getDrawable(2131232323), ov8Var);
        this.d = a.b.getDrawable(2131232321).mutate();
        ov8Var.a();
        b();
    }

    public static nv8 c(Drawable drawable, ov8 ov8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        ov8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        ov8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, ov8Var.f);
        ov8Var.f.setXfermode(null);
        int[] iArr = ov8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static pv8 d() {
        pv8 pv8Var = j;
        if (pv8Var == null) {
            pv8 pv8Var2 = new pv8();
            j = pv8Var2;
            return pv8Var2;
        }
        return pv8Var;
    }

    public final nv8 a(nv8 nv8Var) {
        ov8 ov8Var = this.a;
        int[] iArr = ov8Var.l;
        int i = iArr[0];
        int[] iArr2 = nv8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return nv8Var;
        }
        return c(nv8Var.b, ov8Var);
    }

    public final void b() {
        int i = p0c.t9;
        if (p0c.v0(null, i, false) != this.i) {
            this.i = p0c.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (pk7.u1(znc.t0).P3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(p0c.v0(null, p0c.xi, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

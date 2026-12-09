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
public final class ct8 {
    public static ct8 j;
    public final bt8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public at8 f;
    public at8 g;
    public final at8 h;
    public int i;

    public ct8() {
        bt8 bt8Var = new bt8(nwb.Ak, nwb.Bk, nwb.Ck, nwb.Dk, null);
        this.a = bt8Var;
        bt8 bt8Var2 = new bt8(nwb.Uk, nwb.Vk, -1, -1, null);
        this.b = bt8Var.f;
        this.e = a.b.getDrawable(2131232317).mutate();
        this.f = c(a.b.getDrawable(2131232372), bt8Var);
        this.h = c(a.b.getDrawable(2131232372), bt8Var2);
        this.g = c(a.b.getDrawable(2131232319), bt8Var);
        this.d = a.b.getDrawable(2131232317).mutate();
        bt8Var.a();
        b();
    }

    public static at8 c(Drawable drawable, bt8 bt8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        bt8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        bt8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, bt8Var.f);
        bt8Var.f.setXfermode(null);
        int[] iArr = bt8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static ct8 d() {
        ct8 ct8Var = j;
        if (ct8Var == null) {
            ct8 ct8Var2 = new ct8();
            j = ct8Var2;
            return ct8Var2;
        }
        return ct8Var;
    }

    public final at8 a(at8 at8Var) {
        bt8 bt8Var = this.a;
        int[] iArr = bt8Var.l;
        int i = iArr[0];
        int[] iArr2 = at8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return at8Var;
        }
        return c(at8Var.b, bt8Var);
    }

    public final void b() {
        int i = nwb.z9;
        if (nwb.x0(null, i, false) != this.i) {
            this.i = nwb.x0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (xi7.s1(njc.t0).N3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(nwb.x0(null, nwb.Di, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

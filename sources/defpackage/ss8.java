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
public final class ss8 {
    public static ss8 j;
    public final rs8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public qs8 f;
    public qs8 g;
    public final qs8 h;
    public int i;

    public ss8() {
        rs8 rs8Var = new rs8(jwb.Ak, jwb.Bk, jwb.Ck, jwb.Dk, null);
        this.a = rs8Var;
        rs8 rs8Var2 = new rs8(jwb.Uk, jwb.Vk, -1, -1, null);
        this.b = rs8Var.f;
        this.e = a.b.getDrawable(2131232317).mutate();
        this.f = c(a.b.getDrawable(2131232372), rs8Var);
        this.h = c(a.b.getDrawable(2131232372), rs8Var2);
        this.g = c(a.b.getDrawable(2131232319), rs8Var);
        this.d = a.b.getDrawable(2131232317).mutate();
        rs8Var.a();
        b();
    }

    public static qs8 c(Drawable drawable, rs8 rs8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        rs8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        rs8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, rs8Var.f);
        rs8Var.f.setXfermode(null);
        int[] iArr = rs8Var.l;
        ?? bitmapDrawable = new BitmapDrawable(a.b.getResources(), createBitmap);
        bitmapDrawable.b = drawable;
        int[] iArr2 = new int[iArr.length];
        bitmapDrawable.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return bitmapDrawable;
    }

    public static ss8 d() {
        ss8 ss8Var = j;
        if (ss8Var == null) {
            ss8 ss8Var2 = new ss8();
            j = ss8Var2;
            return ss8Var2;
        }
        return ss8Var;
    }

    public final qs8 a(qs8 qs8Var) {
        rs8 rs8Var = this.a;
        int[] iArr = rs8Var.l;
        int i = iArr[0];
        int[] iArr2 = qs8Var.a;
        if (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) {
            return qs8Var;
        }
        return c(qs8Var.b, rs8Var);
    }

    public final void b() {
        int i = jwb.z9;
        if (jwb.x0(null, i, false) != this.i) {
            this.i = jwb.x0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (li7.s1(djc.t0).N3()) {
            Paint paint = this.c;
            if (paint == null) {
                paint = new Paint(1);
                this.c = paint;
            }
            paint.setColor(jwb.x0(null, jwb.Di, false));
            return this.c;
        }
        return this.b;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}

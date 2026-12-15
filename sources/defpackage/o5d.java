package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class o5d {
    public static final Rect h = new Rect();
    public un7 c;
    public hx8 d;
    public final g55 a = new g55();
    public final f55 b = new f55();
    public final s37 e = new s37(new gfc((byte) 15));
    public final s37 f = new s37(new gfc((byte) 16));
    public final s37 g = new s37(new gfc((byte) 17));

    public final int a(b55 b55Var) {
        if (b55Var instanceof g55) {
            return ((g55) b55Var).b;
        }
        if (b55Var instanceof f55) {
            return ((Integer) this.f.H(((f55) b55Var).f)).intValue();
        } else if (b55Var instanceof l55) {
            return a(((l55) b55Var).a);
        } else {
            return 0;
        }
    }

    public final int b(b55 b55Var) {
        if (b55Var instanceof g55) {
            return ((g55) b55Var).b;
        }
        if (b55Var instanceof f55) {
            return ((Integer) this.g.H(((f55) b55Var).f)).intValue();
        } else if (b55Var instanceof l55) {
            return b(((l55) b55Var).a);
        } else {
            return 0;
        }
    }

    public final b55 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        g55 g55Var = this.a;
        if (z) {
            g55Var.a(((ColorDrawable) drawable).getColor());
            return g55Var;
        }
        boolean z2 = drawable instanceof un7;
        e55 e55Var = f55.x;
        f55 f55Var = this.b;
        if (z2) {
            un7 un7Var = (un7) drawable;
            if (un7Var.s < 0) {
                g55Var.a(-16777216);
                return g55Var;
            }
            f55Var.c(un7Var.h);
            if (this.c != un7Var) {
                this.c = un7Var;
                int i = jwa.T;
                this.d = new hx8(un7Var, (byte) 17);
            }
            e55 e55Var2 = this.d;
            if (e55Var2 != null) {
                e55Var = e55Var2;
            }
            f55Var.d = e55Var;
            return f55Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        s37 s37Var = this.e;
        if (z3) {
            f55Var.c((Bitmap) s37Var.H(((BitmapDrawable) drawable).getBitmap()));
            f55Var.d = e55Var;
            return f55Var;
        } else if (drawable instanceof ba2) {
            return c(((ba2) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = f55Var.w;
                if (bitmap != null && !bitmap.isRecycled() && f55Var.w.getWidth() == 120 && f55Var.w.getHeight() == 120) {
                    f55Var.w.eraseColor(0);
                } else {
                    f55Var.w = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(f55Var.w);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                f55Var.c(f55Var.w);
                f55Var.w = null;
                f55Var.c((Bitmap) s37Var.H(f55Var.f));
                f55Var.d = e55Var;
            }
            return f55Var;
        }
    }
}

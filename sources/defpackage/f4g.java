package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class f4g {
    public static final Rect h = new Rect();
    public vk7 c;
    public ina d;
    public final g45 a = new g45();
    public final f45 b = new f45();
    public final f17 e = new f17(new v8f((byte) 25));
    public final f17 f = new f17(new v8f((byte) 26));
    public final f17 g = new f17(new v8f((byte) 27));

    public final int a(b45 b45Var) {
        if (b45Var instanceof g45) {
            return ((g45) b45Var).b;
        }
        if (b45Var instanceof f45) {
            return ((Integer) this.f.D(((f45) b45Var).f)).intValue();
        } else if (b45Var instanceof l45) {
            return a(((l45) b45Var).a);
        } else {
            return 0;
        }
    }

    public final int b(b45 b45Var) {
        if (b45Var instanceof g45) {
            return ((g45) b45Var).b;
        }
        if (b45Var instanceof f45) {
            return ((Integer) this.g.D(((f45) b45Var).f)).intValue();
        } else if (b45Var instanceof l45) {
            return b(((l45) b45Var).a);
        } else {
            return 0;
        }
    }

    public final b45 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        g45 g45Var = this.a;
        if (z) {
            g45Var.a(((ColorDrawable) drawable).getColor());
            return g45Var;
        }
        boolean z2 = drawable instanceof vk7;
        e45 e45Var = f45.s;
        f45 f45Var = this.b;
        if (z2) {
            vk7 vk7Var = (vk7) drawable;
            if (vk7Var.s < 0) {
                g45Var.a(-16777216);
                return g45Var;
            }
            f45Var.b(vk7Var.h);
            if (this.c != vk7Var) {
                this.c = vk7Var;
                int i = cqa.W;
                this.d = new ina(vk7Var, (byte) 1);
            }
            e45 e45Var2 = this.d;
            if (e45Var2 != null) {
                e45Var = e45Var2;
            }
            f45Var.d = e45Var;
            return f45Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        f17 f17Var = this.e;
        if (z3) {
            f45Var.b((Bitmap) f17Var.D(((BitmapDrawable) drawable).getBitmap()));
            f45Var.d = e45Var;
            return f45Var;
        } else if (drawable instanceof p82) {
            return c(((p82) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = f45Var.r;
                if (bitmap != null && !bitmap.isRecycled() && f45Var.r.getWidth() == 120 && f45Var.r.getHeight() == 120) {
                    f45Var.r.eraseColor(0);
                } else {
                    f45Var.r = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(f45Var.r);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                f45Var.b(f45Var.r);
                f45Var.r = null;
                f45Var.b((Bitmap) f17Var.D(f45Var.f));
                f45Var.d = e45Var;
            }
            return f45Var;
        }
    }
}

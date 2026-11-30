package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class ozc {
    public static final Rect f = new Rect();
    public final g15 a = new g15();
    public final f15 b = new f15();
    public final wz6 c = new wz6(new fhc((byte) 6));
    public final wz6 d = new wz6(new fhc((byte) 7));
    public final wz6 e = new wz6(new fhc((byte) 8));

    public final int a(e15 e15Var) {
        if (e15Var instanceof g15) {
            return ((g15) e15Var).b;
        }
        if (e15Var instanceof f15) {
            return ((Integer) this.d.G(((f15) e15Var).d)).intValue();
        } else if (e15Var instanceof k15) {
            return a(((k15) e15Var).a);
        } else {
            return 0;
        }
    }

    public final int b(e15 e15Var) {
        if (e15Var instanceof g15) {
            return ((g15) e15Var).b;
        }
        if (e15Var instanceof f15) {
            return ((Integer) this.e.G(((f15) e15Var).d)).intValue();
        } else if (e15Var instanceof k15) {
            return b(((k15) e15Var).a);
        } else {
            return 0;
        }
    }

    public final e15 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        g15 g15Var = this.a;
        if (z) {
            g15Var.a(((ColorDrawable) drawable).getColor());
            return g15Var;
        }
        boolean z2 = drawable instanceof sj7;
        f15 f15Var = this.b;
        if (z2) {
            sj7 sj7Var = (sj7) drawable;
            if (sj7Var.q < 0) {
                g15Var.a(-16777216);
                return g15Var;
            }
            f15Var.a(sj7Var.k);
            return f15Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        wz6 wz6Var = this.c;
        if (z3) {
            f15Var.a((Bitmap) wz6Var.G(((BitmapDrawable) drawable).getBitmap()));
            return f15Var;
        } else if (drawable instanceof n82) {
            return c(((n82) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = f15Var.f;
                if (bitmap != null && !bitmap.isRecycled() && f15Var.f.getWidth() == 120 && f15Var.f.getHeight() == 120) {
                    f15Var.f.eraseColor(0);
                } else {
                    f15Var.f = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(f15Var.f);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = f;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                f15Var.a(f15Var.f);
                f15Var.f = null;
                f15Var.a((Bitmap) wz6Var.G(f15Var.d));
            }
            return f15Var;
        }
    }
}

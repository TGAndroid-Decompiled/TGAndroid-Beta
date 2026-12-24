package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class j9d {
    public static final Rect h = new Rect();
    public cp7 c;
    public wh8 d;
    public final u55 a = new u55();
    public final t55 b = new t55();
    public final b57 e = new b57(new xhc((byte) 18));
    public final b57 f = new b57(new xhc((byte) 19));
    public final b57 g = new b57(new xhc((byte) 20));

    public final int a(p55 p55Var) {
        if (p55Var instanceof u55) {
            return ((u55) p55Var).b;
        }
        if (p55Var instanceof t55) {
            return ((Integer) this.f.H(((t55) p55Var).f)).intValue();
        } else if (p55Var instanceof z55) {
            return a(((z55) p55Var).a);
        } else {
            return 0;
        }
    }

    public final int b(p55 p55Var) {
        if (p55Var instanceof u55) {
            return ((u55) p55Var).b;
        }
        if (p55Var instanceof t55) {
            return ((Integer) this.g.H(((t55) p55Var).f)).intValue();
        } else if (p55Var instanceof z55) {
            return b(((z55) p55Var).a);
        } else {
            return 0;
        }
    }

    public final p55 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        u55 u55Var = this.a;
        if (z) {
            u55Var.a(((ColorDrawable) drawable).getColor());
            return u55Var;
        }
        boolean z2 = drawable instanceof cp7;
        s55 s55Var = t55.s;
        t55 t55Var = this.b;
        if (z2) {
            cp7 cp7Var = (cp7) drawable;
            if (cp7Var.s < 0) {
                u55Var.a(-16777216);
                return u55Var;
            }
            t55Var.b(cp7Var.h);
            if (this.c != cp7Var) {
                this.c = cp7Var;
                int i = oya.T;
                this.d = new wh8(cp7Var, (byte) 19);
            }
            s55 s55Var2 = this.d;
            if (s55Var2 != null) {
                s55Var = s55Var2;
            }
            t55Var.d = s55Var;
            return t55Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        b57 b57Var = this.e;
        if (z3) {
            t55Var.b((Bitmap) b57Var.H(((BitmapDrawable) drawable).getBitmap()));
            t55Var.d = s55Var;
            return t55Var;
        } else if (drawable instanceof aa2) {
            return c(((aa2) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = t55Var.r;
                if (bitmap != null && !bitmap.isRecycled() && t55Var.r.getWidth() == 120 && t55Var.r.getHeight() == 120) {
                    t55Var.r.eraseColor(0);
                } else {
                    t55Var.r = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(t55Var.r);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                t55Var.b(t55Var.r);
                t55Var.r = null;
                t55Var.b((Bitmap) b57Var.H(t55Var.f));
                t55Var.d = s55Var;
            }
            return t55Var;
        }
    }
}

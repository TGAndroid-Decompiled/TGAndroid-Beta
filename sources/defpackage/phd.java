package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class phd {
    public static final Rect h = new Rect();
    public pu7 c;
    public ef9 d;
    public final fb5 a = new fb5();
    public final eb5 b = new eb5();
    public final ma7 e = new ma7(new qac((byte) 27));
    public final ma7 f = new ma7(new qac((byte) 28));
    public final ma7 g = new ma7(new qac((byte) 29));

    public final int a(ab5 ab5Var) {
        if (ab5Var instanceof fb5) {
            return ((fb5) ab5Var).b;
        }
        if (ab5Var instanceof eb5) {
            return ((Integer) this.f.F(((eb5) ab5Var).f)).intValue();
        } else if (ab5Var instanceof kb5) {
            return a(((kb5) ab5Var).a);
        } else {
            return 0;
        }
    }

    public final int b(ab5 ab5Var) {
        if (ab5Var instanceof fb5) {
            return ((fb5) ab5Var).b;
        }
        if (ab5Var instanceof eb5) {
            return ((Integer) this.g.F(((eb5) ab5Var).f)).intValue();
        } else if (ab5Var instanceof kb5) {
            return b(((kb5) ab5Var).a);
        } else {
            return 0;
        }
    }

    public final ab5 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        fb5 fb5Var = this.a;
        if (z) {
            fb5Var.a(((ColorDrawable) drawable).getColor());
            return fb5Var;
        }
        boolean z2 = drawable instanceof pu7;
        db5 db5Var = eb5.s;
        eb5 eb5Var = this.b;
        if (z2) {
            pu7 pu7Var = (pu7) drawable;
            if (pu7Var.s < 0) {
                fb5Var.a(-16777216);
                return fb5Var;
            }
            eb5Var.b(pu7Var.h);
            if (this.c != pu7Var) {
                this.c = pu7Var;
                int i = j5b.W;
                this.d = new ef9(pu7Var, (byte) 15);
            }
            db5 db5Var2 = this.d;
            if (db5Var2 != null) {
                db5Var = db5Var2;
            }
            eb5Var.d = db5Var;
            return eb5Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        ma7 ma7Var = this.e;
        if (z3) {
            eb5Var.b((Bitmap) ma7Var.F(((BitmapDrawable) drawable).getBitmap()));
            eb5Var.d = db5Var;
            return eb5Var;
        } else if (drawable instanceof dc2) {
            return c(((dc2) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = eb5Var.r;
                if (bitmap != null && !bitmap.isRecycled() && eb5Var.r.getWidth() == 120 && eb5Var.r.getHeight() == 120) {
                    eb5Var.r.eraseColor(0);
                } else {
                    eb5Var.r = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(eb5Var.r);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                eb5Var.b(eb5Var.r);
                eb5Var.r = null;
                eb5Var.b((Bitmap) ma7Var.F(eb5Var.f));
                eb5Var.d = db5Var;
            }
            return eb5Var;
        }
    }
}

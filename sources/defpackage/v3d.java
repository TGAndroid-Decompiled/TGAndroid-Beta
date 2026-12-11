package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class v3d {
    public static final Rect f = new Rect();
    public final s45 a = new s45();
    public final r45 b = new r45();
    public final x27 c = new x27(new odc((byte) 12));
    public final x27 d = new x27(new odc((byte) 13));
    public final x27 e = new x27(new odc((byte) 14));

    public final int a(q45 q45Var) {
        if (q45Var instanceof s45) {
            return ((s45) q45Var).b;
        }
        if (q45Var instanceof r45) {
            return ((Integer) this.d.I(((r45) q45Var).d)).intValue();
        } else if (q45Var instanceof w45) {
            return a(((w45) q45Var).a);
        } else {
            return 0;
        }
    }

    public final int b(q45 q45Var) {
        if (q45Var instanceof s45) {
            return ((s45) q45Var).b;
        }
        if (q45Var instanceof r45) {
            return ((Integer) this.e.I(((r45) q45Var).d)).intValue();
        } else if (q45Var instanceof w45) {
            return b(((w45) q45Var).a);
        } else {
            return 0;
        }
    }

    public final q45 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        s45 s45Var = this.a;
        if (z) {
            s45Var.a(((ColorDrawable) drawable).getColor());
            return s45Var;
        }
        boolean z2 = drawable instanceof xm7;
        r45 r45Var = this.b;
        if (z2) {
            xm7 xm7Var = (xm7) drawable;
            if (xm7Var.s < 0) {
                s45Var.a(-16777216);
                return s45Var;
            }
            r45Var.b(xm7Var.h);
            return r45Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        x27 x27Var = this.c;
        if (z3) {
            r45Var.b((Bitmap) x27Var.I(((BitmapDrawable) drawable).getBitmap()));
            return r45Var;
        } else if (drawable instanceof ba2) {
            return c(((ba2) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = r45Var.n;
                if (bitmap != null && !bitmap.isRecycled() && r45Var.n.getWidth() == 120 && r45Var.n.getHeight() == 120) {
                    r45Var.n.eraseColor(0);
                } else {
                    r45Var.n = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(r45Var.n);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = f;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                r45Var.b(r45Var.n);
                r45Var.n = null;
                r45Var.b((Bitmap) x27Var.I(r45Var.d));
            }
            return r45Var;
        }
    }
}

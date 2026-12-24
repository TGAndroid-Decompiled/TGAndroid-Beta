package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class kic extends View {
    public final cd9 a;
    public final io b;
    public final Paint c;
    public final Paint d;
    public final b61 e;
    public boolean f;
    public final gn h;

    public kic(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new b61(this);
        a73 a73Var = a73.h;
        this.h = new gn(this, 0L, 240L, a73Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(2.66f));
        paint.setShadowLayer(bm.O(3.0f), 0.0f, bm.M(1.66f), 805306368);
        paint2.setColor(855638016);
        cd9 cd9Var = new cd9(2131624045, bm.M(48.0f), bm.M(48.0f), true, null);
        this.a = cd9Var;
        cd9Var.N(this);
        cd9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        cd9Var.h = true;
        cd9Var.L(0);
        cd9Var.F(true);
        cd9Var.start();
        io ioVar = new io(true, true, false);
        this.b = ioVar;
        ioVar.n(0.3f, 250L, a73Var);
        ioVar.N = bm.q.x;
        ioVar.w(bm.M(14.0f));
        ioVar.u(-1);
        ioVar.s(bm.O(1.33f), bm.M(1.0f), 1073741824);
        ioVar.t(wi6.M0(2131743422, null), true, true);
        ioVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        int i;
        this.e.c(z);
        if (!z && !z2) {
            i = 2131743422;
        } else {
            i = 2131743421;
        }
        boolean z3 = true;
        this.b.t(wi6.M0(i, null), true, true);
        int i2 = 0;
        if (!z || z2) {
            z3 = false;
        }
        this.f = z3;
        cd9 cd9Var = this.a;
        if (z3) {
            if (cd9Var.b0 > 34) {
                cd9Var.J(0, false, false);
            }
            cd9Var.L(33);
            cd9Var.start();
        } else {
            if (z2) {
                i2 = 66;
            }
            cd9Var.L(i2);
            cd9Var.start();
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = bm.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float e = (this.h.e(this.f) * bm.M(3.0f)) + M;
        canvas.drawCircle(width, height, e, this.d);
        canvas.drawCircle(width, height, e, this.c);
        float M2 = bm.M(48.0f) / 2.0f;
        cd9 cd9Var = this.a;
        cd9Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        cd9Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        io ioVar = this.b;
        ioVar.setBounds(0, (int) (height + M + bm.M(7.0f)), width2, height2);
        ioVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, bm.M(120.0f));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

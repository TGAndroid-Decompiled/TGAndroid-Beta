package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class koc extends View {
    public final bi9 a;
    public final jo b;
    public final Paint c;
    public final Paint d;
    public final v61 e;
    public boolean f;
    public final hn h;

    public koc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new v61(this);
        i83 i83Var = i83.h;
        this.h = new hn(this, 0L, 240L, i83Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.O(2.66f));
        paint.setShadowLayer(cm.O(3.0f), 0.0f, cm.M(1.66f), 805306368);
        paint2.setColor(855638016);
        bi9 bi9Var = new bi9(2131624058, cm.M(48.0f), cm.M(48.0f), true, null);
        this.a = bi9Var;
        bi9Var.N(this);
        bi9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        bi9Var.h = true;
        bi9Var.L(0);
        bi9Var.F(true);
        bi9Var.start();
        jo joVar = new jo(true, true, false);
        this.b = joVar;
        joVar.n(0.3f, 250L, i83Var);
        joVar.N = cm.q.x;
        joVar.w(cm.M(14.0f));
        joVar.u(-1);
        joVar.s(cm.O(1.33f), cm.M(1.0f), 1073741824);
        joVar.t(on6.M0(2131743467, null), true, true);
        joVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        int i;
        this.e.c(z);
        if (!z && !z2) {
            i = 2131743467;
        } else {
            i = 2131743466;
        }
        boolean z3 = true;
        this.b.t(on6.M0(i, null), true, true);
        int i2 = 0;
        if (!z || z2) {
            z3 = false;
        }
        this.f = z3;
        bi9 bi9Var = this.a;
        if (z3) {
            if (bi9Var.e0 > 34) {
                bi9Var.J(0, false, false);
            }
            bi9Var.L(33);
            bi9Var.start();
        } else {
            if (z2) {
                i2 = 66;
            }
            bi9Var.L(i2);
            bi9Var.start();
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = cm.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float d = (this.h.d(this.f) * cm.M(3.0f)) + M;
        canvas.drawCircle(width, height, d, this.d);
        canvas.drawCircle(width, height, d, this.c);
        float M2 = cm.M(48.0f) / 2.0f;
        bi9 bi9Var = this.a;
        bi9Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        bi9Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        jo joVar = this.b;
        joVar.setBounds(0, (int) (height + M + cm.M(7.0f)), width2, height2);
        joVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, cm.M(120.0f));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

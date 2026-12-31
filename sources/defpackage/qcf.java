package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class qcf extends View {
    public final a79 a;
    public final wo b;
    public final Paint c;
    public final Paint d;
    public final a61 e;
    public boolean f;
    public final un h;

    public qcf(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new a61(this);
        t43 t43Var = t43.h;
        this.h = new un(this, 0L, 240L, t43Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.O(2.66f));
        paint.setShadowLayer(pm.O(3.0f), 0.0f, pm.M(1.66f), 805306368);
        paint2.setColor(855638016);
        a79 a79Var = new a79(2131624059, pm.M(48.0f), pm.M(48.0f), true, null);
        this.a = a79Var;
        a79Var.N(this);
        a79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        a79Var.h = true;
        a79Var.L(0);
        a79Var.F(true);
        a79Var.start();
        wo woVar = new wo(true, true, false);
        this.b = woVar;
        woVar.n(0.3f, 250L, t43Var);
        woVar.N = pm.q.x;
        woVar.w(pm.M(14.0f));
        woVar.u(-1);
        woVar.s(pm.O(1.33f), pm.M(1.0f), 1073741824);
        woVar.t(rf6.M0(2131743358, null), true, true);
        woVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        int i;
        this.e.c(z);
        if (!z && !z2) {
            i = 2131743358;
        } else {
            i = 2131743357;
        }
        boolean z3 = true;
        this.b.t(rf6.M0(i, null), true, true);
        int i2 = 0;
        if (!z || z2) {
            z3 = false;
        }
        this.f = z3;
        a79 a79Var = this.a;
        if (z3) {
            if (a79Var.e0 > 34) {
                a79Var.J(0, false, false);
            }
            a79Var.L(33);
            a79Var.start();
        } else {
            if (z2) {
                i2 = 66;
            }
            a79Var.L(i2);
            a79Var.start();
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = pm.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float e = (this.h.e(this.f) * pm.M(3.0f)) + M;
        canvas.drawCircle(width, height, e, this.d);
        canvas.drawCircle(width, height, e, this.c);
        float M2 = pm.M(48.0f) / 2.0f;
        a79 a79Var = this.a;
        a79Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        a79Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        wo woVar = this.b;
        woVar.setBounds(0, (int) (height + M + pm.M(7.0f)), width2, height2);
        woVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, pm.M(120.0f));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

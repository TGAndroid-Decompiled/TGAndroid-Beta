package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class j4f extends View {
    public final ic9 a;
    public final uo b;
    public final Paint c;
    public final Paint d;
    public final m61 e;
    public boolean f;
    public final sn h;

    public j4f(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new m61(this);
        i63 i63Var = i63.h;
        this.h = new sn(this, 0L, 240L, i63Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.O(2.66f));
        paint.setShadowLayer(nm.O(3.0f), 0.0f, nm.M(1.66f), 805306368);
        paint2.setColor(855638016);
        ic9 ic9Var = new ic9(2131624059, nm.M(48.0f), nm.M(48.0f), true, null);
        this.a = ic9Var;
        ic9Var.N(this);
        ic9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        ic9Var.h = true;
        ic9Var.L(0);
        ic9Var.F(true);
        ic9Var.start();
        uo uoVar = new uo(true, true, false);
        this.b = uoVar;
        uoVar.n(0.3f, 250L, i63Var);
        uoVar.N = nm.q.x;
        uoVar.w(nm.M(14.0f));
        uoVar.u(-1);
        uoVar.s(nm.O(1.33f), nm.M(1.0f), 1073741824);
        uoVar.t(fj6.M0(2131743360, null), true, true);
        uoVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        int i;
        this.e.c(z);
        if (!z && !z2) {
            i = 2131743360;
        } else {
            i = 2131743359;
        }
        boolean z3 = true;
        this.b.t(fj6.M0(i, null), true, true);
        int i2 = 0;
        if (!z || z2) {
            z3 = false;
        }
        this.f = z3;
        ic9 ic9Var = this.a;
        if (z3) {
            if (ic9Var.e0 > 34) {
                ic9Var.J(0, false, false);
            }
            ic9Var.L(33);
            ic9Var.start();
        } else {
            if (z2) {
                i2 = 66;
            }
            ic9Var.L(i2);
            ic9Var.start();
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = nm.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float e = (this.h.e(this.f) * nm.M(3.0f)) + M;
        canvas.drawCircle(width, height, e, this.d);
        canvas.drawCircle(width, height, e, this.c);
        float M2 = nm.M(48.0f) / 2.0f;
        ic9 ic9Var = this.a;
        ic9Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        ic9Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        uo uoVar = this.b;
        uoVar.setBounds(0, (int) (height + M + nm.M(7.0f)), width2, height2);
        uoVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, nm.M(120.0f));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

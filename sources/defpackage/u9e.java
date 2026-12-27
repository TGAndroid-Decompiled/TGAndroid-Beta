package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class u9e extends View {
    public final qj9 a;
    public final hp b;
    public final Paint c;
    public final Paint d;
    public final p71 e;
    public boolean f;
    public final go h;

    public u9e(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new p71(this);
        d93 d93Var = d93.h;
        this.h = new go(this, 0L, 240L, d93Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.O(2.66f));
        paint.setShadowLayer(an.O(3.0f), 0.0f, an.M(1.66f), 805306368);
        paint2.setColor(855638016);
        qj9 qj9Var = new qj9(2131624059, an.M(48.0f), an.M(48.0f), true, null);
        this.a = qj9Var;
        qj9Var.N(this);
        qj9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        qj9Var.h = true;
        qj9Var.L(0);
        qj9Var.F(true);
        qj9Var.start();
        hp hpVar = new hp(true, true, false);
        this.b = hpVar;
        hpVar.n(0.3f, 250L, d93Var);
        hpVar.N = an.q.x;
        hpVar.w(an.M(14.0f));
        hpVar.u(-1);
        hpVar.s(an.O(1.33f), an.M(1.0f), 1073741824);
        hpVar.t(qo6.M0(2131743394, null), true, true);
        hpVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        int i;
        this.e.c(z);
        if (!z && !z2) {
            i = 2131743394;
        } else {
            i = 2131743393;
        }
        boolean z3 = true;
        this.b.t(qo6.M0(i, null), true, true);
        int i2 = 0;
        if (!z || z2) {
            z3 = false;
        }
        this.f = z3;
        qj9 qj9Var = this.a;
        if (z3) {
            if (qj9Var.e0 > 34) {
                qj9Var.J(0, false, false);
            }
            qj9Var.L(33);
            qj9Var.start();
        } else {
            if (z2) {
                i2 = 66;
            }
            qj9Var.L(i2);
            qj9Var.start();
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = an.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float e = (this.h.e(this.f) * an.M(3.0f)) + M;
        canvas.drawCircle(width, height, e, this.d);
        canvas.drawCircle(width, height, e, this.c);
        float M2 = an.M(48.0f) / 2.0f;
        qj9 qj9Var = this.a;
        qj9Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        qj9Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        hp hpVar = this.b;
        hpVar.setBounds(0, (int) (height + M + an.M(7.0f)), width2, height2);
        hpVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, an.M(120.0f));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

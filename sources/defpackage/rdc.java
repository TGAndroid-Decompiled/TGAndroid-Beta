package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class rdc extends View {
    public final z99 a;
    public final ho b;
    public final Paint c;
    public final Paint d;
    public final e61 e;
    public boolean f;
    public final fn h;

    public rdc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new e61(this);
        r63 r63Var = r63.h;
        this.h = new fn(this, 0L, 240L, r63Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.O(2.66f));
        paint.setShadowLayer(am.O(3.0f), 0.0f, am.M(1.66f), 805306368);
        paint2.setColor(855638016);
        z99 z99Var = new z99(2131624044, am.M(48.0f), am.M(48.0f), true, null);
        this.a = z99Var;
        z99Var.N(this);
        z99Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        z99Var.h = true;
        z99Var.L(0);
        z99Var.F(true);
        z99Var.start();
        ho hoVar = new ho(true, true, false);
        this.b = hoVar;
        hoVar.n(0.3f, 250L, r63Var);
        hoVar.N = am.q.x;
        hoVar.w(am.M(14.0f));
        hoVar.u(-1);
        hoVar.s(am.O(1.33f), am.M(1.0f), 1073741824);
        hoVar.t(jh6.M0(2131743519, null), true, true);
        hoVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        int i;
        this.e.c(z);
        if (!z && !z2) {
            i = 2131743519;
        } else {
            i = 2131743518;
        }
        boolean z3 = true;
        this.b.t(jh6.M0(i, null), true, true);
        int i2 = 0;
        if (!z || z2) {
            z3 = false;
        }
        this.f = z3;
        z99 z99Var = this.a;
        if (z3) {
            if (z99Var.b0 > 34) {
                z99Var.J(0, false, false);
            }
            z99Var.L(33);
            z99Var.start();
        } else {
            if (z2) {
                i2 = 66;
            }
            z99Var.L(i2);
            z99Var.start();
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = am.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float d = (this.h.d(this.f) * am.M(3.0f)) + M;
        canvas.drawCircle(width, height, d, this.d);
        canvas.drawCircle(width, height, d, this.c);
        float M2 = am.M(48.0f) / 2.0f;
        z99 z99Var = this.a;
        z99Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        z99Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        ho hoVar = this.b;
        hoVar.setBounds(0, (int) (height + M + am.M(7.0f)), width2, height2);
        hoVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, am.M(120.0f));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class qqc extends View {
    public final vj9 a;
    public final jp b;
    public final Paint c;
    public final Paint d;
    public final v71 e;
    public boolean f;
    public final io h;

    public qqc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new v71(this);
        m93 m93Var = m93.h;
        this.h = new io(this, 0L, 240L, m93Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.O(2.66f));
        paint.setShadowLayer(cn.O(3.0f), 0.0f, cn.M(1.66f), 805306368);
        paint2.setColor(855638016);
        vj9 vj9Var = new vj9(2131624059, cn.M(48.0f), cn.M(48.0f), true, null);
        this.a = vj9Var;
        vj9Var.N(this);
        vj9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        vj9Var.h = true;
        vj9Var.L(0);
        vj9Var.F(true);
        vj9Var.start();
        jp jpVar = new jp(true, true, false);
        this.b = jpVar;
        jpVar.n(0.3f, 250L, m93Var);
        jpVar.N = cn.q.x;
        jpVar.w(cn.M(14.0f));
        jpVar.u(-1);
        jpVar.s(cn.O(1.33f), cn.M(1.0f), 1073741824);
        jpVar.t(xo6.M0(2131743391, null), true, true);
        jpVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        int i;
        this.e.c(z);
        if (!z && !z2) {
            i = 2131743391;
        } else {
            i = 2131743390;
        }
        boolean z3 = true;
        this.b.t(xo6.M0(i, null), true, true);
        int i2 = 0;
        if (!z || z2) {
            z3 = false;
        }
        this.f = z3;
        vj9 vj9Var = this.a;
        if (z3) {
            if (vj9Var.e0 > 34) {
                vj9Var.J(0, false, false);
            }
            vj9Var.L(33);
            vj9Var.start();
        } else {
            if (z2) {
                i2 = 66;
            }
            vj9Var.L(i2);
            vj9Var.start();
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = cn.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float e = (this.h.e(this.f) * cn.M(3.0f)) + M;
        canvas.drawCircle(width, height, e, this.d);
        canvas.drawCircle(width, height, e, this.c);
        float M2 = cn.M(48.0f) / 2.0f;
        vj9 vj9Var = this.a;
        vj9Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        vj9Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        jp jpVar = this.b;
        jpVar.setBounds(0, (int) (height + M + cn.M(7.0f)), width2, height2);
        jpVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, cn.M(120.0f));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

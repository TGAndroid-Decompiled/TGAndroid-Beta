package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class hpc extends View {
    public final vi9 a;
    public final jp b;
    public final Paint c;
    public final Paint d;
    public final t71 e;
    public boolean f;
    public final io h;

    public hpc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new t71(this);
        k93 k93Var = k93.h;
        this.h = new io(this, 0L, 240L, k93Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.O(2.66f));
        paint.setShadowLayer(cn.O(3.0f), 0.0f, cn.M(1.66f), 805306368);
        paint2.setColor(855638016);
        vi9 vi9Var = new vi9(2131624059, cn.M(48.0f), cn.M(48.0f), true, null);
        this.a = vi9Var;
        vi9Var.N(this);
        vi9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        vi9Var.h = true;
        vi9Var.L(0);
        vi9Var.F(true);
        vi9Var.start();
        jp jpVar = new jp(true, true, false);
        this.b = jpVar;
        jpVar.n(0.3f, 250L, k93Var);
        jpVar.N = cn.q.x;
        jpVar.w(cn.M(14.0f));
        jpVar.u(-1);
        jpVar.s(cn.O(1.33f), cn.M(1.0f), 1073741824);
        jpVar.t(uo6.M0(2131743394, null), true, true);
        jpVar.b = 17;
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
        this.b.t(uo6.M0(i, null), true, true);
        int i2 = 0;
        if (!z || z2) {
            z3 = false;
        }
        this.f = z3;
        vi9 vi9Var = this.a;
        if (z3) {
            if (vi9Var.e0 > 34) {
                vi9Var.J(0, false, false);
            }
            vi9Var.L(33);
            vi9Var.start();
        } else {
            if (z2) {
                i2 = 66;
            }
            vi9Var.L(i2);
            vi9Var.start();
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
        vi9 vi9Var = this.a;
        vi9Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        vi9Var.draw(canvas);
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

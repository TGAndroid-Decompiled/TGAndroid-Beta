package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class h9c extends View {
    public final p59 a;
    public final hn b;
    public final Paint c;
    public final Paint d;
    public final w41 e;
    public boolean f;
    public final mm h;

    public h9c(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new w41(this);
        v43 v43Var = v43.h;
        this.h = new mm(this, 0L, 240L, v43Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.O(2.66f));
        paint.setShadowLayer(hl.O(3.0f), 0.0f, hl.M(1.66f), 805306368);
        paint2.setColor(855638016);
        p59 p59Var = new p59(2131624043, hl.M(48.0f), hl.M(48.0f), true, null);
        this.a = p59Var;
        p59Var.M(this);
        p59Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        p59Var.h = true;
        p59Var.K(0);
        p59Var.E(true);
        p59Var.start();
        hn hnVar = new hn(true, true, false);
        this.b = hnVar;
        hnVar.n(0.3f, 250L, v43Var);
        hnVar.N = hl.q.x;
        hnVar.w(hl.M(14.0f));
        hnVar.u(-1);
        hnVar.s(hl.O(1.33f), hl.M(1.0f), 1073741824);
        hnVar.t(xd6.M0(2131743592, null), true, true);
        hnVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        int i;
        this.e.c(z);
        if (!z && !z2) {
            i = 2131743592;
        } else {
            i = 2131743591;
        }
        boolean z3 = true;
        this.b.t(xd6.M0(i, null), true, true);
        int i2 = 0;
        if (!z || z2) {
            z3 = false;
        }
        this.f = z3;
        p59 p59Var = this.a;
        if (z3) {
            if (p59Var.b0 > 34) {
                p59Var.I(0, false, false);
            }
            p59Var.K(33);
            p59Var.start();
        } else {
            if (z2) {
                i2 = 66;
            }
            p59Var.K(i2);
            p59Var.start();
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = hl.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float d = (this.h.d(this.f) * hl.M(3.0f)) + M;
        canvas.drawCircle(width, height, d, this.d);
        canvas.drawCircle(width, height, d, this.c);
        float M2 = hl.M(48.0f) / 2.0f;
        p59 p59Var = this.a;
        p59Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        p59Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        hn hnVar = this.b;
        hnVar.setBounds(0, (int) (height + M + hl.M(7.0f)), width2, height2);
        hnVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, hl.M(120.0f));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

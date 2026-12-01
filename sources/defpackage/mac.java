package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class mac extends View {
    public final r69 a;
    public final gn b;
    public final Paint c;
    public final Paint d;
    public final h51 e;
    public boolean f;
    public final lm h;

    public mac(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new h51(this);
        q53 q53Var = q53.h;
        this.h = new lm(this, 0L, 240L, q53Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.O(2.66f));
        paint.setShadowLayer(gl.O(3.0f), 0.0f, gl.M(1.66f), 805306368);
        paint2.setColor(855638016);
        r69 r69Var = new r69(2131624043, gl.M(48.0f), gl.M(48.0f), true, null);
        this.a = r69Var;
        r69Var.M(this);
        r69Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        r69Var.h = true;
        r69Var.K(0);
        r69Var.E(true);
        r69Var.start();
        gn gnVar = new gn(true, true, false);
        this.b = gnVar;
        gnVar.n(0.3f, 250L, q53Var);
        gnVar.N = gl.q.x;
        gnVar.w(gl.M(14.0f));
        gnVar.u(-1);
        gnVar.s(gl.O(1.33f), gl.M(1.0f), 1073741824);
        gnVar.t(ve6.M0(2131743592, null), true, true);
        gnVar.b = 17;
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
        this.b.t(ve6.M0(i, null), true, true);
        int i2 = 0;
        if (!z || z2) {
            z3 = false;
        }
        this.f = z3;
        r69 r69Var = this.a;
        if (z3) {
            if (r69Var.b0 > 34) {
                r69Var.I(0, false, false);
            }
            r69Var.K(33);
            r69Var.start();
        } else {
            if (z2) {
                i2 = 66;
            }
            r69Var.K(i2);
            r69Var.start();
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = gl.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float d = (this.h.d(this.f) * gl.M(3.0f)) + M;
        canvas.drawCircle(width, height, d, this.d);
        canvas.drawCircle(width, height, d, this.c);
        float M2 = gl.M(48.0f) / 2.0f;
        r69 r69Var = this.a;
        r69Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        r69Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        gn gnVar = this.b;
        gnVar.setBounds(0, (int) (height + M + gl.M(7.0f)), width2, height2);
        gnVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, gl.M(120.0f));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

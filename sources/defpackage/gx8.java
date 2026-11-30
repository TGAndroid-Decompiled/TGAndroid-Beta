package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class gx8 extends hnb {
    public final m2b a0;
    public final int b0;
    public final om8 c0;

    public gx8(int i, kqb kqbVar, Context context) {
        super(context, kqbVar);
        int i2;
        this.a0 = new m2b(1, 15);
        this.c0 = new om8(this, (byte) 15);
        if (i == 1) {
            i2 = pqb.Wk;
        } else {
            i2 = pqb.Dk;
        }
        this.b0 = i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e = l96.e(131072);
        om8 om8Var = this.c0;
        if (e) {
            m2b m2bVar = this.a0;
            m2bVar.d();
            m2bVar.a(canvas, pqb.w0(null, this.b0, false));
            rh2.d().a(15, om8Var);
        } else {
            rh2.d().g(om8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rh2.d().g(this.c0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m49 m49Var = this.e;
        float width = (m49Var.getWidth() / 2.0f) + m49Var.getX();
        float y = m49Var.getY();
        float height = ((m49Var.getHeight() / 2.0f) + (y + m49Var.getPaddingTop())) - gl.M(3.0f);
        RectF rectF = gl.P;
        rectF.set(width - gl.M(16.0f), height - gl.M(16.0f), width + gl.M(16.0f), height + gl.M(16.0f));
        this.a0.g(rectF);
    }
}

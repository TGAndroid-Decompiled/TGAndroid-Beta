package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class n78 extends FrameLayout {
    public final byte a;
    public final m88 b;

    public n78(m88 m88Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                if (m88Var.p2.getVisibility() == 0 && m88Var.p2.getLayoutParams().width != (x = (int) (((m88Var.k2.getX() + m88Var.k2.getMeasuredWidth()) - m88Var.p2.getX()) + gl.M(10.0f)))) {
                    m88Var.p2.getLayoutParams().width = x;
                    m88Var.p2.invalidate();
                    m88Var.p2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (m88Var.n1 && m88Var.B0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - m88Var.B0.c()) - gl.M(6.0f), 0.0f);
                    lm lmVar = m88Var.D0;
                    if (!m88Var.F0) {
                        f = 0.0f;
                    }
                    float e = lmVar.e(false, f);
                    canvas.scale(e, e, m88Var.B0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar = m88Var.B0;
                    gnVar.C = 255;
                    gnVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (m88Var.n1 && m88Var.A0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - m88Var.A0.c()) - gl.M(6.0f), 0.0f);
                    lm lmVar2 = m88Var.C0;
                    if (!m88Var.E0) {
                        f = 0.0f;
                    }
                    float e2 = lmVar2.e(false, f);
                    canvas.scale(e2, e2, m88Var.A0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar2 = m88Var.A0;
                    gnVar2.C = 255;
                    gnVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 1:
                if (drawable == m88Var.B0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == m88Var.A0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}

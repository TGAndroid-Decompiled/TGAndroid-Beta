package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class q12 extends FrameLayout {
    private final Path a;
    public final ue3 b;
    public int c;
    public final u22 d;

    public q12(u22 u22Var, Context context) {
        super(context);
        this.d = u22Var;
        this.a = new Path();
        this.b = new ue3((byte) 9);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        u22 u22Var = this.d;
        qm0 qm0Var = u22Var.K1;
        if (qm0Var != null) {
            qm0Var.setBounds(0, (int) u22Var.Z2, getMeasuredWidth(), getMeasuredHeight());
            qm0Var.draw(canvas);
        }
        float M = bm.M(20.0f);
        int M2 = bm.M(7.0f);
        int M3 = bm.M(7.0f);
        RectF rectF = bm.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), bm.M(6.0f) + M2);
        ue3 ue3Var = this.b;
        ue3Var.q(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - bm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        ue3Var.q(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.c;
        ImageView imageView = this.d.C0;
        int top = i5 - imageView.getTop();
        super.onLayout(z, i, i2, i3, i4);
        this.c = getHeight();
        if (imageView.getVisibility() == 0 && getHeight() - imageView.getTop() != top) {
            imageView.setTranslationY(imageView.getTranslationY() + ((getHeight() - imageView.getTop()) - top));
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(a73.h).start();
        }
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class s12 extends FrameLayout {
    private final Path a;
    public final no3 b;
    public int c;
    public final w22 d;

    public s12(w22 w22Var, Context context) {
        super(context);
        this.d = w22Var;
        this.a = new Path();
        this.b = new no3((byte) 8);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        w22 w22Var = this.d;
        gm0 gm0Var = w22Var.K1;
        if (gm0Var != null) {
            gm0Var.setBounds(0, (int) w22Var.Z2, getMeasuredWidth(), getMeasuredHeight());
            gm0Var.draw(canvas);
        }
        float M = ol.M(20.0f);
        int M2 = ol.M(7.0f);
        int M3 = ol.M(7.0f);
        RectF rectF = ol.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), ol.M(6.0f) + M2);
        no3 no3Var = this.b;
        no3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - ol.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        no3Var.r(canvas, rectF, 3, 1.0f);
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
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(j63.h).start();
        }
    }
}

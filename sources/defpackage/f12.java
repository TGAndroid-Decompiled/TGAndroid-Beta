package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class f12 extends FrameLayout {
    private final Path a;
    public final vn3 b;
    public int c;
    public final j22 d;

    public f12(j22 j22Var, Context context) {
        super(context);
        this.d = j22Var;
        this.a = new Path();
        this.b = new vn3((byte) 8);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        j22 j22Var = this.d;
        ul0 ul0Var = j22Var.K1;
        if (ul0Var != null) {
            ul0Var.setBounds(0, (int) j22Var.Z2, getMeasuredWidth(), getMeasuredHeight());
            ul0Var.draw(canvas);
        }
        float M = gl.M(20.0f);
        int M2 = gl.M(7.0f);
        int M3 = gl.M(7.0f);
        RectF rectF = gl.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), gl.M(6.0f) + M2);
        vn3 vn3Var = this.b;
        vn3Var.s(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - gl.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        vn3Var.s(canvas, rectF, 3, 1.0f);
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
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(q53.h).start();
        }
    }
}

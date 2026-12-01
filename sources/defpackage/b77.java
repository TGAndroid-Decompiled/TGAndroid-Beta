package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class b77 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final d18 d;

    public b77(d18 d18Var, Context context) {
        super(context);
        this.d = d18Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ImageReceiver photoImage;
        d18 d18Var = this.d;
        c77 c77Var = d18Var.t0;
        if (view == d18Var.y0) {
            yc2 q = j77.q(d18Var);
            int i = 0;
            if (q == null || (photoImage = q.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / d18Var.A0, photoImage.O0 / d18Var.B0);
            matrix.postScale((d18Var.A0 / d18Var.y0.getWidth()) * max, (d18Var.B0 / d18Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.r() + (q.getX() + c77Var.getX())) - ((d18Var.A0 * max) / 2.0f), (photoImage.s() + (q.getY() + c77Var.getY())) - ((d18Var.B0 * max) / 2.0f));
            d18Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            gl.P.set(q.getX() + c77Var.getX() + photoImage.L0, q.getY() + c77Var.getY() + photoImage.M0, photoImage.w() + q.getX() + c77Var.getX(), photoImage.x() + q.getY() + c77Var.getY());
            while (true) {
                int[] iArr = photoImage.X0;
                int length = iArr.length;
                float[] fArr = this.b;
                if (i < length) {
                    int i2 = i << 1;
                    float f = iArr[i];
                    fArr[i2] = f;
                    fArr[i2 + 1] = f;
                    i++;
                } else {
                    this.c.addRoundRect(gl.P, fArr, Path.Direction.CW);
                    canvas.clipPath(this.c);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d18 d18Var = this.d;
        c77 c77Var = d18Var.t0;
        int measuredWidth = c77Var.getMeasuredWidth();
        for (int i5 = 0; i5 < c77Var.getChildCount(); i5++) {
            View childAt = c77Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof yc2) {
                yc2 yc2Var = (yc2) childAt;
                left = childAt.getLeft() + yc2Var.getBoundsLeft();
                childAt.getLeft();
                yc2Var.getBoundsRight();
            } else if (childAt instanceof rl1) {
                rl1 rl1Var = (rl1) childAt;
                left = childAt.getLeft() + rl1Var.getBoundsLeft();
                childAt.getLeft();
                rl1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        c77Var.layout(-measuredWidth, 0, c77Var.getMeasuredWidth() - measuredWidth, c77Var.getMeasuredHeight());
        TextureView textureView = d18Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), c77Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        d18 d18Var = this.d;
        c77 c77Var = d18Var.t0;
        c77Var.measure(i, 0);
        TextureView textureView = d18Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(c77Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(c77Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = c77Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < c77Var.getChildCount(); i4++) {
            View childAt = c77Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof yc2) {
                yc2 yc2Var = (yc2) childAt;
                left2 = childAt.getLeft() + yc2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = yc2Var.getBoundsRight();
            } else if (childAt instanceof rl1) {
                rl1 rl1Var = (rl1) childAt;
                left2 = childAt.getLeft() + rl1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = rl1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, c77Var.getMeasuredHeight());
    }
}

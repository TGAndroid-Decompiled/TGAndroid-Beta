package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class c77 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final c18 d;

    public c77(c18 c18Var, Context context) {
        super(context);
        this.d = c18Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ImageReceiver photoImage;
        c18 c18Var = this.d;
        d77 d77Var = c18Var.t0;
        if (view == c18Var.y0) {
            yc2 q = k77.q(c18Var);
            int i = 0;
            if (q == null || (photoImage = q.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / c18Var.A0, photoImage.O0 / c18Var.B0);
            matrix.postScale((c18Var.A0 / c18Var.y0.getWidth()) * max, (c18Var.B0 / c18Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.r() + (q.getX() + d77Var.getX())) - ((c18Var.A0 * max) / 2.0f), (photoImage.s() + (q.getY() + d77Var.getY())) - ((c18Var.B0 * max) / 2.0f));
            c18Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            gl.P.set(q.getX() + d77Var.getX() + photoImage.L0, q.getY() + d77Var.getY() + photoImage.M0, photoImage.w() + q.getX() + d77Var.getX(), photoImage.x() + q.getY() + d77Var.getY());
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
        c18 c18Var = this.d;
        d77 d77Var = c18Var.t0;
        int measuredWidth = d77Var.getMeasuredWidth();
        for (int i5 = 0; i5 < d77Var.getChildCount(); i5++) {
            View childAt = d77Var.getChildAt(i5);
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
        d77Var.layout(-measuredWidth, 0, d77Var.getMeasuredWidth() - measuredWidth, d77Var.getMeasuredHeight());
        TextureView textureView = c18Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), d77Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        c18 c18Var = this.d;
        d77 d77Var = c18Var.t0;
        d77Var.measure(i, 0);
        TextureView textureView = c18Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(d77Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(d77Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = d77Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < d77Var.getChildCount(); i4++) {
            View childAt = d77Var.getChildAt(i4);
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
        setMeasuredDimension(i3 - measuredWidth, d77Var.getMeasuredHeight());
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class g87 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final a38 d;

    public g87(a38 a38Var, Context context) {
        super(context);
        this.d = a38Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ImageReceiver photoImage;
        a38 a38Var = this.d;
        h87 h87Var = a38Var.t0;
        if (view == a38Var.y0) {
            ld2 q = o87.q(a38Var);
            int i = 0;
            if (q == null || (photoImage = q.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / a38Var.A0, photoImage.O0 / a38Var.B0);
            matrix.postScale((a38Var.A0 / a38Var.y0.getWidth()) * max, (a38Var.B0 / a38Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.r() + (q.getX() + h87Var.getX())) - ((a38Var.A0 * max) / 2.0f), (photoImage.s() + (q.getY() + h87Var.getY())) - ((a38Var.B0 * max) / 2.0f));
            a38Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            pl.P.set(q.getX() + h87Var.getX() + photoImage.L0, q.getY() + h87Var.getY() + photoImage.M0, photoImage.w() + q.getX() + h87Var.getX(), photoImage.x() + q.getY() + h87Var.getY());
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
                    this.c.addRoundRect(pl.P, fArr, Path.Direction.CW);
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
        a38 a38Var = this.d;
        h87 h87Var = a38Var.t0;
        int measuredWidth = h87Var.getMeasuredWidth();
        for (int i5 = 0; i5 < h87Var.getChildCount(); i5++) {
            View childAt = h87Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof ld2) {
                ld2 ld2Var = (ld2) childAt;
                left = childAt.getLeft() + ld2Var.getBoundsLeft();
                childAt.getLeft();
                ld2Var.getBoundsRight();
            } else if (childAt instanceof em1) {
                em1 em1Var = (em1) childAt;
                left = childAt.getLeft() + em1Var.getBoundsLeft();
                childAt.getLeft();
                em1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        h87Var.layout(-measuredWidth, 0, h87Var.getMeasuredWidth() - measuredWidth, h87Var.getMeasuredHeight());
        TextureView textureView = a38Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), h87Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        a38 a38Var = this.d;
        h87 h87Var = a38Var.t0;
        h87Var.measure(i, 0);
        TextureView textureView = a38Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(h87Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(h87Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = h87Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < h87Var.getChildCount(); i4++) {
            View childAt = h87Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof ld2) {
                ld2 ld2Var = (ld2) childAt;
                left2 = childAt.getLeft() + ld2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = ld2Var.getBoundsRight();
            } else if (childAt instanceof em1) {
                em1 em1Var = (em1) childAt;
                left2 = childAt.getLeft() + em1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = em1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, h87Var.getMeasuredHeight());
    }
}

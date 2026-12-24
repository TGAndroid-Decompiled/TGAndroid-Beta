package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class ib7 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final c78 d;

    public ib7(c78 c78Var, Context context) {
        super(context);
        this.d = c78Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd2 cell;
        ImageReceiver photoImage;
        c78 c78Var = this.d;
        jb7 jb7Var = c78Var.t0;
        if (view == c78Var.y0) {
            cell = c78Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / c78Var.A0, photoImage.O0 / c78Var.B0);
            matrix.postScale((c78Var.A0 / c78Var.y0.getWidth()) * max, (c78Var.B0 / c78Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.q() + (cell.getX() + jb7Var.getX())) - ((c78Var.A0 * max) / 2.0f), (photoImage.r() + (cell.getY() + jb7Var.getY())) - ((c78Var.B0 * max) / 2.0f));
            c78Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            bm.P.set(cell.getX() + jb7Var.getX() + photoImage.L0, cell.getY() + jb7Var.getY() + photoImage.M0, photoImage.v() + cell.getX() + jb7Var.getX(), photoImage.w() + cell.getY() + jb7Var.getY());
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
                    this.c.addRoundRect(bm.P, fArr, Path.Direction.CW);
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
        c78 c78Var = this.d;
        jb7 jb7Var = c78Var.t0;
        int measuredWidth = jb7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < jb7Var.getChildCount(); i5++) {
            View childAt = jb7Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                left = childAt.getLeft() + yd2Var.getBoundsLeft();
                childAt.getLeft();
                yd2Var.getBoundsRight();
            } else if (childAt instanceof im1) {
                im1 im1Var = (im1) childAt;
                left = childAt.getLeft() + im1Var.getBoundsLeft();
                childAt.getLeft();
                im1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        jb7Var.layout(-measuredWidth, 0, jb7Var.getMeasuredWidth() - measuredWidth, jb7Var.getMeasuredHeight());
        TextureView textureView = c78Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), jb7Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        c78 c78Var = this.d;
        jb7 jb7Var = c78Var.t0;
        jb7Var.measure(i, 0);
        TextureView textureView = c78Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(jb7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(jb7Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = jb7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < jb7Var.getChildCount(); i4++) {
            View childAt = jb7Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                left2 = childAt.getLeft() + yd2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = yd2Var.getBoundsRight();
            } else if (childAt instanceof im1) {
                im1 im1Var = (im1) childAt;
                left2 = childAt.getLeft() + im1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = im1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, jb7Var.getMeasuredHeight());
    }
}

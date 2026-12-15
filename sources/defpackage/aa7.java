package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class aa7 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final f58 d;

    public aa7(f58 f58Var, Context context) {
        super(context);
        this.d = f58Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd2 cell;
        ImageReceiver photoImage;
        f58 f58Var = this.d;
        ba7 ba7Var = f58Var.t0;
        if (view == f58Var.y0) {
            cell = f58Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / f58Var.A0, photoImage.O0 / f58Var.B0);
            matrix.postScale((f58Var.A0 / f58Var.y0.getWidth()) * max, (f58Var.B0 / f58Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.r() + (cell.getX() + ba7Var.getX())) - ((f58Var.A0 * max) / 2.0f), (photoImage.s() + (cell.getY() + ba7Var.getY())) - ((f58Var.B0 * max) / 2.0f));
            f58Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            bm.P.set(cell.getX() + ba7Var.getX() + photoImage.L0, cell.getY() + ba7Var.getY() + photoImage.M0, photoImage.w() + cell.getX() + ba7Var.getX(), photoImage.x() + cell.getY() + ba7Var.getY());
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
        f58 f58Var = this.d;
        ba7 ba7Var = f58Var.t0;
        int measuredWidth = ba7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < ba7Var.getChildCount(); i5++) {
            View childAt = ba7Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                left = childAt.getLeft() + yd2Var.getBoundsLeft();
                childAt.getLeft();
                yd2Var.getBoundsRight();
            } else if (childAt instanceof lm1) {
                lm1 lm1Var = (lm1) childAt;
                left = childAt.getLeft() + lm1Var.getBoundsLeft();
                childAt.getLeft();
                lm1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        ba7Var.layout(-measuredWidth, 0, ba7Var.getMeasuredWidth() - measuredWidth, ba7Var.getMeasuredHeight());
        TextureView textureView = f58Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), ba7Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        f58 f58Var = this.d;
        ba7 ba7Var = f58Var.t0;
        ba7Var.measure(i, 0);
        TextureView textureView = f58Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(ba7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ba7Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = ba7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < ba7Var.getChildCount(); i4++) {
            View childAt = ba7Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                left2 = childAt.getLeft() + yd2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = yd2Var.getBoundsRight();
            } else if (childAt instanceof lm1) {
                lm1 lm1Var = (lm1) childAt;
                left2 = childAt.getLeft() + lm1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = lm1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, ba7Var.getMeasuredHeight());
    }
}

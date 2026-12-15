package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class ga7 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final l58 d;

    public ga7(l58 l58Var, Context context) {
        super(context);
        this.d = l58Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd2 cell;
        ImageReceiver photoImage;
        l58 l58Var = this.d;
        ha7 ha7Var = l58Var.t0;
        if (view == l58Var.y0) {
            cell = l58Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / l58Var.A0, photoImage.O0 / l58Var.B0);
            matrix.postScale((l58Var.A0 / l58Var.y0.getWidth()) * max, (l58Var.B0 / l58Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.r() + (cell.getX() + ha7Var.getX())) - ((l58Var.A0 * max) / 2.0f), (photoImage.s() + (cell.getY() + ha7Var.getY())) - ((l58Var.B0 * max) / 2.0f));
            l58Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            bm.P.set(cell.getX() + ha7Var.getX() + photoImage.L0, cell.getY() + ha7Var.getY() + photoImage.M0, photoImage.w() + cell.getX() + ha7Var.getX(), photoImage.x() + cell.getY() + ha7Var.getY());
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
        l58 l58Var = this.d;
        ha7 ha7Var = l58Var.t0;
        int measuredWidth = ha7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < ha7Var.getChildCount(); i5++) {
            View childAt = ha7Var.getChildAt(i5);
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
        ha7Var.layout(-measuredWidth, 0, ha7Var.getMeasuredWidth() - measuredWidth, ha7Var.getMeasuredHeight());
        TextureView textureView = l58Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), ha7Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        l58 l58Var = this.d;
        ha7 ha7Var = l58Var.t0;
        ha7Var.measure(i, 0);
        TextureView textureView = l58Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(ha7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ha7Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = ha7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < ha7Var.getChildCount(); i4++) {
            View childAt = ha7Var.getChildAt(i4);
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
        setMeasuredDimension(i3 - measuredWidth, ha7Var.getMeasuredHeight());
    }
}

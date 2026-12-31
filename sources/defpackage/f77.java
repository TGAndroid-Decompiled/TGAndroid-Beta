package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class f77 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final y28 d;

    public f77(y28 y28Var, Context context) {
        super(context);
        this.d = y28Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hc2 cell;
        ImageReceiver photoImage;
        y28 y28Var = this.d;
        g77 g77Var = y28Var.w0;
        if (view == y28Var.B0) {
            cell = y28Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.Q0 / y28Var.D0, photoImage.R0 / y28Var.E0);
            matrix.postScale((y28Var.D0 / y28Var.B0.getWidth()) * max, (y28Var.E0 / y28Var.B0.getHeight()) * max);
            matrix.postTranslate((photoImage.q() + (cell.getX() + g77Var.getX())) - ((y28Var.D0 * max) / 2.0f), (photoImage.r() + (cell.getY() + g77Var.getY())) - ((y28Var.E0 * max) / 2.0f));
            y28Var.B0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            pm.P.set(cell.getX() + g77Var.getX() + photoImage.O0, cell.getY() + g77Var.getY() + photoImage.P0, photoImage.v() + cell.getX() + g77Var.getX(), photoImage.w() + cell.getY() + g77Var.getY());
            while (true) {
                int[] iArr = photoImage.a1;
                int length = iArr.length;
                float[] fArr = this.b;
                if (i < length) {
                    int i2 = i << 1;
                    float f = iArr[i];
                    fArr[i2] = f;
                    fArr[i2 + 1] = f;
                    i++;
                } else {
                    this.c.addRoundRect(pm.P, fArr, Path.Direction.CW);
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
        y28 y28Var = this.d;
        g77 g77Var = y28Var.w0;
        int measuredWidth = g77Var.getMeasuredWidth();
        for (int i5 = 0; i5 < g77Var.getChildCount(); i5++) {
            View childAt = g77Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof hc2) {
                hc2 hc2Var = (hc2) childAt;
                left = childAt.getLeft() + hc2Var.getBoundsLeft();
                childAt.getLeft();
                hc2Var.getBoundsRight();
            } else if (childAt instanceof wl1) {
                wl1 wl1Var = (wl1) childAt;
                left = childAt.getLeft() + wl1Var.getBoundsLeft();
                childAt.getLeft();
                wl1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        g77Var.layout(-measuredWidth, 0, g77Var.getMeasuredWidth() - measuredWidth, g77Var.getMeasuredHeight());
        TextureView textureView = y28Var.B0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), g77Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        y28 y28Var = this.d;
        g77 g77Var = y28Var.w0;
        g77Var.measure(i, 0);
        TextureView textureView = y28Var.B0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(g77Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(g77Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = g77Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < g77Var.getChildCount(); i4++) {
            View childAt = g77Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof hc2) {
                hc2 hc2Var = (hc2) childAt;
                left2 = childAt.getLeft() + hc2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = hc2Var.getBoundsRight();
            } else if (childAt instanceof wl1) {
                wl1 wl1Var = (wl1) childAt;
                left2 = childAt.getLeft() + wl1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = wl1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, g77Var.getMeasuredHeight());
    }
}

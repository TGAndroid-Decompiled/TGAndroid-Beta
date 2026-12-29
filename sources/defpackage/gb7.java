package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class gb7 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final i78 d;

    public gb7(i78 i78Var, Context context) {
        super(context);
        this.d = i78Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pd2 cell;
        ImageReceiver photoImage;
        i78 i78Var = this.d;
        hb7 hb7Var = i78Var.w0;
        if (view == i78Var.B0) {
            cell = i78Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.Q0 / i78Var.D0, photoImage.R0 / i78Var.E0);
            matrix.postScale((i78Var.D0 / i78Var.B0.getWidth()) * max, (i78Var.E0 / i78Var.B0.getHeight()) * max);
            matrix.postTranslate((photoImage.q() + (cell.getX() + hb7Var.getX())) - ((i78Var.D0 * max) / 2.0f), (photoImage.r() + (cell.getY() + hb7Var.getY())) - ((i78Var.E0 * max) / 2.0f));
            i78Var.B0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            nm.P.set(cell.getX() + hb7Var.getX() + photoImage.O0, cell.getY() + hb7Var.getY() + photoImage.P0, photoImage.v() + cell.getX() + hb7Var.getX(), photoImage.w() + cell.getY() + hb7Var.getY());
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
                    this.c.addRoundRect(nm.P, fArr, Path.Direction.CW);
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
        i78 i78Var = this.d;
        hb7 hb7Var = i78Var.w0;
        int measuredWidth = hb7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < hb7Var.getChildCount(); i5++) {
            View childAt = hb7Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof pd2) {
                pd2 pd2Var = (pd2) childAt;
                left = childAt.getLeft() + pd2Var.getBoundsLeft();
                childAt.getLeft();
                pd2Var.getBoundsRight();
            } else if (childAt instanceof pm1) {
                pm1 pm1Var = (pm1) childAt;
                left = childAt.getLeft() + pm1Var.getBoundsLeft();
                childAt.getLeft();
                pm1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        hb7Var.layout(-measuredWidth, 0, hb7Var.getMeasuredWidth() - measuredWidth, hb7Var.getMeasuredHeight());
        TextureView textureView = i78Var.B0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), hb7Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        i78 i78Var = this.d;
        hb7 hb7Var = i78Var.w0;
        hb7Var.measure(i, 0);
        TextureView textureView = i78Var.B0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(hb7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(hb7Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = hb7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < hb7Var.getChildCount(); i4++) {
            View childAt = hb7Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof pd2) {
                pd2 pd2Var = (pd2) childAt;
                left2 = childAt.getLeft() + pd2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = pd2Var.getBoundsRight();
            } else if (childAt instanceof pm1) {
                pm1 pm1Var = (pm1) childAt;
                left2 = childAt.getLeft() + pm1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = pm1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, hb7Var.getMeasuredHeight());
    }
}

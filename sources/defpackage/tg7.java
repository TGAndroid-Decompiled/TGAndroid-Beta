package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class tg7 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final pc8 d;

    public tg7(pc8 pc8Var, Context context) {
        super(context);
        this.d = pc8Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dg2 cell;
        ImageReceiver photoImage;
        pc8 pc8Var = this.d;
        ug7 ug7Var = pc8Var.w0;
        if (view == pc8Var.B0) {
            cell = pc8Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.Q0 / pc8Var.D0, photoImage.R0 / pc8Var.E0);
            matrix.postScale((pc8Var.D0 / pc8Var.B0.getWidth()) * max, (pc8Var.E0 / pc8Var.B0.getHeight()) * max);
            matrix.postTranslate((photoImage.q() + (cell.getX() + ug7Var.getX())) - ((pc8Var.D0 * max) / 2.0f), (photoImage.r() + (cell.getY() + ug7Var.getY())) - ((pc8Var.E0 * max) / 2.0f));
            pc8Var.B0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            cn.P.set(cell.getX() + ug7Var.getX() + photoImage.O0, cell.getY() + ug7Var.getY() + photoImage.P0, photoImage.v() + cell.getX() + ug7Var.getX(), photoImage.w() + cell.getY() + ug7Var.getY());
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
                    this.c.addRoundRect(cn.P, fArr, Path.Direction.CW);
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
        pc8 pc8Var = this.d;
        ug7 ug7Var = pc8Var.w0;
        int measuredWidth = ug7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < ug7Var.getChildCount(); i5++) {
            View childAt = ug7Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof dg2) {
                dg2 dg2Var = (dg2) childAt;
                left = childAt.getLeft() + dg2Var.getBoundsLeft();
                childAt.getLeft();
                dg2Var.getBoundsRight();
            } else if (childAt instanceof do1) {
                do1 do1Var = (do1) childAt;
                left = childAt.getLeft() + do1Var.getBoundsLeft();
                childAt.getLeft();
                do1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        ug7Var.layout(-measuredWidth, 0, ug7Var.getMeasuredWidth() - measuredWidth, ug7Var.getMeasuredHeight());
        TextureView textureView = pc8Var.B0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), ug7Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        pc8 pc8Var = this.d;
        ug7 ug7Var = pc8Var.w0;
        ug7Var.measure(i, 0);
        TextureView textureView = pc8Var.B0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(ug7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ug7Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = ug7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < ug7Var.getChildCount(); i4++) {
            View childAt = ug7Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof dg2) {
                dg2 dg2Var = (dg2) childAt;
                left2 = childAt.getLeft() + dg2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = dg2Var.getBoundsRight();
            } else if (childAt instanceof do1) {
                do1 do1Var = (do1) childAt;
                left2 = childAt.getLeft() + do1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = do1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, ug7Var.getMeasuredHeight());
    }
}

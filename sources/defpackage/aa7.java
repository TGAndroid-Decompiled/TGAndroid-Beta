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
    public final q58 d;

    public aa7(q58 q58Var, Context context) {
        super(context);
        this.d = q58Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        od2 cell;
        ImageReceiver photoImage;
        q58 q58Var = this.d;
        ba7 ba7Var = q58Var.w0;
        if (view == q58Var.B0) {
            cell = q58Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.Q0 / q58Var.D0, photoImage.R0 / q58Var.E0);
            matrix.postScale((q58Var.D0 / q58Var.B0.getWidth()) * max, (q58Var.E0 / q58Var.B0.getHeight()) * max);
            matrix.postTranslate((photoImage.q() + (cell.getX() + ba7Var.getX())) - ((q58Var.D0 * max) / 2.0f), (photoImage.r() + (cell.getY() + ba7Var.getY())) - ((q58Var.E0 * max) / 2.0f));
            q58Var.B0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            nm.P.set(cell.getX() + ba7Var.getX() + photoImage.O0, cell.getY() + ba7Var.getY() + photoImage.P0, photoImage.v() + cell.getX() + ba7Var.getX(), photoImage.w() + cell.getY() + ba7Var.getY());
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
        q58 q58Var = this.d;
        ba7 ba7Var = q58Var.w0;
        int measuredWidth = ba7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < ba7Var.getChildCount(); i5++) {
            View childAt = ba7Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof od2) {
                od2 od2Var = (od2) childAt;
                left = childAt.getLeft() + od2Var.getBoundsLeft();
                childAt.getLeft();
                od2Var.getBoundsRight();
            } else if (childAt instanceof om1) {
                om1 om1Var = (om1) childAt;
                left = childAt.getLeft() + om1Var.getBoundsLeft();
                childAt.getLeft();
                om1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        ba7Var.layout(-measuredWidth, 0, ba7Var.getMeasuredWidth() - measuredWidth, ba7Var.getMeasuredHeight());
        TextureView textureView = q58Var.B0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), ba7Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        q58 q58Var = this.d;
        ba7 ba7Var = q58Var.w0;
        ba7Var.measure(i, 0);
        TextureView textureView = q58Var.B0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(ba7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ba7Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = ba7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < ba7Var.getChildCount(); i4++) {
            View childAt = ba7Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof od2) {
                od2 od2Var = (od2) childAt;
                left2 = childAt.getLeft() + od2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = od2Var.getBoundsRight();
            } else if (childAt instanceof om1) {
                om1 om1Var = (om1) childAt;
                left2 = childAt.getLeft() + om1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = om1Var.getBoundsRight();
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

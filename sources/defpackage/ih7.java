package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class ih7 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final pd8 d;

    public ih7(pd8 pd8Var, Context context) {
        super(context);
        this.d = pd8Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eg2 cell;
        ImageReceiver photoImage;
        pd8 pd8Var = this.d;
        jh7 jh7Var = pd8Var.w0;
        if (view == pd8Var.B0) {
            cell = pd8Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.Q0 / pd8Var.D0, photoImage.R0 / pd8Var.E0);
            matrix.postScale((pd8Var.D0 / pd8Var.B0.getWidth()) * max, (pd8Var.E0 / pd8Var.B0.getHeight()) * max);
            matrix.postTranslate((photoImage.q() + (cell.getX() + jh7Var.getX())) - ((pd8Var.D0 * max) / 2.0f), (photoImage.r() + (cell.getY() + jh7Var.getY())) - ((pd8Var.E0 * max) / 2.0f));
            pd8Var.B0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            cn.P.set(cell.getX() + jh7Var.getX() + photoImage.O0, cell.getY() + jh7Var.getY() + photoImage.P0, photoImage.v() + cell.getX() + jh7Var.getX(), photoImage.w() + cell.getY() + jh7Var.getY());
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
        pd8 pd8Var = this.d;
        jh7 jh7Var = pd8Var.w0;
        int measuredWidth = jh7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < jh7Var.getChildCount(); i5++) {
            View childAt = jh7Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof eg2) {
                eg2 eg2Var = (eg2) childAt;
                left = childAt.getLeft() + eg2Var.getBoundsLeft();
                childAt.getLeft();
                eg2Var.getBoundsRight();
            } else if (childAt instanceof fo1) {
                fo1 fo1Var = (fo1) childAt;
                left = childAt.getLeft() + fo1Var.getBoundsLeft();
                childAt.getLeft();
                fo1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        jh7Var.layout(-measuredWidth, 0, jh7Var.getMeasuredWidth() - measuredWidth, jh7Var.getMeasuredHeight());
        TextureView textureView = pd8Var.B0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), jh7Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        pd8 pd8Var = this.d;
        jh7 jh7Var = pd8Var.w0;
        jh7Var.measure(i, 0);
        TextureView textureView = pd8Var.B0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(jh7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(jh7Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = jh7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < jh7Var.getChildCount(); i4++) {
            View childAt = jh7Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof eg2) {
                eg2 eg2Var = (eg2) childAt;
                left2 = childAt.getLeft() + eg2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = eg2Var.getBoundsRight();
            } else if (childAt instanceof fo1) {
                fo1 fo1Var = (fo1) childAt;
                left2 = childAt.getLeft() + fo1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = fo1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, jh7Var.getMeasuredHeight());
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class a57 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final ry7 d;

    public a57(ry7 ry7Var, Context context) {
        super(context);
        this.d = ry7Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ec2 cell;
        ImageReceiver photoImage;
        ry7 ry7Var = this.d;
        b57 b57Var = ry7Var.t0;
        if (view == ry7Var.y0) {
            cell = ry7Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / ry7Var.A0, photoImage.O0 / ry7Var.B0);
            matrix.postScale((ry7Var.A0 / ry7Var.y0.getWidth()) * max, (ry7Var.B0 / ry7Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.r() + (cell.getX() + b57Var.getX())) - ((ry7Var.A0 * max) / 2.0f), (photoImage.s() + (cell.getY() + b57Var.getY())) - ((ry7Var.B0 * max) / 2.0f));
            ry7Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            gl.P.set(cell.getX() + b57Var.getX() + photoImage.L0, cell.getY() + b57Var.getY() + photoImage.M0, photoImage.w() + cell.getX() + b57Var.getX(), photoImage.x() + cell.getY() + b57Var.getY());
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
        ry7 ry7Var = this.d;
        b57 b57Var = ry7Var.t0;
        int measuredWidth = b57Var.getMeasuredWidth();
        for (int i5 = 0; i5 < b57Var.getChildCount(); i5++) {
            View childAt = b57Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof ec2) {
                ec2 ec2Var = (ec2) childAt;
                left = childAt.getLeft() + ec2Var.getBoundsLeft();
                childAt.getLeft();
                ec2Var.getBoundsRight();
            } else if (childAt instanceof fl1) {
                fl1 fl1Var = (fl1) childAt;
                left = childAt.getLeft() + fl1Var.getBoundsLeft();
                childAt.getLeft();
                fl1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        b57Var.layout(-measuredWidth, 0, b57Var.getMeasuredWidth() - measuredWidth, b57Var.getMeasuredHeight());
        TextureView textureView = ry7Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), b57Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        ry7 ry7Var = this.d;
        b57 b57Var = ry7Var.t0;
        b57Var.measure(i, 0);
        TextureView textureView = ry7Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(b57Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(b57Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = b57Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < b57Var.getChildCount(); i4++) {
            View childAt = b57Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof ec2) {
                ec2 ec2Var = (ec2) childAt;
                left2 = childAt.getLeft() + ec2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = ec2Var.getBoundsRight();
            } else if (childAt instanceof fl1) {
                fl1 fl1Var = (fl1) childAt;
                left2 = childAt.getLeft() + fl1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = fl1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, b57Var.getMeasuredHeight());
    }
}

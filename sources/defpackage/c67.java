package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class c67 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final yz7 d;

    public c67(yz7 yz7Var, Context context) {
        super(context);
        this.d = yz7Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ImageReceiver photoImage;
        yz7 yz7Var = this.d;
        d67 d67Var = yz7Var.t0;
        if (view == yz7Var.y0) {
            fc2 q = k67.q(yz7Var);
            int i = 0;
            if (q == null || (photoImage = q.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / yz7Var.A0, photoImage.O0 / yz7Var.B0);
            matrix.postScale((yz7Var.A0 / yz7Var.y0.getWidth()) * max, (yz7Var.B0 / yz7Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.r() + (q.getX() + d67Var.getX())) - ((yz7Var.A0 * max) / 2.0f), (photoImage.s() + (q.getY() + d67Var.getY())) - ((yz7Var.B0 * max) / 2.0f));
            yz7Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            hl.P.set(q.getX() + d67Var.getX() + photoImage.L0, q.getY() + d67Var.getY() + photoImage.M0, photoImage.w() + q.getX() + d67Var.getX(), photoImage.x() + q.getY() + d67Var.getY());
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
                    this.c.addRoundRect(hl.P, fArr, Path.Direction.CW);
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
        yz7 yz7Var = this.d;
        d67 d67Var = yz7Var.t0;
        int measuredWidth = d67Var.getMeasuredWidth();
        for (int i5 = 0; i5 < d67Var.getChildCount(); i5++) {
            View childAt = d67Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof fc2) {
                fc2 fc2Var = (fc2) childAt;
                left = childAt.getLeft() + fc2Var.getBoundsLeft();
                childAt.getLeft();
                fc2Var.getBoundsRight();
            } else if (childAt instanceof fl1) {
                fl1 fl1Var = (fl1) childAt;
                left = childAt.getLeft() + fl1Var.getBoundsLeft();
                childAt.getLeft();
                fl1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        d67Var.layout(-measuredWidth, 0, d67Var.getMeasuredWidth() - measuredWidth, d67Var.getMeasuredHeight());
        TextureView textureView = yz7Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), d67Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        yz7 yz7Var = this.d;
        d67 d67Var = yz7Var.t0;
        d67Var.measure(i, 0);
        TextureView textureView = yz7Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(d67Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(d67Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = d67Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < d67Var.getChildCount(); i4++) {
            View childAt = d67Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof fc2) {
                fc2 fc2Var = (fc2) childAt;
                left2 = childAt.getLeft() + fc2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = fc2Var.getBoundsRight();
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
        setMeasuredDimension(i3 - measuredWidth, d67Var.getMeasuredHeight());
    }
}

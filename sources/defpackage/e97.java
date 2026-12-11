package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class e97 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final c48 d;

    public e97(c48 c48Var, Context context) {
        super(context);
        this.d = c48Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ImageReceiver photoImage;
        c48 c48Var = this.d;
        f97 f97Var = c48Var.t0;
        if (view == c48Var.y0) {
            td2 q = m97.q(c48Var);
            int i = 0;
            if (q == null || (photoImage = q.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / c48Var.A0, photoImage.O0 / c48Var.B0);
            matrix.postScale((c48Var.A0 / c48Var.y0.getWidth()) * max, (c48Var.B0 / c48Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.r() + (q.getX() + f97Var.getX())) - ((c48Var.A0 * max) / 2.0f), (photoImage.s() + (q.getY() + f97Var.getY())) - ((c48Var.B0 * max) / 2.0f));
            c48Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            am.P.set(q.getX() + f97Var.getX() + photoImage.L0, q.getY() + f97Var.getY() + photoImage.M0, photoImage.w() + q.getX() + f97Var.getX(), photoImage.x() + q.getY() + f97Var.getY());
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
                    this.c.addRoundRect(am.P, fArr, Path.Direction.CW);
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
        c48 c48Var = this.d;
        f97 f97Var = c48Var.t0;
        int measuredWidth = f97Var.getMeasuredWidth();
        for (int i5 = 0; i5 < f97Var.getChildCount(); i5++) {
            View childAt = f97Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof td2) {
                td2 td2Var = (td2) childAt;
                left = childAt.getLeft() + td2Var.getBoundsLeft();
                childAt.getLeft();
                td2Var.getBoundsRight();
            } else if (childAt instanceof mm1) {
                mm1 mm1Var = (mm1) childAt;
                left = childAt.getLeft() + mm1Var.getBoundsLeft();
                childAt.getLeft();
                mm1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        f97Var.layout(-measuredWidth, 0, f97Var.getMeasuredWidth() - measuredWidth, f97Var.getMeasuredHeight());
        TextureView textureView = c48Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), f97Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        c48 c48Var = this.d;
        f97 f97Var = c48Var.t0;
        f97Var.measure(i, 0);
        TextureView textureView = c48Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(f97Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(f97Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = f97Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < f97Var.getChildCount(); i4++) {
            View childAt = f97Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof td2) {
                td2 td2Var = (td2) childAt;
                left2 = childAt.getLeft() + td2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = td2Var.getBoundsRight();
            } else if (childAt instanceof mm1) {
                mm1 mm1Var = (mm1) childAt;
                left2 = childAt.getLeft() + mm1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = mm1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, f97Var.getMeasuredHeight());
    }
}

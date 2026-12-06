package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class m87 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final h38 d;

    public m87(h38 h38Var, Context context) {
        super(context);
        this.d = h38Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ImageReceiver photoImage;
        h38 h38Var = this.d;
        n87 n87Var = h38Var.t0;
        if (view == h38Var.y0) {
            qd2 q = u87.q(h38Var);
            int i = 0;
            if (q == null || (photoImage = q.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / h38Var.A0, photoImage.O0 / h38Var.B0);
            matrix.postScale((h38Var.A0 / h38Var.y0.getWidth()) * max, (h38Var.B0 / h38Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.r() + (q.getX() + n87Var.getX())) - ((h38Var.A0 * max) / 2.0f), (photoImage.s() + (q.getY() + n87Var.getY())) - ((h38Var.B0 * max) / 2.0f));
            h38Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            ul.P.set(q.getX() + n87Var.getX() + photoImage.L0, q.getY() + n87Var.getY() + photoImage.M0, photoImage.w() + q.getX() + n87Var.getX(), photoImage.x() + q.getY() + n87Var.getY());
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
                    this.c.addRoundRect(ul.P, fArr, Path.Direction.CW);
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
        h38 h38Var = this.d;
        n87 n87Var = h38Var.t0;
        int measuredWidth = n87Var.getMeasuredWidth();
        for (int i5 = 0; i5 < n87Var.getChildCount(); i5++) {
            View childAt = n87Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof qd2) {
                qd2 qd2Var = (qd2) childAt;
                left = childAt.getLeft() + qd2Var.getBoundsLeft();
                childAt.getLeft();
                qd2Var.getBoundsRight();
            } else if (childAt instanceof km1) {
                km1 km1Var = (km1) childAt;
                left = childAt.getLeft() + km1Var.getBoundsLeft();
                childAt.getLeft();
                km1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        n87Var.layout(-measuredWidth, 0, n87Var.getMeasuredWidth() - measuredWidth, n87Var.getMeasuredHeight());
        TextureView textureView = h38Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), n87Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        h38 h38Var = this.d;
        n87 n87Var = h38Var.t0;
        n87Var.measure(i, 0);
        TextureView textureView = h38Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(n87Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(n87Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = n87Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < n87Var.getChildCount(); i4++) {
            View childAt = n87Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof qd2) {
                qd2 qd2Var = (qd2) childAt;
                left2 = childAt.getLeft() + qd2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = qd2Var.getBoundsRight();
            } else if (childAt instanceof km1) {
                km1 km1Var = (km1) childAt;
                left2 = childAt.getLeft() + km1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = km1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, n87Var.getMeasuredHeight());
    }
}

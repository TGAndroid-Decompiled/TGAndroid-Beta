package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class u77 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final s18 d;

    public u77(s18 s18Var, Context context) {
        super(context);
        this.d = s18Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ImageReceiver photoImage;
        s18 s18Var = this.d;
        v77 v77Var = s18Var.t0;
        if (view == s18Var.y0) {
            ld2 q = c87.q(s18Var);
            int i = 0;
            if (q == null || (photoImage = q.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / s18Var.A0, photoImage.O0 / s18Var.B0);
            matrix.postScale((s18Var.A0 / s18Var.y0.getWidth()) * max, (s18Var.B0 / s18Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.r() + (q.getX() + v77Var.getX())) - ((s18Var.A0 * max) / 2.0f), (photoImage.s() + (q.getY() + v77Var.getY())) - ((s18Var.B0 * max) / 2.0f));
            s18Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            ol.P.set(q.getX() + v77Var.getX() + photoImage.L0, q.getY() + v77Var.getY() + photoImage.M0, photoImage.w() + q.getX() + v77Var.getX(), photoImage.x() + q.getY() + v77Var.getY());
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
                    this.c.addRoundRect(ol.P, fArr, Path.Direction.CW);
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
        s18 s18Var = this.d;
        v77 v77Var = s18Var.t0;
        int measuredWidth = v77Var.getMeasuredWidth();
        for (int i5 = 0; i5 < v77Var.getChildCount(); i5++) {
            View childAt = v77Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof ld2) {
                ld2 ld2Var = (ld2) childAt;
                left = childAt.getLeft() + ld2Var.getBoundsLeft();
                childAt.getLeft();
                ld2Var.getBoundsRight();
            } else if (childAt instanceof em1) {
                em1 em1Var = (em1) childAt;
                left = childAt.getLeft() + em1Var.getBoundsLeft();
                childAt.getLeft();
                em1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        v77Var.layout(-measuredWidth, 0, v77Var.getMeasuredWidth() - measuredWidth, v77Var.getMeasuredHeight());
        TextureView textureView = s18Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), v77Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        s18 s18Var = this.d;
        v77 v77Var = s18Var.t0;
        v77Var.measure(i, 0);
        TextureView textureView = s18Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(v77Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(v77Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = v77Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < v77Var.getChildCount(); i4++) {
            View childAt = v77Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof ld2) {
                ld2 ld2Var = (ld2) childAt;
                left2 = childAt.getLeft() + ld2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = ld2Var.getBoundsRight();
            } else if (childAt instanceof em1) {
                em1 em1Var = (em1) childAt;
                left2 = childAt.getLeft() + em1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = em1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, v77Var.getMeasuredHeight());
    }
}

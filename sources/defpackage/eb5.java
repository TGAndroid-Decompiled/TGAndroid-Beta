package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class eb5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final fd5 d;

    public eb5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = fd5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        ge5 ge5Var;
        fd5 fd5Var = this.d;
        cb5 cb5Var = fd5Var.h1;
        if (fd5Var.S3 != 1.0f) {
            if (fd5Var.I4 != null && fd5Var.M4) {
                canvas.save();
                float measuredHeight = (fd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / fd5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = fd5Var.S3;
                int M = (int) ((pl.M(13.0f) * f) + ((1.0f - fd5Var.S3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                fd5Var.I4.getAvatarWavesDrawable().a(canvas, fd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, fd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                fd5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                fd5Var.I4.getAvatarImageView().t(M, M, i, i);
                fd5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                fd5Var.I4.getAvatarImageView().setRoundRadius(fd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (fd5Var.L4 != null && fd5Var.K4 == null && fd5Var.A4) {
                canvas.save();
                float measuredHeight2 = (fd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / fd5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f2 = fd5Var.S3;
                int M2 = (int) ((pl.M(13.0f) * f2) + ((1.0f - fd5Var.S3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                fd5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                fd5Var.L4.getAvatarImageView().t(M2, M2, i2, i2);
                fd5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                fd5Var.L4.getAvatarImageView().setRoundRadius(fd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        cb5Var.setAlpha(fd5Var.S3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{pl.M(13.0f), pl.M(13.0f), pl.M(13.0f), pl.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (cb5Var.j1) {
            for (int i3 = 0; i3 < cb5Var.getChildCount(); i3++) {
                view = cb5Var.getChildAt(i3);
                if (view instanceof ny8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (ge5Var = fd5Var.K4) != null && ge5Var.w && !fd5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            cb5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-cb5Var.getMeasuredWidth())) {
                i4 += cb5Var.getMeasuredWidth() << 1;
            } else if (i4 > cb5Var.getMeasuredWidth()) {
                i4 -= cb5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            fd5Var.K4.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.d.b.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, 1073741824));
    }
}

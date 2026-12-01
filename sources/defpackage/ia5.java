package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class ia5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final jc5 d;

    public ia5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = jc5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        kd5 kd5Var;
        jc5 jc5Var = this.d;
        ga5 ga5Var = jc5Var.h1;
        if (jc5Var.S3 != 1.0f) {
            if (jc5Var.I4 != null && jc5Var.M4) {
                canvas.save();
                float measuredHeight = (jc5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / jc5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = jc5Var.S3;
                int M = (int) ((gl.M(13.0f) * f) + ((1.0f - jc5Var.S3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                jc5Var.I4.getAvatarWavesDrawable().a(canvas, jc5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, jc5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                jc5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                jc5Var.I4.getAvatarImageView().t(M, M, i, i);
                jc5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                jc5Var.I4.getAvatarImageView().setRoundRadius(jc5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (jc5Var.L4 != null && jc5Var.K4 == null && jc5Var.A4) {
                canvas.save();
                float measuredHeight2 = (jc5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / jc5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f2 = jc5Var.S3;
                int M2 = (int) ((gl.M(13.0f) * f2) + ((1.0f - jc5Var.S3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                jc5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                jc5Var.L4.getAvatarImageView().t(M2, M2, i2, i2);
                jc5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                jc5Var.L4.getAvatarImageView().setRoundRadius(jc5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        ga5Var.setAlpha(jc5Var.S3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{gl.M(13.0f), gl.M(13.0f), gl.M(13.0f), gl.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (ga5Var.j1) {
            for (int i3 = 0; i3 < ga5Var.getChildCount(); i3++) {
                view = ga5Var.getChildAt(i3);
                if (view instanceof rx8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (kd5Var = jc5Var.K4) != null && kd5Var.w && !jc5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            ga5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-ga5Var.getMeasuredWidth())) {
                i4 += ga5Var.getMeasuredWidth() << 1;
            } else if (i4 > ga5Var.getMeasuredWidth()) {
                i4 -= ga5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            jc5Var.K4.draw(canvas);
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

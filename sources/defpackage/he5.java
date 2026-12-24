package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class he5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final jg5 d;

    public he5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = jg5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        jh5 jh5Var;
        jg5 jg5Var = this.d;
        fe5 fe5Var = jg5Var.h1;
        if (jg5Var.S3 != 1.0f) {
            if (jg5Var.I4 != null && jg5Var.M4) {
                canvas.save();
                float measuredHeight = (jg5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / jg5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = jg5Var.S3;
                int M = (int) ((bm.M(13.0f) * f) + ((1.0f - jg5Var.S3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                jg5Var.I4.getAvatarWavesDrawable().a(canvas, jg5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, jg5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                jg5Var.I4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                jg5Var.I4.getAvatarImageView().t(M, M, i, i);
                jg5Var.I4.getAvatarImageView().getImageReceiver().g(canvas);
                jg5Var.I4.getAvatarImageView().setRoundRadius(jg5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (jg5Var.L4 != null && jg5Var.K4 == null && jg5Var.A4) {
                canvas.save();
                float measuredHeight2 = (jg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / jg5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f2 = jg5Var.S3;
                int M2 = (int) ((bm.M(13.0f) * f2) + ((1.0f - jg5Var.S3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                jg5Var.L4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                jg5Var.L4.getAvatarImageView().t(M2, M2, i2, i2);
                jg5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                jg5Var.L4.getAvatarImageView().setRoundRadius(jg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        fe5Var.setAlpha(jg5Var.S3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (fe5Var.j1) {
            for (int i3 = 0; i3 < fe5Var.getChildCount(); i3++) {
                view = fe5Var.getChildAt(i3);
                if (view instanceof w39) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (jh5Var = jg5Var.K4) != null && jh5Var.w && !jg5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            fe5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-fe5Var.getMeasuredWidth())) {
                i4 += fe5Var.getMeasuredWidth() << 1;
            } else if (i4 > fe5Var.getMeasuredWidth()) {
                i4 -= fe5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            jg5Var.K4.draw(canvas);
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

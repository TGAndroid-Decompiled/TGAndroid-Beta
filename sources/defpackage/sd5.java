package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class sd5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final sf5 d;

    public sd5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = sf5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        tg5 tg5Var;
        sf5 sf5Var = this.d;
        qd5 qd5Var = sf5Var.h1;
        if (sf5Var.S3 != 1.0f) {
            if (sf5Var.I4 != null && sf5Var.M4) {
                canvas.save();
                float measuredHeight = (sf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / sf5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = sf5Var.S3;
                int M = (int) ((bm.M(13.0f) * f) + ((1.0f - sf5Var.S3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                sf5Var.I4.getAvatarWavesDrawable().a(canvas, sf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, sf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                sf5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                sf5Var.I4.getAvatarImageView().t(M, M, i, i);
                sf5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                sf5Var.I4.getAvatarImageView().setRoundRadius(sf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (sf5Var.L4 != null && sf5Var.K4 == null && sf5Var.A4) {
                canvas.save();
                float measuredHeight2 = (sf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / sf5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f2 = sf5Var.S3;
                int M2 = (int) ((bm.M(13.0f) * f2) + ((1.0f - sf5Var.S3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                sf5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                sf5Var.L4.getAvatarImageView().t(M2, M2, i2, i2);
                sf5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                sf5Var.L4.getAvatarImageView().setRoundRadius(sf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        qd5Var.setAlpha(sf5Var.S3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (qd5Var.j1) {
            for (int i3 = 0; i3 < qd5Var.getChildCount(); i3++) {
                view = qd5Var.getChildAt(i3);
                if (view instanceof f29) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (tg5Var = sf5Var.K4) != null && tg5Var.w && !sf5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            qd5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-qd5Var.getMeasuredWidth())) {
                i4 += qd5Var.getMeasuredWidth() << 1;
            } else if (i4 > qd5Var.getMeasuredWidth()) {
                i4 -= qd5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            sf5Var.K4.draw(canvas);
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

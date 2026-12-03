package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class cb5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final dd5 d;

    public cb5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = dd5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        ee5 ee5Var;
        dd5 dd5Var = this.d;
        ab5 ab5Var = dd5Var.h1;
        if (dd5Var.S3 != 1.0f) {
            if (dd5Var.I4 != null && dd5Var.M4) {
                canvas.save();
                float measuredHeight = (dd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / dd5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = dd5Var.S3;
                int M = (int) ((ol.M(13.0f) * f) + ((1.0f - dd5Var.S3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                dd5Var.I4.getAvatarWavesDrawable().a(canvas, dd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, dd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                dd5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                dd5Var.I4.getAvatarImageView().t(M, M, i, i);
                dd5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                dd5Var.I4.getAvatarImageView().setRoundRadius(dd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (dd5Var.L4 != null && dd5Var.K4 == null && dd5Var.A4) {
                canvas.save();
                float measuredHeight2 = (dd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / dd5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f2 = dd5Var.S3;
                int M2 = (int) ((ol.M(13.0f) * f2) + ((1.0f - dd5Var.S3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                dd5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                dd5Var.L4.getAvatarImageView().t(M2, M2, i2, i2);
                dd5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                dd5Var.L4.getAvatarImageView().setRoundRadius(dd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        ab5Var.setAlpha(dd5Var.S3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{ol.M(13.0f), ol.M(13.0f), ol.M(13.0f), ol.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (ab5Var.j1) {
            for (int i3 = 0; i3 < ab5Var.getChildCount(); i3++) {
                view = ab5Var.getChildAt(i3);
                if (view instanceof ly8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (ee5Var = dd5Var.K4) != null && ee5Var.w && !dd5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            ab5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-ab5Var.getMeasuredWidth())) {
                i4 += ab5Var.getMeasuredWidth() << 1;
            } else if (i4 > ab5Var.getMeasuredWidth()) {
                i4 -= ab5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            dd5Var.K4.draw(canvas);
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

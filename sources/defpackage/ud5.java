package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class ud5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final uf5 d;

    public ud5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = uf5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        vg5 vg5Var;
        uf5 uf5Var = this.d;
        sd5 sd5Var = uf5Var.h1;
        if (uf5Var.S3 != 1.0f) {
            if (uf5Var.I4 != null && uf5Var.M4) {
                canvas.save();
                float measuredHeight = (uf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / uf5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = uf5Var.S3;
                int M = (int) ((bm.M(13.0f) * f) + ((1.0f - uf5Var.S3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                uf5Var.I4.getAvatarWavesDrawable().a(canvas, uf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, uf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                uf5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                uf5Var.I4.getAvatarImageView().t(M, M, i, i);
                uf5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                uf5Var.I4.getAvatarImageView().setRoundRadius(uf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (uf5Var.L4 != null && uf5Var.K4 == null && uf5Var.A4) {
                canvas.save();
                float measuredHeight2 = (uf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / uf5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f2 = uf5Var.S3;
                int M2 = (int) ((bm.M(13.0f) * f2) + ((1.0f - uf5Var.S3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                uf5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                uf5Var.L4.getAvatarImageView().t(M2, M2, i2, i2);
                uf5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                uf5Var.L4.getAvatarImageView().setRoundRadius(uf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        sd5Var.setAlpha(uf5Var.S3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (sd5Var.j1) {
            for (int i3 = 0; i3 < sd5Var.getChildCount(); i3++) {
                view = sd5Var.getChildAt(i3);
                if (view instanceof i29) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (vg5Var = uf5Var.K4) != null && vg5Var.w && !uf5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            sd5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-sd5Var.getMeasuredWidth())) {
                i4 += sd5Var.getMeasuredWidth() << 1;
            } else if (i4 > sd5Var.getMeasuredWidth()) {
                i4 -= sd5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            uf5Var.K4.draw(canvas);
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

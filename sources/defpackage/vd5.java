package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class vd5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final vf5 d;

    public vd5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = vf5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        wg5 wg5Var;
        vf5 vf5Var = this.d;
        td5 td5Var = vf5Var.h1;
        if (vf5Var.S3 != 1.0f) {
            if (vf5Var.I4 != null && vf5Var.M4) {
                canvas.save();
                float measuredHeight = (vf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / vf5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = vf5Var.S3;
                int M = (int) ((bm.M(13.0f) * f) + ((1.0f - vf5Var.S3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                vf5Var.I4.getAvatarWavesDrawable().a(canvas, vf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, vf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                vf5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                vf5Var.I4.getAvatarImageView().t(M, M, i, i);
                vf5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                vf5Var.I4.getAvatarImageView().setRoundRadius(vf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (vf5Var.L4 != null && vf5Var.K4 == null && vf5Var.A4) {
                canvas.save();
                float measuredHeight2 = (vf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / vf5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f2 = vf5Var.S3;
                int M2 = (int) ((bm.M(13.0f) * f2) + ((1.0f - vf5Var.S3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                vf5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                vf5Var.L4.getAvatarImageView().t(M2, M2, i2, i2);
                vf5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                vf5Var.L4.getAvatarImageView().setRoundRadius(vf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        td5Var.setAlpha(vf5Var.S3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (td5Var.j1) {
            for (int i3 = 0; i3 < td5Var.getChildCount(); i3++) {
                view = td5Var.getChildAt(i3);
                if (view instanceof j29) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (wg5Var = vf5Var.K4) != null && wg5Var.w && !vf5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            td5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-td5Var.getMeasuredWidth())) {
                i4 += td5Var.getMeasuredWidth() << 1;
            } else if (i4 > td5Var.getMeasuredWidth()) {
                i4 -= td5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            vf5Var.K4.draw(canvas);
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

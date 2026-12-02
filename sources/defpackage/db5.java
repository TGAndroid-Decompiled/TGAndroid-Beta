package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class db5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final ed5 d;

    public db5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = ed5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        fe5 fe5Var;
        ed5 ed5Var = this.d;
        bb5 bb5Var = ed5Var.h1;
        if (ed5Var.S3 != 1.0f) {
            if (ed5Var.I4 != null && ed5Var.M4) {
                canvas.save();
                float measuredHeight = (ed5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ed5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = ed5Var.S3;
                int M = (int) ((ol.M(13.0f) * f) + ((1.0f - ed5Var.S3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                ed5Var.I4.getAvatarWavesDrawable().a(canvas, ed5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, ed5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                ed5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ed5Var.I4.getAvatarImageView().t(M, M, i, i);
                ed5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                ed5Var.I4.getAvatarImageView().setRoundRadius(ed5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (ed5Var.L4 != null && ed5Var.K4 == null && ed5Var.A4) {
                canvas.save();
                float measuredHeight2 = (ed5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ed5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f2 = ed5Var.S3;
                int M2 = (int) ((ol.M(13.0f) * f2) + ((1.0f - ed5Var.S3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                ed5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ed5Var.L4.getAvatarImageView().t(M2, M2, i2, i2);
                ed5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                ed5Var.L4.getAvatarImageView().setRoundRadius(ed5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        bb5Var.setAlpha(ed5Var.S3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{ol.M(13.0f), ol.M(13.0f), ol.M(13.0f), ol.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (bb5Var.j1) {
            for (int i3 = 0; i3 < bb5Var.getChildCount(); i3++) {
                view = bb5Var.getChildAt(i3);
                if (view instanceof my8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (fe5Var = ed5Var.K4) != null && fe5Var.w && !ed5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            bb5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-bb5Var.getMeasuredWidth())) {
                i4 += bb5Var.getMeasuredWidth() << 1;
            } else if (i4 > bb5Var.getMeasuredWidth()) {
                i4 -= bb5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            ed5Var.K4.draw(canvas);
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

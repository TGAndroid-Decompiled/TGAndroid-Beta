package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class sb5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final td5 d;

    public sb5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = td5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        te5 te5Var;
        td5 td5Var = this.d;
        qb5 qb5Var = td5Var.h1;
        if (td5Var.S3 != 1.0f) {
            if (td5Var.I4 != null && td5Var.M4) {
                canvas.save();
                float measuredHeight = (td5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / td5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = td5Var.S3;
                int M = (int) ((ul.M(13.0f) * f) + ((1.0f - td5Var.S3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                td5Var.I4.getAvatarWavesDrawable().a(canvas, td5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, td5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                td5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                td5Var.I4.getAvatarImageView().t(M, M, i, i);
                td5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                td5Var.I4.getAvatarImageView().setRoundRadius(td5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (td5Var.L4 != null && td5Var.K4 == null && td5Var.A4) {
                canvas.save();
                float measuredHeight2 = (td5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / td5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f2 = td5Var.S3;
                int M2 = (int) ((ul.M(13.0f) * f2) + ((1.0f - td5Var.S3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                td5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                td5Var.L4.getAvatarImageView().t(M2, M2, i2, i2);
                td5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                td5Var.L4.getAvatarImageView().setRoundRadius(td5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        qb5Var.setAlpha(td5Var.S3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{ul.M(13.0f), ul.M(13.0f), ul.M(13.0f), ul.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (qb5Var.j1) {
            for (int i3 = 0; i3 < qb5Var.getChildCount(); i3++) {
                view = qb5Var.getChildAt(i3);
                if (view instanceof e09) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (te5Var = td5Var.K4) != null && te5Var.w && !td5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            qb5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-qb5Var.getMeasuredWidth())) {
                i4 += qb5Var.getMeasuredWidth() << 1;
            } else if (i4 > qb5Var.getMeasuredWidth()) {
                i4 -= qb5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            td5Var.K4.draw(canvas);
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

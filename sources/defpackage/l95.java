package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class l95 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final lb5 d;

    public l95(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = lb5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        mc5 mc5Var;
        lb5 lb5Var = this.d;
        j95 j95Var = lb5Var.l1;
        if (lb5Var.W3 != 1.0f) {
            if (lb5Var.M4 != null && lb5Var.Q4) {
                canvas.save();
                float measuredHeight = (lb5Var.M4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / lb5Var.M4.getAvatarImageView().getMeasuredHeight());
                float f = lb5Var.W3;
                int M = (int) ((hl.M(13.0f) * f) + ((1.0f - lb5Var.W3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                lb5Var.M4.getAvatarWavesDrawable().a(canvas, lb5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, lb5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, this);
                lb5Var.M4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                lb5Var.M4.getAvatarImageView().t(M, M, i, i);
                lb5Var.M4.getAvatarImageView().getImageReceiver().h(canvas, null);
                lb5Var.M4.getAvatarImageView().setRoundRadius(lb5Var.M4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (lb5Var.P4 != null && lb5Var.O4 == null && lb5Var.E4) {
                canvas.save();
                float measuredHeight2 = (lb5Var.P4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / lb5Var.P4.getAvatarImageView().getMeasuredHeight());
                float f2 = lb5Var.W3;
                int M2 = (int) ((hl.M(13.0f) * f2) + ((1.0f - lb5Var.W3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                lb5Var.P4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                lb5Var.P4.getAvatarImageView().t(M2, M2, i2, i2);
                lb5Var.P4.getAvatarImageView().getImageReceiver().h(canvas, null);
                lb5Var.P4.getAvatarImageView().setRoundRadius(lb5Var.P4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        j95Var.setAlpha(lb5Var.W3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{hl.M(13.0f), hl.M(13.0f), hl.M(13.0f), hl.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (j95Var.j1) {
            for (int i3 = 0; i3 < j95Var.getChildCount(); i3++) {
                view = j95Var.getChildAt(i3);
                if (view instanceof rw8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (mc5Var = lb5Var.O4) != null && mc5Var.w && !lb5Var.v4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            j95Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-j95Var.getMeasuredWidth())) {
                i4 += j95Var.getMeasuredWidth() << 1;
            } else if (i4 > j95Var.getMeasuredWidth()) {
                i4 -= j95Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            lb5Var.O4.draw(canvas);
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

package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class hc5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final rd5 d;

    public hc5(rd5 rd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = rd5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        qe5 qe5Var;
        rd5 rd5Var = this.d;
        fc5 fc5Var = rd5Var.k1;
        if (rd5Var.V3 != 1.0f) {
            if (rd5Var.L4 != null && rd5Var.P4) {
                canvas.save();
                float measuredHeight = (rd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / rd5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = rd5Var.V3;
                int M = (int) ((pm.M(13.0f) * f) + ((1.0f - rd5Var.V3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                rd5Var.L4.getAvatarWavesDrawable().a(canvas, rd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, rd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                rd5Var.L4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rd5Var.L4.getAvatarImageView().t(M, M, i, i);
                rd5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                rd5Var.L4.getAvatarImageView().setRoundRadius(rd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (rd5Var.O4 != null && rd5Var.N4 == null && rd5Var.D4) {
                canvas.save();
                float measuredHeight2 = (rd5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / rd5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f2 = rd5Var.V3;
                int M2 = (int) ((pm.M(13.0f) * f2) + ((1.0f - rd5Var.V3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                rd5Var.O4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rd5Var.O4.getAvatarImageView().t(M2, M2, i2, i2);
                rd5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                rd5Var.O4.getAvatarImageView().setRoundRadius(rd5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        fc5Var.setAlpha(rd5Var.V3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{pm.M(13.0f), pm.M(13.0f), pm.M(13.0f), pm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (fc5Var.m1) {
            for (int i3 = 0; i3 < fc5Var.getChildCount(); i3++) {
                view = fc5Var.getChildAt(i3);
                if (view instanceof cy8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (qe5Var = rd5Var.N4) != null && qe5Var.w && !rd5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            fc5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-fc5Var.getMeasuredWidth())) {
                i4 += fc5Var.getMeasuredWidth() << 1;
            } else if (i4 > fc5Var.getMeasuredWidth()) {
                i4 -= fc5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            rd5Var.N4.draw(canvas);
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

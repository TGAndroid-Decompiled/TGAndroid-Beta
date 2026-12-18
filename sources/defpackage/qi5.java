package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class qi5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final rk5 d;

    public qi5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = rk5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        rl5 rl5Var;
        rk5 rk5Var = this.d;
        oi5 oi5Var = rk5Var.k1;
        if (rk5Var.V3 != 1.0f) {
            if (rk5Var.L4 != null && rk5Var.P4) {
                canvas.save();
                float measuredHeight = (rk5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / rk5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = rk5Var.V3;
                int M = (int) ((cm.M(13.0f) * f) + ((1.0f - rk5Var.V3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                rk5Var.L4.getAvatarWavesDrawable().a(canvas, rk5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, rk5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                rk5Var.L4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rk5Var.L4.getAvatarImageView().t(M, M, i, i);
                rk5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                rk5Var.L4.getAvatarImageView().setRoundRadius(rk5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (rk5Var.O4 != null && rk5Var.N4 == null && rk5Var.D4) {
                canvas.save();
                float measuredHeight2 = (rk5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / rk5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f2 = rk5Var.V3;
                int M2 = (int) ((cm.M(13.0f) * f2) + ((1.0f - rk5Var.V3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                rk5Var.O4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rk5Var.O4.getAvatarImageView().t(M2, M2, i2, i2);
                rk5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                rk5Var.O4.getAvatarImageView().setRoundRadius(rk5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        oi5Var.setAlpha(rk5Var.V3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{cm.M(13.0f), cm.M(13.0f), cm.M(13.0f), cm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (oi5Var.m1) {
            for (int i3 = 0; i3 < oi5Var.getChildCount(); i3++) {
                view = oi5Var.getChildAt(i3);
                if (view instanceof c99) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (rl5Var = rk5Var.N4) != null && rl5Var.w && !rk5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            oi5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-oi5Var.getMeasuredWidth())) {
                i4 += oi5Var.getMeasuredWidth() << 1;
            } else if (i4 > oi5Var.getMeasuredWidth()) {
                i4 -= oi5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            rk5Var.N4.draw(canvas);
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

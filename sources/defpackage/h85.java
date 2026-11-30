package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class h85 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final ha5 d;

    public h85(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = ha5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        hb5 hb5Var;
        ha5 ha5Var = this.d;
        f85 f85Var = ha5Var.l1;
        if (ha5Var.W3 != 1.0f) {
            if (ha5Var.M4 != null && ha5Var.Q4) {
                canvas.save();
                float measuredHeight = (ha5Var.M4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ha5Var.M4.getAvatarImageView().getMeasuredHeight());
                float f = ha5Var.W3;
                int M = (int) ((gl.M(13.0f) * f) + ((1.0f - ha5Var.W3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                ha5Var.M4.getAvatarWavesDrawable().a(canvas, ha5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, ha5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, this);
                ha5Var.M4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ha5Var.M4.getAvatarImageView().t(M, M, i, i);
                ha5Var.M4.getAvatarImageView().getImageReceiver().h(canvas, null);
                ha5Var.M4.getAvatarImageView().setRoundRadius(ha5Var.M4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (ha5Var.P4 != null && ha5Var.O4 == null && ha5Var.E4) {
                canvas.save();
                float measuredHeight2 = (ha5Var.P4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ha5Var.P4.getAvatarImageView().getMeasuredHeight());
                float f2 = ha5Var.W3;
                int M2 = (int) ((gl.M(13.0f) * f2) + ((1.0f - ha5Var.W3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                ha5Var.P4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ha5Var.P4.getAvatarImageView().t(M2, M2, i2, i2);
                ha5Var.P4.getAvatarImageView().getImageReceiver().h(canvas, null);
                ha5Var.P4.getAvatarImageView().setRoundRadius(ha5Var.P4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        f85Var.setAlpha(ha5Var.W3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{gl.M(13.0f), gl.M(13.0f), gl.M(13.0f), gl.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (f85Var.j1) {
            for (int i3 = 0; i3 < f85Var.getChildCount(); i3++) {
                view = f85Var.getChildAt(i3);
                if (view instanceof iv8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (hb5Var = ha5Var.O4) != null && hb5Var.w && !ha5Var.v4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            f85Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-f85Var.getMeasuredWidth())) {
                i4 += f85Var.getMeasuredWidth() << 1;
            } else if (i4 > f85Var.getMeasuredWidth()) {
                i4 -= f85Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            ha5Var.O4.draw(canvas);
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

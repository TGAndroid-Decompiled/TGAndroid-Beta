package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class oj5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final pl5 d;

    public oj5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = pl5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        pm5 pm5Var;
        pl5 pl5Var = this.d;
        mj5 mj5Var = pl5Var.k1;
        if (pl5Var.V3 != 1.0f) {
            if (pl5Var.L4 != null && pl5Var.P4) {
                canvas.save();
                float measuredHeight = (pl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / pl5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = pl5Var.V3;
                int M = (int) ((an.M(13.0f) * f) + ((1.0f - pl5Var.V3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                pl5Var.L4.getAvatarWavesDrawable().a(canvas, pl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, pl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                pl5Var.L4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                pl5Var.L4.getAvatarImageView().t(M, M, i, i);
                pl5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                pl5Var.L4.getAvatarImageView().setRoundRadius(pl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (pl5Var.O4 != null && pl5Var.N4 == null && pl5Var.D4) {
                canvas.save();
                float measuredHeight2 = (pl5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / pl5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f2 = pl5Var.V3;
                int M2 = (int) ((an.M(13.0f) * f2) + ((1.0f - pl5Var.V3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                pl5Var.O4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                pl5Var.O4.getAvatarImageView().t(M2, M2, i2, i2);
                pl5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                pl5Var.O4.getAvatarImageView().setRoundRadius(pl5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        mj5Var.setAlpha(pl5Var.V3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{an.M(13.0f), an.M(13.0f), an.M(13.0f), an.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (mj5Var.m1) {
            for (int i3 = 0; i3 < mj5Var.getChildCount(); i3++) {
                view = mj5Var.getChildAt(i3);
                if (view instanceof ja9) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (pm5Var = pl5Var.N4) != null && pm5Var.w && !pl5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            mj5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-mj5Var.getMeasuredWidth())) {
                i4 += mj5Var.getMeasuredWidth() << 1;
            } else if (i4 > mj5Var.getMeasuredWidth()) {
                i4 -= mj5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            pl5Var.N4.draw(canvas);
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

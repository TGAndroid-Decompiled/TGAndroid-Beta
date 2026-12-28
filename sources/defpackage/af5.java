package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class af5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final mg5 d;

    public af5(mg5 mg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = mg5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        lh5 lh5Var;
        mg5 mg5Var = this.d;
        ye5 ye5Var = mg5Var.k1;
        if (mg5Var.V3 != 1.0f) {
            if (mg5Var.L4 != null && mg5Var.P4) {
                canvas.save();
                float measuredHeight = (mg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / mg5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = mg5Var.V3;
                int M = (int) ((nm.M(13.0f) * f) + ((1.0f - mg5Var.V3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                mg5Var.L4.getAvatarWavesDrawable().a(canvas, mg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, mg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                mg5Var.L4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mg5Var.L4.getAvatarImageView().t(M, M, i, i);
                mg5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                mg5Var.L4.getAvatarImageView().setRoundRadius(mg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (mg5Var.O4 != null && mg5Var.N4 == null && mg5Var.D4) {
                canvas.save();
                float measuredHeight2 = (mg5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / mg5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f2 = mg5Var.V3;
                int M2 = (int) ((nm.M(13.0f) * f2) + ((1.0f - mg5Var.V3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                mg5Var.O4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mg5Var.O4.getAvatarImageView().t(M2, M2, i2, i2);
                mg5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                mg5Var.O4.getAvatarImageView().setRoundRadius(mg5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        ye5Var.setAlpha(mg5Var.V3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (ye5Var.m1) {
            for (int i3 = 0; i3 < ye5Var.getChildCount(); i3++) {
                view = ye5Var.getChildAt(i3);
                if (view instanceof p19) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (lh5Var = mg5Var.N4) != null && lh5Var.w && !mg5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            ye5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-ye5Var.getMeasuredWidth())) {
                i4 += ye5Var.getMeasuredWidth() << 1;
            } else if (i4 > ye5Var.getMeasuredWidth()) {
                i4 -= ye5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            mg5Var.N4.draw(canvas);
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

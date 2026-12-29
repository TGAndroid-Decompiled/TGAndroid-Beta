package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class cf5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final og5 d;

    public cf5(og5 og5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = og5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        nh5 nh5Var;
        og5 og5Var = this.d;
        af5 af5Var = og5Var.k1;
        if (og5Var.V3 != 1.0f) {
            if (og5Var.L4 != null && og5Var.P4) {
                canvas.save();
                float measuredHeight = (og5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / og5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = og5Var.V3;
                int M = (int) ((nm.M(13.0f) * f) + ((1.0f - og5Var.V3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                og5Var.L4.getAvatarWavesDrawable().a(canvas, og5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, og5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                og5Var.L4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                og5Var.L4.getAvatarImageView().t(M, M, i, i);
                og5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                og5Var.L4.getAvatarImageView().setRoundRadius(og5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (og5Var.O4 != null && og5Var.N4 == null && og5Var.D4) {
                canvas.save();
                float measuredHeight2 = (og5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / og5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f2 = og5Var.V3;
                int M2 = (int) ((nm.M(13.0f) * f2) + ((1.0f - og5Var.V3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                og5Var.O4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                og5Var.O4.getAvatarImageView().t(M2, M2, i2, i2);
                og5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                og5Var.O4.getAvatarImageView().setRoundRadius(og5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        af5Var.setAlpha(og5Var.V3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (af5Var.m1) {
            for (int i3 = 0; i3 < af5Var.getChildCount(); i3++) {
                view = af5Var.getChildAt(i3);
                if (view instanceof g39) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (nh5Var = og5Var.N4) != null && nh5Var.w && !og5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            af5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-af5Var.getMeasuredWidth())) {
                i4 += af5Var.getMeasuredWidth() << 1;
            } else if (i4 > af5Var.getMeasuredWidth()) {
                i4 -= af5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            og5Var.N4.draw(canvas);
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

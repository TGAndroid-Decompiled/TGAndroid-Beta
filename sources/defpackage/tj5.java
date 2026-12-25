package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class tj5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final ul5 d;

    public tj5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = ul5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        um5 um5Var;
        ul5 ul5Var = this.d;
        rj5 rj5Var = ul5Var.k1;
        if (ul5Var.V3 != 1.0f) {
            if (ul5Var.L4 != null && ul5Var.P4) {
                canvas.save();
                float measuredHeight = (ul5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ul5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = ul5Var.V3;
                int M = (int) ((cn.M(13.0f) * f) + ((1.0f - ul5Var.V3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                ul5Var.L4.getAvatarWavesDrawable().a(canvas, ul5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, ul5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                ul5Var.L4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ul5Var.L4.getAvatarImageView().t(M, M, i, i);
                ul5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                ul5Var.L4.getAvatarImageView().setRoundRadius(ul5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (ul5Var.O4 != null && ul5Var.N4 == null && ul5Var.D4) {
                canvas.save();
                float measuredHeight2 = (ul5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ul5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f2 = ul5Var.V3;
                int M2 = (int) ((cn.M(13.0f) * f2) + ((1.0f - ul5Var.V3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                ul5Var.O4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ul5Var.O4.getAvatarImageView().t(M2, M2, i2, i2);
                ul5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                ul5Var.O4.getAvatarImageView().setRoundRadius(ul5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        rj5Var.setAlpha(ul5Var.V3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{cn.M(13.0f), cn.M(13.0f), cn.M(13.0f), cn.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (rj5Var.m1) {
            for (int i3 = 0; i3 < rj5Var.getChildCount(); i3++) {
                view = rj5Var.getChildAt(i3);
                if (view instanceof o99) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (um5Var = ul5Var.N4) != null && um5Var.w && !ul5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            rj5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-rj5Var.getMeasuredWidth())) {
                i4 += rj5Var.getMeasuredWidth() << 1;
            } else if (i4 > rj5Var.getMeasuredWidth()) {
                i4 -= rj5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            ul5Var.N4.draw(canvas);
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

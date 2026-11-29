package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class c95 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final db5 d;

    public c95(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = db5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        ec5 ec5Var;
        db5 db5Var = this.d;
        a95 a95Var = db5Var.l1;
        if (db5Var.W3 != 1.0f) {
            if (db5Var.M4 != null && db5Var.Q4) {
                canvas.save();
                float measuredHeight = (db5Var.M4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / db5Var.M4.getAvatarImageView().getMeasuredHeight());
                float f = db5Var.W3;
                int L = (int) ((hm.L(13.0f) * f) + ((1.0f - db5Var.W3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                db5Var.M4.getAvatarWavesDrawable().a(canvas, db5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, db5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, this);
                db5Var.M4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                db5Var.M4.getAvatarImageView().t(L, L, i, i);
                db5Var.M4.getAvatarImageView().getImageReceiver().h(canvas, null);
                db5Var.M4.getAvatarImageView().setRoundRadius(db5Var.M4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (db5Var.P4 != null && db5Var.O4 == null && db5Var.E4) {
                canvas.save();
                float measuredHeight2 = (db5Var.P4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / db5Var.P4.getAvatarImageView().getMeasuredHeight());
                float f2 = db5Var.W3;
                int L2 = (int) ((hm.L(13.0f) * f2) + ((1.0f - db5Var.W3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                db5Var.P4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                db5Var.P4.getAvatarImageView().t(L2, L2, i2, i2);
                db5Var.P4.getAvatarImageView().getImageReceiver().h(canvas, null);
                db5Var.P4.getAvatarImageView().setRoundRadius(db5Var.P4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        a95Var.setAlpha(db5Var.W3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{hm.L(13.0f), hm.L(13.0f), hm.L(13.0f), hm.L(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (a95Var.j1) {
            for (int i3 = 0; i3 < a95Var.getChildCount(); i3++) {
                view = a95Var.getChildAt(i3);
                if (view instanceof rv8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (ec5Var = db5Var.O4) != null && ec5Var.w && !db5Var.v4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            a95Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-a95Var.getMeasuredWidth())) {
                i4 += a95Var.getMeasuredWidth() << 1;
            } else if (i4 > a95Var.getMeasuredWidth()) {
                i4 -= a95Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            db5Var.O4.draw(canvas);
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

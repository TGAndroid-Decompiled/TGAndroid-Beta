package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class pz0 extends a {
    public final byte L1;
    public final Object M1;
    public final sy0 N1;

    public pz0(sy0 sy0Var, Context context, Object obj, byte b) {
        super(context, null);
        this.L1 = b;
        this.N1 = sy0Var;
        this.M1 = obj;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.L1) {
            case 1:
                qh2 qh2Var = (qh2) this.M1;
                super.dispatchDraw(canvas);
                if (getAdditionalSubtitleTextView().getVisibility() == 0) {
                    canvas.save();
                    canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - pm.M(1.0f));
                    qh2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
                    qh2Var.draw(canvas);
                    canvas.restore();
                    invalidate();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 0:
                sz0 sz0Var = (sz0) this.N1;
                if (sz0Var.E1 && sz0Var.F1) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.L1) {
            case 0:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((cqa) this.M1).invalidate();
                    return;
                }
                return;
            default:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((rd5) this.N1).b.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setTag(Object obj) {
        switch (this.L1) {
            case 0:
                super.setTag(obj);
                ((sz0) this.N1).R0();
                return;
            default:
                super.setTag(obj);
                return;
        }
    }
}

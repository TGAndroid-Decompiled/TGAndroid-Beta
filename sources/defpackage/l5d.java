package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class l5d extends z5d {
    public boolean c0;
    private final Path d0;
    public final m5d e0;

    public l5d(m5d m5dVar, Context context) {
        super(context, null);
        this.e0 = m5dVar;
        this.d0 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c0) {
            this.d0.rewind();
            float O = cn.O(24.0f);
            RectF rectF = cn.P;
            rectF.set(0.0f, cn.m, getWidth(), getHeight());
            this.d0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.d0);
        }
        super.dispatchDraw(canvas);
        if (this.c0) {
            canvas.restore();
        }
    }

    @Override
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        e j0 = ((sw6) this.e0).j0();
        if (!(j0 instanceof rw6)) {
            return false;
        }
        return ((rw6) j0).d0(motionEvent, false);
    }

    @Override
    public final boolean i(MotionEvent motionEvent) {
        e j0 = ((sw6) this.e0).j0();
        if (j0 instanceof rw6) {
            return ((rw6) j0).d0(motionEvent, true);
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void setTabletLayout(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        invalidate();
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        this.e0.g0();
    }

    @Override
    public final void u() {
        gq3 gq3Var;
        m5d m5dVar = this.e0;
        sw6 sw6Var = (sw6) m5dVar;
        if (sw6Var.M != null) {
            sw6Var.C0(sw6Var.c.getCurrentPosition(), true);
            sw6Var.D0(false, 0.0f);
        }
        sw6Var.k0();
        l5d l5dVar = sw6Var.c;
        if (l5dVar != null) {
            int currentPosition = l5dVar.getCurrentPosition();
            sw6Var.p0(true);
            if (currentPosition != 3) {
                sw6Var.i0(3);
            }
            Integer num = sw6Var.P;
            if (num != null && currentPosition == sw6Var.w && (gq3Var = sw6Var.Q) != null) {
                gq3Var.Y4(num.intValue());
                sw6Var.P = null;
            }
        }
        if (sw6Var.y) {
            sw6Var.y = false;
            cn.g3(new nw6(sw6Var, (byte) 7));
        }
        m5dVar.g0();
    }

    @Override
    public final void w(boolean z) {
        m5d m5dVar = this.e0;
        sw6 sw6Var = (sw6) m5dVar;
        boolean z2 = !z;
        if (sw6Var.M != null) {
            float positionAnimated = sw6Var.c.getPositionAnimated();
            sw6Var.D0(z2, positionAnimated);
            if (!z) {
                sw6Var.C0(Math.round(positionAnimated), true);
            }
        }
        sw6Var.q0();
        sw6Var.k0();
        sw6Var.b.invalidate();
        m5dVar.g0();
        m5dVar.checkSystemBarColors();
    }
}

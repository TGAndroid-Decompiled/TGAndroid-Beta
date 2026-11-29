package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class jlc extends xlc {
    public boolean W;
    private final Path a0;
    public final klc b0;

    public jlc(klc klcVar, Context context) {
        super(context, null);
        this.b0 = klcVar;
        this.a0 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float N = hm.N(24.0f);
            RectF rectF = hm.P;
            rectF.set(0.0f, hm.m, getWidth(), getHeight());
            this.a0.addRoundRect(rectF, N, N, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.a0);
        }
        super.dispatchDraw(canvas);
        if (this.W) {
            canvas.restore();
        }
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        e c0 = ((fl6) this.b0).c0();
        if (!(c0 instanceof el6)) {
            return false;
        }
        return ((el6) c0).W(motionEvent, false);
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
    public final boolean i(MotionEvent motionEvent) {
        e c0 = ((fl6) this.b0).c0();
        if (c0 instanceof el6) {
            return ((el6) c0).W(motionEvent, true);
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
        if (this.W == z) {
            return;
        }
        this.W = z;
        invalidate();
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        this.b0.Z();
    }

    @Override
    public final void v() {
        bl3 bl3Var;
        klc klcVar = this.b0;
        fl6 fl6Var = (fl6) klcVar;
        if (fl6Var.I != null) {
            fl6Var.u0(fl6Var.c.getCurrentPosition(), true);
            fl6Var.v0(false, 0.0f);
        }
        fl6Var.d0();
        jlc jlcVar = fl6Var.c;
        if (jlcVar != null) {
            int currentPosition = jlcVar.getCurrentPosition();
            fl6Var.i0(true);
            if (currentPosition != 3) {
                fl6Var.b0(3);
            }
            Integer num = fl6Var.L;
            if (num != null && currentPosition == 0 && (bl3Var = fl6Var.M) != null) {
                bl3Var.Q4(num.intValue());
                fl6Var.L = null;
            }
        }
        klcVar.Z();
    }

    @Override
    public final void x(boolean z) {
        klc klcVar = this.b0;
        fl6 fl6Var = (fl6) klcVar;
        boolean z2 = !z;
        if (fl6Var.I != null) {
            float positionAnimated = fl6Var.c.getPositionAnimated();
            fl6Var.v0(z2, positionAnimated);
            if (!z) {
                fl6Var.u0(Math.round(positionAnimated), true);
            }
        }
        fl6Var.j0();
        fl6Var.d0();
        fl6Var.b.invalidate();
        klcVar.Z();
        klcVar.checkSystemBarColors();
    }
}

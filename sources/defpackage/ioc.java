package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class ioc extends woc {
    public boolean W;
    private final Path a0;
    public final joc b0;

    public ioc(joc jocVar, Context context) {
        super(context, null);
        this.b0 = jocVar;
        this.a0 = new Path();
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        e c0 = ((gn6) this.b0).c0();
        if (!(c0 instanceof fn6)) {
            return false;
        }
        return ((fn6) c0).X(motionEvent, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = pl.O(24.0f);
            RectF rectF = pl.P;
            rectF.set(0.0f, pl.m, getWidth(), getHeight());
            this.a0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.a0);
        }
        super.dispatchDraw(canvas);
        if (this.W) {
            canvas.restore();
        }
    }

    @Override
    public final boolean g(MotionEvent motionEvent) {
        e c0 = ((gn6) this.b0).c0();
        if (c0 instanceof fn6) {
            return ((fn6) c0).X(motionEvent, true);
        }
        return false;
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
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void r(View view, View view2, int i, int i2) {
        this.b0.Z();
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
    public final void t() {
        sl3 sl3Var;
        joc jocVar = this.b0;
        gn6 gn6Var = (gn6) jocVar;
        if (gn6Var.J != null) {
            gn6Var.u0(gn6Var.c.getCurrentPosition(), true);
            gn6Var.v0(false, 0.0f);
        }
        gn6Var.d0();
        ioc iocVar = gn6Var.c;
        if (iocVar != null) {
            int currentPosition = iocVar.getCurrentPosition();
            gn6Var.i0(true);
            if (currentPosition != 3) {
                gn6Var.b0(3);
            }
            Integer num = gn6Var.M;
            if (num != null && currentPosition == gn6Var.w && (sl3Var = gn6Var.N) != null) {
                sl3Var.Q4(num.intValue());
                gn6Var.M = null;
            }
        }
        if (gn6Var.y) {
            gn6Var.y = false;
            pl.e3(new bn6(gn6Var, (byte) 6));
        }
        jocVar.Z();
    }

    @Override
    public final void v(boolean z) {
        joc jocVar = this.b0;
        gn6 gn6Var = (gn6) jocVar;
        boolean z2 = !z;
        if (gn6Var.J != null) {
            float positionAnimated = gn6Var.c.getPositionAnimated();
            gn6Var.v0(z2, positionAnimated);
            if (!z) {
                gn6Var.u0(Math.round(positionAnimated), true);
            }
        }
        gn6Var.j0();
        gn6Var.d0();
        gn6Var.b.invalidate();
        jocVar.Z();
        jocVar.checkSystemBarColors();
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class hoc extends voc {
    public boolean W;
    private final Path a0;
    public final ioc b0;

    public hoc(ioc iocVar, Context context) {
        super(context, null);
        this.b0 = iocVar;
        this.a0 = new Path();
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        e c0 = ((en6) this.b0).c0();
        if (!(c0 instanceof dn6)) {
            return false;
        }
        return ((dn6) c0).X(motionEvent, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = ol.O(24.0f);
            RectF rectF = ol.P;
            rectF.set(0.0f, ol.m, getWidth(), getHeight());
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
        e c0 = ((en6) this.b0).c0();
        if (c0 instanceof dn6) {
            return ((dn6) c0).X(motionEvent, true);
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
        rl3 rl3Var;
        ioc iocVar = this.b0;
        en6 en6Var = (en6) iocVar;
        if (en6Var.J != null) {
            en6Var.u0(en6Var.c.getCurrentPosition(), true);
            en6Var.v0(false, 0.0f);
        }
        en6Var.d0();
        hoc hocVar = en6Var.c;
        if (hocVar != null) {
            int currentPosition = hocVar.getCurrentPosition();
            en6Var.i0(true);
            if (currentPosition != 3) {
                en6Var.b0(3);
            }
            Integer num = en6Var.M;
            if (num != null && currentPosition == en6Var.w && (rl3Var = en6Var.N) != null) {
                rl3Var.Q4(num.intValue());
                en6Var.M = null;
            }
        }
        if (en6Var.y) {
            en6Var.y = false;
            ol.d3(new zm6(en6Var, (byte) 6));
        }
        iocVar.Z();
    }

    @Override
    public final void v(boolean z) {
        ioc iocVar = this.b0;
        en6 en6Var = (en6) iocVar;
        boolean z2 = !z;
        if (en6Var.J != null) {
            float positionAnimated = en6Var.c.getPositionAnimated();
            en6Var.v0(z2, positionAnimated);
            if (!z) {
                en6Var.u0(Math.round(positionAnimated), true);
            }
        }
        en6Var.j0();
        en6Var.d0();
        en6Var.b.invalidate();
        iocVar.Z();
        iocVar.checkSystemBarColors();
    }
}

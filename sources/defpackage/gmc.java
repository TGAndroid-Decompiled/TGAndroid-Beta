package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class gmc extends umc {
    public boolean W;
    private final Path a0;
    public final hmc b0;

    public gmc(hmc hmcVar, Context context) {
        super(context, null);
        this.b0 = hmcVar;
        this.a0 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = hl.O(24.0f);
            RectF rectF = hl.P;
            rectF.set(0.0f, hl.m, getWidth(), getHeight());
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
        e b0 = ((ol6) this.b0).b0();
        if (!(b0 instanceof nl6)) {
            return false;
        }
        return ((nl6) b0).V(motionEvent, false);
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
        e b0 = ((ol6) this.b0).b0();
        if (b0 instanceof nl6) {
            return ((nl6) b0).V(motionEvent, true);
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
        this.b0.Y();
    }

    @Override
    public final void v() {
        gk3 gk3Var;
        hmc hmcVar = this.b0;
        ol6 ol6Var = (ol6) hmcVar;
        if (ol6Var.J != null) {
            ol6Var.t0(ol6Var.c.getCurrentPosition(), true);
            ol6Var.u0(false, 0.0f);
        }
        ol6Var.c0();
        gmc gmcVar = ol6Var.c;
        if (gmcVar != null) {
            int currentPosition = gmcVar.getCurrentPosition();
            ol6Var.h0(true);
            if (currentPosition != 3) {
                ol6Var.a0(3);
            }
            Integer num = ol6Var.M;
            if (num != null && currentPosition == ol6Var.w && (gk3Var = ol6Var.N) != null) {
                gk3Var.P4(num.intValue());
                ol6Var.M = null;
            }
        }
        if (ol6Var.y) {
            ol6Var.y = false;
            hl.d3(new jl6(ol6Var, (byte) 6));
        }
        hmcVar.Y();
    }

    @Override
    public final void x(boolean z) {
        hmc hmcVar = this.b0;
        ol6 ol6Var = (ol6) hmcVar;
        boolean z2 = !z;
        if (ol6Var.J != null) {
            float positionAnimated = ol6Var.c.getPositionAnimated();
            ol6Var.u0(z2, positionAnimated);
            if (!z) {
                ol6Var.t0(Math.round(positionAnimated), true);
            }
        }
        ol6Var.i0();
        ol6Var.c0();
        ol6Var.b.invalidate();
        hmcVar.Y();
        hmcVar.checkSystemBarColors();
    }
}

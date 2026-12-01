package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class gnc extends unc {
    public boolean W;
    private final Path a0;
    public final hnc b0;

    public gnc(hnc hncVar, Context context) {
        super(context, null);
        this.b0 = hncVar;
        this.a0 = new Path();
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        e b0 = ((lm6) this.b0).b0();
        if (!(b0 instanceof km6)) {
            return false;
        }
        return ((km6) b0).W(motionEvent, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = gl.O(24.0f);
            RectF rectF = gl.P;
            rectF.set(0.0f, gl.m, getWidth(), getHeight());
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
        e b0 = ((lm6) this.b0).b0();
        if (b0 instanceof km6) {
            return ((km6) b0).W(motionEvent, true);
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
        this.b0.Y();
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
        yk3 yk3Var;
        hnc hncVar = this.b0;
        lm6 lm6Var = (lm6) hncVar;
        if (lm6Var.J != null) {
            lm6Var.t0(lm6Var.c.getCurrentPosition(), true);
            lm6Var.u0(false, 0.0f);
        }
        lm6Var.c0();
        gnc gncVar = lm6Var.c;
        if (gncVar != null) {
            int currentPosition = gncVar.getCurrentPosition();
            lm6Var.h0(true);
            if (currentPosition != 3) {
                lm6Var.a0(3);
            }
            Integer num = lm6Var.M;
            if (num != null && currentPosition == lm6Var.w && (yk3Var = lm6Var.N) != null) {
                yk3Var.P4(num.intValue());
                lm6Var.M = null;
            }
        }
        if (lm6Var.y) {
            lm6Var.y = false;
            gl.d3(new gm6(lm6Var, (byte) 6));
        }
        hncVar.Y();
    }

    @Override
    public final void v(boolean z) {
        hnc hncVar = this.b0;
        lm6 lm6Var = (lm6) hncVar;
        boolean z2 = !z;
        if (lm6Var.J != null) {
            float positionAnimated = lm6Var.c.getPositionAnimated();
            lm6Var.u0(z2, positionAnimated);
            if (!z) {
                lm6Var.t0(Math.round(positionAnimated), true);
            }
        }
        lm6Var.i0();
        lm6Var.c0();
        lm6Var.b.invalidate();
        hncVar.Y();
        hncVar.checkSystemBarColors();
    }
}

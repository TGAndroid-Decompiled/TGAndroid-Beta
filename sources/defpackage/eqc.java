package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class eqc extends tqc {
    public boolean W;
    private final Path a0;
    public final fqc b0;

    public eqc(fqc fqcVar, Context context) {
        super(context, null);
        this.b0 = fqcVar;
        this.a0 = new Path();
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        e c0 = ((wn6) this.b0).c0();
        if (!(c0 instanceof vn6)) {
            return false;
        }
        return ((vn6) c0).X(motionEvent, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = ul.O(24.0f);
            RectF rectF = ul.P;
            rectF.set(0.0f, ul.m, getWidth(), getHeight());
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
        e c0 = ((wn6) this.b0).c0();
        if (c0 instanceof vn6) {
            return ((vn6) c0).X(motionEvent, true);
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
    public final void s(View view, View view2, int i, int i2) {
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
        xl3 xl3Var;
        fqc fqcVar = this.b0;
        wn6 wn6Var = (wn6) fqcVar;
        if (wn6Var.J != null) {
            wn6Var.u0(wn6Var.c.getCurrentPosition(), true);
            wn6Var.v0(false, 0.0f);
        }
        wn6Var.d0();
        eqc eqcVar = wn6Var.c;
        if (eqcVar != null) {
            int currentPosition = eqcVar.getCurrentPosition();
            wn6Var.i0(true);
            if (currentPosition != 3) {
                wn6Var.b0(3);
            }
            Integer num = wn6Var.M;
            if (num != null && currentPosition == wn6Var.w && (xl3Var = wn6Var.N) != null) {
                xl3Var.Q4(num.intValue());
                wn6Var.M = null;
            }
        }
        if (wn6Var.y) {
            wn6Var.y = false;
            ul.e3(new rn6(wn6Var, (byte) 7));
        }
        fqcVar.Z();
    }

    @Override
    public final void w(boolean z) {
        fqc fqcVar = this.b0;
        wn6 wn6Var = (wn6) fqcVar;
        boolean z2 = !z;
        if (wn6Var.J != null) {
            float positionAnimated = wn6Var.c.getPositionAnimated();
            wn6Var.v0(z2, positionAnimated);
            if (!z) {
                wn6Var.u0(Math.round(positionAnimated), true);
            }
        }
        wn6Var.j0();
        wn6Var.d0();
        wn6Var.b.invalidate();
        fqcVar.Z();
        fqcVar.checkSystemBarColors();
    }
}

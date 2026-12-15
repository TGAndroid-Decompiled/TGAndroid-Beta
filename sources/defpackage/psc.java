package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class psc extends dtc {
    public boolean W;
    private final Path a0;
    public final qsc b0;

    public psc(qsc qscVar, Context context) {
        super(context, null);
        this.b0 = qscVar;
        this.a0 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = bm.O(24.0f);
            RectF rectF = bm.P;
            rectF.set(0.0f, bm.m, getWidth(), getHeight());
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
    public final boolean f(MotionEvent motionEvent) {
        e d0 = ((yp6) this.b0).d0();
        if (!(d0 instanceof xp6)) {
            return false;
        }
        return ((xp6) d0).X(motionEvent, false);
    }

    @Override
    public final boolean g(MotionEvent motionEvent) {
        e d0 = ((yp6) this.b0).d0();
        if (d0 instanceof xp6) {
            return ((xp6) d0).X(motionEvent, true);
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
        this.b0.a0();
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
        om3 om3Var;
        qsc qscVar = this.b0;
        yp6 yp6Var = (yp6) qscVar;
        if (yp6Var.J != null) {
            yp6Var.v0(yp6Var.c.getCurrentPosition(), true);
            yp6Var.w0(false, 0.0f);
        }
        yp6Var.e0();
        psc pscVar = yp6Var.c;
        if (pscVar != null) {
            int currentPosition = pscVar.getCurrentPosition();
            yp6Var.j0(true);
            if (currentPosition != 3) {
                yp6Var.c0(3);
            }
            Integer num = yp6Var.M;
            if (num != null && currentPosition == yp6Var.w && (om3Var = yp6Var.N) != null) {
                om3Var.R4(num.intValue());
                yp6Var.M = null;
            }
        }
        if (yp6Var.y) {
            yp6Var.y = false;
            bm.f3(new tp6(yp6Var, (byte) 7));
        }
        qscVar.a0();
    }

    @Override
    public final void w(boolean z) {
        qsc qscVar = this.b0;
        yp6 yp6Var = (yp6) qscVar;
        boolean z2 = !z;
        if (yp6Var.J != null) {
            float positionAnimated = yp6Var.c.getPositionAnimated();
            yp6Var.w0(z2, positionAnimated);
            if (!z) {
                yp6Var.v0(Math.round(positionAnimated), true);
            }
        }
        yp6Var.k0();
        yp6Var.e0();
        yp6Var.b.invalidate();
        qscVar.a0();
        qscVar.checkSystemBarColors();
    }
}

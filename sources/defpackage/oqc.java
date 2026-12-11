package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class oqc extends crc {
    public boolean W;
    private final Path a0;
    public final pqc b0;

    public oqc(pqc pqcVar, Context context) {
        super(context, null);
        this.b0 = pqcVar;
        this.a0 = new Path();
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        e d0 = ((bp6) this.b0).d0();
        if (!(d0 instanceof ap6)) {
            return false;
        }
        return ((ap6) d0).X(motionEvent, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = am.O(24.0f);
            RectF rectF = am.P;
            rectF.set(0.0f, am.m, getWidth(), getHeight());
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
        e d0 = ((bp6) this.b0).d0();
        if (d0 instanceof ap6) {
            return ((ap6) d0).X(motionEvent, true);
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
    public final void q(View view, View view2, int i, int i2) {
        this.b0.a0();
    }

    @Override
    public final void s() {
        am3 am3Var;
        pqc pqcVar = this.b0;
        bp6 bp6Var = (bp6) pqcVar;
        if (bp6Var.J != null) {
            bp6Var.v0(bp6Var.c.getCurrentPosition(), true);
            bp6Var.w0(false, 0.0f);
        }
        bp6Var.e0();
        oqc oqcVar = bp6Var.c;
        if (oqcVar != null) {
            int currentPosition = oqcVar.getCurrentPosition();
            bp6Var.j0(true);
            if (currentPosition != 3) {
                bp6Var.c0(3);
            }
            Integer num = bp6Var.M;
            if (num != null && currentPosition == bp6Var.w && (am3Var = bp6Var.N) != null) {
                am3Var.R4(num.intValue());
                bp6Var.M = null;
            }
        }
        if (bp6Var.y) {
            bp6Var.y = false;
            am.f3(new wo6(bp6Var, (byte) 7));
        }
        pqcVar.a0();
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
    public final void u(boolean z) {
        pqc pqcVar = this.b0;
        bp6 bp6Var = (bp6) pqcVar;
        boolean z2 = !z;
        if (bp6Var.J != null) {
            float positionAnimated = bp6Var.c.getPositionAnimated();
            bp6Var.w0(z2, positionAnimated);
            if (!z) {
                bp6Var.v0(Math.round(positionAnimated), true);
            }
        }
        bp6Var.k0();
        bp6Var.e0();
        bp6Var.b.invalidate();
        pqcVar.a0();
        pqcVar.checkSystemBarColors();
    }
}

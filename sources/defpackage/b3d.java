package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class b3d extends p3d {
    public boolean c0;
    private final Path d0;
    public final c3d e0;

    public b3d(c3d c3dVar, Context context) {
        super(context, null);
        this.e0 = c3dVar;
        this.d0 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c0) {
            this.d0.rewind();
            float O = cm.O(24.0f);
            RectF rectF = cm.P;
            rectF.set(0.0f, cm.m, getWidth(), getHeight());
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
    public final boolean i(MotionEvent motionEvent) {
        e j0 = ((iv6) this.e0).j0();
        if (!(j0 instanceof hv6)) {
            return false;
        }
        return ((hv6) j0).d0(motionEvent, false);
    }

    @Override
    public final boolean j(MotionEvent motionEvent) {
        e j0 = ((iv6) this.e0).j0();
        if (j0 instanceof hv6) {
            return ((hv6) j0).d0(motionEvent, true);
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
        bp3 bp3Var;
        c3d c3dVar = this.e0;
        iv6 iv6Var = (iv6) c3dVar;
        if (iv6Var.M != null) {
            iv6Var.C0(iv6Var.c.getCurrentPosition(), true);
            iv6Var.D0(false, 0.0f);
        }
        iv6Var.k0();
        b3d b3dVar = iv6Var.c;
        if (b3dVar != null) {
            int currentPosition = b3dVar.getCurrentPosition();
            iv6Var.p0(true);
            if (currentPosition != 3) {
                iv6Var.i0(3);
            }
            Integer num = iv6Var.P;
            if (num != null && currentPosition == iv6Var.w && (bp3Var = iv6Var.Q) != null) {
                bp3Var.Y4(num.intValue());
                iv6Var.P = null;
            }
        }
        if (iv6Var.y) {
            iv6Var.y = false;
            cm.f3(new dv6(iv6Var, (byte) 7));
        }
        c3dVar.g0();
    }

    @Override
    public final void w(boolean z) {
        c3d c3dVar = this.e0;
        iv6 iv6Var = (iv6) c3dVar;
        boolean z2 = !z;
        if (iv6Var.M != null) {
            float positionAnimated = iv6Var.c.getPositionAnimated();
            iv6Var.D0(z2, positionAnimated);
            if (!z) {
                iv6Var.C0(Math.round(positionAnimated), true);
            }
        }
        iv6Var.q0();
        iv6Var.k0();
        iv6Var.b.invalidate();
        c3dVar.g0();
        c3dVar.checkSystemBarColors();
    }
}

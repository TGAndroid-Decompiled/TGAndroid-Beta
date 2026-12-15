package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class hsc extends vsc {
    public boolean W;
    private final Path a0;
    public final isc b0;

    public hsc(isc iscVar, Context context) {
        super(context, null);
        this.b0 = iscVar;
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
        e d0 = ((wp6) this.b0).d0();
        if (!(d0 instanceof vp6)) {
            return false;
        }
        return ((vp6) d0).X(motionEvent, false);
    }

    @Override
    public final boolean g(MotionEvent motionEvent) {
        e d0 = ((wp6) this.b0).d0();
        if (d0 instanceof vp6) {
            return ((vp6) d0).X(motionEvent, true);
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
        nm3 nm3Var;
        isc iscVar = this.b0;
        wp6 wp6Var = (wp6) iscVar;
        if (wp6Var.J != null) {
            wp6Var.v0(wp6Var.c.getCurrentPosition(), true);
            wp6Var.w0(false, 0.0f);
        }
        wp6Var.e0();
        hsc hscVar = wp6Var.c;
        if (hscVar != null) {
            int currentPosition = hscVar.getCurrentPosition();
            wp6Var.j0(true);
            if (currentPosition != 3) {
                wp6Var.c0(3);
            }
            Integer num = wp6Var.M;
            if (num != null && currentPosition == wp6Var.w && (nm3Var = wp6Var.N) != null) {
                nm3Var.R4(num.intValue());
                wp6Var.M = null;
            }
        }
        if (wp6Var.y) {
            wp6Var.y = false;
            bm.f3(new rp6(wp6Var, (byte) 7));
        }
        iscVar.a0();
    }

    @Override
    public final void w(boolean z) {
        isc iscVar = this.b0;
        wp6 wp6Var = (wp6) iscVar;
        boolean z2 = !z;
        if (wp6Var.J != null) {
            float positionAnimated = wp6Var.c.getPositionAnimated();
            wp6Var.w0(z2, positionAnimated);
            if (!z) {
                wp6Var.v0(Math.round(positionAnimated), true);
            }
        }
        wp6Var.k0();
        wp6Var.e0();
        wp6Var.b.invalidate();
        iscVar.a0();
        iscVar.checkSystemBarColors();
    }
}

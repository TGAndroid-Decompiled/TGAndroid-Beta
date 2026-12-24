package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class awc extends owc {
    public boolean W;
    private final Path a0;
    public final bwc b0;

    public awc(bwc bwcVar, Context context) {
        super(context, null);
        this.b0 = bwcVar;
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
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override
    public final boolean i(MotionEvent motionEvent) {
        e c0 = ((qq6) this.b0).c0();
        if (!(c0 instanceof pq6)) {
            return false;
        }
        return ((pq6) c0).W(motionEvent, false);
    }

    @Override
    public final boolean j(MotionEvent motionEvent) {
        e c0 = ((qq6) this.b0).c0();
        if (c0 instanceof pq6) {
            return ((pq6) c0).W(motionEvent, true);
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
    public final void u() {
        om3 om3Var;
        bwc bwcVar = this.b0;
        qq6 qq6Var = (qq6) bwcVar;
        if (qq6Var.J != null) {
            qq6Var.v0(qq6Var.c.getCurrentPosition(), true);
            qq6Var.w0(false, 0.0f);
        }
        qq6Var.d0();
        awc awcVar = qq6Var.c;
        if (awcVar != null) {
            int currentPosition = awcVar.getCurrentPosition();
            qq6Var.i0(true);
            if (currentPosition != 3) {
                qq6Var.b0(3);
            }
            Integer num = qq6Var.M;
            if (num != null && currentPosition == qq6Var.w && (om3Var = qq6Var.N) != null) {
                om3Var.R4(num.intValue());
                qq6Var.M = null;
            }
        }
        if (qq6Var.y) {
            qq6Var.y = false;
            bm.g3(new lq6(qq6Var, (byte) 7));
        }
        bwcVar.Z();
    }

    @Override
    public final void w(boolean z) {
        bwc bwcVar = this.b0;
        qq6 qq6Var = (qq6) bwcVar;
        boolean z2 = !z;
        if (qq6Var.J != null) {
            float positionAnimated = qq6Var.c.getPositionAnimated();
            qq6Var.w0(z2, positionAnimated);
            if (!z) {
                qq6Var.v0(Math.round(positionAnimated), true);
            }
        }
        qq6Var.j0();
        qq6Var.d0();
        qq6Var.b.invalidate();
        bwcVar.Z();
        bwcVar.checkSystemBarColors();
    }
}

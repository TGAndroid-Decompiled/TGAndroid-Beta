package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class fff extends tff {
    public boolean c0;
    private final Path d0;
    public final gff e0;

    public fff(gff gffVar, Context context) {
        super(context, null);
        this.e0 = gffVar;
        this.d0 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c0) {
            this.d0.rewind();
            float O = nm.O(24.0f);
            RectF rectF = nm.P;
            rectF.set(0.0f, nm.m, getWidth(), getHeight());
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
    public final boolean f(MotionEvent motionEvent) {
        e k0 = ((dq6) this.e0).k0();
        if (!(k0 instanceof cq6)) {
            return false;
        }
        return ((cq6) k0).e0(motionEvent, false);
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
    public final boolean h(MotionEvent motionEvent) {
        e k0 = ((dq6) this.e0).k0();
        if (k0 instanceof cq6) {
            return ((cq6) k0).e0(motionEvent, true);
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
        this.e0.h0();
    }

    @Override
    public final void u() {
        zm3 zm3Var;
        gff gffVar = this.e0;
        dq6 dq6Var = (dq6) gffVar;
        if (dq6Var.M != null) {
            dq6Var.C0(dq6Var.c.getCurrentPosition(), true);
            dq6Var.D0(false, 0.0f);
        }
        dq6Var.l0();
        fff fffVar = dq6Var.c;
        if (fffVar != null) {
            int currentPosition = fffVar.getCurrentPosition();
            dq6Var.q0(true);
            if (currentPosition != 3) {
                dq6Var.j0(3);
            }
            Integer num = dq6Var.P;
            if (num != null && currentPosition == dq6Var.w && (zm3Var = dq6Var.Q) != null) {
                zm3Var.Y4(num.intValue());
                dq6Var.P = null;
            }
        }
        if (dq6Var.y) {
            dq6Var.y = false;
            nm.h3(new yp6(dq6Var, (byte) 7));
        }
        gffVar.h0();
    }

    @Override
    public final void w(boolean z) {
        gff gffVar = this.e0;
        dq6 dq6Var = (dq6) gffVar;
        boolean z2 = !z;
        if (dq6Var.M != null) {
            float positionAnimated = dq6Var.c.getPositionAnimated();
            dq6Var.D0(z2, positionAnimated);
            if (!z) {
                dq6Var.C0(Math.round(positionAnimated), true);
            }
        }
        dq6Var.r0();
        dq6Var.l0();
        dq6Var.b.invalidate();
        gffVar.h0();
        gffVar.checkSystemBarColors();
    }
}

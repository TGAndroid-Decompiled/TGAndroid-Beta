package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class cjf extends qjf {
    public boolean c0;
    private final Path d0;
    public final djf e0;

    public cjf(djf djfVar, Context context) {
        super(context, null);
        this.e0 = djfVar;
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
        e k0 = ((yq6) this.e0).k0();
        if (!(k0 instanceof xq6)) {
            return false;
        }
        return ((xq6) k0).e0(motionEvent, false);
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
        e k0 = ((yq6) this.e0).k0();
        if (k0 instanceof xq6) {
            return ((xq6) k0).e0(motionEvent, true);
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
        an3 an3Var;
        djf djfVar = this.e0;
        yq6 yq6Var = (yq6) djfVar;
        if (yq6Var.M != null) {
            yq6Var.C0(yq6Var.c.getCurrentPosition(), true);
            yq6Var.D0(false, 0.0f);
        }
        yq6Var.l0();
        cjf cjfVar = yq6Var.c;
        if (cjfVar != null) {
            int currentPosition = cjfVar.getCurrentPosition();
            yq6Var.q0(true);
            if (currentPosition != 3) {
                yq6Var.j0(3);
            }
            Integer num = yq6Var.P;
            if (num != null && currentPosition == yq6Var.w && (an3Var = yq6Var.Q) != null) {
                an3Var.Y4(num.intValue());
                yq6Var.P = null;
            }
        }
        if (yq6Var.y) {
            yq6Var.y = false;
            nm.h3(new tq6(yq6Var, (byte) 7));
        }
        djfVar.h0();
    }

    @Override
    public final void w(boolean z) {
        djf djfVar = this.e0;
        yq6 yq6Var = (yq6) djfVar;
        boolean z2 = !z;
        if (yq6Var.M != null) {
            float positionAnimated = yq6Var.c.getPositionAnimated();
            yq6Var.D0(z2, positionAnimated);
            if (!z) {
                yq6Var.C0(Math.round(positionAnimated), true);
            }
        }
        yq6Var.r0();
        yq6Var.l0();
        yq6Var.b.invalidate();
        djfVar.h0();
        djfVar.checkSystemBarColors();
    }
}

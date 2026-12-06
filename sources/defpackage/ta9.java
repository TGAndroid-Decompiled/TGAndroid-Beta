package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
public final class ta9 extends n64 {
    public boolean A0;
    public float B0;
    public fua s0;
    public rhb t0;
    public rhb u0;
    public qa9 v0;
    public qa9 w0;
    public wb9 x0;
    public zm y0;
    public zm z0;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        fua fuaVar = this.s0;
        int padding = getPadding();
        float e = this.z0.e(false, 1.0f);
        if (e == 1.0f) {
            this.u0 = null;
        }
        canvas.save();
        float f = this.B0;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        rhb rhbVar = this.u0;
        if (rhbVar != null) {
            rhbVar.e = (int) ((1.0f - e) * 255.0f);
            rhbVar.setBounds(padding, padding, ((int) fuaVar.a) - padding, ((int) fuaVar.b) - padding);
            this.u0.draw(canvas);
        }
        rhb rhbVar2 = this.t0;
        rhbVar2.e = (int) (e * 255.0f);
        rhbVar2.setBounds(padding, padding, ((int) fuaVar.a) - padding, ((int) fuaVar.b) - padding);
        this.t0.draw(canvas);
        Rect rect = ul.Q;
        float width = (this.t0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.t0.getBounds().centerX() - width), (int) (this.t0.getBounds().centerY() - width), (int) (this.t0.getBounds().centerX() + width), (int) (this.t0.getBounds().centerY() + width));
        float e2 = this.y0.e(false, 1.0f);
        this.v0.c(rect);
        this.w0.c(rect);
        qa9 qa9Var = this.v0;
        if (this.t0.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        qa9Var.d(i);
        if (e2 == 1.0f) {
            this.v0.a(canvas);
        } else {
            canvas.save();
            float f2 = 1.0f - e2;
            canvas.scale(f2, f2, rect.centerX(), rect.top);
            qa9 qa9Var2 = this.w0;
            qa9Var2.h = f2;
            qa9Var2.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e2, e2, rect.centerX(), rect.bottom);
            qa9 qa9Var3 = this.v0;
            qa9Var3.h = e2;
            qa9Var3.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public wb9 getCurrentReaction() {
        return this.x0;
    }

    @Override
    public float getMaxScale() {
        return 1.8f;
    }

    @Override
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.s0.b - ul.M(84.0f)) / 2.0f);
    }

    @Override
    public zc9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new zc9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override
    public final void k() {
        fua fuaVar = this.s0;
        setX(getPositionX() - (fuaVar.a / 2.0f));
        setY(getPositionY() - (fuaVar.b / 2.0f));
        m();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.v0.b(true);
        this.w0.b(true);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.v0.b(false);
        this.w0.b(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        fua fuaVar = this.s0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) fuaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) fuaVar.b, 1073741824));
    }

    public final void q(boolean z) {
        rhb rhbVar = this.t0;
        if (!z) {
            rhbVar.a();
        } else {
            this.u0 = rhbVar;
            rhb rhbVar2 = new rhb(this);
            this.t0 = rhbVar2;
            if (this.u0.a != 1) {
                rhbVar2.a();
            }
            this.t0.b(this.A0, false);
            this.t0.c(getScaleX());
            this.z0.e(true, 0.0f);
        }
        invalidate();
    }

    public final void r(boolean z) {
        boolean z2 = !this.A0;
        this.A0 = z2;
        if (!z) {
            this.t0.b(z2, z);
            return;
        }
        boolean[] zArr = {false};
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new zk(this, zArr, (byte) 26));
        ofFloat.addListener(new li8(this, zArr, (byte) 6));
        ofFloat.setInterpolator(n63.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(wb9 wb9Var, boolean z) {
        if (Objects.equals(this.x0, wb9Var)) {
            return;
        }
        if (!z) {
            this.x0 = wb9Var;
            this.v0.e(wb9Var);
            invalidate();
            return;
        }
        this.x0 = wb9Var;
        this.w0.e(wb9Var);
        qa9 qa9Var = this.v0;
        this.v0 = this.w0;
        this.w0 = qa9Var;
        this.y0.e(true, 0.0f);
        invalidate();
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            super.setScaleX(f);
            this.t0.c(f);
            invalidate();
        }
    }
}

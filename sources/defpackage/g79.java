package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
public final class g79 extends t44 {
    public boolean A0;
    public float B0;
    public jqa s0;
    public xdb t0;
    public xdb u0;
    public d79 v0;
    public d79 w0;
    public k89 x0;
    public mm y0;
    public mm z0;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        jqa jqaVar = this.s0;
        int padding = getPadding();
        float e = this.z0.e(false, 1.0f);
        if (e == 1.0f) {
            this.u0 = null;
        }
        canvas.save();
        float f = this.B0;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        xdb xdbVar = this.u0;
        if (xdbVar != null) {
            xdbVar.e = (int) ((1.0f - e) * 255.0f);
            xdbVar.setBounds(padding, padding, ((int) jqaVar.a) - padding, ((int) jqaVar.b) - padding);
            this.u0.draw(canvas);
        }
        xdb xdbVar2 = this.t0;
        xdbVar2.e = (int) (e * 255.0f);
        xdbVar2.setBounds(padding, padding, ((int) jqaVar.a) - padding, ((int) jqaVar.b) - padding);
        this.t0.draw(canvas);
        Rect rect = hl.Q;
        float width = (this.t0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.t0.getBounds().centerX() - width), (int) (this.t0.getBounds().centerY() - width), (int) (this.t0.getBounds().centerX() + width), (int) (this.t0.getBounds().centerY() + width));
        float e2 = this.y0.e(false, 1.0f);
        this.v0.c(rect);
        this.w0.c(rect);
        d79 d79Var = this.v0;
        if (this.t0.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        d79Var.d(i);
        if (e2 == 1.0f) {
            this.v0.a(canvas);
        } else {
            canvas.save();
            float f2 = 1.0f - e2;
            canvas.scale(f2, f2, rect.centerX(), rect.top);
            d79 d79Var2 = this.w0;
            d79Var2.h = f2;
            d79Var2.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e2, e2, rect.centerX(), rect.bottom);
            d79 d79Var3 = this.v0;
            d79Var3.h = e2;
            d79Var3.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public k89 getCurrentReaction() {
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
        return (int) ((this.s0.b - hl.M(84.0f)) / 2.0f);
    }

    @Override
    public o99 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new o99((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override
    public final void k() {
        jqa jqaVar = this.s0;
        setX(getPositionX() - (jqaVar.a / 2.0f));
        setY(getPositionY() - (jqaVar.b / 2.0f));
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
        jqa jqaVar = this.s0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) jqaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) jqaVar.b, 1073741824));
    }

    public final void q(boolean z) {
        xdb xdbVar = this.t0;
        if (!z) {
            xdbVar.a();
        } else {
            this.u0 = xdbVar;
            xdb xdbVar2 = new xdb(this);
            this.t0 = xdbVar2;
            if (this.u0.a != 1) {
                xdbVar2.a();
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
        ofFloat.addUpdateListener(new lk(this, zArr, (byte) 23));
        ofFloat.addListener(new fh8(this, zArr, (byte) 5));
        ofFloat.setInterpolator(v43.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(k89 k89Var, boolean z) {
        if (Objects.equals(this.x0, k89Var)) {
            return;
        }
        if (!z) {
            this.x0 = k89Var;
            this.v0.e(k89Var);
            invalidate();
            return;
        }
        this.x0 = k89Var;
        this.w0.e(k89Var);
        d79 d79Var = this.v0;
        this.v0 = this.w0;
        this.w0 = d79Var;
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

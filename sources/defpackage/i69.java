package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
public final class i69 extends m54 {
    public boolean A0;
    public float B0;
    public kpa s0;
    public zcb t0;
    public zcb u0;
    public f69 v0;
    public f69 w0;
    public l79 x0;
    public mn y0;
    public mn z0;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        kpa kpaVar = this.s0;
        int padding = getPadding();
        float e = this.z0.e(false, 1.0f);
        if (e == 1.0f) {
            this.u0 = null;
        }
        canvas.save();
        float f = this.B0;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        zcb zcbVar = this.u0;
        if (zcbVar != null) {
            zcbVar.e = (int) ((1.0f - e) * 255.0f);
            zcbVar.setBounds(padding, padding, ((int) kpaVar.a) - padding, ((int) kpaVar.b) - padding);
            this.u0.draw(canvas);
        }
        zcb zcbVar2 = this.t0;
        zcbVar2.e = (int) (e * 255.0f);
        zcbVar2.setBounds(padding, padding, ((int) kpaVar.a) - padding, ((int) kpaVar.b) - padding);
        this.t0.draw(canvas);
        Rect rect = hm.Q;
        float width = (this.t0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.t0.getBounds().centerX() - width), (int) (this.t0.getBounds().centerY() - width), (int) (this.t0.getBounds().centerX() + width), (int) (this.t0.getBounds().centerY() + width));
        float e2 = this.y0.e(false, 1.0f);
        this.v0.c(rect);
        this.w0.c(rect);
        f69 f69Var = this.v0;
        if (this.t0.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        f69Var.d(i);
        if (e2 == 1.0f) {
            this.v0.a(canvas);
        } else {
            canvas.save();
            float f2 = 1.0f - e2;
            canvas.scale(f2, f2, rect.centerX(), rect.top);
            f69 f69Var2 = this.w0;
            f69Var2.h = f2;
            f69Var2.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e2, e2, rect.centerX(), rect.bottom);
            f69 f69Var3 = this.v0;
            f69Var3.h = e2;
            f69Var3.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public l79 getCurrentReaction() {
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
        return (int) ((this.s0.b - hm.L(84.0f)) / 2.0f);
    }

    @Override
    public p89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new p89((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override
    public final void k() {
        kpa kpaVar = this.s0;
        setX(getPositionX() - (kpaVar.a / 2.0f));
        setY(getPositionY() - (kpaVar.b / 2.0f));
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
        kpa kpaVar = this.s0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) kpaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) kpaVar.b, 1073741824));
    }

    public final void q(boolean z) {
        zcb zcbVar = this.t0;
        if (!z) {
            zcbVar.a();
        } else {
            this.u0 = zcbVar;
            zcb zcbVar2 = new zcb(this);
            this.t0 = zcbVar2;
            if (this.u0.a != 1) {
                zcbVar2.a();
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
        ofFloat.addUpdateListener(new ll(this, zArr, (byte) 23));
        ofFloat.addListener(new gg8(this, zArr, (byte) 5));
        ofFloat.setInterpolator(r53.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(l79 l79Var, boolean z) {
        if (Objects.equals(this.x0, l79Var)) {
            return;
        }
        if (!z) {
            this.x0 = l79Var;
            this.v0.e(l79Var);
            invalidate();
            return;
        }
        this.x0 = l79Var;
        this.w0.e(l79Var);
        f69 f69Var = this.v0;
        this.v0 = this.w0;
        this.w0 = f69Var;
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

package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
public final class te9 extends e74 {
    public boolean A0;
    public float B0;
    public jya s0;
    public emb t0;
    public emb u0;
    public qe9 v0;
    public qe9 w0;
    public vf9 x0;
    public gn y0;
    public gn z0;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        jya jyaVar = this.s0;
        int padding = getPadding();
        float f = this.z0.f(false, 1.0f);
        if (f == 1.0f) {
            this.u0 = null;
        }
        canvas.save();
        float f2 = this.B0;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        emb embVar = this.u0;
        if (embVar != null) {
            embVar.e = (int) ((1.0f - f) * 255.0f);
            embVar.setBounds(padding, padding, ((int) jyaVar.a) - padding, ((int) jyaVar.b) - padding);
            this.u0.draw(canvas);
        }
        emb embVar2 = this.t0;
        embVar2.e = (int) (f * 255.0f);
        embVar2.setBounds(padding, padding, ((int) jyaVar.a) - padding, ((int) jyaVar.b) - padding);
        this.t0.draw(canvas);
        Rect rect = bm.Q;
        float width = (this.t0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.t0.getBounds().centerX() - width), (int) (this.t0.getBounds().centerY() - width), (int) (this.t0.getBounds().centerX() + width), (int) (this.t0.getBounds().centerY() + width));
        float f3 = this.y0.f(false, 1.0f);
        this.v0.c(rect);
        this.w0.c(rect);
        qe9 qe9Var = this.v0;
        if (this.t0.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        qe9Var.d(i);
        if (f3 == 1.0f) {
            this.v0.a(canvas);
        } else {
            canvas.save();
            float f4 = 1.0f - f3;
            canvas.scale(f4, f4, rect.centerX(), rect.top);
            qe9 qe9Var2 = this.w0;
            qe9Var2.h = f4;
            qe9Var2.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f3, f3, rect.centerX(), rect.bottom);
            qe9 qe9Var3 = this.v0;
            qe9Var3.h = f3;
            qe9Var3.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public vf9 getCurrentReaction() {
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
        return (int) ((this.s0.b - bm.M(84.0f)) / 2.0f);
    }

    @Override
    public yg9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new yg9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override
    public final void k() {
        jya jyaVar = this.s0;
        setX(getPositionX() - (jyaVar.a / 2.0f));
        setY(getPositionY() - (jyaVar.b / 2.0f));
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
        jya jyaVar = this.s0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) jyaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) jyaVar.b, 1073741824));
    }

    public final void q(boolean z) {
        emb embVar = this.t0;
        if (!z) {
            embVar.a();
        } else {
            this.u0 = embVar;
            emb embVar2 = new emb(this);
            this.t0 = embVar2;
            if (this.u0.a != 1) {
                embVar2.a();
            }
            this.t0.b(this.A0, false);
            this.t0.c(getScaleX());
            this.z0.f(true, 0.0f);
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
        ofFloat.addUpdateListener(new fl(this, zArr, (byte) 26));
        ofFloat.addListener(new sa8(this, zArr, (byte) 7));
        ofFloat.setInterpolator(a73.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(vf9 vf9Var, boolean z) {
        if (Objects.equals(this.x0, vf9Var)) {
            return;
        }
        if (!z) {
            this.x0 = vf9Var;
            this.v0.e(vf9Var);
            invalidate();
            return;
        }
        this.x0 = vf9Var;
        this.w0.e(vf9Var);
        qe9 qe9Var = this.v0;
        this.v0 = this.w0;
        this.w0 = qe9Var;
        this.y0.f(true, 0.0f);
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

package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
public final class o89 extends p54 {
    public p99 A0;
    public un B0;
    public un C0;
    public boolean D0;
    public float E0;
    public xpa v0;
    public vcb w0;
    public vcb x0;
    public l89 y0;
    public l89 z0;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        xpa xpaVar = this.v0;
        int padding = getPadding();
        float f = this.C0.f(false, 1.0f);
        if (f == 1.0f) {
            this.x0 = null;
        }
        canvas.save();
        float f2 = this.E0;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        vcb vcbVar = this.x0;
        if (vcbVar != null) {
            vcbVar.e = (int) ((1.0f - f) * 255.0f);
            vcbVar.setBounds(padding, padding, ((int) xpaVar.a) - padding, ((int) xpaVar.b) - padding);
            this.x0.draw(canvas);
        }
        vcb vcbVar2 = this.w0;
        vcbVar2.e = (int) (f * 255.0f);
        vcbVar2.setBounds(padding, padding, ((int) xpaVar.a) - padding, ((int) xpaVar.b) - padding);
        this.w0.draw(canvas);
        Rect rect = pm.Q;
        float width = (this.w0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.w0.getBounds().centerX() - width), (int) (this.w0.getBounds().centerY() - width), (int) (this.w0.getBounds().centerX() + width), (int) (this.w0.getBounds().centerY() + width));
        float f3 = this.B0.f(false, 1.0f);
        this.y0.c(rect);
        this.z0.c(rect);
        l89 l89Var = this.y0;
        if (this.w0.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        l89Var.d(i);
        if (f3 == 1.0f) {
            this.y0.a(canvas);
        } else {
            canvas.save();
            float f4 = 1.0f - f3;
            canvas.scale(f4, f4, rect.centerX(), rect.top);
            l89 l89Var2 = this.z0;
            l89Var2.h = f4;
            l89Var2.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f3, f3, rect.centerX(), rect.bottom);
            l89 l89Var3 = this.y0;
            l89Var3.h = f3;
            l89Var3.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public p99 getCurrentReaction() {
        return this.A0;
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
        return (int) ((this.v0.b - pm.M(84.0f)) / 2.0f);
    }

    @Override
    public pa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new pa9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override
    public final void k() {
        xpa xpaVar = this.v0;
        setX(getPositionX() - (xpaVar.a / 2.0f));
        setY(getPositionY() - (xpaVar.b / 2.0f));
        m();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y0.b(true);
        this.z0.b(true);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y0.b(false);
        this.z0.b(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xpa xpaVar = this.v0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) xpaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) xpaVar.b, 1073741824));
    }

    public final void q(boolean z) {
        vcb vcbVar = this.w0;
        if (!z) {
            vcbVar.a();
        } else {
            this.x0 = vcbVar;
            vcb vcbVar2 = new vcb(this);
            this.w0 = vcbVar2;
            if (this.x0.a != 1) {
                vcbVar2.a();
            }
            this.w0.b(this.D0, false);
            this.w0.c(getScaleX());
            this.C0.f(true, 0.0f);
        }
        invalidate();
    }

    public final void r(boolean z) {
        boolean z2 = !this.D0;
        this.D0 = z2;
        if (!z) {
            this.w0.b(z2, z);
            return;
        }
        boolean[] zArr = {false};
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new tl(this, zArr, (byte) 26));
        ofFloat.addListener(new j68(this, zArr, (byte) 7));
        ofFloat.setInterpolator(t43.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(p99 p99Var, boolean z) {
        if (Objects.equals(this.A0, p99Var)) {
            return;
        }
        if (!z) {
            this.A0 = p99Var;
            this.y0.e(p99Var);
            invalidate();
            return;
        }
        this.A0 = p99Var;
        this.z0.e(p99Var);
        l89 l89Var = this.y0;
        this.y0 = this.z0;
        this.z0 = l89Var;
        this.B0.f(true, 0.0f);
        invalidate();
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            super.setScaleX(f);
            this.w0.c(f);
            invalidate();
        }
    }
}

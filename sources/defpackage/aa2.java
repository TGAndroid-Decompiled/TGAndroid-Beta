package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
public abstract class aa2 extends pm1 {
    public o8 B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public final RectF G0;

    public aa2(ule uleVar, Context context, boolean z) {
        super(uleVar, context, z);
        this.G0 = new RectF();
    }

    @Override
    public void E(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        l0();
        canvas.save();
        canvas.translate(this.C0, this.D0);
        this.B0.b(canvas);
        if (getDelegate() == null || getDelegate().j()) {
            this.B0.e(canvas);
        }
        canvas.restore();
    }

    @Override
    public final void F(Canvas canvas, Paint paint, boolean z) {
        Paint paint2;
        if (this.B0 == null) {
            return;
        }
        l0();
        o8 o8Var = this.B0;
        RectF rectF = this.G0;
        o8Var.d(rectF);
        rectF.offset(this.C0, this.D0);
        Paint paint3 = this.r0;
        int alpha = paint3.getAlpha();
        if (this.q0 > 0.0f && z) {
            paint3.setAlpha((int) (getAlpha() * alpha));
        }
        o8 o8Var2 = this.B0;
        if (this.q0 > 0.0f) {
            paint2 = paint3;
        } else {
            paint2 = null;
        }
        o8Var2.k(canvas, rectF, paint, paint2);
        paint3.setAlpha(alpha);
    }

    @Override
    public final void I(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        l0();
        canvas.save();
        canvas.translate(this.C0, this.D0);
        this.B0.e(canvas);
        canvas.restore();
    }

    @Override
    public int Z() {
        o8 o8Var = this.B0;
        if (o8Var == null) {
            return -1;
        }
        float f = o8Var.f(getTextBottom());
        return this.B0.j() + ((int) (this.B0.getHeight() + f));
    }

    @Override
    public boolean a0(MotionEvent motionEvent, boolean z) {
        o8 o8Var;
        if (!z && (o8Var = this.B0) != null) {
            if (o8Var.g((this.M / 2.0f) + this.C0, this.D0 + getPaddingTop(), motionEvent)) {
                if (motionEvent.getAction() == 0) {
                    this.E0 = motionEvent.getX();
                    this.F0 = motionEvent.getY();
                    t();
                    return true;
                } else if (motionEvent.getAction() == 2) {
                    float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                    if (Math.abs(motionEvent.getX() - this.E0) > scaledTouchSlop || Math.abs(motionEvent.getY() - this.F0) > scaledTouchSlop) {
                        m();
                        return true;
                    }
                    return true;
                } else {
                    m();
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        dc7 messageObject;
        if (i == ex7.P3) {
            invalidate();
        } else if (i != ex7.Z2 && i != ex7.L3 && i != ex7.a3) {
            if (i == ex7.A0) {
                if (Objects.equals(objArr[0], t9f.h(getCurrentAccount()).f0) && (messageObject = getMessageObject()) != null) {
                    e0(messageObject, true);
                    return;
                }
                return;
            }
            super.didReceivedNotification(i, i2, objArr);
        } else {
            dc7 messageObject2 = getMessageObject();
            if (messageObject2 != null) {
                e0(messageObject2, true);
            }
        }
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getBoundsLeft() {
        dc7 dc7Var;
        if (this.B0 == null) {
            return super.getBoundsLeft();
        }
        l0();
        o8 o8Var = this.B0;
        RectF rectF = this.G0;
        o8Var.d(rectF);
        int i = (int) (this.C0 + rectF.left);
        int i2 = this.M / 2;
        if (this.x.b != null && ((dc7Var = this.g0) == null || !dc7Var.k2)) {
            i = Math.min(getPillLeft(), i);
        }
        return i2 + i;
    }

    @Override
    public int getBoundsRight() {
        dc7 dc7Var;
        if (this.B0 == null) {
            return super.getBoundsRight();
        }
        l0();
        o8 o8Var = this.B0;
        RectF rectF = this.G0;
        o8Var.d(rectF);
        int ceil = (int) Math.ceil(this.C0 + rectF.right);
        int i = this.M / 2;
        if (this.x.b != null && ((dc7Var = this.g0) == null || !dc7Var.k2)) {
            ceil = Math.max(getPillRight(), ceil);
        }
        return i + ceil;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public ub7 getCurrentPosition() {
        return null;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public abstract o8 k0(dc7 dc7Var, boolean z);

    public void l0() {
        if (this.B0 != null) {
            this.C0 = (getWidth() - this.B0.getWidth()) / 2.0f;
            this.D0 = this.B0.f(getTextBottom());
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int currentAccount = getCurrentAccount();
        ex7.f(currentAccount).b(this, ex7.Z2);
        ex7.f(currentAccount).b(this, ex7.a3);
        ex7.f(currentAccount).b(this, ex7.L3);
        ex7.f(currentAccount).b(this, ex7.A0);
        ex7.e().b(this, ex7.P3);
        o8 o8Var = this.B0;
        if (o8Var != null) {
            o8Var.h();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int currentAccount = getCurrentAccount();
        ex7.f(currentAccount).n(this, ex7.Z2);
        ex7.f(currentAccount).n(this, ex7.a3);
        ex7.f(currentAccount).n(this, ex7.L3);
        ex7.f(currentAccount).n(this, ex7.A0);
        ex7.e().n(this, ex7.P3);
        o8 o8Var = this.B0;
        if (o8Var != null) {
            o8Var.c();
        }
    }

    public final void setCard(o8 o8Var) {
        o8 o8Var2 = this.B0;
        if (o8Var2 != o8Var) {
            if (o8Var2 != null && this.s0) {
                o8Var2.c();
            }
            this.B0 = o8Var;
            if (o8Var != null && this.s0) {
                o8Var.h();
            }
        }
    }

    @Override
    public void u(dc7 dc7Var, boolean z, boolean z2) {
        o8 o8Var;
        if (z) {
            o8Var = k0(dc7Var, z2);
        } else {
            o8Var = null;
        }
        setCard(o8Var);
    }

    @Override
    public final boolean x() {
        o8 o8Var = this.B0;
        if (o8Var != null && o8Var.i()) {
            return true;
        }
        return false;
    }
}

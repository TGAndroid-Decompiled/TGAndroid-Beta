package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
public abstract class ea2 extends im1 {
    public float A0;
    public float B0;
    public float C0;
    public final RectF D0;
    public q8 y0;
    public float z0;

    public ea2(k0c k0cVar, Context context, boolean z) {
        super(k0cVar, context, z);
        this.D0 = new RectF();
    }

    @Override
    public void H(Canvas canvas) {
        if (this.y0 == null) {
            return;
        }
        k0();
        canvas.save();
        canvas.translate(this.z0, this.A0);
        this.y0.b(canvas);
        if (getDelegate() == null || getDelegate().i()) {
            this.y0.e(canvas);
        }
        canvas.restore();
    }

    @Override
    public final void I(Canvas canvas, Paint paint, boolean z) {
        Paint paint2;
        if (this.y0 == null) {
            return;
        }
        k0();
        q8 q8Var = this.y0;
        RectF rectF = this.D0;
        q8Var.d(rectF);
        rectF.offset(this.z0, this.A0);
        Paint paint3 = this.o0;
        int alpha = paint3.getAlpha();
        if (this.n0 > 0.0f && z) {
            paint3.setAlpha((int) (getAlpha() * alpha));
        }
        q8 q8Var2 = this.y0;
        if (this.n0 > 0.0f) {
            paint2 = paint3;
        } else {
            paint2 = null;
        }
        q8Var2.k(canvas, rectF, paint, paint2);
        paint3.setAlpha(alpha);
    }

    @Override
    public final void J(Canvas canvas) {
        if (this.y0 == null) {
            return;
        }
        k0();
        canvas.save();
        canvas.translate(this.z0, this.A0);
        this.y0.e(canvas);
        canvas.restore();
    }

    @Override
    public int Y() {
        q8 q8Var = this.y0;
        if (q8Var == null) {
            return -1;
        }
        float f = q8Var.f(getTextBottom());
        return this.y0.j() + ((int) (this.y0.getHeight() + f));
    }

    @Override
    public boolean Z(MotionEvent motionEvent, boolean z) {
        q8 q8Var;
        if (!z && (q8Var = this.y0) != null) {
            if (q8Var.g((this.J / 2.0f) + this.z0, this.A0 + getPaddingTop(), motionEvent)) {
                if (motionEvent.getAction() == 0) {
                    this.B0 = motionEvent.getX();
                    this.C0 = motionEvent.getY();
                    t();
                    return true;
                } else if (motionEvent.getAction() == 2) {
                    float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                    if (Math.abs(motionEvent.getX() - this.B0) > scaledTouchSlop || Math.abs(motionEvent.getY() - this.C0) > scaledTouchSlop) {
                        n();
                        return true;
                    }
                    return true;
                } else {
                    n();
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        fc7 messageObject;
        if (i == xw7.P3) {
            invalidate();
        } else if (i != xw7.Z2 && i != xw7.L3 && i != xw7.a3) {
            if (i == xw7.A0) {
                if (Objects.equals(objArr[0], znc.h(getCurrentAccount()).c0) && (messageObject = getMessageObject()) != null) {
                    d0(messageObject, true);
                    return;
                }
                return;
            }
            super.didReceivedNotification(i, i2, objArr);
        } else {
            fc7 messageObject2 = getMessageObject();
            if (messageObject2 != null) {
                d0(messageObject2, true);
            }
        }
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getBoundsLeft() {
        fc7 fc7Var;
        if (this.y0 == null) {
            return super.getBoundsLeft();
        }
        k0();
        q8 q8Var = this.y0;
        RectF rectF = this.D0;
        q8Var.d(rectF);
        int i = (int) (this.z0 + rectF.left);
        int i2 = this.J / 2;
        if (this.x.b != null && ((fc7Var = this.d0) == null || !fc7Var.k2)) {
            i = Math.min(getPillLeft(), i);
        }
        return i2 + i;
    }

    @Override
    public int getBoundsRight() {
        fc7 fc7Var;
        if (this.y0 == null) {
            return super.getBoundsRight();
        }
        k0();
        q8 q8Var = this.y0;
        RectF rectF = this.D0;
        q8Var.d(rectF);
        int ceil = (int) Math.ceil(this.z0 + rectF.right);
        int i = this.J / 2;
        if (this.x.b != null && ((fc7Var = this.d0) == null || !fc7Var.k2)) {
            ceil = Math.max(getPillRight(), ceil);
        }
        return i + ceil;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public xb7 getCurrentPosition() {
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

    public abstract q8 j0(fc7 fc7Var, boolean z);

    public void k0() {
        if (this.y0 != null) {
            this.z0 = (getWidth() - this.y0.getWidth()) / 2.0f;
            this.A0 = this.y0.f(getTextBottom());
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int currentAccount = getCurrentAccount();
        xw7.f(currentAccount).b(this, xw7.Z2);
        xw7.f(currentAccount).b(this, xw7.a3);
        xw7.f(currentAccount).b(this, xw7.L3);
        xw7.f(currentAccount).b(this, xw7.A0);
        xw7.e().b(this, xw7.P3);
        q8 q8Var = this.y0;
        if (q8Var != null) {
            q8Var.h();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int currentAccount = getCurrentAccount();
        xw7.f(currentAccount).n(this, xw7.Z2);
        xw7.f(currentAccount).n(this, xw7.a3);
        xw7.f(currentAccount).n(this, xw7.L3);
        xw7.f(currentAccount).n(this, xw7.A0);
        xw7.e().n(this, xw7.P3);
        q8 q8Var = this.y0;
        if (q8Var != null) {
            q8Var.c();
        }
    }

    public final void setCard(q8 q8Var) {
        q8 q8Var2 = this.y0;
        if (q8Var2 != q8Var) {
            if (q8Var2 != null && this.p0) {
                q8Var2.c();
            }
            this.y0 = q8Var;
            if (q8Var != null && this.p0) {
                q8Var.h();
            }
        }
    }

    @Override
    public void u(fc7 fc7Var, boolean z, boolean z2) {
        q8 q8Var;
        if (z) {
            q8Var = j0(fc7Var, z2);
        } else {
            q8Var = null;
        }
        setCard(q8Var);
    }

    @Override
    public final boolean z() {
        q8 q8Var = this.y0;
        if (q8Var != null && q8Var.i()) {
            return true;
        }
        return false;
    }
}

package defpackage;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Wallet.c;
public final class kg2 extends t82 {
    public dyf H0;
    public int I0;
    public float J0;

    @Override
    public final void C(Canvas canvas) {
        if (k0()) {
            j0();
            dyf dyfVar = this.H0;
            dyfVar.p = (this.M / 2.0f) + this.C0;
            dyfVar.q = this.D0 + getPaddingTop();
        }
        super.C(canvas);
    }

    @Override
    public final CharSequence M(z77 z77Var) {
        if (!k0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((xbc) z77Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return rf6.V(null, null, 2131742297, pn.cloneSpans(z77Var.v), s);
    }

    @Override
    public final int X() {
        return -1;
    }

    @Override
    public final boolean Y(MotionEvent motionEvent, boolean z) {
        if (!super.Y(motionEvent, z)) {
            return false;
        }
        if (this.H0.x != -1) {
            n();
            return true;
        }
        return true;
    }

    @Override
    public final void c0(z77 z77Var, boolean z) {
        boolean z2;
        if (z77Var == null) {
            return;
        }
        z77 messageObject = getMessageObject();
        if (messageObject != z77Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        fac facVar = z77Var.k;
        boolean z3 = false;
        if (facVar != null && (facVar.action instanceof xbc) && this.I0 != facVar.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != z77Var && messageObject.m1 == z77Var.m1 && k0()) {
            z77Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.c0(z77Var, z3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.i4) {
            if (k0()) {
                this.v0 = null;
                this.y = 0;
                requestLayout();
                invalidate();
                return;
            }
            return;
        }
        super.didReceivedNotification(i, i2, objArr);
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getCardExtraHeight() {
        if (k0()) {
            return pm.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public r77 getCurrentPosition() {
        return null;
    }

    @Override
    public na2 getItemType() {
        return na2.L;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public float getWalletSlidingOffset() {
        return this.J0;
    }

    @Override
    public final defpackage.q8 i0(defpackage.z77 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg2.i0(z77, boolean):q8");
    }

    public final boolean k0() {
        q8 q8Var = this.B0;
        if (q8Var != null && q8Var == this.H0) {
            return true;
        }
        return false;
    }

    public final boolean l0(float f, float f2, zn1 zn1Var) {
        z77 messageObject = getMessageObject();
        if (k0() && !messageObject.c4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + pm.M(140.0f) <= f2) {
                dyf dyfVar = this.H0;
                a79 a79Var = dyfVar.l;
                if (dyfVar.i0 && dyfVar.j0 == null) {
                    dyfVar.i0 = false;
                    dyfVar.k0 = zn1Var;
                    dyfVar.K.f(true, 0.0f);
                    dyfVar.M = false;
                    dyfVar.N = 0L;
                    dyfVar.l();
                    dyfVar.p();
                    dyfVar.t = 18.0f;
                    dyfVar.u.f();
                    a79Var.P(true, 0.0f);
                    a79Var.start();
                    dyfVar.H = true;
                    float f4 = dyfVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dyfVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    dyfVar.j0.setInterpolator(t43.h);
                    dyfVar.j0.addUpdateListener(new gn1(dyfVar, f4, (byte) 9));
                    dyfVar.j0.addListener(new jsf(dyfVar, (byte) 8));
                    dyfVar.j0.start();
                    dyfVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    wi7.c0(getCurrentAccount()).e2(z77.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(getCurrentAccount()).b(this, ws7.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(getCurrentAccount()).n(this, ws7.i4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        cyf cyfVar;
        dyf dyfVar = this.H0;
        if (dyfVar == null) {
            cyfVar = null;
        } else {
            cyfVar = dyfVar.m;
        }
        if (cyfVar != null) {
            cyfVar.layout(0, 0, pm.M(42.0f), pm.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cyf cyfVar;
        dyf dyfVar = this.H0;
        if (dyfVar == null) {
            cyfVar = null;
        } else {
            cyfVar = dyfVar.m;
        }
        if (cyfVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(42.0f), 1073741824);
            cyfVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        dyf dyfVar = this.H0;
        if (dyfVar != null) {
            dyfVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override
    public final void t(z77 z77Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.t(z77Var, z, z2);
        dyf dyfVar = this.H0;
        if (dyfVar != null) {
            kg2 kg2Var = dyfVar.a;
            dyfVar.n = z;
            boolean z3 = true;
            if (z && dyfVar.m == null && !dyfVar.o && qp8.B(kg2Var) && oia.o() != 0 && (activityManager = (ActivityManager) kg2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                cyf cyfVar = new cyf(dyfVar, kg2Var.getContext(), new zxf(dyfVar, (byte) 1));
                dyfVar.m = cyfVar;
                kg2Var.addView(cyfVar, new ViewGroup.LayoutParams(pm.M(42.0f), pm.M(42.0f)));
            }
            cyf cyfVar2 = dyfVar.m;
            if (cyfVar2 != null) {
                if (z && !dyfVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                cyfVar2.setVisibility(i);
                cyf cyfVar3 = dyfVar.m;
                if (z && !dyfVar.o) {
                    z3 = false;
                }
                cyfVar3.setPaused(z3);
            }
            if (!z) {
                dyfVar.o();
                dyfVar.s();
            }
        }
    }
}

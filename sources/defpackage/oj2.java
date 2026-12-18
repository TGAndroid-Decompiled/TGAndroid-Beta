package defpackage;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class oj2 extends ib2 {
    public aad H0;
    public int I0;
    public float J0;

    @Override
    public final void G(Canvas canvas) {
        if (l0()) {
            k0();
            aad aadVar = this.H0;
            aadVar.p = (this.M / 2.0f) + this.C0;
            aadVar.q = this.D0 + getPaddingTop();
        }
        super.G(canvas);
    }

    @Override
    public final CharSequence P(ug7 ug7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence q = c.D(getCurrentAccount()).q(((TLRPC.TL_messageActionGramTransfer) ug7Var.k.action).amount, false);
        if (TextUtils.isEmpty(q)) {
            return null;
        }
        return on6.V(null, null, 2131742407, cn.cloneSpans(ug7Var.v), q);
    }

    @Override
    public final int Y() {
        return -1;
    }

    @Override
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        if (!super.Z(motionEvent, z)) {
            return false;
        }
        if (this.H0.x != -1) {
            o();
            return true;
        }
        return true;
    }

    @Override
    public final void d0(ug7 ug7Var, boolean z) {
        boolean z2;
        if (ug7Var == null) {
            return;
        }
        ug7 messageObject = getMessageObject();
        if (messageObject != ug7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = ug7Var.k;
        boolean z3 = false;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer) && this.I0 != message.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != ug7Var && messageObject.m1 == ug7Var.m1 && l0()) {
            ug7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.d0(ug7Var, z3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.e4) {
            if (l0()) {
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
        if (l0()) {
            return cm.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public mg7 getCurrentPosition() {
        return null;
    }

    @Override
    public ed2 getItemType() {
        return ed2.L;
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
    public final defpackage.q8 j0(defpackage.ug7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj2.j0(ug7, boolean):q8");
    }

    public final boolean l0() {
        q8 q8Var = this.B0;
        if (q8Var != null && q8Var == this.H0) {
            return true;
        }
        return false;
    }

    public final boolean m0(float f, float f2, jp1 jp1Var) {
        ug7 messageObject = getMessageObject();
        if (l0() && !messageObject.T3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + cm.M(140.0f) <= f2) {
                aad aadVar = this.H0;
                bi9 bi9Var = aadVar.l;
                if (aadVar.i0 && aadVar.j0 == null) {
                    aadVar.i0 = false;
                    aadVar.k0 = jp1Var;
                    aadVar.K.e(true, 0.0f);
                    aadVar.M = false;
                    aadVar.N = 0L;
                    aadVar.l();
                    aadVar.p();
                    aadVar.t = 18.0f;
                    aadVar.u.f();
                    bi9Var.P(true, 0.0f);
                    bi9Var.start();
                    aadVar.H = true;
                    float f4 = aadVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    aadVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    aadVar.j0.setInterpolator(i83.h);
                    aadVar.j0.addUpdateListener(new to1(aadVar, f4, (byte) 9));
                    aadVar.j0.addListener(new n7d(aadVar, (byte) 3));
                    aadVar.j0.start();
                    aadVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    sr7.a0(getCurrentAccount()).c2(ug7.B0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(getCurrentAccount()).b(this, v18.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(getCurrentAccount()).n(this, v18.e4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z9d z9dVar;
        aad aadVar = this.H0;
        if (aadVar == null) {
            z9dVar = null;
        } else {
            z9dVar = aadVar.m;
        }
        if (z9dVar != null) {
            z9dVar.layout(0, 0, cm.M(42.0f), cm.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        z9d z9dVar;
        aad aadVar = this.H0;
        if (aadVar == null) {
            z9dVar = null;
        } else {
            z9dVar = aadVar.m;
        }
        if (z9dVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(42.0f), 1073741824);
            z9dVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        aad aadVar = this.H0;
        if (aadVar != null) {
            aadVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override
    public final void v(ug7 ug7Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.v(ug7Var, z, z2);
        aad aadVar = this.H0;
        if (aadVar != null) {
            oj2 oj2Var = aadVar.a;
            aadVar.n = z;
            boolean z3 = true;
            if (z && aadVar.m == null && !aadVar.o && wz8.B(oj2Var) && hwa.o() != 0 && (activityManager = (ActivityManager) oj2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                z9d z9dVar = new z9d(aadVar, oj2Var.getContext(), new w9d(aadVar, (byte) 1));
                aadVar.m = z9dVar;
                oj2Var.addView(z9dVar, new ViewGroup.LayoutParams(cm.M(42.0f), cm.M(42.0f)));
            }
            z9d z9dVar2 = aadVar.m;
            if (z9dVar2 != null) {
                if (z && !aadVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                z9dVar2.setVisibility(i);
                z9d z9dVar3 = aadVar.m;
                if (z && !aadVar.o) {
                    z3 = false;
                }
                z9dVar3.setPaused(z3);
            }
            if (!z) {
                aadVar.o();
                aadVar.s();
            }
        }
    }
}

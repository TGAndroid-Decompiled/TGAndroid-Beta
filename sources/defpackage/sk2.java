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
public final class sk2 extends jc2 {
    public mcd H0;
    public int I0;
    public float J0;

    @Override
    public final void E(Canvas canvas) {
        if (k0()) {
            j0();
            mcd mcdVar = this.H0;
            mcdVar.p = (this.M / 2.0f) + this.C0;
            mcdVar.q = this.D0 + getPaddingTop();
        }
        super.E(canvas);
    }

    @Override
    public final CharSequence N(fi7 fi7Var) {
        if (!k0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((TLRPC.TL_messageActionGramTransfer) fi7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return xo6.V(null, null, 2131742331, co.cloneSpans(fi7Var.v), s);
    }

    @Override
    public final int W() {
        return -1;
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (!super.X(motionEvent, z)) {
            return false;
        }
        if (this.H0.x != -1) {
            k();
            return true;
        }
        return true;
    }

    @Override
    public final void c0(fi7 fi7Var, boolean z) {
        boolean z2;
        if (fi7Var == null) {
            return;
        }
        fi7 messageObject = getMessageObject();
        if (messageObject != fi7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = fi7Var.k;
        boolean z3 = false;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer) && this.I0 != message.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != fi7Var && messageObject.m1 == fi7Var.m1 && k0()) {
            fi7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.c0(fi7Var, z3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.i4) {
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
            return cn.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public xh7 getCurrentPosition() {
        return null;
    }

    @Override
    public fe2 getItemType() {
        return fe2.L;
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
    public final defpackage.q8 i0(defpackage.fi7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk2.i0(fi7, boolean):q8");
    }

    public final boolean k0() {
        q8 q8Var = this.B0;
        if (q8Var != null && q8Var == this.H0) {
            return true;
        }
        return false;
    }

    public final boolean l0(float f, float f2, hq1 hq1Var) {
        fi7 messageObject = getMessageObject();
        if (k0() && !messageObject.a4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + cn.M(140.0f) <= f2) {
                mcd mcdVar = this.H0;
                vj9 vj9Var = mcdVar.l;
                if (mcdVar.i0 && mcdVar.j0 == null) {
                    mcdVar.i0 = false;
                    mcdVar.k0 = hq1Var;
                    mcdVar.K.f(true, 0.0f);
                    mcdVar.M = false;
                    mcdVar.N = 0L;
                    mcdVar.l();
                    mcdVar.p();
                    mcdVar.t = 18.0f;
                    mcdVar.u.f();
                    vj9Var.P(true, 0.0f);
                    vj9Var.start();
                    mcdVar.H = true;
                    float f4 = mcdVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    mcdVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    mcdVar.j0.setInterpolator(m93.h);
                    mcdVar.j0.addUpdateListener(new rp1(mcdVar, f4, (byte) 9));
                    mcdVar.j0.addListener(new q9d(mcdVar, (byte) 5));
                    mcdVar.j0.start();
                    mcdVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    et7.a0(getCurrentAccount()).c2(fi7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(getCurrentAccount()).b(this, j38.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(getCurrentAccount()).n(this, j38.i4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lcd lcdVar;
        mcd mcdVar = this.H0;
        if (mcdVar == null) {
            lcdVar = null;
        } else {
            lcdVar = mcdVar.m;
        }
        if (lcdVar != null) {
            lcdVar.layout(0, 0, cn.M(42.0f), cn.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lcd lcdVar;
        mcd mcdVar = this.H0;
        if (mcdVar == null) {
            lcdVar = null;
        } else {
            lcdVar = mcdVar.m;
        }
        if (lcdVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), 1073741824);
            lcdVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        mcd mcdVar = this.H0;
        if (mcdVar != null) {
            mcdVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override
    public final void t(fi7 fi7Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.t(fi7Var, z, z2);
        mcd mcdVar = this.H0;
        if (mcdVar != null) {
            sk2 sk2Var = mcdVar.a;
            mcdVar.n = z;
            boolean z3 = true;
            if (z && mcdVar.m == null && !mcdVar.o && j19.B(sk2Var) && yxa.o() != 0 && (activityManager = (ActivityManager) sk2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                lcd lcdVar = new lcd(mcdVar, sk2Var.getContext(), new icd(mcdVar, (byte) 1));
                mcdVar.m = lcdVar;
                sk2Var.addView(lcdVar, new ViewGroup.LayoutParams(cn.M(42.0f), cn.M(42.0f)));
            }
            lcd lcdVar2 = mcdVar.m;
            if (lcdVar2 != null) {
                if (z && !mcdVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                lcdVar2.setVisibility(i);
                lcd lcdVar3 = mcdVar.m;
                if (z && !mcdVar.o) {
                    z3 = false;
                }
                lcdVar3.setPaused(z3);
            }
            if (!z) {
                mcdVar.o();
                mcdVar.s();
            }
        }
    }
}

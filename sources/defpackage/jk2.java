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
public final class jk2 extends bc2 {
    public tve H0;
    public int I0;
    public float J0;

    @Override
    public final void C(Canvas canvas) {
        if (l0()) {
            k0();
            tve tveVar = this.H0;
            tveVar.p = (this.M / 2.0f) + this.C0;
            tveVar.q = this.D0 + getPaddingTop();
        }
        super.C(canvas);
    }

    @Override
    public final CharSequence L(vh7 vh7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((TLRPC.TL_messageActionGramTransfer) vh7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return qo6.V(null, null, 2131742334, ao.cloneSpans(vh7Var.v), s);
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
    public final void c0(vh7 vh7Var, boolean z) {
        boolean z2;
        if (vh7Var == null) {
            return;
        }
        vh7 messageObject = getMessageObject();
        if (messageObject != vh7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = vh7Var.k;
        boolean z3 = false;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer) && this.I0 != message.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != vh7Var && messageObject.m1 == vh7Var.m1 && l0()) {
            vh7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.c0(vh7Var, z3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.i4) {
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
            return an.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override
    public xd2 getItemType() {
        return xd2.L;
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
    public final defpackage.q8 j0(defpackage.vh7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk2.j0(vh7, boolean):q8");
    }

    public final boolean l0() {
        q8 q8Var = this.B0;
        if (q8Var != null && q8Var == this.H0) {
            return true;
        }
        return false;
    }

    public final boolean m0(float f, float f2, bq1 bq1Var) {
        vh7 messageObject = getMessageObject();
        if (l0() && !messageObject.a4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + an.M(140.0f) <= f2) {
                tve tveVar = this.H0;
                qj9 qj9Var = tveVar.l;
                if (tveVar.i0 && tveVar.j0 == null) {
                    tveVar.i0 = false;
                    tveVar.k0 = bq1Var;
                    tveVar.K.f(true, 0.0f);
                    tveVar.M = false;
                    tveVar.N = 0L;
                    tveVar.l();
                    tveVar.p();
                    tveVar.t = 18.0f;
                    tveVar.u.f();
                    qj9Var.P(true, 0.0f);
                    qj9Var.start();
                    tveVar.H = true;
                    float f4 = tveVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    tveVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    tveVar.j0.setInterpolator(d93.h);
                    tveVar.j0.addUpdateListener(new lp1(tveVar, f4, (byte) 9));
                    tveVar.j0.addListener(new dqe(tveVar, (byte) 6));
                    tveVar.j0.start();
                    tveVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    at7.b0(getCurrentAccount()).d2(vh7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(getCurrentAccount()).b(this, e38.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(getCurrentAccount()).n(this, e38.i4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sve sveVar;
        tve tveVar = this.H0;
        if (tveVar == null) {
            sveVar = null;
        } else {
            sveVar = tveVar.m;
        }
        if (sveVar != null) {
            sveVar.layout(0, 0, an.M(42.0f), an.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        sve sveVar;
        tve tveVar = this.H0;
        if (tveVar == null) {
            sveVar = null;
        } else {
            sveVar = tveVar.m;
        }
        if (sveVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(42.0f), 1073741824);
            sveVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void r(vh7 vh7Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.r(vh7Var, z, z2);
        tve tveVar = this.H0;
        if (tveVar != null) {
            jk2 jk2Var = tveVar.a;
            tveVar.n = z;
            boolean z3 = true;
            if (z && tveVar.m == null && !tveVar.o && g19.B(jk2Var) && pxa.o() != 0 && (activityManager = (ActivityManager) jk2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                sve sveVar = new sve(tveVar, jk2Var.getContext(), new pve(tveVar, (byte) 1));
                tveVar.m = sveVar;
                jk2Var.addView(sveVar, new ViewGroup.LayoutParams(an.M(42.0f), an.M(42.0f)));
            }
            sve sveVar2 = tveVar.m;
            if (sveVar2 != null) {
                if (z && !tveVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                sveVar2.setVisibility(i);
                sve sveVar3 = tveVar.m;
                if (z && !tveVar.o) {
                    z3 = false;
                }
                sveVar3.setPaused(z3);
            }
            if (!z) {
                tveVar.o();
                tveVar.s();
            }
        }
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        tve tveVar = this.H0;
        if (tveVar != null) {
            tveVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }
}

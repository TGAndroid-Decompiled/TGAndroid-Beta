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
public final class li2 extends fa2 {
    public ozc E0;
    public int F0;
    public float G0;

    @Override
    public final void I(Canvas canvas) {
        if (l0()) {
            k0();
            ozc ozcVar = this.E0;
            ozcVar.p = (this.J / 2.0f) + this.z0;
            ozcVar.q = this.A0 + getPaddingTop();
        }
        super.I(canvas);
    }

    @Override
    public final CharSequence R(bb7 bb7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence q = c.D(getCurrentAccount()).q(((TLRPC.TL_messageActionGramTransfer) bb7Var.k.action).amount, false);
        if (TextUtils.isEmpty(q)) {
            return null;
        }
        return ii6.V(null, null, 2131742445, bn.cloneSpans(bb7Var.v), q);
    }

    @Override
    public final int Z() {
        return -1;
    }

    @Override
    public final boolean a0(MotionEvent motionEvent, boolean z) {
        if (!super.a0(motionEvent, z)) {
            return false;
        }
        if (this.E0.x != -1) {
            n();
            return true;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.e4) {
            if (l0()) {
                this.s0 = null;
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
    public final void e0(bb7 bb7Var, boolean z) {
        boolean z2;
        if (bb7Var == null) {
            return;
        }
        bb7 messageObject = getMessageObject();
        if (messageObject != bb7Var && this.G0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = bb7Var.k;
        boolean z3 = false;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer) && this.F0 != message.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != bb7Var && messageObject.m1 == bb7Var.m1 && l0()) {
            bb7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.e0(bb7Var, z3);
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getCardExtraHeight() {
        if (l0()) {
            return bm.M(8.0f) + ((int) this.E0.getHeight());
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public ta7 getCurrentPosition() {
        return null;
    }

    @Override
    public bc2 getItemType() {
        return bc2.I;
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
        return this.G0;
    }

    @Override
    public final defpackage.q8 j0(defpackage.bb7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li2.j0(bb7, boolean):q8");
    }

    public final boolean l0() {
        q8 q8Var = this.y0;
        if (q8Var != null && q8Var == this.E0) {
            return true;
        }
        return false;
    }

    public final boolean m0(float f, float f2, oo1 oo1Var) {
        bb7 messageObject = getMessageObject();
        if (l0() && !messageObject.Q3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.E0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + bm.M(140.0f) <= f2) {
                ozc ozcVar = this.E0;
                eb9 eb9Var = ozcVar.l;
                if (ozcVar.i0 && ozcVar.j0 == null) {
                    ozcVar.i0 = false;
                    ozcVar.k0 = oo1Var;
                    ozcVar.K.e(true, 0.0f);
                    ozcVar.M = false;
                    ozcVar.N = 0L;
                    ozcVar.l();
                    ozcVar.p();
                    ozcVar.t = 18.0f;
                    ozcVar.u.f();
                    eb9Var.P(true, 0.0f);
                    eb9Var.start();
                    ozcVar.H = true;
                    float f4 = ozcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ozcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    ozcVar.j0.setInterpolator(f73.h);
                    ozcVar.j0.addUpdateListener(new yn1(ozcVar, f4, (byte) 8));
                    ozcVar.j0.addListener(new cxc(ozcVar, (byte) 3));
                    ozcVar.j0.start();
                    ozcVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    am7.a0(getCurrentAccount()).c2(bb7.B0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(getCurrentAccount()).b(this, sv7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(getCurrentAccount()).n(this, sv7.e4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        nzc nzcVar;
        ozc ozcVar = this.E0;
        if (ozcVar == null) {
            nzcVar = null;
        } else {
            nzcVar = ozcVar.m;
        }
        if (nzcVar != null) {
            nzcVar.layout(0, 0, bm.M(42.0f), bm.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nzc nzcVar;
        ozc ozcVar = this.E0;
        if (ozcVar == null) {
            nzcVar = null;
        } else {
            nzcVar = ozcVar.m;
        }
        if (nzcVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824);
            nzcVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        ozc ozcVar = this.E0;
        if (ozcVar != null) {
            ozcVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.G0) + f);
        this.G0 = f;
    }

    @Override
    public final void w(bb7 bb7Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.w(bb7Var, z, z2);
        ozc ozcVar = this.E0;
        if (ozcVar != null) {
            li2 li2Var = ozcVar.a;
            ozcVar.n = z;
            boolean z3 = true;
            if (z && ozcVar.m == null && !ozcVar.o && dt8.B(li2Var) && hoa.o() != 0 && (activityManager = (ActivityManager) li2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                nzc nzcVar = new nzc(ozcVar, li2Var.getContext(), new kzc(ozcVar, (byte) 1));
                ozcVar.m = nzcVar;
                li2Var.addView(nzcVar, new ViewGroup.LayoutParams(bm.M(42.0f), bm.M(42.0f)));
            }
            nzc nzcVar2 = ozcVar.m;
            if (nzcVar2 != null) {
                if (z && !ozcVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                nzcVar2.setVisibility(i);
                nzc nzcVar3 = ozcVar.m;
                if (z && !ozcVar.o) {
                    z3 = false;
                }
                nzcVar3.setPaused(z3);
            }
            if (!z) {
                ozcVar.o();
                ozcVar.s();
            }
        }
    }
}

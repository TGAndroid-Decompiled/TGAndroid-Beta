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
    public mzc E0;
    public int F0;
    public float G0;

    @Override
    public final void I(Canvas canvas) {
        if (l0()) {
            k0();
            mzc mzcVar = this.E0;
            mzcVar.p = (this.J / 2.0f) + this.z0;
            mzcVar.q = this.A0 + getPaddingTop();
        }
        super.I(canvas);
    }

    @Override
    public final CharSequence R(ab7 ab7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence q = c.D(getCurrentAccount()).q(((TLRPC.TL_messageActionGramTransfer) ab7Var.k.action).amount, false);
        if (TextUtils.isEmpty(q)) {
            return null;
        }
        return hi6.V(null, null, 2131742445, bn.cloneSpans(ab7Var.v), q);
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
        if (i == rv7.e4) {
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
    public final void e0(ab7 ab7Var, boolean z) {
        boolean z2;
        if (ab7Var == null) {
            return;
        }
        ab7 messageObject = getMessageObject();
        if (messageObject != ab7Var && this.G0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = ab7Var.k;
        boolean z3 = false;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer) && this.F0 != message.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != ab7Var && messageObject.m1 == ab7Var.m1 && l0()) {
            ab7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.e0(ab7Var, z3);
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
    public sa7 getCurrentPosition() {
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
    public final defpackage.q8 j0(defpackage.ab7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li2.j0(ab7, boolean):q8");
    }

    public final boolean l0() {
        q8 q8Var = this.y0;
        if (q8Var != null && q8Var == this.E0) {
            return true;
        }
        return false;
    }

    public final boolean m0(float f, float f2, oo1 oo1Var) {
        ab7 messageObject = getMessageObject();
        if (l0() && !messageObject.Q3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.E0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + bm.M(140.0f) <= f2) {
                mzc mzcVar = this.E0;
                db9 db9Var = mzcVar.l;
                if (mzcVar.i0 && mzcVar.j0 == null) {
                    mzcVar.i0 = false;
                    mzcVar.k0 = oo1Var;
                    mzcVar.K.e(true, 0.0f);
                    mzcVar.M = false;
                    mzcVar.N = 0L;
                    mzcVar.l();
                    mzcVar.p();
                    mzcVar.t = 18.0f;
                    mzcVar.u.f();
                    db9Var.P(true, 0.0f);
                    db9Var.start();
                    mzcVar.H = true;
                    float f4 = mzcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    mzcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    mzcVar.j0.setInterpolator(f73.h);
                    mzcVar.j0.addUpdateListener(new yn1(mzcVar, f4, (byte) 8));
                    mzcVar.j0.addListener(new zwc(mzcVar, (byte) 3));
                    mzcVar.j0.start();
                    mzcVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    zl7.a0(getCurrentAccount()).c2(ab7.B0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.f(getCurrentAccount()).b(this, rv7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(getCurrentAccount()).n(this, rv7.e4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lzc lzcVar;
        mzc mzcVar = this.E0;
        if (mzcVar == null) {
            lzcVar = null;
        } else {
            lzcVar = mzcVar.m;
        }
        if (lzcVar != null) {
            lzcVar.layout(0, 0, bm.M(42.0f), bm.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lzc lzcVar;
        mzc mzcVar = this.E0;
        if (mzcVar == null) {
            lzcVar = null;
        } else {
            lzcVar = mzcVar.m;
        }
        if (lzcVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824);
            lzcVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        mzc mzcVar = this.E0;
        if (mzcVar != null) {
            mzcVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.G0) + f);
        this.G0 = f;
    }

    @Override
    public final void w(ab7 ab7Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.w(ab7Var, z, z2);
        mzc mzcVar = this.E0;
        if (mzcVar != null) {
            li2 li2Var = mzcVar.a;
            mzcVar.n = z;
            boolean z3 = true;
            if (z && mzcVar.m == null && !mzcVar.o && ct8.B(li2Var) && goa.o() != 0 && (activityManager = (ActivityManager) li2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                lzc lzcVar = new lzc(mzcVar, li2Var.getContext(), new izc(mzcVar, (byte) 1));
                mzcVar.m = lzcVar;
                li2Var.addView(lzcVar, new ViewGroup.LayoutParams(bm.M(42.0f), bm.M(42.0f)));
            }
            lzc lzcVar2 = mzcVar.m;
            if (lzcVar2 != null) {
                if (z && !mzcVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                lzcVar2.setVisibility(i);
                lzc lzcVar3 = mzcVar.m;
                if (z && !mzcVar.o) {
                    z3 = false;
                }
                lzcVar3.setPaused(z3);
            }
            if (!z) {
                mzcVar.o();
                mzcVar.s();
            }
        }
    }
}

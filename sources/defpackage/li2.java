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
    public dzc E0;
    public int F0;
    public float G0;

    @Override
    public final void I(Canvas canvas) {
        if (l0()) {
            k0();
            dzc dzcVar = this.E0;
            dzcVar.p = (this.J / 2.0f) + this.z0;
            dzcVar.q = this.A0 + getPaddingTop();
        }
        super.I(canvas);
    }

    @Override
    public final CharSequence R(xa7 xa7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence q = c.D(getCurrentAccount()).q(((TLRPC.TL_messageActionGramTransfer) xa7Var.k.action).amount, false);
        if (TextUtils.isEmpty(q)) {
            return null;
        }
        return fi6.V(null, null, 2131742445, bn.cloneSpans(xa7Var.v), q);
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
        if (i == ov7.e4) {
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
    public final void e0(xa7 xa7Var, boolean z) {
        boolean z2;
        if (xa7Var == null) {
            return;
        }
        xa7 messageObject = getMessageObject();
        if (messageObject != xa7Var && this.G0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = xa7Var.k;
        boolean z3 = false;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer) && this.F0 != message.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != xa7Var && messageObject.m1 == xa7Var.m1 && l0()) {
            xa7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.e0(xa7Var, z3);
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
    public pa7 getCurrentPosition() {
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
    public final defpackage.q8 j0(defpackage.xa7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li2.j0(xa7, boolean):q8");
    }

    public final boolean l0() {
        q8 q8Var = this.y0;
        if (q8Var != null && q8Var == this.E0) {
            return true;
        }
        return false;
    }

    public final boolean m0(float f, float f2, oo1 oo1Var) {
        xa7 messageObject = getMessageObject();
        if (l0() && !messageObject.Q3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.E0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + bm.M(140.0f) <= f2) {
                dzc dzcVar = this.E0;
                ab9 ab9Var = dzcVar.l;
                if (dzcVar.i0 && dzcVar.j0 == null) {
                    dzcVar.i0 = false;
                    dzcVar.k0 = oo1Var;
                    dzcVar.K.e(true, 0.0f);
                    dzcVar.M = false;
                    dzcVar.N = 0L;
                    dzcVar.l();
                    dzcVar.p();
                    dzcVar.t = 18.0f;
                    dzcVar.u.f();
                    ab9Var.P(true, 0.0f);
                    ab9Var.start();
                    dzcVar.H = true;
                    float f4 = dzcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dzcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    dzcVar.j0.setInterpolator(f73.h);
                    dzcVar.j0.addUpdateListener(new yn1(dzcVar, f4, (byte) 8));
                    dzcVar.j0.addListener(new rwc(dzcVar, (byte) 3));
                    dzcVar.j0.start();
                    dzcVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    wl7.a0(getCurrentAccount()).b2(xa7.B0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(getCurrentAccount()).b(this, ov7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(getCurrentAccount()).n(this, ov7.e4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        czc czcVar;
        dzc dzcVar = this.E0;
        if (dzcVar == null) {
            czcVar = null;
        } else {
            czcVar = dzcVar.m;
        }
        if (czcVar != null) {
            czcVar.layout(0, 0, bm.M(42.0f), bm.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        czc czcVar;
        dzc dzcVar = this.E0;
        if (dzcVar == null) {
            czcVar = null;
        } else {
            czcVar = dzcVar.m;
        }
        if (czcVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824);
            czcVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        dzc dzcVar = this.E0;
        if (dzcVar != null) {
            dzcVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.G0) + f);
        this.G0 = f;
    }

    @Override
    public final void v(xa7 xa7Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.v(xa7Var, z, z2);
        dzc dzcVar = this.E0;
        if (dzcVar != null) {
            li2 li2Var = dzcVar.a;
            dzcVar.n = z;
            boolean z3 = true;
            if (z && dzcVar.m == null && !dzcVar.o && zs8.B(li2Var) && doa.o() != 0 && (activityManager = (ActivityManager) li2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                czc czcVar = new czc(dzcVar, li2Var.getContext(), new zyc(dzcVar, (byte) 1));
                dzcVar.m = czcVar;
                li2Var.addView(czcVar, new ViewGroup.LayoutParams(bm.M(42.0f), bm.M(42.0f)));
            }
            czc czcVar2 = dzcVar.m;
            if (czcVar2 != null) {
                if (z && !dzcVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                czcVar2.setVisibility(i);
                czc czcVar3 = dzcVar.m;
                if (z && !dzcVar.o) {
                    z3 = false;
                }
                czcVar3.setPaused(z3);
            }
            if (!z) {
                dzcVar.o();
                dzcVar.s();
            }
        }
    }
}

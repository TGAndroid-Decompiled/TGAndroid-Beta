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
public final class qk2 extends hc2 {
    public cbd H0;
    public int I0;
    public float J0;

    @Override
    public final void E(Canvas canvas) {
        if (k0()) {
            j0();
            cbd cbdVar = this.H0;
            cbdVar.p = (this.M / 2.0f) + this.C0;
            cbdVar.q = this.D0 + getPaddingTop();
        }
        super.E(canvas);
    }

    @Override
    public final CharSequence N(qh7 qh7Var) {
        if (!k0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((TLRPC.TL_messageActionGramTransfer) qh7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return uo6.V(null, null, 2131742334, co.cloneSpans(qh7Var.v), s);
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
    public final void c0(qh7 qh7Var, boolean z) {
        boolean z2;
        if (qh7Var == null) {
            return;
        }
        qh7 messageObject = getMessageObject();
        if (messageObject != qh7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = qh7Var.k;
        boolean z3 = false;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer) && this.I0 != message.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != qh7Var && messageObject.m1 == qh7Var.m1 && k0()) {
            qh7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.c0(qh7Var, z3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.i4) {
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
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override
    public ee2 getItemType() {
        return ee2.L;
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
    public final defpackage.q8 i0(defpackage.qh7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk2.i0(qh7, boolean):q8");
    }

    public final boolean k0() {
        q8 q8Var = this.B0;
        if (q8Var != null && q8Var == this.H0) {
            return true;
        }
        return false;
    }

    public final boolean l0(float f, float f2, fq1 fq1Var) {
        qh7 messageObject = getMessageObject();
        if (k0() && !messageObject.a4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + cn.M(140.0f) <= f2) {
                cbd cbdVar = this.H0;
                vi9 vi9Var = cbdVar.l;
                if (cbdVar.i0 && cbdVar.j0 == null) {
                    cbdVar.i0 = false;
                    cbdVar.k0 = fq1Var;
                    cbdVar.K.f(true, 0.0f);
                    cbdVar.M = false;
                    cbdVar.N = 0L;
                    cbdVar.l();
                    cbdVar.p();
                    cbdVar.t = 18.0f;
                    cbdVar.u.f();
                    vi9Var.P(true, 0.0f);
                    vi9Var.start();
                    cbdVar.H = true;
                    float f4 = cbdVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    cbdVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    cbdVar.j0.setInterpolator(k93.h);
                    cbdVar.j0.addUpdateListener(new pp1(cbdVar, f4, (byte) 9));
                    cbdVar.j0.addListener(new e8d(cbdVar, (byte) 5));
                    cbdVar.j0.start();
                    cbdVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    qs7.a0(getCurrentAccount()).c2(qh7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(getCurrentAccount()).b(this, v28.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(getCurrentAccount()).n(this, v28.i4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        bbd bbdVar;
        cbd cbdVar = this.H0;
        if (cbdVar == null) {
            bbdVar = null;
        } else {
            bbdVar = cbdVar.m;
        }
        if (bbdVar != null) {
            bbdVar.layout(0, 0, cn.M(42.0f), cn.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bbd bbdVar;
        cbd cbdVar = this.H0;
        if (cbdVar == null) {
            bbdVar = null;
        } else {
            bbdVar = cbdVar.m;
        }
        if (bbdVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), 1073741824);
            bbdVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        cbd cbdVar = this.H0;
        if (cbdVar != null) {
            cbdVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override
    public final void t(qh7 qh7Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.t(qh7Var, z, z2);
        cbd cbdVar = this.H0;
        if (cbdVar != null) {
            qk2 qk2Var = cbdVar.a;
            cbdVar.n = z;
            boolean z3 = true;
            if (z && cbdVar.m == null && !cbdVar.o && k09.B(qk2Var) && xwa.o() != 0 && (activityManager = (ActivityManager) qk2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                bbd bbdVar = new bbd(cbdVar, qk2Var.getContext(), new yad(cbdVar, (byte) 1));
                cbdVar.m = bbdVar;
                qk2Var.addView(bbdVar, new ViewGroup.LayoutParams(cn.M(42.0f), cn.M(42.0f)));
            }
            bbd bbdVar2 = cbdVar.m;
            if (bbdVar2 != null) {
                if (z && !cbdVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                bbdVar2.setVisibility(i);
                bbd bbdVar3 = cbdVar.m;
                if (z && !cbdVar.o) {
                    z3 = false;
                }
                bbdVar3.setPaused(z3);
            }
            if (!z) {
                cbdVar.o();
                cbdVar.s();
            }
        }
    }
}

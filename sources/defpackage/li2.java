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
    public qzc E0;
    public int F0;
    public float G0;

    @Override
    public final void I(Canvas canvas) {
        if (l0()) {
            k0();
            qzc qzcVar = this.E0;
            qzcVar.p = (this.J / 2.0f) + this.z0;
            qzcVar.q = this.A0 + getPaddingTop();
        }
        super.I(canvas);
    }

    @Override
    public final CharSequence R(db7 db7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence q = c.D(getCurrentAccount()).q(((TLRPC.TL_messageActionGramTransfer) db7Var.k.action).amount, false);
        if (TextUtils.isEmpty(q)) {
            return null;
        }
        return ki6.V(null, null, 2131742445, bn.cloneSpans(db7Var.v), q);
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
        if (i == uv7.e4) {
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
    public final void e0(db7 db7Var, boolean z) {
        boolean z2;
        if (db7Var == null) {
            return;
        }
        db7 messageObject = getMessageObject();
        if (messageObject != db7Var && this.G0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = db7Var.k;
        boolean z3 = false;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer) && this.F0 != message.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != db7Var && messageObject.m1 == db7Var.m1 && l0()) {
            db7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.e0(db7Var, z3);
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
    public va7 getCurrentPosition() {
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
    public final defpackage.q8 j0(defpackage.db7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li2.j0(db7, boolean):q8");
    }

    public final boolean l0() {
        q8 q8Var = this.y0;
        if (q8Var != null && q8Var == this.E0) {
            return true;
        }
        return false;
    }

    public final boolean m0(float f, float f2, oo1 oo1Var) {
        db7 messageObject = getMessageObject();
        if (l0() && !messageObject.Q3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.E0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + bm.M(140.0f) <= f2) {
                qzc qzcVar = this.E0;
                gb9 gb9Var = qzcVar.l;
                if (qzcVar.i0 && qzcVar.j0 == null) {
                    qzcVar.i0 = false;
                    qzcVar.k0 = oo1Var;
                    qzcVar.K.e(true, 0.0f);
                    qzcVar.M = false;
                    qzcVar.N = 0L;
                    qzcVar.l();
                    qzcVar.p();
                    qzcVar.t = 18.0f;
                    qzcVar.u.f();
                    gb9Var.P(true, 0.0f);
                    gb9Var.start();
                    qzcVar.H = true;
                    float f4 = qzcVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    qzcVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    qzcVar.j0.setInterpolator(f73.h);
                    qzcVar.j0.addUpdateListener(new yn1(qzcVar, f4, (byte) 8));
                    qzcVar.j0.addListener(new exc(qzcVar, (byte) 3));
                    qzcVar.j0.start();
                    qzcVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    cm7.a0(getCurrentAccount()).c2(db7.B0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(getCurrentAccount()).b(this, uv7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(getCurrentAccount()).n(this, uv7.e4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pzc pzcVar;
        qzc qzcVar = this.E0;
        if (qzcVar == null) {
            pzcVar = null;
        } else {
            pzcVar = qzcVar.m;
        }
        if (pzcVar != null) {
            pzcVar.layout(0, 0, bm.M(42.0f), bm.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pzc pzcVar;
        qzc qzcVar = this.E0;
        if (qzcVar == null) {
            pzcVar = null;
        } else {
            pzcVar = qzcVar.m;
        }
        if (pzcVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824);
            pzcVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        qzc qzcVar = this.E0;
        if (qzcVar != null) {
            qzcVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.G0) + f);
        this.G0 = f;
    }

    @Override
    public final void w(db7 db7Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.w(db7Var, z, z2);
        qzc qzcVar = this.E0;
        if (qzcVar != null) {
            li2 li2Var = qzcVar.a;
            qzcVar.n = z;
            boolean z3 = true;
            if (z && qzcVar.m == null && !qzcVar.o && ft8.B(li2Var) && joa.o() != 0 && (activityManager = (ActivityManager) li2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                pzc pzcVar = new pzc(qzcVar, li2Var.getContext(), new mzc(qzcVar, (byte) 1));
                qzcVar.m = pzcVar;
                li2Var.addView(pzcVar, new ViewGroup.LayoutParams(bm.M(42.0f), bm.M(42.0f)));
            }
            pzc pzcVar2 = qzcVar.m;
            if (pzcVar2 != null) {
                if (z && !qzcVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                pzcVar2.setVisibility(i);
                pzc pzcVar3 = qzcVar.m;
                if (z && !qzcVar.o) {
                    z3 = false;
                }
                pzcVar3.setPaused(z3);
            }
            if (!z) {
                qzcVar.o();
                qzcVar.s();
            }
        }
    }
}

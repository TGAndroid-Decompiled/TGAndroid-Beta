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
public final class li2 extends ea2 {
    public x2d E0;
    public int F0;
    public float G0;

    @Override
    public final void H(Canvas canvas) {
        if (l0()) {
            k0();
            x2d x2dVar = this.E0;
            x2dVar.p = (this.J / 2.0f) + this.z0;
            x2dVar.q = this.A0 + getPaddingTop();
        }
        super.H(canvas);
    }

    @Override
    public final CharSequence Q(fc7 fc7Var) {
        if (!l0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((TLRPC.TL_messageActionGramTransfer) fc7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return wi6.V(null, null, 2131742362, bn.cloneSpans(fc7Var.v), s);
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
        if (this.E0.x != -1) {
            n();
            return true;
        }
        return true;
    }

    @Override
    public final void d0(fc7 fc7Var, boolean z) {
        boolean z2;
        if (fc7Var == null) {
            return;
        }
        fc7 messageObject = getMessageObject();
        if (messageObject != fc7Var && this.G0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = fc7Var.k;
        boolean z3 = false;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionGramTransfer) && this.F0 != message.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != fc7Var && messageObject.m1 == fc7Var.m1 && l0()) {
            fc7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.d0(fc7Var, z3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.h4) {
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
    public xb7 getCurrentPosition() {
        return null;
    }

    @Override
    public ac2 getItemType() {
        return ac2.I;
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
    public final defpackage.q8 j0(defpackage.fc7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li2.j0(fc7, boolean):q8");
    }

    public final boolean l0() {
        q8 q8Var = this.y0;
        if (q8Var != null && q8Var == this.E0) {
            return true;
        }
        return false;
    }

    public final boolean m0(float f, float f2, ko1 ko1Var) {
        fc7 messageObject = getMessageObject();
        if (l0() && !messageObject.Y3() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.E0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + bm.M(140.0f) <= f2) {
                x2d x2dVar = this.E0;
                cd9 cd9Var = x2dVar.l;
                if (x2dVar.i0 && x2dVar.j0 == null) {
                    x2dVar.i0 = false;
                    x2dVar.k0 = ko1Var;
                    x2dVar.K.f(true, 0.0f);
                    x2dVar.M = false;
                    x2dVar.N = 0L;
                    x2dVar.l();
                    x2dVar.p();
                    x2dVar.t = 18.0f;
                    x2dVar.u.f();
                    cd9Var.P(true, 0.0f);
                    cd9Var.start();
                    x2dVar.H = true;
                    float f4 = x2dVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    x2dVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    x2dVar.j0.setInterpolator(a73.h);
                    x2dVar.j0.addUpdateListener(new un1(x2dVar, f4, (byte) 8));
                    x2dVar.j0.addListener(new l0d(x2dVar, (byte) 3));
                    x2dVar.j0.start();
                    x2dVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    en7.a0(getCurrentAccount()).c2(fc7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(getCurrentAccount()).b(this, xw7.h4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(getCurrentAccount()).n(this, xw7.h4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w2d w2dVar;
        x2d x2dVar = this.E0;
        if (x2dVar == null) {
            w2dVar = null;
        } else {
            w2dVar = x2dVar.m;
        }
        if (w2dVar != null) {
            w2dVar.layout(0, 0, bm.M(42.0f), bm.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        w2d w2dVar;
        x2d x2dVar = this.E0;
        if (x2dVar == null) {
            w2dVar = null;
        } else {
            w2dVar = x2dVar.m;
        }
        if (w2dVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824);
            w2dVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        x2d x2dVar = this.E0;
        if (x2dVar != null) {
            x2dVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.G0) + f);
        this.G0 = f;
    }

    @Override
    public final void u(fc7 fc7Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.u(fc7Var, z, z2);
        x2d x2dVar = this.E0;
        if (x2dVar != null) {
            li2 li2Var = x2dVar.a;
            x2dVar.n = z;
            boolean z3 = true;
            if (z && x2dVar.m == null && !x2dVar.o && vu8.B(li2Var) && hqa.o() != 0 && (activityManager = (ActivityManager) li2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                w2d w2dVar = new w2d(x2dVar, li2Var.getContext(), new t2d(x2dVar, (byte) 1));
                x2dVar.m = w2dVar;
                li2Var.addView(w2dVar, new ViewGroup.LayoutParams(bm.M(42.0f), bm.M(42.0f)));
            }
            w2d w2dVar2 = x2dVar.m;
            if (w2dVar2 != null) {
                if (z && !x2dVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                w2dVar2.setVisibility(i);
                w2d w2dVar3 = x2dVar.m;
                if (z && !x2dVar.o) {
                    z3 = false;
                }
                w2dVar3.setPaused(z3);
            }
            if (!z) {
                x2dVar.o();
                x2dVar.s();
            }
        }
    }
}

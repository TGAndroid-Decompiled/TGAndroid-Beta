package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.RectF;
import android.text.Spannable;
import android.text.TextPaint;
import android.view.Menu;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;
public final class m98 extends ChatActivityEnterView {
    public ValueAnimator Y7;
    public int Z7;
    public int a8;
    public int b8;
    public final ua8 c8;

    public m98(ua8 ua8Var, Activity activity, ua8 ua8Var2, bv0 bv0Var) {
        super(activity, ua8Var2, null, true, bv0Var);
        this.c8 = ua8Var;
    }

    @Override
    public final void D2(int i, boolean z) {
        super.D2(i, z);
        W2();
    }

    @Override
    public final boolean E1() {
        long messageMinPrice;
        int i;
        int i2;
        if (this.p2.getAlpha() < 0.5f) {
            o1();
            return false;
        }
        ua8 ua8Var = this.c8;
        if (ua8Var.E1.f) {
            long j = ua8Var.A3;
            messageMinPrice = ua8Var.getMessageMinPrice();
            long max = Math.max(j, messageMinPrice);
            TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
            CharSequence j0 = z77.j0(textWithEntities, false, false, new TextPaint());
            int length = j0.length();
            int[] iArr = fg7.s1(ua8Var.s2).U3;
            if (iArr != null && iArr.length > 2) {
                i = iArr[2];
            } else {
                i = 400;
            }
            if (length > i) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    gl.B3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            if (!ua8Var.v0(true)) {
                if (j0 instanceof Spannable) {
                    Spannable spannable = (Spannable) j0;
                    i2 = ((gm[]) spannable.getSpans(0, j0.length(), gm.class)).length + ((vw3[]) spannable.getSpans(0, j0.length(), vw3.class)).length;
                } else {
                    i2 = 0;
                }
                int i3 = (int) max;
                if (i2 > dj5.b(ua8Var.s2, i3, 2) || j0.length() > dj5.b(ua8Var.s2, i3, 1)) {
                    ua8Var.H0();
                    return false;
                }
            }
            ua8Var.B0.n(textWithEntities, max);
            this.F0.setText("");
            gl.u1(this);
            ua8Var.A3 = 0L;
            ua8Var.h0(true);
            Q(true);
            return true;
        }
        return super.E1();
    }

    @Override
    public final void F0(Menu menu) {
        ov1.D6(menu, null, false, !this.c8.E1.f, true, true);
    }

    @Override
    public final boolean F1(boolean z, int i, int i2, long j, boolean z2) {
        ua8 ua8Var = this.c8;
        if (fg7.s1(ua8Var.s2).x2()) {
            i5.b(ua8Var.s2);
            return false;
        }
        return super.F1(z, i, i2, j, z2);
    }

    @Override
    public final void H2(boolean z) {
        boolean z2;
        ua8 ua8Var = this.c8;
        if (!ua8Var.v1 && !ua8Var.w1) {
            z2 = false;
        } else {
            z2 = true;
        }
        I2(z2, z);
    }

    @Override
    public final void S1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.c8.W1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.S1(f, f2, f3, z);
    }

    public final void W2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m98.W2():void");
    }

    @Override
    public final void Y0() {
        W2();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        TextView textView;
        TextView textView2;
        if (!isEnabled()) {
            RectF rectF = gl.P;
            float width = getWidth();
            ua8 ua8Var = this.c8;
            if (ua8Var.Y1 != null) {
                f = this.E * 1.5f;
            } else {
                f = 0.0f;
            }
            rectF.set(0.0f, 0.0f, width + f, getHeight());
            boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (contains && (textView2 = ua8Var.Y1) != null) {
                    textView2.setPressed(true);
                }
            } else if (motionEvent.getAction() == 1) {
                TextView textView3 = ua8Var.Y1;
                if (textView3 != null) {
                    if (contains && textView3.isPressed()) {
                        ua8Var.Y0();
                    }
                    ua8Var.Y1.setPressed(false);
                }
            } else if (motionEvent.getAction() == 3 && (textView = ua8Var.Y1) != null) {
                textView.setPressed(false);
            }
            TextView textView4 = ua8Var.Y1;
            if (textView4 == null || !textView4.isPressed()) {
                return false;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean g2(Runnable runnable) {
        this.c8.d0(runnable);
        return true;
    }

    @Override
    public final int getMessagesCount() {
        if (this.c8.E1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override
    public final long getStarsPrice() {
        long messageMinPrice;
        ua8 ua8Var = this.c8;
        if (ua8Var.E1.f) {
            messageMinPrice = ua8Var.getMessageMinPrice();
            return Math.max(messageMinPrice, ua8Var.A3);
        }
        return super.getStarsPrice();
    }

    @Override
    public final void h1(int i, int i2) {
        ua8 ua8Var = this.c8;
        if (ua8Var.R1 != null) {
            this.c4 = true;
            this.a8 = this.F0.getMeasuredHeight();
            this.b8 = this.F0.getScrollY();
            invalidate();
            ua8Var.invalidate();
            this.Z7 = ua8Var.R1.getBackgroundTop();
        }
    }

    @Override
    public final boolean w() {
        return this.c8.v0(true);
    }
}

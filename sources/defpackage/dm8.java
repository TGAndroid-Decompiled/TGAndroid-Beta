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
public final class dm8 extends ChatActivityEnterView {
    public ValueAnimator A9;
    public int B9;
    public int C9;
    public int D9;
    public final jn8 E9;

    public dm8(jn8 jn8Var, Activity activity, jn8 jn8Var2, lx0 lx0Var) {
        super(activity, jn8Var2, null, true, lx0Var);
        this.E9 = jn8Var;
    }

    public final void A3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm8.A3():void");
    }

    @Override
    public final void H0(Menu menu) {
        yx1.L6(menu, null, false, !this.E9.s1.f, true, true);
    }

    @Override
    public final boolean K1() {
        long messageMinPrice;
        int i;
        int i2;
        if (this.s2.getAlpha() < 0.5f) {
            u1();
            return false;
        }
        jn8 jn8Var = this.E9;
        if (jn8Var.s1.f) {
            long j = jn8Var.o3;
            messageMinPrice = jn8Var.getMessageMinPrice();
            long max = Math.max(j, messageMinPrice);
            TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
            CharSequence k0 = fi7.k0(textWithEntities, false, false, new TextPaint());
            int length = k0.length();
            int[] iArr = pq7.v1(jn8Var.g2).Z3;
            if (iArr != null && iArr.length > 2) {
                i = iArr[2];
            } else {
                i = 400;
            }
            if (length > i) {
                NumberTextView numberTextView = this.f0;
                if (numberTextView != null) {
                    cn.E3(3.5f, numberTextView, null);
                    try {
                        this.f0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            if (!jn8Var.p0(true)) {
                if (k0 instanceof Spannable) {
                    Spannable spannable = (Spannable) k0;
                    i2 = ((co[]) spannable.getSpans(0, k0.length(), co.class)).length + ((r24[]) spannable.getSpans(0, k0.length(), r24.class)).length;
                } else {
                    i2 = 0;
                }
                int i3 = (int) max;
                if (i2 > ps5.b(jn8Var.g2, i3, 2) || k0.length() > ps5.b(jn8Var.g2, i3, 1)) {
                    jn8Var.B0();
                    return false;
                }
            }
            jn8Var.p0.n(textWithEntities, max);
            this.I0.setText("");
            cn.x1(this);
            jn8Var.o3 = 0L;
            jn8Var.b0(true);
            R(true);
            return true;
        }
        return super.K1();
    }

    @Override
    public final void K2(int i, boolean z) {
        super.K2(i, z);
        A3();
    }

    @Override
    public final boolean L1(boolean z, int i, int i2, long j, boolean z2) {
        jn8 jn8Var = this.E9;
        if (pq7.v1(jn8Var.g2).A2()) {
            i5.b(jn8Var.g2);
            return false;
        }
        return super.L1(z, i, i2, j, z2);
    }

    @Override
    public final void O2(boolean z) {
        boolean z2;
        jn8 jn8Var = this.E9;
        if (!jn8Var.j1 && !jn8Var.k1) {
            z2 = false;
        } else {
            z2 = true;
        }
        P2(z2, z);
    }

    @Override
    public final void Y1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.E9.K1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.Y1(f, f2, f3, z);
    }

    @Override
    public final void d1() {
        A3();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        TextView textView;
        TextView textView2;
        if (!isEnabled()) {
            RectF rectF = cn.P;
            float width = getWidth();
            jn8 jn8Var = this.E9;
            if (jn8Var.M1 != null) {
                f = this.H * 1.5f;
            } else {
                f = 0.0f;
            }
            rectF.set(0.0f, 0.0f, width + f, getHeight());
            boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (contains && (textView2 = jn8Var.M1) != null) {
                    textView2.setPressed(true);
                }
            } else if (motionEvent.getAction() == 1) {
                TextView textView3 = jn8Var.M1;
                if (textView3 != null) {
                    if (contains && textView3.isPressed()) {
                        jn8Var.S0();
                    }
                    jn8Var.M1.setPressed(false);
                }
            } else if (motionEvent.getAction() == 3 && (textView = jn8Var.M1) != null) {
                textView.setPressed(false);
            }
            TextView textView4 = jn8Var.M1;
            if (textView4 == null || !textView4.isPressed()) {
                return false;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getMessagesCount() {
        if (this.E9.s1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override
    public final long getStarsPrice() {
        long messageMinPrice;
        jn8 jn8Var = this.E9;
        if (jn8Var.s1.f) {
            messageMinPrice = jn8Var.getMessageMinPrice();
            return Math.max(messageMinPrice, jn8Var.o3);
        }
        return super.getStarsPrice();
    }

    @Override
    public final boolean m2(Runnable runnable) {
        this.E9.X(runnable);
        return true;
    }

    @Override
    public final void n1(int i, int i2) {
        jn8 jn8Var = this.E9;
        if (jn8Var.F1 != null) {
            this.f4 = true;
            this.C9 = this.I0.getMeasuredHeight();
            this.D9 = this.I0.getScrollY();
            invalidate();
            jn8Var.invalidate();
            this.B9 = jn8Var.F1.getBackgroundTop();
        }
    }

    @Override
    public final boolean y() {
        return this.E9.p0(true);
    }
}

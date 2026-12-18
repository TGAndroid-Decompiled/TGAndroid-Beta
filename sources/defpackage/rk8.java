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
public final class rk8 extends ChatActivityEnterView {
    public ValueAnimator r9;
    public int s9;
    public int t9;
    public int u9;
    public final xl8 v9;

    public rk8(xl8 xl8Var, Activity activity, xl8 xl8Var2, mw0 mw0Var) {
        super(activity, xl8Var2, null, true, mw0Var);
        this.v9 = xl8Var;
    }

    @Override
    public final void E2(int i, boolean z) {
        super.E2(i, z);
        u3();
    }

    @Override
    public final void G0(Menu menu) {
        zw1.K6(menu, null, false, !this.v9.s1.f, true, true);
    }

    @Override
    public final boolean G1() {
        long messageMinPrice;
        int i;
        int i2;
        if (this.s2.getAlpha() < 0.5f) {
            q1();
            return false;
        }
        xl8 xl8Var = this.v9;
        if (xl8Var.s1.f) {
            long j = xl8Var.o3;
            messageMinPrice = xl8Var.getMessageMinPrice();
            long max = Math.max(j, messageMinPrice);
            TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
            CharSequence j0 = ug7.j0(textWithEntities, false, false, new TextPaint());
            int length = j0.length();
            int[] iArr = ep7.s1(xl8Var.g2).Z3;
            if (iArr != null && iArr.length > 2) {
                i = iArr[2];
            } else {
                i = 400;
            }
            if (length > i) {
                NumberTextView numberTextView = this.f0;
                if (numberTextView != null) {
                    cm.D3(3.5f, numberTextView, null);
                    try {
                        this.f0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            if (!xl8Var.p0(true)) {
                if (j0 instanceof Spannable) {
                    Spannable spannable = (Spannable) j0;
                    i2 = ((cn[]) spannable.getSpans(0, j0.length(), cn.class)).length + ((j14[]) spannable.getSpans(0, j0.length(), j14.class)).length;
                } else {
                    i2 = 0;
                }
                int i3 = (int) max;
                if (i2 > ir5.b(xl8Var.g2, i3, 2) || j0.length() > ir5.b(xl8Var.g2, i3, 1)) {
                    xl8Var.B0();
                    return false;
                }
            }
            xl8Var.p0.n(textWithEntities, max);
            this.I0.setText("");
            cm.w1(this);
            xl8Var.o3 = 0L;
            xl8Var.b0(true);
            P(true);
            return true;
        }
        return super.G1();
    }

    @Override
    public final boolean H1(boolean z, int i, int i2, long j, boolean z2) {
        xl8 xl8Var = this.v9;
        if (ep7.s1(xl8Var.g2).x2()) {
            i5.b(xl8Var.g2);
            return false;
        }
        return super.H1(z, i, i2, j, z2);
    }

    @Override
    public final void I2(boolean z) {
        boolean z2;
        xl8 xl8Var = this.v9;
        if (!xl8Var.j1 && !xl8Var.k1) {
            z2 = false;
        } else {
            z2 = true;
        }
        J2(z2, z);
    }

    @Override
    public final void U1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.v9.K1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.U1(f, f2, f3, z);
    }

    @Override
    public final void a1() {
        u3();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        TextView textView;
        TextView textView2;
        if (!isEnabled()) {
            RectF rectF = cm.P;
            float width = getWidth();
            xl8 xl8Var = this.v9;
            if (xl8Var.M1 != null) {
                f = this.H * 1.5f;
            } else {
                f = 0.0f;
            }
            rectF.set(0.0f, 0.0f, width + f, getHeight());
            boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (contains && (textView2 = xl8Var.M1) != null) {
                    textView2.setPressed(true);
                }
            } else if (motionEvent.getAction() == 1) {
                TextView textView3 = xl8Var.M1;
                if (textView3 != null) {
                    if (contains && textView3.isPressed()) {
                        xl8Var.S0();
                    }
                    xl8Var.M1.setPressed(false);
                }
            } else if (motionEvent.getAction() == 3 && (textView = xl8Var.M1) != null) {
                textView.setPressed(false);
            }
            TextView textView4 = xl8Var.M1;
            if (textView4 == null || !textView4.isPressed()) {
                return false;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getMessagesCount() {
        if (this.v9.s1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override
    public final long getStarsPrice() {
        long messageMinPrice;
        xl8 xl8Var = this.v9;
        if (xl8Var.s1.f) {
            messageMinPrice = xl8Var.getMessageMinPrice();
            return Math.max(messageMinPrice, xl8Var.o3);
        }
        return super.getStarsPrice();
    }

    @Override
    public final boolean i2(Runnable runnable) {
        this.v9.X(runnable);
        return true;
    }

    @Override
    public final void j1(int i, int i2) {
        xl8 xl8Var = this.v9;
        if (xl8Var.F1 != null) {
            this.f4 = true;
            this.t9 = this.I0.getMeasuredHeight();
            this.u9 = this.I0.getScrollY();
            invalidate();
            xl8Var.invalidate();
            this.s9 = xl8Var.F1.getBackgroundTop();
        }
    }

    public final void u3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk8.u3():void");
    }

    @Override
    public final boolean w() {
        return this.v9.p0(true);
    }
}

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
public final class p78 extends ChatActivityEnterView {
    public ValueAnimator g8;
    public int h8;
    public int i8;
    public int j8;
    public final x88 k8;

    public p78(x88 x88Var, Activity activity, x88 x88Var2, pv0 pv0Var) {
        super(activity, x88Var2, null, true, pv0Var);
        this.k8 = x88Var;
    }

    @Override
    public final void F0(Menu menu) {
        zv1.E6(menu, null, false, !this.k8.E1.f, true, true);
    }

    @Override
    public final boolean G1() {
        long messageMinPrice;
        int i;
        int i2;
        if (this.p2.getAlpha() < 0.5f) {
            q1();
            return false;
        }
        x88 x88Var = this.k8;
        if (x88Var.E1.f) {
            long j = x88Var.A3;
            messageMinPrice = x88Var.getMessageMinPrice();
            long max = Math.max(j, messageMinPrice);
            TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
            CharSequence j0 = s67.j0(textWithEntities, false, false, new TextPaint());
            int length = j0.length();
            int[] iArr = ye7.t1(x88Var.s2).U3;
            if (iArr != null && iArr.length > 2) {
                i = iArr[2];
            } else {
                i = 400;
            }
            if (length > i) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    hm.A3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            if (!x88Var.v0(true)) {
                if (j0 instanceof Spannable) {
                    Spannable spannable = (Spannable) j0;
                    i2 = ((hn[]) spannable.getSpans(0, j0.length(), hn.class)).length + ((rw3[]) spannable.getSpans(0, j0.length(), rw3.class)).length;
                } else {
                    i2 = 0;
                }
                int i3 = (int) max;
                if (i2 > xh5.b(x88Var.s2, i3, 2) || j0.length() > xh5.b(x88Var.s2, i3, 1)) {
                    x88Var.H0();
                    return false;
                }
            }
            x88Var.B0.n(textWithEntities, max);
            this.F0.setText("");
            hm.t1(this);
            x88Var.A3 = 0L;
            x88Var.h0(true);
            P(true);
            return true;
        }
        return super.G1();
    }

    @Override
    public final boolean H1(boolean z, int i, int i2, long j, boolean z2) {
        x88 x88Var = this.k8;
        if (ye7.t1(x88Var.s2).y2()) {
            i5.b(x88Var.s2);
            return false;
        }
        return super.H1(z, i, i2, j, z2);
    }

    @Override
    public final void H2(int i, boolean z) {
        super.H2(i, z);
        b3();
    }

    @Override
    public final void M2(boolean z) {
        boolean z2;
        x88 x88Var = this.k8;
        if (!x88Var.v1 && !x88Var.w1) {
            z2 = false;
        } else {
            z2 = true;
        }
        N2(z2, z);
    }

    @Override
    public final void U1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.k8.W1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.U1(f, f2, f3, z);
    }

    @Override
    public final void Z0() {
        b3();
    }

    public final void b3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p78.b3():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        TextView textView;
        TextView textView2;
        if (!isEnabled()) {
            RectF rectF = hm.P;
            float width = getWidth();
            x88 x88Var = this.k8;
            if (x88Var.Y1 != null) {
                f = this.E * 1.5f;
            } else {
                f = 0.0f;
            }
            rectF.set(0.0f, 0.0f, width + f, getHeight());
            boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (contains && (textView2 = x88Var.Y1) != null) {
                    textView2.setPressed(true);
                }
            } else if (motionEvent.getAction() == 1) {
                TextView textView3 = x88Var.Y1;
                if (textView3 != null) {
                    if (contains && textView3.isPressed()) {
                        x88Var.Y0();
                    }
                    x88Var.Y1.setPressed(false);
                }
            } else if (motionEvent.getAction() == 3 && (textView = x88Var.Y1) != null) {
                textView.setPressed(false);
            }
            TextView textView4 = x88Var.Y1;
            if (textView4 == null || !textView4.isPressed()) {
                return false;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getMessagesCount() {
        if (this.k8.E1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override
    public final long getStarsPrice() {
        long messageMinPrice;
        x88 x88Var = this.k8;
        if (x88Var.E1.f) {
            messageMinPrice = x88Var.getMessageMinPrice();
            return Math.max(messageMinPrice, x88Var.A3);
        }
        return super.getStarsPrice();
    }

    @Override
    public final boolean i2(Runnable runnable) {
        this.k8.d0(runnable);
        return true;
    }

    @Override
    public final void j1(int i, int i2) {
        x88 x88Var = this.k8;
        if (x88Var.R1 != null) {
            this.c4 = true;
            this.i8 = this.F0.getMeasuredHeight();
            this.j8 = this.F0.getScrollY();
            invalidate();
            x88Var.invalidate();
            this.h8 = x88Var.R1.getBackgroundTop();
        }
    }

    @Override
    public final boolean v() {
        return this.k8.v0(true);
    }
}

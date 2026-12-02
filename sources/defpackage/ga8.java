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
public final class ga8 extends ChatActivityEnterView {
    public ValueAnimator Z7;
    public int a8;
    public int b8;
    public int c8;
    public final ob8 d8;

    public ga8(ob8 ob8Var, Activity activity, ob8 ob8Var2, nv0 nv0Var) {
        super(activity, ob8Var2, null, true, nv0Var);
        this.d8 = ob8Var;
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
        ob8 ob8Var = this.d8;
        if (ob8Var.I1.f) {
            long j = ob8Var.E3;
            messageMinPrice = ob8Var.getMessageMinPrice();
            long max = Math.max(j, messageMinPrice);
            TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
            CharSequence j0 = t87.j0(textWithEntities, false, false, new TextPaint());
            int length = j0.length();
            int[] iArr = zg7.s1(ob8Var.w2).U3;
            if (iArr != null && iArr.length > 2) {
                i = iArr[2];
            } else {
                i = 400;
            }
            if (length > i) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    ol.B3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            if (!ob8Var.x0(true)) {
                if (j0 instanceof Spannable) {
                    Spannable spannable = (Spannable) j0;
                    i2 = ((om[]) spannable.getSpans(0, j0.length(), om.class)).length + ((px3[]) spannable.getSpans(0, j0.length(), px3.class)).length;
                } else {
                    i2 = 0;
                }
                int i3 = (int) max;
                if (i2 > yj5.b(ob8Var.w2, i3, 2) || j0.length() > yj5.b(ob8Var.w2, i3, 1)) {
                    ob8Var.J0();
                    return false;
                }
            }
            ob8Var.F0.n(textWithEntities, max);
            this.F0.setText("");
            ol.u1(this);
            ob8Var.E3 = 0L;
            ob8Var.j0(true);
            Q(true);
            return true;
        }
        return super.E1();
    }

    @Override
    public final void F0(Menu menu) {
        bw1.E6(menu, null, false, !this.d8.I1.f, true, true);
    }

    @Override
    public final boolean F1(boolean z, int i, int i2, long j, boolean z2) {
        ob8 ob8Var = this.d8;
        if (zg7.s1(ob8Var.w2).w2()) {
            i5.b(ob8Var.w2);
            return false;
        }
        return super.F1(z, i, i2, j, z2);
    }

    @Override
    public final void H2(boolean z) {
        boolean z2;
        ob8 ob8Var = this.d8;
        if (!ob8Var.z1 && !ob8Var.A1) {
            z2 = false;
        } else {
            z2 = true;
        }
        I2(z2, z);
    }

    @Override
    public final void S1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.d8.a2;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.S1(f, f2, f3, z);
    }

    public final void W2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga8.W2():void");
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
            RectF rectF = ol.P;
            float width = getWidth();
            ob8 ob8Var = this.d8;
            if (ob8Var.c2 != null) {
                f = this.E * 1.5f;
            } else {
                f = 0.0f;
            }
            rectF.set(0.0f, 0.0f, width + f, getHeight());
            boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (contains && (textView2 = ob8Var.c2) != null) {
                    textView2.setPressed(true);
                }
            } else if (motionEvent.getAction() == 1) {
                TextView textView3 = ob8Var.c2;
                if (textView3 != null) {
                    if (contains && textView3.isPressed()) {
                        ob8Var.a1();
                    }
                    ob8Var.c2.setPressed(false);
                }
            } else if (motionEvent.getAction() == 3 && (textView = ob8Var.c2) != null) {
                textView.setPressed(false);
            }
            TextView textView4 = ob8Var.c2;
            if (textView4 == null || !textView4.isPressed()) {
                return false;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean g2(Runnable runnable) {
        this.d8.f0(runnable);
        return true;
    }

    @Override
    public final int getMessagesCount() {
        if (this.d8.I1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override
    public final long getStarsPrice() {
        long messageMinPrice;
        ob8 ob8Var = this.d8;
        if (ob8Var.I1.f) {
            messageMinPrice = ob8Var.getMessageMinPrice();
            return Math.max(messageMinPrice, ob8Var.E3);
        }
        return super.getStarsPrice();
    }

    @Override
    public final void h1(int i, int i2) {
        ob8 ob8Var = this.d8;
        if (ob8Var.V1 != null) {
            this.c4 = true;
            this.b8 = this.F0.getMeasuredHeight();
            this.c8 = this.F0.getScrollY();
            invalidate();
            ob8Var.invalidate();
            this.a8 = ob8Var.V1.getBackgroundTop();
        }
    }

    @Override
    public final boolean v() {
        return this.d8.x0(true);
    }
}

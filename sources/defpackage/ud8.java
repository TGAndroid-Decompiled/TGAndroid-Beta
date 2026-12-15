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
public final class ud8 extends ChatActivityEnterView {
    public ValueAnimator V7;
    public int W7;
    public int X7;
    public int Y7;
    public final bf8 Z7;

    public ud8(bf8 bf8Var, Activity activity, bf8 bf8Var2, yv0 yv0Var) {
        super(activity, bf8Var2, null, true, yv0Var);
        this.Z7 = bf8Var;
    }

    @Override
    public final void B2(int i, boolean z) {
        super.B2(i, z);
        U2();
    }

    @Override
    public final boolean D1() {
        long messageMinPrice;
        int i;
        int i2;
        if (this.p2.getAlpha() < 0.5f) {
            n1();
            return false;
        }
        bf8 bf8Var = this.Z7;
        if (bf8Var.p1.f) {
            long j = bf8Var.l3;
            messageMinPrice = bf8Var.getMessageMinPrice();
            long max = Math.max(j, messageMinPrice);
            TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
            CharSequence j0 = xa7.j0(textWithEntities, false, false, new TextPaint());
            int length = j0.length();
            int[] iArr = ij7.s1(bf8Var.d2).W3;
            if (iArr != null && iArr.length > 2) {
                i = iArr[2];
            } else {
                i = 400;
            }
            if (length > i) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    bm.D3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            if (!bf8Var.p0(true)) {
                if (j0 instanceof Spannable) {
                    Spannable spannable = (Spannable) j0;
                    i2 = ((bn[]) spannable.getSpans(0, j0.length(), bn.class)).length + ((ly3[]) spannable.getSpans(0, j0.length(), ly3.class)).length;
                } else {
                    i2 = 0;
                }
                int i3 = (int) max;
                if (i2 > lm5.b(bf8Var.d2, i3, 2) || j0.length() > lm5.b(bf8Var.d2, i3, 1)) {
                    bf8Var.B0();
                    return false;
                }
            }
            bf8Var.m0.n(textWithEntities, max);
            this.F0.setText("");
            bm.w1(this);
            bf8Var.l3 = 0L;
            bf8Var.b0(true);
            Q(true);
            return true;
        }
        return super.D1();
    }

    @Override
    public final void E0(Menu menu) {
        gw1.D6(menu, null, false, !this.Z7.p1.f, true, true);
    }

    @Override
    public final boolean E1(boolean z, int i, int i2, long j, boolean z2) {
        bf8 bf8Var = this.Z7;
        if (ij7.s1(bf8Var.d2).x2()) {
            i5.b(bf8Var.d2);
            return false;
        }
        return super.E1(z, i, i2, j, z2);
    }

    @Override
    public final void F2(boolean z) {
        boolean z2;
        bf8 bf8Var = this.Z7;
        if (!bf8Var.g1 && !bf8Var.h1) {
            z2 = false;
        } else {
            z2 = true;
        }
        G2(z2, z);
    }

    @Override
    public final void R1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.Z7.H1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.R1(f, f2, f3, z);
    }

    public final void U2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud8.U2():void");
    }

    @Override
    public final void X0() {
        U2();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        TextView textView;
        TextView textView2;
        if (!isEnabled()) {
            RectF rectF = bm.P;
            float width = getWidth();
            bf8 bf8Var = this.Z7;
            if (bf8Var.J1 != null) {
                f = this.E * 1.5f;
            } else {
                f = 0.0f;
            }
            rectF.set(0.0f, 0.0f, width + f, getHeight());
            boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (contains && (textView2 = bf8Var.J1) != null) {
                    textView2.setPressed(true);
                }
            } else if (motionEvent.getAction() == 1) {
                TextView textView3 = bf8Var.J1;
                if (textView3 != null) {
                    if (contains && textView3.isPressed()) {
                        bf8Var.S0();
                    }
                    bf8Var.J1.setPressed(false);
                }
            } else if (motionEvent.getAction() == 3 && (textView = bf8Var.J1) != null) {
                textView.setPressed(false);
            }
            TextView textView4 = bf8Var.J1;
            if (textView4 == null || !textView4.isPressed()) {
                return false;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean f2(Runnable runnable) {
        this.Z7.X(runnable);
        return true;
    }

    @Override
    public final void g1(int i, int i2) {
        bf8 bf8Var = this.Z7;
        if (bf8Var.C1 != null) {
            this.c4 = true;
            this.X7 = this.F0.getMeasuredHeight();
            this.Y7 = this.F0.getScrollY();
            invalidate();
            bf8Var.invalidate();
            this.W7 = bf8Var.C1.getBackgroundTop();
        }
    }

    @Override
    public final int getMessagesCount() {
        if (this.Z7.p1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override
    public final long getStarsPrice() {
        long messageMinPrice;
        bf8 bf8Var = this.Z7;
        if (bf8Var.p1.f) {
            messageMinPrice = bf8Var.getMessageMinPrice();
            return Math.max(messageMinPrice, bf8Var.l3);
        }
        return super.getStarsPrice();
    }

    @Override
    public final boolean v() {
        return this.Z7.p0(true);
    }
}

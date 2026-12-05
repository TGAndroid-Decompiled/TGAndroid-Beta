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
public final class pb8 extends ChatActivityEnterView {
    public ValueAnimator Z7;
    public int a8;
    public int b8;
    public int c8;
    public final wc8 d8;

    public pb8(wc8 wc8Var, Activity activity, wc8 wc8Var2, ov0 ov0Var) {
        super(activity, wc8Var2, null, true, ov0Var);
        this.d8 = wc8Var;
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
        wc8 wc8Var = this.d8;
        if (wc8Var.I1.f) {
            long j = wc8Var.E3;
            messageMinPrice = wc8Var.getMessageMinPrice();
            long max = Math.max(j, messageMinPrice);
            TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
            CharSequence j0 = e97.j0(textWithEntities, false, false, new TextPaint());
            int length = j0.length();
            int[] iArr = kh7.s1(wc8Var.w2).W3;
            if (iArr != null && iArr.length > 2) {
                i = iArr[2];
            } else {
                i = 400;
            }
            if (length > i) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    pl.C3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            if (!wc8Var.x0(true)) {
                if (j0 instanceof Spannable) {
                    Spannable spannable = (Spannable) j0;
                    i2 = ((pm[]) spannable.getSpans(0, j0.length(), pm.class)).length + ((rx3[]) spannable.getSpans(0, j0.length(), rx3.class)).length;
                } else {
                    i2 = 0;
                }
                int i3 = (int) max;
                if (i2 > hk5.b(wc8Var.w2, i3, 2) || j0.length() > hk5.b(wc8Var.w2, i3, 1)) {
                    wc8Var.J0();
                    return false;
                }
            }
            wc8Var.F0.n(textWithEntities, max);
            this.F0.setText("");
            pl.v1(this);
            wc8Var.E3 = 0L;
            wc8Var.j0(true);
            Q(true);
            return true;
        }
        return super.D1();
    }

    @Override
    public final void E0(Menu menu) {
        bw1.E6(menu, null, false, !this.d8.I1.f, true, true);
    }

    @Override
    public final boolean E1(boolean z, int i, int i2, long j, boolean z2) {
        wc8 wc8Var = this.d8;
        if (kh7.s1(wc8Var.w2).x2()) {
            i5.b(wc8Var.w2);
            return false;
        }
        return super.E1(z, i, i2, j, z2);
    }

    @Override
    public final void F2(boolean z) {
        boolean z2;
        wc8 wc8Var = this.d8;
        if (!wc8Var.z1 && !wc8Var.A1) {
            z2 = false;
        } else {
            z2 = true;
        }
        G2(z2, z);
    }

    @Override
    public final void R1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.d8.a2;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.R1(f, f2, f3, z);
    }

    public final void U2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb8.U2():void");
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
            RectF rectF = pl.P;
            float width = getWidth();
            wc8 wc8Var = this.d8;
            if (wc8Var.c2 != null) {
                f = this.E * 1.5f;
            } else {
                f = 0.0f;
            }
            rectF.set(0.0f, 0.0f, width + f, getHeight());
            boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (contains && (textView2 = wc8Var.c2) != null) {
                    textView2.setPressed(true);
                }
            } else if (motionEvent.getAction() == 1) {
                TextView textView3 = wc8Var.c2;
                if (textView3 != null) {
                    if (contains && textView3.isPressed()) {
                        wc8Var.a1();
                    }
                    wc8Var.c2.setPressed(false);
                }
            } else if (motionEvent.getAction() == 3 && (textView = wc8Var.c2) != null) {
                textView.setPressed(false);
            }
            TextView textView4 = wc8Var.c2;
            if (textView4 == null || !textView4.isPressed()) {
                return false;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean f2(Runnable runnable) {
        this.d8.f0(runnable);
        return true;
    }

    @Override
    public final void g1(int i, int i2) {
        wc8 wc8Var = this.d8;
        if (wc8Var.V1 != null) {
            this.c4 = true;
            this.b8 = this.F0.getMeasuredHeight();
            this.c8 = this.F0.getScrollY();
            invalidate();
            wc8Var.invalidate();
            this.a8 = wc8Var.V1.getBackgroundTop();
        }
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
        wc8 wc8Var = this.d8;
        if (wc8Var.I1.f) {
            messageMinPrice = wc8Var.getMessageMinPrice();
            return Math.max(messageMinPrice, wc8Var.E3);
        }
        return super.getStarsPrice();
    }

    @Override
    public final boolean v() {
        return this.d8.x0(true);
    }
}

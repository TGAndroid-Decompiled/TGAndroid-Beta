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
public final class sc8 extends ChatActivityEnterView {
    public ValueAnimator X7;
    public int Y7;
    public int Z7;
    public int a8;
    public final zd8 b8;

    public sc8(zd8 zd8Var, Activity activity, zd8 zd8Var2, yv0 yv0Var) {
        super(activity, zd8Var2, null, true, yv0Var);
        this.b8 = zd8Var;
    }

    @Override
    public final void B2(int i, boolean z) {
        super.B2(i, z);
        V2();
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
        zd8 zd8Var = this.b8;
        if (zd8Var.o1.f) {
            long j = zd8Var.k3;
            messageMinPrice = zd8Var.getMessageMinPrice();
            long max = Math.max(j, messageMinPrice);
            TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
            CharSequence j0 = ca7.j0(textWithEntities, false, false, new TextPaint());
            int length = j0.length();
            int[] iArr = li7.s1(zd8Var.c2).W3;
            if (iArr != null && iArr.length > 2) {
                i = iArr[2];
            } else {
                i = 400;
            }
            if (length > i) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    am.D3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            if (!zd8Var.p0(true)) {
                if (j0 instanceof Spannable) {
                    Spannable spannable = (Spannable) j0;
                    i2 = ((an[]) spannable.getSpans(0, j0.length(), an.class)).length + ((xx3[]) spannable.getSpans(0, j0.length(), xx3.class)).length;
                } else {
                    i2 = 0;
                }
                int i3 = (int) max;
                if (i2 > ql5.b(zd8Var.c2, i3, 2) || j0.length() > ql5.b(zd8Var.c2, i3, 1)) {
                    zd8Var.B0();
                    return false;
                }
            }
            zd8Var.l0.n(textWithEntities, max);
            this.F0.setText("");
            am.w1(this);
            zd8Var.k3 = 0L;
            zd8Var.b0(true);
            Q(true);
            return true;
        }
        return super.D1();
    }

    @Override
    public final void E0(Menu menu) {
        hw1.F6(menu, null, false, !this.b8.o1.f, true, true);
    }

    @Override
    public final boolean E1(boolean z, int i, int i2, long j, boolean z2) {
        zd8 zd8Var = this.b8;
        if (li7.s1(zd8Var.c2).x2()) {
            i5.b(zd8Var.c2);
            return false;
        }
        return super.E1(z, i, i2, j, z2);
    }

    @Override
    public final void G2(boolean z) {
        boolean z2;
        zd8 zd8Var = this.b8;
        if (!zd8Var.f1 && !zd8Var.g1) {
            z2 = false;
        } else {
            z2 = true;
        }
        H2(z2, z);
    }

    @Override
    public final void R1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.b8.G1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.R1(f, f2, f3, z);
    }

    public final void V2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc8.V2():void");
    }

    @Override
    public final void X0() {
        V2();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        TextView textView;
        TextView textView2;
        if (!isEnabled()) {
            RectF rectF = am.P;
            float width = getWidth();
            zd8 zd8Var = this.b8;
            if (zd8Var.I1 != null) {
                f = this.E * 1.5f;
            } else {
                f = 0.0f;
            }
            rectF.set(0.0f, 0.0f, width + f, getHeight());
            boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (contains && (textView2 = zd8Var.I1) != null) {
                    textView2.setPressed(true);
                }
            } else if (motionEvent.getAction() == 1) {
                TextView textView3 = zd8Var.I1;
                if (textView3 != null) {
                    if (contains && textView3.isPressed()) {
                        zd8Var.S0();
                    }
                    zd8Var.I1.setPressed(false);
                }
            } else if (motionEvent.getAction() == 3 && (textView = zd8Var.I1) != null) {
                textView.setPressed(false);
            }
            TextView textView4 = zd8Var.I1;
            if (textView4 == null || !textView4.isPressed()) {
                return false;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean f2(Runnable runnable) {
        this.b8.X(runnable);
        return true;
    }

    @Override
    public final void g1(int i, int i2) {
        zd8 zd8Var = this.b8;
        if (zd8Var.B1 != null) {
            this.c4 = true;
            this.Z7 = this.F0.getMeasuredHeight();
            this.a8 = this.F0.getScrollY();
            invalidate();
            zd8Var.invalidate();
            this.Y7 = zd8Var.B1.getBackgroundTop();
        }
    }

    @Override
    public final int getMessagesCount() {
        if (this.b8.o1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override
    public final long getStarsPrice() {
        long messageMinPrice;
        zd8 zd8Var = this.b8;
        if (zd8Var.o1.f) {
            messageMinPrice = zd8Var.getMessageMinPrice();
            return Math.max(messageMinPrice, zd8Var.k3);
        }
        return super.getStarsPrice();
    }

    @Override
    public final boolean w() {
        return this.b8.p0(true);
    }
}

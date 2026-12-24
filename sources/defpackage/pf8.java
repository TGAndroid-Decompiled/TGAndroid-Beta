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
public final class pf8 extends ChatActivityEnterView {
    public ValueAnimator W7;
    public int X7;
    public int Y7;
    public int Z7;
    public final vg8 a8;

    public pf8(vg8 vg8Var, Activity activity, vg8 vg8Var2, uv0 uv0Var) {
        super(activity, vg8Var2, null, true, uv0Var);
        this.a8 = vg8Var;
    }

    @Override
    public final void C2(int i, boolean z) {
        super.C2(i, z);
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
        vg8 vg8Var = this.a8;
        if (vg8Var.p1.f) {
            long j = vg8Var.l3;
            messageMinPrice = vg8Var.getMessageMinPrice();
            long max = Math.max(j, messageMinPrice);
            TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
            CharSequence k0 = fc7.k0(textWithEntities, false, false, new TextPaint());
            int length = k0.length();
            int[] iArr = pk7.u1(vg8Var.d2).W3;
            if (iArr != null && iArr.length > 2) {
                i = iArr[2];
            } else {
                i = 400;
            }
            if (length > i) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    bm.E3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            if (!vg8Var.p0(true)) {
                if (k0 instanceof Spannable) {
                    Spannable spannable = (Spannable) k0;
                    i2 = ((bn[]) spannable.getSpans(0, k0.length(), bn.class)).length + ((py3[]) spannable.getSpans(0, k0.length(), py3.class)).length;
                } else {
                    i2 = 0;
                }
                int i3 = (int) max;
                if (i2 > bn5.b(vg8Var.d2, i3, 2) || k0.length() > bn5.b(vg8Var.d2, i3, 1)) {
                    vg8Var.B0();
                    return false;
                }
            }
            vg8Var.m0.n(textWithEntities, max);
            this.F0.setText("");
            bm.x1(this);
            vg8Var.l3 = 0L;
            vg8Var.b0(true);
            Q(true);
            return true;
        }
        return super.E1();
    }

    @Override
    public final void F0(Menu menu) {
        zv1.D6(menu, null, false, !this.a8.p1.f, true, true);
    }

    @Override
    public final boolean F1(boolean z, int i, int i2, long j, boolean z2) {
        vg8 vg8Var = this.a8;
        if (pk7.u1(vg8Var.d2).y2()) {
            i5.b(vg8Var.d2);
            return false;
        }
        return super.F1(z, i, i2, j, z2);
    }

    @Override
    public final void G2(boolean z) {
        boolean z2;
        vg8 vg8Var = this.a8;
        if (!vg8Var.g1 && !vg8Var.h1) {
            z2 = false;
        } else {
            z2 = true;
        }
        H2(z2, z);
    }

    @Override
    public final void S1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.a8.H1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.S1(f, f2, f3, z);
    }

    public final void W2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf8.W2():void");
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
            RectF rectF = bm.P;
            float width = getWidth();
            vg8 vg8Var = this.a8;
            if (vg8Var.J1 != null) {
                f = this.E * 1.5f;
            } else {
                f = 0.0f;
            }
            rectF.set(0.0f, 0.0f, width + f, getHeight());
            boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (contains && (textView2 = vg8Var.J1) != null) {
                    textView2.setPressed(true);
                }
            } else if (motionEvent.getAction() == 1) {
                TextView textView3 = vg8Var.J1;
                if (textView3 != null) {
                    if (contains && textView3.isPressed()) {
                        vg8Var.S0();
                    }
                    vg8Var.J1.setPressed(false);
                }
            } else if (motionEvent.getAction() == 3 && (textView = vg8Var.J1) != null) {
                textView.setPressed(false);
            }
            TextView textView4 = vg8Var.J1;
            if (textView4 == null || !textView4.isPressed()) {
                return false;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean g2(Runnable runnable) {
        this.a8.X(runnable);
        return true;
    }

    @Override
    public final int getMessagesCount() {
        if (this.a8.p1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override
    public final long getStarsPrice() {
        long messageMinPrice;
        vg8 vg8Var = this.a8;
        if (vg8Var.p1.f) {
            messageMinPrice = vg8Var.getMessageMinPrice();
            return Math.max(messageMinPrice, vg8Var.l3);
        }
        return super.getStarsPrice();
    }

    @Override
    public final void h1(int i, int i2) {
        vg8 vg8Var = this.a8;
        if (vg8Var.C1 != null) {
            this.c4 = true;
            this.Y7 = this.F0.getMeasuredHeight();
            this.Z7 = this.F0.getScrollY();
            invalidate();
            vg8Var.invalidate();
            this.X7 = vg8Var.C1.getBackgroundTop();
        }
    }

    @Override
    public final boolean w() {
        return this.a8.p0(true);
    }
}

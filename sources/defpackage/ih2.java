package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class ih2 extends do1 {
    public StaticLayout B0;
    public int C0;
    public final RectF D0;

    public ih2(z6c z6cVar, Context context, boolean z) {
        super(z6cVar, context, z);
        this.D0 = new RectF();
    }

    public static CharSequence i0(CharSequence charSequence, TextPaint textPaint) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (p24 p24Var : (p24[]) spannable.getSpans(0, spannable.length(), p24.class)) {
                spannable.removeSpan(p24Var);
            }
        }
        return s24.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
    }

    @Override
    public final StaticLayout C(int i, TextPaint textPaint, CharSequence charSequence) {
        this.B0 = null;
        this.C0 = 0;
        if (!this.i0) {
            return super.C(i, textPaint, charSequence);
        }
        CharSequence i0 = i0(charSequence, textPaint);
        StaticLayout staticLayout = new StaticLayout(s24.n(cn.W2(uo6.M0(2131743815, null)), textPaint.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.B0 = staticLayout;
        this.C0 = cn.M(12.0f) + staticLayout.getHeight();
        return new StaticLayout(i0, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override
    public final void E(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        canvas.save();
        canvas.translate((getLayoutWidth() - this.B0.getWidth()) / 2, getTextY() - this.C0);
        this.B0.draw(canvas);
        canvas.restore();
    }

    @Override
    public final RectF M(int i) {
        if (this.B0 == null) {
            return null;
        }
        float measuredWidth = getMeasuredWidth() / 2;
        float textWidth = (getTextWidth() / 2.0f) + measuredWidth + cn.M(17.0f);
        int textHeight = getTextHeight() + i + this.C0;
        RectF rectF = this.D0;
        rectF.set((measuredWidth - (getTextWidth() / 2.0f)) - cn.M(17.0f), i, textWidth, cn.M(28.0f) + textHeight);
        return rectF;
    }

    @Override
    public final int P(int i) {
        float f;
        if (this.i0) {
            if (this.L) {
                f = 28.0f;
            } else {
                f = 82.0f;
            }
            return Math.min(i - cn.M(f), cn.M(272.0f));
        }
        return i;
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getCardExtraHeight() {
        if (this.B0 != null) {
            return cn.M(24.0f) + this.C0;
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override
    public ee2 getItemType() {
        return ee2.O;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override
    public TextPaint getTextLayoutPaint() {
        if (this.i0) {
            return (TextPaint) Q("paintChatActionText3");
        }
        return super.getTextLayoutPaint();
    }

    @Override
    public int getTextTopOffset() {
        if (this.B0 != null) {
            return cn.M(11.0f) + this.C0;
        }
        return 0;
    }
}

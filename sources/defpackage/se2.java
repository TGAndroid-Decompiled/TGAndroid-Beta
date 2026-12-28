package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class se2 extends om1 {
    public StaticLayout B0;
    public int C0;
    public final RectF D0;

    public se2(wie wieVar, Context context, boolean z) {
        super(wieVar, context, z);
        this.D0 = new RectF();
    }

    public static CharSequence k0(CharSequence charSequence, TextPaint textPaint) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (kz3 kz3Var : (kz3[]) spannable.getSpans(0, spannable.length(), kz3.class)) {
                spannable.removeSpan(kz3Var);
            }
        }
        return nz3.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
    }

    @Override
    public final StaticLayout C(int i, TextPaint textPaint, CharSequence charSequence) {
        this.B0 = null;
        this.C0 = 0;
        if (!this.i0) {
            return super.C(i, textPaint, charSequence);
        }
        CharSequence k0 = k0(charSequence, textPaint);
        StaticLayout staticLayout = new StaticLayout(nz3.n(nm.X2(ki6.M0(2131743815, null)), textPaint.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.B0 = staticLayout;
        this.C0 = nm.M(12.0f) + staticLayout.getHeight();
        return new StaticLayout(k0, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
    public final RectF O(int i) {
        if (this.B0 == null) {
            return null;
        }
        float measuredWidth = getMeasuredWidth() / 2;
        float textWidth = (getTextWidth() / 2.0f) + measuredWidth + nm.M(17.0f);
        int textHeight = getTextHeight() + i + this.C0;
        RectF rectF = this.D0;
        rectF.set((measuredWidth - (getTextWidth() / 2.0f)) - nm.M(17.0f), i, textWidth, nm.M(28.0f) + textHeight);
        return rectF;
    }

    @Override
    public final int R(int i) {
        float f;
        if (this.i0) {
            if (this.L) {
                f = 28.0f;
            } else {
                f = 82.0f;
            }
            return Math.min(i - nm.M(f), nm.M(272.0f));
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
            return nm.M(24.0f) + this.C0;
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override
    public ub2 getItemType() {
        return ub2.O;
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
            return (TextPaint) S("paintChatActionText3");
        }
        return super.getTextLayoutPaint();
    }

    @Override
    public int getTextTopOffset() {
        if (this.B0 != null) {
            return nm.M(11.0f) + this.C0;
        }
        return 0;
    }
}

package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class ihf extends CharacterStyle implements UpdateAppearance {
    public static final int b = 0;
    public final float a = 0.4f;

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setAlpha((int) (textPaint.getAlpha() * this.a));
    }
}

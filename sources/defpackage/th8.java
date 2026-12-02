package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
public final class th8 implements LineHeightSpan {
    public final byte a;

    public th8(byte b) {
        this.a = b;
    }

    @Override
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                fontMetricsInt.descent = ol.M(4.0f) + fontMetricsInt.descent;
                fontMetricsInt.ascent = fontMetricsInt.ascent;
                return;
            default:
                fontMetricsInt.ascent -= ol.M(2.0f);
                fontMetricsInt.top -= ol.M(2.0f);
                return;
        }
    }
}

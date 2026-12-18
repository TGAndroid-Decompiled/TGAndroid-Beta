package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
public final class bs8 implements LineHeightSpan {
    public final byte a;

    public bs8(byte b) {
        this.a = b;
    }

    @Override
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                fontMetricsInt.descent = cm.M(4.0f) + fontMetricsInt.descent;
                fontMetricsInt.ascent = fontMetricsInt.ascent;
                return;
            default:
                fontMetricsInt.ascent -= cm.M(2.0f);
                fontMetricsInt.top -= cm.M(2.0f);
                return;
        }
    }
}

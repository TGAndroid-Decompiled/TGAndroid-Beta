package defpackage;

import android.widget.TextView;
public final class oj extends TextView {
    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(s24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}

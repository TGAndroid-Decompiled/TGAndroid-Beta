package defpackage;

import android.widget.TextView;
public final class ki extends TextView {
    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(m14.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}

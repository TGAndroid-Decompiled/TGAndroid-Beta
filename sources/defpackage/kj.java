package defpackage;

import android.widget.TextView;
public final class kj extends TextView {
    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(u24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}

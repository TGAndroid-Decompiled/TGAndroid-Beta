package defpackage;

import android.widget.TextView;
public final class pj extends TextView {
    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(p24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}

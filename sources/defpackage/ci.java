package defpackage;

import android.widget.TextView;
public final class ci extends TextView {
    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(sx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}

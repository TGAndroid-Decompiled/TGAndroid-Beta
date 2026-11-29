package defpackage;

import android.widget.TextView;
public final class vi extends TextView {
    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(uw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}

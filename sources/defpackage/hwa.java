package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class hwa extends ClickableSpan {
    public final long a;
    public final zxa b;

    public hwa(zxa zxaVar, long j) {
        this.b = zxaVar;
        this.a = j;
    }

    @Override
    public final void onClick(View view) {
        this.b.Z1(this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(textPaint.linkColor);
    }
}

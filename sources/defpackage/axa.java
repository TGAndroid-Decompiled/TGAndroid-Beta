package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class axa extends ClickableSpan {
    public final long a;
    public final sya b;

    public axa(sya syaVar, long j) {
        this.b = syaVar;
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

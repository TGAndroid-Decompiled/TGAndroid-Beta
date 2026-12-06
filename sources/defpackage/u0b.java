package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class u0b extends ClickableSpan {
    public final long a;
    public final m2b b;

    public u0b(m2b m2bVar, long j) {
        this.b = m2bVar;
        this.a = j;
    }

    @Override
    public final void onClick(View view) {
        this.b.T1(this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(textPaint.linkColor);
    }
}

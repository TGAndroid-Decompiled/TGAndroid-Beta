package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class k0b extends ClickableSpan {
    public final long a;
    public final d2b b;

    public k0b(d2b d2bVar, long j) {
        this.b = d2bVar;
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

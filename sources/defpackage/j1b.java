package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class j1b extends ClickableSpan {
    public final long a;
    public final d3b b;

    public j1b(d3b d3bVar, long j) {
        this.b = d3bVar;
        this.a = j;
    }

    @Override
    public final void onClick(View view) {
        this.b.V1(this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(textPaint.linkColor);
    }
}

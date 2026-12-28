package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class h1b extends ClickableSpan {
    public final long a;
    public final c3b b;

    public h1b(c3b c3bVar, long j) {
        this.b = c3bVar;
        this.a = j;
    }

    @Override
    public final void onClick(View view) {
        this.b.Y1(this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(textPaint.linkColor);
    }
}

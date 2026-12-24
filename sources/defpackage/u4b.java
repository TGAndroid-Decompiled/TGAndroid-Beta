package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class u4b extends ClickableSpan {
    public final long a;
    public final o6b b;

    public u4b(o6b o6bVar, long j) {
        this.b = o6bVar;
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

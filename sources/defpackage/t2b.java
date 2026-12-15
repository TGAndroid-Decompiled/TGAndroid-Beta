package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class t2b extends ClickableSpan {
    public final long a;
    public final p4b b;

    public t2b(p4b p4bVar, long j) {
        this.b = p4bVar;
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

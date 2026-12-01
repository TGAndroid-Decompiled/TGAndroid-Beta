package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class aya extends ClickableSpan {
    public final long a;
    public final tza b;

    public aya(tza tzaVar, long j) {
        this.b = tzaVar;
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

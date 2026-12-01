package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class eya extends ClickableSpan {
    public final long a;
    public final wza b;

    public eya(wza wzaVar, long j) {
        this.b = wzaVar;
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

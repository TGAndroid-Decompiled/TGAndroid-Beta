package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class sva extends ClickableSpan {
    public final long a;
    public final kxa b;

    public sva(kxa kxaVar, long j) {
        this.b = kxaVar;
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

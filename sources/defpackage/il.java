package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class il extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final rtb c;
    public final Runnable d;

    public il(boolean z, int i, rtb rtbVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = rtbVar;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        this.d.run();
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(ol.o());
        }
        textPaint.setColor(wtb.v0(this.b, this.c));
    }
}

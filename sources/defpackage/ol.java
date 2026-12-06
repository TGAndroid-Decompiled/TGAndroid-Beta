package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class ol extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final nvb c;
    public final Runnable d;

    public ol(boolean z, int i, nvb nvbVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = nvbVar;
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
            textPaint.setTypeface(ul.o());
        }
        textPaint.setColor(svb.w0(this.b, this.c));
    }
}

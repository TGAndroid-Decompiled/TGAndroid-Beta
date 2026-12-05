package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class jl extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final hvb c;
    public final Runnable d;

    public jl(boolean z, int i, hvb hvbVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = hvbVar;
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
            textPaint.setTypeface(pl.o());
        }
        textPaint.setColor(lvb.v0(this.b, this.c));
    }
}

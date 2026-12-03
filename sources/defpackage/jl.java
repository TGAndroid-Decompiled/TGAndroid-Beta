package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class jl extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final stb c;
    public final Runnable d;

    public jl(boolean z, int i, stb stbVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = stbVar;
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
        textPaint.setColor(wtb.v0(this.b, this.c));
    }
}

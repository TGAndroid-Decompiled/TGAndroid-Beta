package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class al extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final kqb c;
    public final Runnable d;

    public al(boolean z, int i, kqb kqbVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = kqbVar;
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
            textPaint.setTypeface(gl.o());
        }
        textPaint.setColor(pqb.v0(this.b, this.c));
    }
}

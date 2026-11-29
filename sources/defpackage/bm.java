package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class bm extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final wqb c;
    public final Runnable d;

    public bm(boolean z, int i, wqb wqbVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = wqbVar;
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
            textPaint.setTypeface(hm.o());
        }
        textPaint.setColor(brb.v0(this.b, this.c));
    }
}

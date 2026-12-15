package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class vl extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final cyb c;
    public final Runnable d;

    public vl(boolean z, int i, cyb cybVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = cybVar;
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
            textPaint.setTypeface(bm.o());
        }
        textPaint.setColor(gyb.u0(this.b, this.c));
    }
}

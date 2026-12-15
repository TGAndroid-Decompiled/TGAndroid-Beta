package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class vl extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final rxb c;
    public final Runnable d;

    public vl(boolean z, int i, rxb rxbVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = rxbVar;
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
        textPaint.setColor(vxb.u0(this.b, this.c));
    }
}

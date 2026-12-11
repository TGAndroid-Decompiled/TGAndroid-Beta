package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class ul extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final ewb c;
    public final Runnable d;

    public ul(boolean z, int i, ewb ewbVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = ewbVar;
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
            textPaint.setTypeface(am.o());
        }
        textPaint.setColor(jwb.w0(this.b, this.c));
    }
}

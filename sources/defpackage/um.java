package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class um extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final krd c;
    public final Runnable d;

    public um(boolean z, int i, krd krdVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = krdVar;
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
            textPaint.setTypeface(an.o());
        }
        textPaint.setColor(ord.u0(this.b, this.c));
    }
}

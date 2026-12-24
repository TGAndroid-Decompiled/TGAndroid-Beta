package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class vl extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final k0c c;
    public final Runnable d;

    public vl(boolean z, int i, k0c k0cVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = k0cVar;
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
        textPaint.setColor(p0c.u0(this.b, this.c));
    }
}

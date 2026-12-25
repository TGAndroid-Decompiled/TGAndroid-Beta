package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class dhb extends ClickableSpan {
    public final ggb a;

    public dhb(ggb ggbVar) {
        this.a = ggbVar;
    }

    @Override
    public final void onClick(View view) {
        this.a.run();
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}

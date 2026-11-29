package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.ui.p;
public final class g58 extends ClickableSpan {
    public final p a;

    public g58(p pVar) {
        this.a = pVar;
    }

    @Override
    public final void onClick(View view) {
        p pVar = this.a;
        pVar.presentFragment(new rac(6, pVar.b0));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}

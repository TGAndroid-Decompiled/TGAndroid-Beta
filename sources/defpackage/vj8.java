package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.ui.p;
public final class vj8 extends ClickableSpan {
    public final p a;

    public vj8(p pVar) {
        this.a = pVar;
    }

    @Override
    public final void onClick(View view) {
        p pVar = this.a;
        pVar.presentFragment(new usc(6, pVar.e0));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}

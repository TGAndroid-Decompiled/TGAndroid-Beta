package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class s5b extends ClickableSpan {
    public final v4b a;

    public s5b(v4b v4bVar) {
        this.a = v4bVar;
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

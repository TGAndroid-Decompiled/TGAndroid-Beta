package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class b78 extends ClickableSpan {
    public final k78 a;

    public b78(k78 k78Var) {
        this.a = k78Var;
    }

    @Override
    public final void onClick(View view) {
        k78 k78Var = this.a;
        l11.u(k78Var.getParentActivity(), k78Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(pl.o());
    }
}

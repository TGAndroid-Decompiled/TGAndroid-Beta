package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class r58 extends ClickableSpan {
    public final b68 a;

    public r58(b68 b68Var) {
        this.a = b68Var;
    }

    @Override
    public final void onClick(View view) {
        b68 b68Var = this.a;
        l11.u(b68Var.getParentActivity(), b68Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(pl.o());
    }
}

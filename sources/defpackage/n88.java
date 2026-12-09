package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class n88 extends ClickableSpan {
    public final w88 a;

    public n88(w88 w88Var) {
        this.a = w88Var;
    }

    @Override
    public final void onClick(View view) {
        w88 w88Var = this.a;
        v11.u(w88Var.getParentActivity(), w88Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(bm.o());
    }
}

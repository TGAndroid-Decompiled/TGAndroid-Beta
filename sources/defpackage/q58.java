package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class q58 extends ClickableSpan {
    public final a68 a;

    public q58(a68 a68Var) {
        this.a = a68Var;
    }

    @Override
    public final void onClick(View view) {
        a68 a68Var = this.a;
        k11.u(a68Var.getParentActivity(), a68Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(ol.o());
    }
}

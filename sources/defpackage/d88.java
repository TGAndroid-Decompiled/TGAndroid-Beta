package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class d88 extends ClickableSpan {
    public final m88 a;

    public d88(m88 m88Var) {
        this.a = m88Var;
    }

    @Override
    public final void onClick(View view) {
        m88 m88Var = this.a;
        v11.u(m88Var.getParentActivity(), m88Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(am.o());
    }
}

package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class a38 extends ClickableSpan {
    public final j38 a;

    public a38(j38 j38Var) {
        this.a = j38Var;
    }

    @Override
    public final void onClick(View view) {
        j38 j38Var = this.a;
        m11.u(j38Var.getParentActivity(), j38Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(hm.o());
    }
}

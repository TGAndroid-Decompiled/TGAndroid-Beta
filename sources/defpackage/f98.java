package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class f98 extends ClickableSpan {
    public final o98 a;

    public f98(o98 o98Var) {
        this.a = o98Var;
    }

    @Override
    public final void onClick(View view) {
        o98 o98Var = this.a;
        v11.u(o98Var.getParentActivity(), o98Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(bm.o());
    }
}

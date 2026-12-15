package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class i98 extends ClickableSpan {
    public final r98 a;

    public i98(r98 r98Var) {
        this.a = r98Var;
    }

    @Override
    public final void onClick(View view) {
        r98 r98Var = this.a;
        v11.u(r98Var.getParentActivity(), r98Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(bm.o());
    }
}

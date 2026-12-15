package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class j98 extends ClickableSpan {
    public final s98 a;

    public j98(s98 s98Var) {
        this.a = s98Var;
    }

    @Override
    public final void onClick(View view) {
        s98 s98Var = this.a;
        v11.u(s98Var.getParentActivity(), s98Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(bm.o());
    }
}

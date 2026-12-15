package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class l98 extends ClickableSpan {
    public final u98 a;

    public l98(u98 u98Var) {
        this.a = u98Var;
    }

    @Override
    public final void onClick(View view) {
        u98 u98Var = this.a;
        v11.u(u98Var.getParentActivity(), u98Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(bm.o());
    }
}

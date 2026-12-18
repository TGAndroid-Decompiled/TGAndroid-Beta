package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class cg8 extends ClickableSpan {
    public final lg8 a;

    public cg8(lg8 lg8Var) {
        this.a = lg8Var;
    }

    @Override
    public final void onClick(View view) {
        lg8 lg8Var = this.a;
        l21.u(lg8Var.getParentActivity(), lg8Var.H.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(cm.o());
    }
}

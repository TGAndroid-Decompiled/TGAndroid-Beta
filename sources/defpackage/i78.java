package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class i78 extends ClickableSpan {
    public final r78 a;

    public i78(r78 r78Var) {
        this.a = r78Var;
    }

    @Override
    public final void onClick(View view) {
        r78 r78Var = this.a;
        q11.u(r78Var.getParentActivity(), r78Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(ul.o());
    }
}

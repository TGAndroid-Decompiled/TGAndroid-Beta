package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class ih8 extends ClickableSpan {
    public final rh8 a;

    public ih8(rh8 rh8Var) {
        this.a = rh8Var;
    }

    @Override
    public final void onClick(View view) {
        rh8 rh8Var = this.a;
        g31.u(rh8Var.getParentActivity(), rh8Var.H.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(an.o());
    }
}

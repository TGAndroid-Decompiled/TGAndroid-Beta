package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class q28 extends ClickableSpan {
    public final z28 a;

    public q28(z28 z28Var) {
        this.a = z28Var;
    }

    @Override
    public final void onClick(View view) {
        z28 z28Var = this.a;
        n01.u(z28Var.getParentActivity(), z28Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(gl.o());
    }
}

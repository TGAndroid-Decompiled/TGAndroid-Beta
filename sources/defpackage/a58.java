package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class a58 extends ClickableSpan {
    public final j58 a;

    public a58(j58 j58Var) {
        this.a = j58Var;
    }

    @Override
    public final void onClick(View view) {
        j58 j58Var = this.a;
        y01.u(j58Var.getParentActivity(), j58Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(gl.o());
    }
}

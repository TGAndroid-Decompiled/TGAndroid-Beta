package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class b58 extends ClickableSpan {
    public final l58 a;

    public b58(l58 l58Var) {
        this.a = l58Var;
    }

    @Override
    public final void onClick(View view) {
        l58 l58Var = this.a;
        y01.u(l58Var.getParentActivity(), l58Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(gl.o());
    }
}

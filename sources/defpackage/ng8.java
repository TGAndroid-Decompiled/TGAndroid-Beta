package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class ng8 extends ClickableSpan {
    public final wg8 a;

    public ng8(wg8 wg8Var) {
        this.a = wg8Var;
    }

    @Override
    public final void onClick(View view) {
        wg8 wg8Var = this.a;
        k31.u(wg8Var.getParentActivity(), wg8Var.H.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(cn.o());
    }
}

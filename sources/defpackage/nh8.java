package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class nh8 extends ClickableSpan {
    public final wh8 a;

    public nh8(wh8 wh8Var) {
        this.a = wh8Var;
    }

    @Override
    public final void onClick(View view) {
        wh8 wh8Var = this.a;
        m31.u(wh8Var.getParentActivity(), wh8Var.H.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(cn.o());
    }
}

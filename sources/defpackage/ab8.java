package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class ab8 extends ClickableSpan {
    public final jb8 a;

    public ab8(jb8 jb8Var) {
        this.a = jb8Var;
    }

    @Override
    public final void onClick(View view) {
        jb8 jb8Var = this.a;
        s11.u(jb8Var.getParentActivity(), jb8Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(bm.o());
    }
}

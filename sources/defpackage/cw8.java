package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class cw8 extends URLSpan {
    public final String a;
    public final lw8 b;

    public cw8(lw8 lw8Var, String str, String str2) {
        super(str);
        this.b = lw8Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        y01.u(this.b.e.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}

package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class ow8 extends URLSpan {
    public final String a;
    public final ww8 b;

    public ow8(ww8 ww8Var, String str, String str2) {
        super(str);
        this.b = ww8Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        j4h.u(this.b.e.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}

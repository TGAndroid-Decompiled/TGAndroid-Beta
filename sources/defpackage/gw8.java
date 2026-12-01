package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class gw8 extends URLSpan {
    public final String a;
    public final pw8 b;

    public gw8(pw8 pw8Var, String str, String str2) {
        super(str);
        this.b = pw8Var;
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
